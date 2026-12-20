package com.adcolony.sdk;

import android.content.Context;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.exoplayer2.C;
import com.google.common.net.HttpHeaders;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class p implements Runnable {
    private HttpURLConnection d;
    private InputStream e;
    private c0 f;
    private a g;
    private String h;
    private Map<String, List<String>> k;
    boolean p;
    int q;
    int r;
    private final int a = 4096;
    private final int b = 299;
    private final int c = 60000;
    private int i = 0;
    private boolean j = false;
    private String l = "";
    private String m = "";
    String n = "";
    String o = "";

    interface a {
        void a(p pVar, c0 c0Var, Map<String, List<String>> map);
    }

    p(c0 c0Var, a aVar) {
        this.f = c0Var;
        this.g = aVar;
    }

    private boolean a() throws IOException {
        JSONObject jSONObjectB = this.f.b();
        String strI = x.i(jSONObjectB, "content_type");
        String strI2 = x.i(jSONObjectB, AppLovinEventTypes.USER_VIEWED_CONTENT);
        int iA = x.a(jSONObjectB, "read_timeout", 60000);
        int iA2 = x.a(jSONObjectB, "connect_timeout", 60000);
        boolean zC = x.c(jSONObjectB, "no_redirect");
        this.n = x.i(jSONObjectB, "url");
        this.l = x.i(jSONObjectB, "filepath");
        StringBuilder sb = new StringBuilder();
        sb.append(com.adcolony.sdk.a.c().y().d());
        String str = this.l;
        sb.append(str.substring(str.lastIndexOf("/") + 1));
        this.m = sb.toString();
        this.h = x.i(jSONObjectB, "encoding");
        int iA3 = x.a(jSONObjectB, "max_size", 0);
        this.i = iA3;
        this.j = iA3 != 0;
        this.q = 0;
        this.e = null;
        this.d = null;
        this.k = null;
        if (!this.n.startsWith("file://")) {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.n).openConnection();
            this.d = httpURLConnection;
            httpURLConnection.setReadTimeout(iA);
            this.d.setConnectTimeout(iA2);
            this.d.setInstanceFollowRedirects(!zC);
            this.d.setRequestProperty(HttpHeaders.ACCEPT_CHARSET, C.UTF8_NAME);
            String strH = com.adcolony.sdk.a.c().j().H();
            if (strH != null && !strH.equals("")) {
                this.d.setRequestProperty("User-Agent", strH);
            }
            if (!strI.equals("")) {
                this.d.setRequestProperty("Content-Type", strI);
            }
            if (this.f.c().equals("WebServices.post")) {
                this.d.setDoOutput(true);
                this.d.setFixedLengthStreamingMode(strI2.getBytes(C.UTF8_NAME).length);
                new PrintStream(this.d.getOutputStream()).print(strI2);
            }
        } else if (this.n.startsWith("file:///android_asset/")) {
            Context contextB = com.adcolony.sdk.a.b();
            if (contextB != null) {
                this.e = contextB.getAssets().open(this.n.substring(22));
            }
        } else {
            this.e = new FileInputStream(this.n.substring(7));
        }
        return (this.d == null && this.e == null) ? false : true;
    }

    private boolean c() throws Exception {
        OutputStream byteArrayOutputStream;
        String strC = this.f.c();
        if (this.e != null) {
            byteArrayOutputStream = this.l.length() == 0 ? new ByteArrayOutputStream(4096) : new FileOutputStream(new File(this.l).getAbsolutePath());
        } else if (strC.equals("WebServices.download")) {
            this.e = this.d.getInputStream();
            byteArrayOutputStream = new FileOutputStream(this.m);
        } else if (strC.equals("WebServices.get")) {
            this.e = this.d.getInputStream();
            byteArrayOutputStream = new ByteArrayOutputStream(4096);
        } else if (strC.equals("WebServices.post")) {
            this.d.connect();
            this.e = (this.d.getResponseCode() < 200 || this.d.getResponseCode() > 299) ? this.d.getErrorStream() : this.d.getInputStream();
            byteArrayOutputStream = new ByteArrayOutputStream(4096);
        } else {
            byteArrayOutputStream = null;
        }
        HttpURLConnection httpURLConnection = this.d;
        if (httpURLConnection != null) {
            this.r = httpURLConnection.getResponseCode();
            this.k = this.d.getHeaderFields();
        }
        return a(this.e, byteArrayOutputStream);
    }

    c0 b() {
        return this.f;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z = false;
        this.p = false;
        try {
            if (a()) {
                this.p = c();
                if (this.f.c().equals("WebServices.post") && this.r != 200) {
                    this.p = false;
                }
            }
        } catch (IOException e) {
            new z.a().a("Download of ").a(this.n).a(" failed: ").a(e.toString()).a(z.h);
            int i = this.r;
            if (i == 0) {
                i = 504;
            }
            this.r = i;
        } catch (IllegalStateException e2) {
            new z.a().a("okhttp error: ").a(e2.toString()).a(z.i);
            e2.printStackTrace();
        } catch (OutOfMemoryError unused) {
            new z.a().a("Out of memory error - disabling AdColony. (").a(this.q).a("/").a(this.i).a("): " + this.n).a(z.i);
            com.adcolony.sdk.a.c().b(true);
        } catch (MalformedURLException e3) {
            new z.a().a("MalformedURLException: ").a(e3.toString()).a(z.j);
            this.p = true;
        } catch (Exception e4) {
            new z.a().a("Exception: ").a(e4.toString()).a(z.i);
            e4.printStackTrace();
        }
        z = true;
        if (z) {
            if (this.f.c().equals("WebServices.download")) {
                a(this.m, this.l);
            }
            this.g.a(this, this.f, this.k);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0093  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098  */
    /* JADX WARN: Code duplicated, block: B:47:0x009d  */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x008e: MOVE (r7 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:41:0x008e */
    private boolean a(InputStream inputStream, OutputStream outputStream) throws Exception {
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                BufferedInputStream bufferedInputStream3 = new BufferedInputStream(inputStream);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i = bufferedInputStream3.read(bArr, 0, 4096);
                        if (i != -1) {
                            int i2 = this.q + i;
                            this.q = i2;
                            if (this.j && i2 > this.i) {
                                throw new Exception("Data exceeds expected maximum (" + this.q + "/" + this.i + "): " + this.d.getURL().toString());
                            }
                            outputStream.write(bArr, 0, i);
                        } else {
                            String str = this.h;
                            String str2 = (str == null || str.isEmpty()) ? C.UTF8_NAME : this.h;
                            if (outputStream instanceof ByteArrayOutputStream) {
                                this.o = ((ByteArrayOutputStream) outputStream).toString(str2);
                            }
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            bufferedInputStream3.close();
                            return true;
                        }
                    }
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                th = th;
                bufferedInputStream2 = bufferedInputStream;
                if (outputStream != null) {
                    outputStream.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                if (bufferedInputStream2 != null) {
                    bufferedInputStream2.close();
                }
                throw th;
            }
        } catch (Exception e2) {
            throw e2;
        } catch (Throwable th2) {
            th = th2;
            if (outputStream != null) {
                outputStream.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
            if (bufferedInputStream2 != null) {
                bufferedInputStream2.close();
            }
            throw th;
        }
    }

    private void a(String str, String str2) {
        try {
            String strSubstring = str2.substring(0, str2.lastIndexOf("/") + 1);
            if (str2.equals("") || strSubstring.equals(com.adcolony.sdk.a.c().y().d()) || new File(str).renameTo(new File(str2))) {
                return;
            }
            new z.a().a("Moving of ").a(str).a(" failed.").a(z.h);
        } catch (Exception e) {
            new z.a().a("Exception: ").a(e.toString()).a(z.i);
            e.printStackTrace();
        }
    }
}
