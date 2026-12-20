package com.adcolony.sdk;

import com.google.android.exoplayer2.C;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class y {
    private URL a;

    y(URL url) {
        this.a = url;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x007b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    public int a(String str) throws Throwable {
        HttpURLConnection httpURLConnection;
        GZIPOutputStream gZIPOutputStream;
        boolean z = true;
        DataOutputStream dataOutputStream = null;
        boolean z2 = false;
        try {
            httpURLConnection = (HttpURLConnection) this.a.openConnection();
            try {
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
                httpURLConnection.setRequestProperty("Content-Type", "application/json");
                httpURLConnection.setDoInput(true);
                gZIPOutputStream = new GZIPOutputStream(httpURLConnection.getOutputStream());
                try {
                    DataOutputStream dataOutputStream2 = new DataOutputStream(gZIPOutputStream);
                    try {
                        dataOutputStream2.write(str.getBytes(Charset.forName(C.UTF8_NAME)));
                        dataOutputStream2.close();
                        try {
                            int responseCode = httpURLConnection.getResponseCode();
                            gZIPOutputStream.close();
                            if (httpURLConnection != null) {
                                if (httpURLConnection.getInputStream() != null) {
                                    httpURLConnection.getInputStream().close();
                                }
                                httpURLConnection.disconnect();
                            }
                            return responseCode;
                        } catch (IOException e) {
                            e = e;
                            dataOutputStream = dataOutputStream2;
                            try {
                                throw e;
                            } catch (Throwable th) {
                                th = th;
                                z2 = z;
                                if (dataOutputStream != null && !z2) {
                                    dataOutputStream.close();
                                }
                                if (gZIPOutputStream != null) {
                                    gZIPOutputStream.close();
                                }
                                if (httpURLConnection != null) {
                                    if (httpURLConnection.getInputStream() != null) {
                                        httpURLConnection.getInputStream().close();
                                    }
                                    httpURLConnection.disconnect();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            dataOutputStream = dataOutputStream2;
                            z2 = z;
                            if (dataOutputStream != null) {
                                dataOutputStream.close();
                            }
                            if (gZIPOutputStream != null) {
                                gZIPOutputStream.close();
                            }
                            if (httpURLConnection != null) {
                                if (httpURLConnection.getInputStream() != null) {
                                    httpURLConnection.getInputStream().close();
                                }
                                httpURLConnection.disconnect();
                            }
                            throw th;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        z = false;
                    } catch (Throwable th3) {
                        th = th3;
                        dataOutputStream = dataOutputStream2;
                        z = false;
                    }
                } catch (IOException e3) {
                    e = e3;
                    z = false;
                    throw e;
                } catch (Throwable th4) {
                    th = th4;
                    if (dataOutputStream != null) {
                        dataOutputStream.close();
                    }
                    if (gZIPOutputStream != null) {
                        gZIPOutputStream.close();
                    }
                    if (httpURLConnection != null) {
                        if (httpURLConnection.getInputStream() != null) {
                            httpURLConnection.getInputStream().close();
                        }
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
                gZIPOutputStream = null;
                z = false;
                throw e;
            } catch (Throwable th5) {
                th = th5;
                gZIPOutputStream = null;
                if (dataOutputStream != null) {
                    dataOutputStream.close();
                }
                if (gZIPOutputStream != null) {
                    gZIPOutputStream.close();
                }
                if (httpURLConnection != null) {
                    if (httpURLConnection.getInputStream() != null) {
                        httpURLConnection.getInputStream().close();
                    }
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
            httpURLConnection = null;
        } catch (Throwable th6) {
            th = th6;
            httpURLConnection = null;
        }
    }
}
