package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ms extends ml {
    private final long d;
    private final long e;
    private final short f;
    private int g;
    private boolean h;
    private byte[] i;
    private byte[] j;
    private int k;
    private int l;
    private int m;
    private boolean n;
    private long o;

    public ms() {
        this((byte) 0);
    }

    private ms(byte b) {
        xu.a(true);
        this.d = SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US;
        this.e = SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US;
        this.f = SilenceSkippingAudioProcessor.DEFAULT_SILENCE_THRESHOLD_LEVEL;
        this.i = yw.f;
        this.j = yw.f;
    }

    public final void a(boolean z) {
        this.h = z;
    }

    public final long k() {
        return this.o;
    }

    @Override // com.yandex.mobile.ads.impl.ml
    public final mf.a b(mf.a aVar) throws mf.b {
        if (aVar.d == 2) {
            return this.h ? aVar : mf.a.a;
        }
        throw new mf.b(aVar);
    }

    @Override // com.yandex.mobile.ads.impl.ml, com.yandex.mobile.ads.impl.mf
    public final boolean a() {
        return this.h;
    }

    @Override // com.yandex.mobile.ads.impl.mf
    public final void a(ByteBuffer byteBuffer) {
        int iPosition;
        while (byteBuffer.hasRemaining() && !g()) {
            int i = this.k;
            if (i == 0) {
                int iLimit = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.i.length));
                xu.a(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
                int iLimit2 = byteBuffer.limit() - 2;
                while (true) {
                    if (iLimit2 >= byteBuffer.position()) {
                        if (Math.abs((int) byteBuffer.getShort(iLimit2)) > this.f) {
                            int i2 = this.g;
                            iPosition = ((iLimit2 / i2) * i2) + i2;
                            break;
                        }
                        iLimit2 -= 2;
                    } else {
                        iPosition = byteBuffer.position();
                        break;
                    }
                }
                if (iPosition == byteBuffer.position()) {
                    this.k = 1;
                } else {
                    byteBuffer.limit(iPosition);
                    int iRemaining = byteBuffer.remaining();
                    a(iRemaining).put(byteBuffer).flip();
                    if (iRemaining > 0) {
                        this.n = true;
                    }
                }
                byteBuffer.limit(iLimit);
            } else if (i == 1) {
                int iLimit3 = byteBuffer.limit();
                int iB = b(byteBuffer);
                int iPosition2 = iB - byteBuffer.position();
                byte[] bArr = this.i;
                int length = bArr.length;
                int i3 = this.l;
                int i4 = length - i3;
                if (iB < iLimit3 && iPosition2 < i4) {
                    a(bArr, i3);
                    this.l = 0;
                    this.k = 0;
                } else {
                    int iMin = Math.min(iPosition2, i4);
                    byteBuffer.limit(byteBuffer.position() + iMin);
                    byteBuffer.get(this.i, this.l, iMin);
                    int i5 = this.l + iMin;
                    this.l = i5;
                    byte[] bArr2 = this.i;
                    if (i5 == bArr2.length) {
                        if (this.n) {
                            a(bArr2, this.m);
                            this.o += (long) ((this.l - (this.m * 2)) / this.g);
                        } else {
                            this.o += (long) ((i5 - this.m) / this.g);
                        }
                        a(byteBuffer, this.i, this.l);
                        this.l = 0;
                        this.k = 2;
                    }
                    byteBuffer.limit(iLimit3);
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException();
                }
                int iLimit4 = byteBuffer.limit();
                int iB2 = b(byteBuffer);
                byteBuffer.limit(iB2);
                this.o += (long) (byteBuffer.remaining() / this.g);
                a(byteBuffer, this.j, this.m);
                if (iB2 < iLimit4) {
                    a(this.j, this.m);
                    this.k = 0;
                    byteBuffer.limit(iLimit4);
                }
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.ml
    protected final void h() {
        int i = this.l;
        if (i > 0) {
            a(this.i, i);
        }
        if (this.n) {
            return;
        }
        this.o += (long) (this.m / this.g);
    }

    @Override // com.yandex.mobile.ads.impl.ml
    protected final void i() {
        if (this.h) {
            this.g = this.b.e;
            int iA = a(this.d) * this.g;
            if (this.i.length != iA) {
                this.i = new byte[iA];
            }
            int iA2 = a(this.e) * this.g;
            this.m = iA2;
            if (this.j.length != iA2) {
                this.j = new byte[iA2];
            }
        }
        this.k = 0;
        this.o = 0L;
        this.l = 0;
        this.n = false;
    }

    @Override // com.yandex.mobile.ads.impl.ml
    protected final void j() {
        this.h = false;
        this.m = 0;
        this.i = yw.f;
        this.j = yw.f;
    }

    private void a(byte[] bArr, int i) {
        a(i).put(bArr, 0, i).flip();
        if (i > 0) {
            this.n = true;
        }
    }

    private void a(ByteBuffer byteBuffer, byte[] bArr, int i) {
        int iMin = Math.min(byteBuffer.remaining(), this.m);
        int i2 = this.m - iMin;
        System.arraycopy(bArr, i - i2, this.j, 0, i2);
        byteBuffer.position(byteBuffer.limit() - iMin);
        byteBuffer.get(this.j, i2, iMin);
    }

    private int a(long j) {
        return (int) ((j * ((long) this.b.b)) / 1000000);
    }

    private int b(ByteBuffer byteBuffer) {
        xu.a(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
        for (int iPosition = byteBuffer.position(); iPosition < byteBuffer.limit(); iPosition += 2) {
            if (Math.abs((int) byteBuffer.getShort(iPosition)) > this.f) {
                int i = this.g;
                return i * (iPosition / i);
            }
        }
        return byteBuffer.limit();
    }
}
