package com.my.target;

import android.content.Context;
import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class dg extends de<String> {
    public static dg cM() {
        return new dg();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code duplicated, block: B:25:0x00b6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v15, types: [T, java.lang.String] */
    @Override // com.my.target.de
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String c(String str, Context context) {
        HttpURLConnection httpURLConnection;
        String str2;
        hy hyVarY = hy.Y(context);
        HttpURLConnection httpURLConnection2 = null;
        if (hyVarY == null) {
            ae.a("unable to open disk cache and load/save video " + str);
            this.eW = false;
            return null;
        }
        this.eX = hyVarY.ae(str);
        if (this.eX != 0) {
            this.dx = true;
        } else {
            try {
                ae.a("send video request: " + str);
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                try {
                    httpURLConnection.setReadTimeout(10000);
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setInstanceFollowRedirects(true);
                    httpURLConnection.setRequestProperty("connection", "close");
                    httpURLConnection.connect();
                    this.responseCode = httpURLConnection.getResponseCode();
                    if (this.responseCode == 200) {
                        File fileB = hyVarY.b(httpURLConnection.getInputStream(), str);
                        if (fileB != null) {
                            this.eX = fileB.getAbsolutePath();
                        } else {
                            this.eW = false;
                            this.c = "video request error: can't save video to disk cache";
                            str2 = this.c;
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                    } else {
                        this.eW = false;
                        this.c = "video request error: response code " + this.responseCode;
                        str2 = this.c;
                    }
                    ae.a(str2);
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection2 = httpURLConnection;
                    this.eW = false;
                    this.c = th.getMessage();
                    ae.a("video request error: " + this.c);
                    httpURLConnection = httpURLConnection2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
        }
        return (String) this.eX;
    }
}
