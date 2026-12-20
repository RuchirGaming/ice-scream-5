package com.yandex.mobile.ads.impl;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class mv extends ml {
    private int d;
    private int e;
    private boolean f;
    private int g;
    private byte[] h = yw.f;
    private int i;
    private long j;

    public final void a(int i, int i2) {
        this.d = i;
        this.e = i2;
    }

    public final void k() {
        this.j = 0L;
    }

    public final long l() {
        return this.j;
    }

    @Override // com.yandex.mobile.ads.impl.ml
    public final mf.a b(mf.a aVar) throws mf.b {
        if (aVar.d != 2) {
            throw new mf.b(aVar);
        }
        this.f = true;
        return (this.d == 0 && this.e == 0) ? mf.a.a : aVar;
    }

    @Override // com.yandex.mobile.ads.impl.mf
    public final void a(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        if (i == 0) {
            return;
        }
        int iMin = Math.min(i, this.g);
        this.j += (long) (iMin / this.b.e);
        this.g -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.g > 0) {
            return;
        }
        int i2 = i - iMin;
        int length = (this.i + i2) - this.h.length;
        ByteBuffer byteBufferA = a(length);
        int iA = yw.a(length, 0, this.i);
        byteBufferA.put(this.h, 0, iA);
        int iA2 = yw.a(length - iA, 0, i2);
        byteBuffer.limit(byteBuffer.position() + iA2);
        byteBufferA.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i3 = i2 - iA2;
        int i4 = this.i - iA;
        this.i = i4;
        byte[] bArr = this.h;
        System.arraycopy(bArr, iA, bArr, 0, i4);
        byteBuffer.get(this.h, this.i, i3);
        this.i += i3;
        byteBufferA.flip();
    }

    @Override // com.yandex.mobile.ads.impl.ml, com.yandex.mobile.ads.impl.mf
    public final ByteBuffer c() {
        int i;
        if (super.d() && (i = this.i) > 0) {
            a(i).put(this.h, 0, this.i).flip();
            this.i = 0;
        }
        return super.c();
    }

    @Override // com.yandex.mobile.ads.impl.ml, com.yandex.mobile.ads.impl.mf
    public final boolean d() {
        return super.d() && this.i == 0;
    }

    @Override // com.yandex.mobile.ads.impl.ml
    protected final void h() {
        if (this.f) {
            int i = this.i;
            if (i > 0) {
                this.j += (long) (i / this.b.e);
            }
            this.i = 0;
        }
    }

    @Override // com.yandex.mobile.ads.impl.ml
    protected final void i() {
        if (this.f) {
            this.f = false;
            this.h = new byte[this.e * this.b.e];
            this.g = this.d * this.b.e;
        }
        this.i = 0;
    }

    @Override // com.yandex.mobile.ads.impl.ml
    protected final void j() {
        this.h = yw.f;
    }
}
