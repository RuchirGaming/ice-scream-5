package com.pgl.sys.a.b;

import com.ironsource.sdk.constants.Events;
import com.yodo1.nohttp.Headers;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class a {
    private static boolean a = false;

    public static String a(String str, byte[] bArr) {
        URL url;
        try {
            url = new URL(str);
        } catch (Throwable unused) {
            url = null;
        }
        return a(url, bArr, Headers.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM);
    }

    private static String a(URL url, byte[] bArr, String str) {
        URLConnection uRLConnectionOpenConnection;
        try {
            if ("https".equals(url.getProtocol().toLowerCase()) && a) {
                HttpsURLConnection.setDefaultSSLSocketFactory(SSLContext.getInstance("TLS").getSocketFactory());
                uRLConnectionOpenConnection = url.openConnection(Proxy.NO_PROXY);
            } else {
                uRLConnectionOpenConnection = url.openConnection();
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setRequestProperty("Content-Type", str);
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(5000);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestMethod("POST");
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(bArr);
            outputStream.flush();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode != 200) {
                return String.format("{\"code\":%d}", Integer.valueOf(responseCode));
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Events.CHARSET_FORMAT));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    inputStream.close();
                    outputStream.close();
                    return sb.toString();
                }
                sb.append(line);
            }
        } catch (Throwable unused) {
            return "";
        }
    }
}
