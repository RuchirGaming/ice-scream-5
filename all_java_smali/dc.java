package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class dc extends de<Bitmap> {
    private final boolean eU;

    private dc(boolean z) {
        this.eU = z;
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [T, android.graphics.Bitmap] */
    private void a(hy hyVar, InputStream inputStream, String str) {
        File fileA = hyVar.a(inputStream, str);
        if (fileA != null) {
            if (this.eU) {
                return;
            }
            this.eX = BitmapFactory.decodeFile(fileA.getAbsolutePath());
        } else {
            this.eW = false;
            this.c = "image request error: can't save image to disk cache";
            ae.a(this.c);
        }
    }

    private void a(hy hyVar, String str) {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        try {
            ae.a("send image request: " + str);
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty("connection", "close");
                httpURLConnection.connect();
                this.responseCode = httpURLConnection.getResponseCode();
                if (this.responseCode == 200) {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (hyVar != null) {
                        a(hyVar, inputStream, str);
                    } else {
                        a(inputStream);
                    }
                } else {
                    this.eW = false;
                    this.c = "image request error: response code " + this.responseCode;
                    ae.a(this.c);
                }
            } catch (Throwable th) {
                th = th;
                httpURLConnection2 = httpURLConnection;
                this.eW = false;
                this.c = th.getMessage();
                ae.a("image request error: " + this.c);
                httpURLConnection = httpURLConnection2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, android.graphics.Bitmap] */
    private void a(InputStream inputStream) {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 8192);
        this.eX = BitmapFactory.decodeStream(bufferedInputStream);
        try {
            bufferedInputStream.close();
        } catch (Throwable th) {
            ae.a(th.getMessage());
        }
    }

    public static dc cF() {
        return new dc(false);
    }

    public static dc cG() {
        return new dc(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, android.graphics.Bitmap] */
    @Override // com.my.target.de
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Bitmap c(String str, Context context) {
        hy hyVarY = hy.Y(context);
        if (hyVarY == null) {
            ae.a("unable to open disk cache and get image " + str);
            if (this.eU) {
                this.eW = false;
                this.c = "image request (caching only) error: can't cache image";
                ae.a(this.c);
                return null;
            }
        } else {
            if (!this.eU) {
                this.eX = hyVarY.getBitmap(str);
                if (this.eX != 0) {
                    this.dx = true;
                }
                return (Bitmap) this.eX;
            }
            if (hyVarY.af(str) != null) {
                ae.a("image request (caching only): image already cached");
                this.dx = true;
                return null;
            }
        }
        a(hyVarY, str);
        return (Bitmap) this.eX;
    }
}
