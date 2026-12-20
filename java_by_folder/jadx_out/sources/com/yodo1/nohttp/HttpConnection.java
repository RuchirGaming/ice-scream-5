package com.yodo1.nohttp;

import android.text.TextUtils;
import android.webkit.URLUtil;
import com.yodo1.nohttp.error.NetworkError;
import com.yodo1.nohttp.error.TimeoutError;
import com.yodo1.nohttp.error.URLError;
import com.yodo1.nohttp.error.UnKnownHostError;
import com.yodo1.nohttp.tools.IOUtils;
import com.yodo1.nohttp.tools.NetUtils;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class HttpConnection {
    private NetworkExecutor mExecutor;

    public HttpConnection(NetworkExecutor networkExecutor) {
        this.mExecutor = networkExecutor;
    }

    private Network createConnectionAndWriteData(BasicRequest<?> basicRequest) throws Exception {
        boolean z = true;
        Exception e = null;
        Network networkCreateNetwork = null;
        for (int retryCount = basicRequest.getRetryCount() + 1; z && retryCount > 0; retryCount--) {
            try {
                networkCreateNetwork = createNetwork(basicRequest);
                z = false;
                e = null;
            } catch (Exception e2) {
                e = e2;
            }
        }
        if (z) {
            throw e;
        }
        if (basicRequest.getRequestMethod().allowRequestBody()) {
            writeRequestBody(basicRequest, networkCreateNetwork.getOutputStream());
        }
        return networkCreateNetwork;
    }

    private Network createNetwork(BasicRequest<?> basicRequest) {
        basicRequest.onPreExecute();
        String strUrl = basicRequest.url();
        Logger.i("Request address: " + strUrl);
        Logger.i("Request method: " + basicRequest.getRequestMethod());
        Headers headers = basicRequest.getHeaders();
        headers.set("Content-Type", basicRequest.getContentType());
        List<String> values = headers.getValues("Connection");
        if (values == null || values.size() == 0) {
            headers.add("Connection", Headers.HEAD_VALUE_CONNECTION_KEEP_ALIVE);
        }
        if (basicRequest.getRequestMethod().allowRequestBody()) {
            headers.set("Content-Length", Long.toString(basicRequest.getContentLength()));
        }
        headers.addCookie(new URI(strUrl), NoHttp.getInitializeConfig().getCookieManager());
        return this.mExecutor.execute(basicRequest);
    }

    private Connection handleRedirect(BasicRequest<?> basicRequest, Headers headers) {
        RedirectHandler redirectHandler = basicRequest.getRedirectHandler();
        BasicRequest<?> basicRequest2 = null;
        if (redirectHandler != null) {
            if (redirectHandler.isDisallowedRedirect(headers)) {
                return new Connection(null, headers, null, null);
            }
            basicRequest2 = redirectHandler.onRedirect(basicRequest, headers);
        }
        if (basicRequest2 == null) {
            String location = headers.getLocation();
            if (!URLUtil.isNetworkUrl(location)) {
                try {
                    URL url = new URL(basicRequest.url());
                    if (!location.startsWith("/")) {
                        location = "/" + location;
                    }
                    location = url.getProtocol() + "://" + url.getHost() + location;
                } catch (MalformedURLException unused) {
                }
            }
            basicRequest2 = new BasicRequest<>(location, basicRequest.getRequestMethod());
            basicRequest2.setRedirectHandler(basicRequest.getRedirectHandler());
            basicRequest2.setSSLSocketFactory(basicRequest.getSSLSocketFactory());
            basicRequest2.setHostnameVerifier(basicRequest.getHostnameVerifier());
            basicRequest2.setParamsEncoding(basicRequest.getParamsEncoding());
            basicRequest2.setProxy(basicRequest.getProxy());
        }
        return getConnection(basicRequest2);
    }

    public static boolean hasResponseBody(int i) {
        return (100 > i || i >= 200) && i != 204 && i != 205 && (300 > i || i >= 400);
    }

    public static boolean hasResponseBody(RequestMethod requestMethod, int i) {
        return requestMethod != RequestMethod.HEAD && hasResponseBody(i);
    }

    private Headers parseResponseHeaders(URI uri, int i, Map<String, List<String>> map) {
        try {
            NoHttp.getInitializeConfig().getCookieManager().put(uri, map);
        } catch (IOException e) {
            Logger.e(e, "Save cookie filed: " + uri.toString() + ".");
        }
        Headers headers = new Headers();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            headers.add(entry.getKey(), (List) entry.getValue());
        }
        headers.set(Headers.HEAD_KEY_RESPONSE_CODE, Integer.toString(i));
        for (String str : headers.keySet()) {
            for (String str2 : headers.getValues(str)) {
                StringBuilder sb = new StringBuilder();
                if (!TextUtils.isEmpty(str)) {
                    sb.append(str);
                    sb.append(": ");
                }
                if (!TextUtils.isEmpty(str2)) {
                    sb.append(str2);
                }
                Logger.i(sb.toString());
            }
        }
        return headers;
    }

    private void writeRequestBody(BasicRequest<?> basicRequest, OutputStream outputStream) throws IOException {
        Logger.i("-------Send handle data start-------");
        BufferedOutputStream bufferedOutputStream = IOUtils.toBufferedOutputStream(outputStream);
        basicRequest.onWriteRequestBody(bufferedOutputStream);
        IOUtils.closeQuietly(bufferedOutputStream);
        Logger.i("-------Send handle data end-------");
    }

    public Connection getConnection(BasicRequest<?> basicRequest) {
        Network networkCreateConnectionAndWriteData;
        InputStream serverStream;
        Exception unKnownHostError;
        Logger.d("--------------Request start--------------");
        Headers headers = new Headers();
        String strUrl = basicRequest.url();
        InputStream inputStream = null;
        excException = null;
        Exception excException = null;
        inputStream = null;
        try {
            try {
                if (!NetUtils.isNetworkAvailable()) {
                    throw new NetworkError("The network is not available, please check the network. The requested url is:" + strUrl);
                }
                networkCreateConnectionAndWriteData = createConnectionAndWriteData(basicRequest);
                try {
                    Logger.d("-------Response start-------");
                    int responseCode = networkCreateConnectionAndWriteData.getResponseCode();
                    headers = parseResponseHeaders(new URI(basicRequest.url()), responseCode, networkCreateConnectionAndWriteData.getResponseHeaders());
                    if (responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307) {
                        Connection connectionHandleRedirect = handleRedirect(basicRequest, headers);
                        headers = connectionHandleRedirect.responseHeaders();
                        InputStream inputStreamServerStream = connectionHandleRedirect.serverStream();
                        try {
                            excException = connectionHandleRedirect.exception();
                            serverStream = inputStreamServerStream;
                        } catch (MalformedURLException unused) {
                            serverStream = inputStreamServerStream;
                            unKnownHostError = new URLError("The url is malformed: " + strUrl + ".");
                            Logger.e((Throwable) unKnownHostError);
                            excException = unKnownHostError;
                            Logger.d("--------------Request finish--------------");
                            return new Connection(networkCreateConnectionAndWriteData, headers, serverStream, excException);
                        } catch (SocketTimeoutException unused2) {
                            serverStream = inputStreamServerStream;
                            unKnownHostError = new TimeoutError("Request time out: " + strUrl + ".");
                            Logger.e((Throwable) unKnownHostError);
                            excException = unKnownHostError;
                            Logger.d("--------------Request finish--------------");
                            return new Connection(networkCreateConnectionAndWriteData, headers, serverStream, excException);
                        } catch (UnknownHostException unused3) {
                            serverStream = inputStreamServerStream;
                            unKnownHostError = new UnKnownHostError("Hostname can not be resolved: " + strUrl + ".");
                            Logger.e((Throwable) unKnownHostError);
                            excException = unKnownHostError;
                            Logger.d("--------------Request finish--------------");
                            return new Connection(networkCreateConnectionAndWriteData, headers, serverStream, excException);
                        } catch (Exception e) {
                            e = e;
                            inputStream = inputStreamServerStream;
                            Logger.e((Throwable) e);
                            InputStream inputStream2 = inputStream;
                            excException = e;
                            serverStream = inputStream2;
                            Logger.d("--------------Request finish--------------");
                            return new Connection(networkCreateConnectionAndWriteData, headers, serverStream, excException);
                        }
                    } else {
                        serverStream = hasResponseBody(basicRequest.getRequestMethod(), responseCode) ? networkCreateConnectionAndWriteData.getServerStream(responseCode, headers) : null;
                    }
                    try {
                        Logger.d("-------Response end-------");
                        if (excException != null) {
                            Logger.e((Throwable) excException);
                        }
                    } catch (MalformedURLException unused4) {
                        unKnownHostError = new URLError("The url is malformed: " + strUrl + ".");
                        Logger.e((Throwable) unKnownHostError);
                        excException = unKnownHostError;
                    } catch (SocketTimeoutException unused5) {
                        unKnownHostError = new TimeoutError("Request time out: " + strUrl + ".");
                        Logger.e((Throwable) unKnownHostError);
                        excException = unKnownHostError;
                    } catch (UnknownHostException unused6) {
                        unKnownHostError = new UnKnownHostError("Hostname can not be resolved: " + strUrl + ".");
                        Logger.e((Throwable) unKnownHostError);
                        excException = unKnownHostError;
                    } catch (Exception e2) {
                        inputStream = serverStream;
                        e = e2;
                        Logger.e((Throwable) e);
                        InputStream inputStream3 = inputStream;
                        excException = e;
                        serverStream = inputStream3;
                    }
                } catch (MalformedURLException unused7) {
                    serverStream = null;
                } catch (SocketTimeoutException unused8) {
                    serverStream = null;
                } catch (UnknownHostException unused9) {
                    serverStream = null;
                } catch (Exception e3) {
                    e = e3;
                }
                Logger.d("--------------Request finish--------------");
                return new Connection(networkCreateConnectionAndWriteData, headers, serverStream, excException);
            } catch (Throwable th) {
                if (0 != 0) {
                    Logger.e((Throwable) null);
                }
                throw th;
            }
        } catch (MalformedURLException unused10) {
            serverStream = null;
            networkCreateConnectionAndWriteData = null;
        } catch (SocketTimeoutException unused11) {
            serverStream = null;
            networkCreateConnectionAndWriteData = null;
        } catch (UnknownHostException unused12) {
            serverStream = null;
            networkCreateConnectionAndWriteData = null;
        } catch (Exception e4) {
            e = e4;
            networkCreateConnectionAndWriteData = null;
        }
    }
}
