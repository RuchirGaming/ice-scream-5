package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ys, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1989ys {
    private Gy a;
    private final Tj<Cs> b;
    private a c;
    private C1428dk d;
    private final b e;
    private final C1441dy f;
    private final C1378bo g;
    private String h;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ys$a */
    public static class a {
        private final Gs a;

        public a() {
            this(new Gs());
        }

        public List<Fs> a(byte[] bArr) {
            ArrayList arrayList = new ArrayList();
            if (C1818sd.a(bArr)) {
                return arrayList;
            }
            try {
                return this.a.a(new String(bArr, com.google.android.exoplayer2.C.UTF8_NAME));
            } catch (UnsupportedEncodingException unused) {
                return arrayList;
            }
        }

        a(Gs gs) {
            this.a = gs;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ys$b */
    static class b {
        b() {
        }

        public HttpURLConnection a(String str, String str2) {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
                if (!TextUtils.isEmpty(str)) {
                    httpURLConnection.setRequestProperty("If-None-Match", str);
                }
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(AbstractC1485fo.a.a);
                httpURLConnection.setReadTimeout(AbstractC1485fo.a.a);
                httpURLConnection.connect();
                return httpURLConnection;
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    public C1989ys(Context context, String str, Gy gy) {
        this(str, InterfaceC1509gl.a.a(Cs.class).a(context), new a(), new b(), gy, new C1428dk(), new C1441dy(), new C1378bo(context));
    }

    public boolean b(C1411cu c1411cu) {
        String str = this.h;
        if (str == null) {
            return c1411cu.h != null;
        }
        return !str.equals(c1411cu.h);
    }

    C1989ys(String str, Tj tj, a aVar, b bVar, Gy gy, C1428dk c1428dk, C1441dy c1441dy, C1378bo c1378bo) {
        this.h = str;
        this.b = tj;
        this.c = aVar;
        this.e = bVar;
        this.a = gy;
        this.d = c1428dk;
        this.f = c1441dy;
        this.g = c1378bo;
    }

    public void a(C1937ws c1937ws) {
        this.a.execute(new RunnableC1963xs(this, c1937ws));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:9:0x0021  */
    public void a(C1937ws c1937ws, String str) {
        Cs csA;
        Cs cs = this.b.read();
        if (!this.g.a() || str == null) {
            csA = null;
        } else {
            try {
                HttpURLConnection httpURLConnectionA = this.e.a(cs.b, str);
                if (httpURLConnectionA != null) {
                    csA = a(httpURLConnectionA, cs);
                } else {
                    csA = null;
                }
            } catch (Throwable unused) {
            }
        }
        if (csA != null) {
            c1937ws.a(csA);
        } else {
            c1937ws.a();
        }
    }

    Cs a(HttpURLConnection httpURLConnection, Cs cs) throws IOException {
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode == 200) {
            String strB = C1662md.b(httpURLConnection.getHeaderField("ETag"));
            try {
                byte[] bArrA = Ia.a(httpURLConnection.getInputStream());
                return new Cs(this.c.a(this.d.a(bArrA, "af9202nao18gswqp")), strB, this.f.a(), true, false);
            } catch (IOException unused) {
            }
        } else if (responseCode == 304) {
            return new Cs(cs.a, cs.b, this.f.a(), true, false);
        }
        return null;
    }

    public void a(C1411cu c1411cu) {
        if (c1411cu != null) {
            this.h = c1411cu.h;
        }
    }
}
