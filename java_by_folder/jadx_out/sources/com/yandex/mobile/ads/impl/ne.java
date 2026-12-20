package com.yandex.mobile.ads.impl;

import java.nio.ByteBuffer;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class ne extends na {
    public final nb a = new nb();
    public ByteBuffer b;
    public boolean c;
    public long d;
    public ByteBuffer e;
    private final int f;

    public ne(int i) {
        this.f = i;
    }

    @EnsuresNonNull({"data"})
    public final void d(int i) {
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer == null) {
            this.b = e(i);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = this.b.position();
        int i2 = i + iPosition;
        if (iCapacity >= i2) {
            return;
        }
        ByteBuffer byteBufferE = e(i2);
        byteBufferE.order(this.b.order());
        if (iPosition > 0) {
            this.b.flip();
            byteBufferE.put(this.b);
        }
        this.b = byteBufferE;
    }

    public final boolean g() {
        return this.b == null && this.f == 0;
    }

    public final boolean h() {
        return c(1073741824);
    }

    public final void i() {
        this.b.flip();
        ByteBuffer byteBuffer = this.e;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
    }

    @Override // com.yandex.mobile.ads.impl.na
    public final void a() {
        super.a();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.e;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.c = false;
    }

    private ByteBuffer e(int i) {
        int i2 = this.f;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.b;
        throw new IllegalStateException("Buffer too small (" + (byteBuffer == null ? 0 : byteBuffer.capacity()) + " < " + i + ")");
    }
}
