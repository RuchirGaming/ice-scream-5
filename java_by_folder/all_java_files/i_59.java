package com.fyber.inneractive.sdk.m;

import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.fyber.inneractive.sdk.util.q;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class i {
    private static final byte[] a = new byte[0];
    private static final i b = new i();
    private final h<k> c = new h<>();

    public static void b() {
    }

    public static i a() {
        return b;
    }

    public final WebResourceResponse a(WebResourceRequest webResourceRequest, int i, int i2, int i3) {
        URL url;
        HttpURLConnection httpURLConnection;
        if (webResourceRequest.getUrl() != null && webResourceRequest.getUrl().getScheme() != null && webResourceRequest.getUrl().getScheme().startsWith("http") && TextUtils.equals(webResourceRequest.getMethod(), "GET")) {
            j jVar = this.c.get(new k(webResourceRequest));
            if (jVar != null) {
                return jVar.b();
            }
            try {
                url = new URL(webResourceRequest.getUrl().toString());
            } catch (MalformedURLException unused) {
                url = null;
            }
            if (url != null) {
                ByteBuffer byteBufferB = com.fyber.inneractive.sdk.util.c.a().b();
                try {
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    try {
                        httpURLConnection.setRequestMethod(webResourceRequest.getMethod());
                        httpURLConnection.setInstanceFollowRedirects(false);
                        a(webResourceRequest, httpURLConnection);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    httpURLConnection = null;
                }
                if (httpURLConnection != null) {
                    httpURLConnection.setConnectTimeout(i);
                    httpURLConnection.setReadTimeout(i2);
                    j jVarA = null;
                    while (i3 > 0) {
                        try {
                            jVarA = a(httpURLConnection, byteBufferB);
                        } catch (SocketTimeoutException | UnknownHostException unused4) {
                        } catch (Throwable unused5) {
                            i3 = 0;
                        }
                        if (jVarA != null) {
                            break;
                        }
                        i3--;
                    }
                    if (jVarA != null) {
                        try {
                            if (jVarA.a()) {
                                this.c.put(new k(webResourceRequest), jVarA);
                            }
                            WebResourceResponse webResourceResponseB = jVarA.b();
                            httpURLConnection.disconnect();
                            com.fyber.inneractive.sdk.util.c.a().a(byteBufferB);
                            return webResourceResponseB;
                        } catch (Throwable unused6) {
                        }
                    }
                    httpURLConnection.disconnect();
                    com.fyber.inneractive.sdk.util.c.a().a(byteBufferB);
                }
            }
        }
        return null;
    }

    private static j a(HttpURLConnection httpURLConnection, ByteBuffer byteBuffer) throws IOException {
        InputStream inputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        String str;
        String strTrim;
        httpURLConnection.connect();
        for (int i = 0; i < 20; i++) {
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode < 300 || responseCode >= 400) {
                try {
                    inputStream = httpURLConnection.getInputStream();
                    try {
                        byte[] bArrArray = byteBuffer.array();
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        while (true) {
                            try {
                                int i2 = inputStream.read(bArrArray);
                                if (i2 == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArrArray, 0, i2);
                            } catch (Throwable unused) {
                            }
                        }
                    } catch (Throwable unused2) {
                        byteArrayOutputStream = null;
                    }
                } catch (Throwable unused3) {
                    inputStream = null;
                    byteArrayOutputStream = null;
                }
                q.a((Closeable) inputStream);
                httpURLConnection.disconnect();
                String contentType = httpURLConnection.getContentType();
                if (TextUtils.isEmpty(contentType)) {
                    str = "";
                    strTrim = str;
                } else {
                    String[] strArrSplit = contentType.split(";");
                    String strTrim2 = strArrSplit.length > 0 ? strArrSplit[0].trim() : "";
                    if (strArrSplit.length > 1) {
                        strTrim = strArrSplit[1].trim();
                        str = strTrim2;
                    } else {
                        str = strTrim2;
                        strTrim = "";
                    }
                }
                HashMap<String, String> mapA = a(httpURLConnection);
                String responseMessage = httpURLConnection.getResponseMessage();
                if (TextUtils.isEmpty(responseMessage)) {
                    return null;
                }
                return new j(byteArrayOutputStream == null ? a : byteArrayOutputStream.toByteArray(), mapA, str, strTrim, responseCode, responseMessage);
            }
            String headerField = httpURLConnection.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                return null;
            }
            httpURLConnection.disconnect();
            httpURLConnection = (HttpURLConnection) new URL(headerField).openConnection();
            httpURLConnection.connect();
        }
        return null;
    }

    private static HashMap<String, String> a(HttpURLConnection httpURLConnection) {
        HashMap<String, String> map = new HashMap<>();
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        if (headerFields != null) {
            for (String str : headerFields.keySet()) {
                List<String> list = headerFields.get(str);
                if (list != null && list.size() > 0) {
                    map.put(str, list.get(0));
                }
            }
        }
        return map;
    }

    private static void a(WebResourceRequest webResourceRequest, HttpURLConnection httpURLConnection) {
        if (webResourceRequest.getRequestHeaders() == null || webResourceRequest.getRequestHeaders().size() <= 0) {
            return;
        }
        for (String str : webResourceRequest.getRequestHeaders().keySet()) {
            if (str != null && webResourceRequest.getRequestHeaders().get(str) != null) {
                httpURLConnection.setRequestProperty(str, webResourceRequest.getRequestHeaders().get(str));
            }
        }
    }
}
