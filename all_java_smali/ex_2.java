package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.text.TextUtils;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ex implements ey {
    private final dc a;
    private final eq b;
    private final Context c;
    private final int d;

    public ex(Context context, aa aaVar, dc dcVar, eq eqVar) {
        this.a = dcVar;
        this.b = eqVar;
        this.c = context.getApplicationContext();
        this.d = aaVar.w();
    }

    @Override // com.yandex.mobile.ads.impl.ey
    public final void a(String str) throws Throwable {
        this.b.a(this.a, b(str));
    }

    private String b(String str) throws Throwable {
        SSLSocketFactory sSLSocketFactoryA;
        HttpURLConnection httpURLConnection = null;
        for (int i = 0; i < this.d; i++) {
            try {
                try {
                    if (fm.a(str) || !fm.c(str)) {
                        fc.a(httpURLConnection);
                        break;
                    }
                    Context context = this.c;
                    int i2 = jy.a;
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
                    httpURLConnection2.setRequestProperty("User-Agent", kj.a(context));
                    if (i2 > 0) {
                        httpURLConnection2.setConnectTimeout(i2);
                        httpURLConnection2.setReadTimeout(i2);
                    }
                    if (kk.a(21) && (httpURLConnection2 instanceof HttpsURLConnection) && (sSLSocketFactoryA = asr.a()) != null) {
                        ((HttpsURLConnection) httpURLConnection2).setSSLSocketFactory(sSLSocketFactoryA);
                    }
                    httpURLConnection2.setInstanceFollowRedirects(false);
                    try {
                        int responseCode = httpURLConnection2.getResponseCode();
                        Integer.valueOf(responseCode);
                        String headerField = httpURLConnection2.getHeaderField(are.LOCATION.a());
                        if (!(responseCode >= 300 && responseCode < 400 && !TextUtils.isEmpty(headerField))) {
                            fc.a(httpURLConnection2);
                            break;
                        }
                        fc.a(httpURLConnection2);
                        str = headerField;
                        httpURLConnection = httpURLConnection2;
                    } catch (Exception e) {
                        e = e;
                        httpURLConnection = httpURLConnection2;
                        e.toString();
                        fc.a(httpURLConnection);
                    } catch (Throwable th) {
                        th = th;
                        httpURLConnection = httpURLConnection2;
                        fc.a(httpURLConnection);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return str;
    }
}
