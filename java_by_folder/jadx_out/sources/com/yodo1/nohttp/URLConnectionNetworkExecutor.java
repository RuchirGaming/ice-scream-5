package com.yodo1.nohttp;

import android.os.Build;
import com.yodo1.nohttp.tools.HeaderUtils;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class URLConnectionNetworkExecutor implements NetworkExecutor {
    private static InputStream getErrorStream(String str, HttpURLConnection httpURLConnection) {
        return gzipInputStream(str, httpURLConnection.getErrorStream());
    }

    private static InputStream getInputStream(String str, HttpURLConnection httpURLConnection) {
        return gzipInputStream(str, httpURLConnection.getInputStream());
    }

    public static InputStream getServerStream(int i, String str, HttpURLConnection httpURLConnection) {
        return i >= 400 ? getErrorStream(str, httpURLConnection) : getInputStream(str, httpURLConnection);
    }

    private static InputStream gzipInputStream(String str, InputStream inputStream) {
        return HeaderUtils.isGzipContent(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    private boolean isAllowBody(RequestMethod requestMethod) {
        boolean zAllowRequestBody = requestMethod.allowRequestBody();
        if (Build.VERSION.SDK_INT < 21) {
            return zAllowRequestBody && requestMethod != RequestMethod.DELETE;
        }
        return zAllowRequestBody;
    }

    @Override // com.yodo1.nohttp.NetworkExecutor
    public Network execute(BasicRequest basicRequest) throws ProtocolException {
        URL url = new URL(basicRequest.url());
        Proxy proxy = basicRequest.getProxy();
        HttpURLConnection httpURLConnection = (HttpURLConnection) (proxy == null ? url.openConnection() : url.openConnection(proxy));
        httpURLConnection.setConnectTimeout(basicRequest.getConnectTimeout());
        httpURLConnection.setReadTimeout(basicRequest.getReadTimeout());
        httpURLConnection.setInstanceFollowRedirects(false);
        if (httpURLConnection instanceof HttpsURLConnection) {
            SSLSocketFactory sSLSocketFactory = basicRequest.getSSLSocketFactory();
            if (sSLSocketFactory != null) {
                ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLSocketFactory);
            }
            HostnameVerifier hostnameVerifier = basicRequest.getHostnameVerifier();
            if (hostnameVerifier != null) {
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(hostnameVerifier);
            }
        }
        httpURLConnection.setRequestMethod(basicRequest.getRequestMethod().getValue());
        httpURLConnection.setDoInput(true);
        boolean zIsAllowBody = isAllowBody(basicRequest.getRequestMethod());
        httpURLConnection.setDoOutput(zIsAllowBody);
        Headers headers = basicRequest.getHeaders();
        List<String> values = headers.getValues("Connection");
        if (values == null || values.size() == 0) {
            headers.set("Connection", Build.VERSION.SDK_INT > 19 ? Headers.HEAD_VALUE_CONNECTION_KEEP_ALIVE : "close");
        }
        if (zIsAllowBody) {
            long contentLength = basicRequest.getContentLength();
            if (contentLength <= 2147483647L) {
                httpURLConnection.setFixedLengthStreamingMode((int) contentLength);
            } else if (Build.VERSION.SDK_INT >= 19) {
                httpURLConnection.setFixedLengthStreamingMode(contentLength);
            } else {
                httpURLConnection.setChunkedStreamingMode(262144);
            }
            headers.set("Content-Length", Long.toString(contentLength));
        }
        for (Map.Entry<String, String> entry : headers.toRequestHeaders().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            Logger.i(key + ": " + value);
            httpURLConnection.setRequestProperty(key, value);
        }
        httpURLConnection.connect();
        return new URLConnectionNetwork(httpURLConnection);
    }
}
