package com.my.target;

import android.content.Context;
import com.google.android.exoplayer2.C;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class db extends de<String> {
    public static db cE() {
        return new db();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.String] */
    @Override // com.my.target.de
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String c(String str, Context context) {
        Throwable th;
        HttpURLConnection httpURLConnection;
        try {
            ae.a("send ad request: " + str);
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty("connection", "close");
                httpURLConnection.connect();
                this.responseCode = httpURLConnection.getResponseCode();
                if (this.responseCode == 200) {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), Charset.forName(C.UTF8_NAME)));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                    }
                    bufferedReader.close();
                    this.eX = sb.toString();
                } else if (this.responseCode != 204) {
                    this.eW = false;
                    this.c = "ad request error: response code " + this.responseCode;
                    ae.a(this.c);
                }
            } catch (Throwable th2) {
                th = th2;
                this.eW = false;
                this.c = th.getMessage();
                ae.a("ad request error: " + this.c);
            }
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        return (String) this.eX;
    }
}
