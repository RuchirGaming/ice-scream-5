package com.inmobi.media;

import android.graphics.Canvas;
import android.graphics.Movie;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: GifMovieObject.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class eg implements ef {
    private Movie b;
    private long c;
    private ef.a e;
    int a = 0;
    private volatile boolean d = false;

    @Override // com.inmobi.media.ef
    public final void a() {
    }

    public eg(String str) throws IOException {
        File file = new File(str);
        byte[] bArr = new byte[(int) file.length()];
        FileInputStream fileInputStream = new FileInputStream(file);
        int i = fileInputStream.read(bArr);
        fileInputStream.close();
        Movie movieDecodeByteArray = Movie.decodeByteArray(bArr, 0, i);
        this.b = movieDecodeByteArray;
        if (movieDecodeByteArray == null) {
            throw new IllegalStateException("Cannot decode gif byte array");
        }
    }

    @Override // com.inmobi.media.ef
    public final void a(boolean z) {
        this.d = z;
        if (!this.d) {
            this.c = SystemClock.uptimeMillis() - ((long) this.a);
        }
        ef.a aVar = this.e;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // com.inmobi.media.ef
    public final int b() {
        return this.b.width();
    }

    @Override // com.inmobi.media.ef
    public final int c() {
        return this.b.height();
    }

    @Override // com.inmobi.media.ef
    public final void a(Canvas canvas, float f, float f2) {
        this.b.draw(canvas, f, f2);
        if (this.a + 20 >= this.b.duration()) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.media.eg.1
                @Override // java.lang.Runnable
                public final void run() {
                    eg.this.a = 0;
                    eg.this.a(false);
                }
            });
        }
    }

    @Override // com.inmobi.media.ef
    public final boolean d() {
        return !this.d;
    }

    @Override // com.inmobi.media.ef
    public final void e() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.c == 0) {
            this.c = jUptimeMillis;
        }
        int iDuration = this.b.duration();
        if (iDuration == 0) {
            iDuration = 1000;
        }
        int i = (int) ((jUptimeMillis - this.c) % ((long) iDuration));
        this.a = i;
        this.b.setTime(i);
    }

    @Override // com.inmobi.media.ef
    public final void a(ef.a aVar) {
        this.e = aVar;
    }
}
