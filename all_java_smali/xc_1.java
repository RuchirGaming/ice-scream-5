package com.yandex.mobile.ads.impl;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class xc implements wh {
    private final xb a;
    private final long b;
    private final int c;
    private wk d;
    private long e;
    private File f;
    private OutputStream g;
    private long h;
    private long i;
    private yo j;

    public static class a extends xb.a {
        public a(IOException iOException) {
            super(iOException);
        }
    }

    public xc(xb xbVar, long j, int i) {
        xu.b(j > 0 || j == -1, "fragmentSize must be positive or C.LENGTH_UNSET.");
        if (j != -1 && j < PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) {
            ye.c("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        this.a = (xb) xu.b(xbVar);
        this.b = j == -1 ? Long.MAX_VALUE : j;
        this.c = i;
    }

    @Override // com.yandex.mobile.ads.impl.wh
    public final void a(wk wkVar) throws a {
        if (wkVar.g == -1 && wkVar.a(2)) {
            this.d = null;
            return;
        }
        this.d = wkVar;
        this.e = wkVar.a(4) ? this.b : Long.MAX_VALUE;
        this.i = 0L;
        try {
            b();
        } catch (IOException e) {
            throw new a(e);
        }
    }

    @Override // com.yandex.mobile.ads.impl.wh
    public final void a(byte[] bArr, int i, int i2) throws a {
        if (this.d == null) {
            return;
        }
        int i3 = 0;
        while (i3 < i2) {
            try {
                if (this.h == this.e) {
                    c();
                    b();
                }
                int iMin = (int) Math.min(i2 - i3, this.e - this.h);
                this.g.write(bArr, i + i3, iMin);
                i3 += iMin;
                long j = iMin;
                this.h += j;
                this.i += j;
            } catch (IOException e) {
                throw new a(e);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.wh
    public final void a() throws a {
        if (this.d == null) {
            return;
        }
        try {
            c();
        } catch (IOException e) {
            throw new a(e);
        }
    }

    private void b() throws IOException {
        this.f = this.a.a(this.d.h, this.d.e + this.i, this.d.g != -1 ? Math.min(this.d.g - this.i, this.e) : -1L);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f);
        if (this.c > 0) {
            yo yoVar = this.j;
            if (yoVar == null) {
                this.j = new yo(fileOutputStream, this.c);
            } else {
                yoVar.a(fileOutputStream);
            }
            this.g = this.j;
        } else {
            this.g = fileOutputStream;
        }
        this.h = 0L;
    }

    private void c() throws IOException {
        OutputStream outputStream = this.g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            yw.a((Closeable) this.g);
            this.g = null;
            File file = this.f;
            this.f = null;
            this.a.a(file, this.h);
        } catch (Throwable th) {
            yw.a((Closeable) this.g);
            this.g = null;
            File file2 = this.f;
            this.f = null;
            file2.delete();
            throw th;
        }
    }
}
