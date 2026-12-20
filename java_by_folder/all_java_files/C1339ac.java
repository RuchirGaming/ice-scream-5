package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ac, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1339ac {
    public boolean a(Zb zb) {
        OutputStream outputStream;
        BufferedOutputStream bufferedOutputStream;
        Closeable closeable;
        Throwable th;
        Closeable closeable2;
        BufferedOutputStream bufferedOutputStream2;
        Closeable closeable3;
        Closeable closeable4;
        BufferedInputStream bufferedInputStream;
        Throwable th2;
        byte[] bArrI;
        HttpURLConnection httpURLConnection = null;
        InputStream inputStream = null;
        try {
            if (!zb.u()) {
                zb.a((Throwable) null);
                C1818sd.a((Closeable) null);
                C1818sd.a((Closeable) null);
                C1818sd.a((Closeable) null);
                C1818sd.a((Closeable) null);
                C1818sd.a((HttpURLConnection) null);
                return false;
            }
            HttpURLConnection httpURLConnectionA = zb.f().a();
            try {
                a(httpURLConnectionA, zb.h());
                if (2 != zb.g() || (bArrI = zb.i()) == null || bArrI.length <= 0) {
                    outputStream = null;
                    bufferedOutputStream = null;
                } else {
                    a(httpURLConnectionA, zb.n(), zb.o());
                    outputStream = httpURLConnectionA.getOutputStream();
                    try {
                        bufferedOutputStream = new BufferedOutputStream(outputStream, bArrI.length);
                        try {
                            bufferedOutputStream.write(zb.i());
                            bufferedOutputStream.flush();
                            C1818sd.a((Closeable) outputStream);
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedOutputStream2 = null;
                            th = th;
                            closeable3 = bufferedOutputStream2;
                            closeable4 = bufferedOutputStream2;
                            httpURLConnection = httpURLConnectionA;
                            closeable2 = closeable3;
                            closeable = closeable4;
                            try {
                                zb.a(th);
                                return false;
                            } finally {
                                C1818sd.a((Closeable) bufferedOutputStream);
                                C1818sd.a(closeable);
                                C1818sd.a((Closeable) outputStream);
                                C1818sd.a(closeable2);
                                C1818sd.a(httpURLConnection);
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedOutputStream = null;
                        bufferedOutputStream2 = bufferedOutputStream;
                        th = th;
                        closeable3 = bufferedOutputStream2;
                        closeable4 = bufferedOutputStream2;
                        httpURLConnection = httpURLConnectionA;
                        closeable2 = closeable3;
                        closeable = closeable4;
                        zb.a(th);
                        return false;
                    }
                }
                int responseCode = httpURLConnectionA.getResponseCode();
                zb.b(responseCode);
                zb.a(httpURLConnectionA.getHeaderFields());
                if (zb.a(responseCode)) {
                    InputStream inputStream2 = httpURLConnectionA.getInputStream();
                    try {
                        bufferedInputStream = new BufferedInputStream(inputStream2, 8000);
                        try {
                            zb.b(Ia.a(bufferedInputStream));
                            C1818sd.a((Closeable) inputStream2);
                            inputStream = inputStream2;
                            bufferedInputStream = bufferedInputStream;
                        } catch (Throwable th5) {
                            th2 = th5;
                            inputStream = inputStream2;
                            th = th2;
                            closeable3 = inputStream;
                            closeable4 = bufferedInputStream;
                            httpURLConnection = httpURLConnectionA;
                            closeable2 = closeable3;
                            closeable = closeable4;
                            zb.a(th);
                            return false;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        closeable4 = null;
                        closeable3 = inputStream2;
                        httpURLConnection = httpURLConnectionA;
                        closeable2 = closeable3;
                        closeable = closeable4;
                        zb.a(th);
                        return false;
                    }
                } else {
                    bufferedInputStream = new BufferedInputStream(httpURLConnectionA.getErrorStream(), 8000);
                }
                try {
                    boolean zV = zb.v();
                    C1818sd.a((Closeable) bufferedOutputStream);
                    C1818sd.a((Closeable) bufferedInputStream);
                    C1818sd.a((Closeable) outputStream);
                    C1818sd.a((Closeable) inputStream);
                    C1818sd.a(httpURLConnectionA);
                    return zV;
                } catch (Throwable th7) {
                    th2 = th7;
                    th = th2;
                    closeable3 = inputStream;
                    closeable4 = bufferedInputStream;
                    httpURLConnection = httpURLConnectionA;
                    closeable2 = closeable3;
                    closeable = closeable4;
                    zb.a(th);
                    return false;
                }
            } catch (Throwable th8) {
                th = th8;
                outputStream = null;
                bufferedOutputStream = null;
            }
        } catch (Throwable th9) {
            outputStream = null;
            bufferedOutputStream = null;
            closeable = null;
            th = th9;
            closeable2 = null;
        }
    }

    private void a(HttpURLConnection httpURLConnection, Map<String, List<String>> map) {
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), TextUtils.join(",", entry.getValue()));
        }
    }

    private HttpURLConnection a(HttpURLConnection httpURLConnection, Long l, Integer num) {
        httpURLConnection.setDoOutput(true);
        if (l != null) {
            httpURLConnection.setRequestProperty("Send-Timestamp", String.valueOf(TimeUnit.MILLISECONDS.toSeconds(l.longValue())));
        }
        if (num != null) {
            httpURLConnection.setRequestProperty("Send-Timezone", String.valueOf(num));
        }
        return httpURLConnection;
    }
}
