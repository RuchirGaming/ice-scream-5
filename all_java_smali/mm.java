package com.yandex.mobile.ads.impl;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class mm extends ml {
    private int[] d;
    private int[] e;

    mm() {
    }

    public final void a(int[] iArr) {
        this.d = iArr;
    }

    @Override // com.yandex.mobile.ads.impl.ml
    public final mf.a b(mf.a aVar) throws mf.b {
        int[] iArr = this.d;
        if (iArr == null) {
            return mf.a.a;
        }
        if (aVar.d != 2) {
            throw new mf.b(aVar);
        }
        boolean z = aVar.c != iArr.length;
        int i = 0;
        while (i < iArr.length) {
            int i2 = iArr[i];
            if (i2 >= aVar.c) {
                throw new mf.b(aVar);
            }
            z |= i2 != i;
            i++;
        }
        return z ? new mf.a(aVar.b, iArr.length, 2) : mf.a.a;
    }

    @Override // com.yandex.mobile.ads.impl.mf
    public final void a(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) xu.b(this.e);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferA = a(((iLimit - iPosition) / this.b.e) * this.c.e);
        while (iPosition < iLimit) {
            for (int i : iArr) {
                byteBufferA.putShort(byteBuffer.getShort((i * 2) + iPosition));
            }
            iPosition += this.b.e;
        }
        byteBuffer.position(iLimit);
        byteBufferA.flip();
    }

    @Override // com.yandex.mobile.ads.impl.ml
    protected final void i() {
        this.e = this.d;
    }

    @Override // com.yandex.mobile.ads.impl.ml
    protected final void j() {
        this.e = null;
        this.d = null;
    }
}
