package com.fyber.inneractive.sdk.util;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class p {
    public static boolean a() {
        if (Build.VERSION.SDK_INT >= 23) {
            return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
        }
        return true;
    }

    public static void a(String str, int i, OutputStream outputStream) throws IOException {
        InputStream inputStream;
        InputStream inputStream2;
        ByteBuffer byteBufferB = c.a().b();
        HttpURLConnection httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection2.setRequestProperty(HttpHeaders.RANGE, String.format(Locale.ENGLISH, "bytes=%d-", Integer.valueOf(i)));
                httpURLConnection2.connect();
                if (httpURLConnection2.getResponseCode() == 206) {
                    InputStream inputStream3 = httpURLConnection2.getInputStream();
                    byte[] bArrArray = byteBufferB.array();
                    while (inputStream3.read(bArrArray) != -1) {
                        outputStream.write(bArrArray);
                    }
                    inputStream3.close();
                    httpURLConnection2.disconnect();
                    if (httpURLConnection2 != null) {
                        try {
                            httpURLConnection2.disconnect();
                        } catch (Exception unused) {
                        }
                    }
                    if (inputStream3 != null) {
                        try {
                            inputStream3.close();
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    }
                    return;
                }
                throw new IOException("Server did not reply with proper range.");
            } catch (IOException e) {
                e = e;
                httpURLConnection = httpURLConnection2;
                inputStream2 = null;
                try {
                    throw e;
                } catch (Throwable th) {
                    if (httpURLConnection != null) {
                        try {
                            httpURLConnection.disconnect();
                        } catch (Exception unused3) {
                        }
                    }
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (Exception unused4) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable unused5) {
                httpURLConnection = httpURLConnection2;
                inputStream = null;
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Exception unused6) {
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception unused7) {
                    }
                }
            }
        } catch (IOException e2) {
            e = e2;
            inputStream2 = null;
        } catch (Throwable unused8) {
            inputStream = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00bc A[Catch: Exception -> 0x00c8, TryCatch #0 {Exception -> 0x00c8, blocks: (B:3:0x0001, B:5:0x001d, B:11:0x002d, B:13:0x0048, B:17:0x0070, B:20:0x0078, B:22:0x0080, B:23:0x0098, B:25:0x009b, B:31:0x00bc, B:32:0x00c4, B:27:0x00a4, B:29:0x00ac, B:14:0x0052, B:15:0x006e), top: B:38:0x0001 }] */
    public static String a(String str, int i, int i2, int i3) throws Exception {
        String headerField;
        int responseCode;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setConnectTimeout(i);
            httpURLConnection.setReadTimeout(i2);
            httpURLConnection.connect();
            InputStream inputStreamA = a(httpURLConnection);
            boolean z = true;
            if (httpURLConnection == null || !((responseCode = httpURLConnection.getResponseCode()) == 302 || responseCode == 303 || responseCode == 307)) {
                headerField = null;
            } else {
                IAlog.b("getRedirectUrl: received redirect code %s", Integer.toString(responseCode));
                headerField = httpURLConnection.getHeaderField(com.fyber.inneractive.sdk.h.i.LOCATION.E);
                if (!TextUtils.isEmpty(headerField)) {
                    IAlog.b("getRedirectUrl: redirecting target url: %s", headerField);
                } else {
                    throw new Exception("Server returned HTTP " + Integer.toString(responseCode) + " with empty location header!");
                }
            }
            if (!TextUtils.isEmpty(headerField)) {
                if (i3 < 0) {
                    throw new Exception("AdServer returned HTTP redirect response more than " + i3 + " times! aborting");
                }
                httpURLConnection.disconnect();
                return a(headerField, i2, i, i3);
            }
            if (httpURLConnection == null) {
                IAlog.b("null connection returned", new Object[0]);
            } else {
                int responseCode2 = httpURLConnection.getResponseCode();
                if (responseCode2 != 200) {
                    IAlog.b("isResponseValid: found invalid response status: %s", Integer.toString(responseCode2));
                }
                String string = z ? q.a(inputStreamA).toString() : null;
                httpURLConnection.disconnect();
                return string;
            }
            z = false;
            if (z) {
            }
            httpURLConnection.disconnect();
            return string;
        } catch (Exception e) {
            IAlog.a("getBodyFromUrl failed", e, new Object[0]);
            throw e;
        }
    }

    private static InputStream a(URLConnection uRLConnection) {
        InputStream bufferedInputStream;
        try {
            InputStream inputStream = uRLConnection.getInputStream();
            if (TextUtils.equals("gzip", uRLConnection.getContentEncoding())) {
                bufferedInputStream = new GZIPInputStream(inputStream);
            } else {
                bufferedInputStream = new BufferedInputStream(inputStream);
            }
            return bufferedInputStream;
        } catch (Exception unused) {
            return null;
        }
    }
}
