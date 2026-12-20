package com.my.target;

import android.content.Context;
import android.os.Build;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class df extends de<String> {
    private int dv;

    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.String] */
    private String a(HttpURLConnection httpURLConnection) {
        if (this.dv <= 10) {
            try {
                ?? string = httpURLConnection.getURL().toURI().resolve(new URI(httpURLConnection.getHeaderField("Location"))).toString();
                boolean z = true;
                if (Build.VERSION.SDK_INT >= 28 && !ip.ap(string)) {
                    z = false;
                }
                if (!ip.an(string) && z) {
                    return string;
                }
                this.eX = string;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static df cL() {
        return new df();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void g(String str, Context context) {
        HttpURLConnection httpURLConnection;
        this.eX = str;
        ae.a("send stat request: " + str);
        di diVarW = di.w(context);
        String strA = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.addRequestProperty("User-Agent", System.getProperty("http.agent"));
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setRequestProperty("connection", "close");
                diVarW.b(httpURLConnection);
                this.responseCode = httpURLConnection.getResponseCode();
                InputStream inputStream = httpURLConnection.getInputStream();
                if (inputStream != null) {
                    inputStream.close();
                }
                if (this.responseCode == 200 || this.responseCode == 204 || this.responseCode == 404 || this.responseCode == 403) {
                    diVarW.a(httpURLConnection);
                } else if (this.responseCode == 302 || this.responseCode == 301 || this.responseCode == 303) {
                    this.dv++;
                    strA = a(httpURLConnection);
                }
            } catch (Throwable th) {
                th = th;
                this.eW = false;
                this.c = th.getMessage();
                ae.a("stat request error: " + this.c);
            }
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection = null;
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        if (strA != null) {
            ae.a("redirected to: " + strA);
            g(strA, context);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.my.target.de
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String c(String str, Context context) {
        this.dv = 0;
        g(str, context);
        return (String) this.eX;
    }
}
