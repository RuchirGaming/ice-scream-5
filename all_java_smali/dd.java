package com.my.target;

import android.content.Context;
import com.google.android.exoplayer2.C;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class dd extends de<Void> {
    private String eV;

    public static dd cH() {
        return new dd();
    }

    public dd L(String str) {
        this.eV = str;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code duplicated, block: B:17:0x0093 A[DONT_GENERATE, PHI: r6
      0x0093: PHI (r6v3 java.net.HttpURLConnection) = (r6v2 java.net.HttpURLConnection), (r6v5 java.net.HttpURLConnection) binds: [B:16:0x0091, B:9:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.my.target.de
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Void c(String str, Context context) {
        HttpURLConnection httpURLConnection;
        if (this.eV == null) {
            ae.a("can't send log request: body is null");
            this.eW = false;
            return null;
        }
        ae.a("send log request");
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(5000);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("Content-Type", "text/html; charset=utf-8");
                httpURLConnection.setRequestProperty("connection", "close");
                httpURLConnection.connect();
                OutputStream outputStream = httpURLConnection.getOutputStream();
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, Charset.forName(C.UTF8_NAME)));
                bufferedWriter.write(this.eV);
                bufferedWriter.flush();
                bufferedWriter.close();
                outputStream.close();
                httpURLConnection.getInputStream().close();
                if (httpURLConnection != null) {
                }
            } catch (Throwable th) {
                th = th;
                try {
                    this.eW = false;
                    this.c = th.getMessage();
                    ae.a("log request error: " + this.c);
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection = null;
        }
        return null;
    }
}
