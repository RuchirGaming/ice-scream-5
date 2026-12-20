package com.yandex.mobile.ads.impl;

import android.support.v4.media.session.PlaybackStateCompat;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class mu implements mf {
    private int b;
    private float c = 1.0f;
    private float d = 1.0f;
    private mf.a e = mf.a.a;
    private mf.a f = mf.a.a;
    private mf.a g = mf.a.a;
    private mf.a h = mf.a.a;
    private boolean i;
    private mt j;
    private ByteBuffer k;
    private ShortBuffer l;
    private ByteBuffer m;
    private long n;
    private long o;
    private boolean p;

    public mu() {
        ByteBuffer byteBuffer = a;
        this.k = byteBuffer;
        this.l = byteBuffer.asShortBuffer();
        this.m = a;
        this.b = -1;
    }

    public final float a(float f) {
        float fA = yw.a(f, 0.1f, 8.0f);
        if (this.c != fA) {
            this.c = fA;
            this.i = true;
        }
        return fA;
    }

    public final float b(float f) {
        float fA = yw.a(f, 0.1f, 8.0f);
        if (this.d != fA) {
            this.d = fA;
            this.i = true;
        }
        return fA;
    }

    public final long a(long j) {
        if (this.o >= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
            if (this.h.b == this.g.b) {
                return yw.b(j, this.n, this.o);
            }
            return yw.b(j, this.n * ((long) this.h.b), this.o * ((long) this.g.b));
        }
        double d = this.c;
        double d2 = j;
        Double.isNaN(d);
        Double.isNaN(d2);
        return (long) (d * d2);
    }

    @Override // com.yandex.mobile.ads.impl.mf
    public final mf.a a(mf.a aVar) throws mf.b {
        if (aVar.d != 2) {
            throw new mf.b(aVar);
        }
        int i = this.b;
        if (i == -1) {
            i = aVar.b;
        }
        this.e = aVar;
        mf.a aVar2 = new mf.a(i, aVar.c, 2);
        this.f = aVar2;
        this.i = true;
        return aVar2;
    }

    @Override // com.yandex.mobile.ads.impl.mf
    public final boolean a() {
        if (this.f.b != -1) {
            return Math.abs(this.c - 1.0f) >= 0.01f || Math.abs(this.d - 1.0f) >= 0.01f || this.f.b != this.e.b;
        }
        return false;
    }

    @Override // com.yandex.mobile.ads.impl.mf
    public final void a(ByteBuffer byteBuffer) {
        mt mtVar = (mt) xu.b(this.j);
        if (byteBuffer.hasRemaining()) {
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.n += (long) iRemaining;
            mtVar.a(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
        int iC = mtVar.c();
        if (iC > 0) {
            if (this.k.capacity() < iC) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iC).order(ByteOrder.nativeOrder());
                this.k = byteBufferOrder;
                this.l = byteBufferOrder.asShortBuffer();
            } else {
                this.k.clear();
                this.l.clear();
            }
            mtVar.b(this.l);
            this.o += (long) iC;
            this.k.limit(iC);
            this.m = this.k;
        }
    }

    @Override // com.yandex.mobile.ads.impl.mf
    public final void b() {
        mt mtVar = this.j;
        if (mtVar != null) {
            mtVar.a();
        }
        this.p = true;
    }

    @Override // com.yandex.mobile.ads.impl.mf
    public final ByteBuffer c() {
        ByteBuffer byteBuffer = this.m;
        this.m = a;
        return byteBuffer;
    }

    @Override // com.yandex.mobile.ads.impl.mf
    public final boolean d() {
        if (!this.p) {
            return false;
        }
        mt mtVar = this.j;
        return mtVar == null || mtVar.c() == 0;
    }

    @Override // com.yandex.mobile.ads.impl.mf
    public final void e() {
        if (a()) {
            mf.a aVar = this.e;
            this.g = aVar;
            this.h = this.f;
            if (this.i) {
                this.j = new mt(aVar.b, this.g.c, this.c, this.d, this.h.b);
            } else {
                mt mtVar = this.j;
                if (mtVar != null) {
                    mtVar.b();
                }
            }
        }
        this.m = a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override // com.yandex.mobile.ads.impl.mf
    public final void f() {
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = mf.a.a;
        this.f = mf.a.a;
        this.g = mf.a.a;
        this.h = mf.a.a;
        ByteBuffer byteBuffer = a;
        this.k = byteBuffer;
        this.l = byteBuffer.asShortBuffer();
        this.m = a;
        this.b = -1;
        this.i = false;
        this.j = null;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }
}
