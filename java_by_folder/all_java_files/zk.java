package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class zk extends ku {
    private final ne a;
    private final yk b;
    private long c;
    private zj d;
    private long e;

    @Override // com.yandex.mobile.ads.impl.lp
    public final boolean x() {
        return true;
    }

    public zk() {
        super(5);
        this.a = new ne(1);
        this.b = new yk();
    }

    @Override // com.yandex.mobile.ads.impl.lq
    public final int a(le leVar) {
        return MimeTypes.APPLICATION_CAMERA_MOTION.equals(leVar.i) ? 4 : 0;
    }

    @Override // com.yandex.mobile.ads.impl.ku, com.yandex.mobile.ads.impl.lo.b
    public final void a(int i, Object obj) throws kz {
        if (i == 7) {
            this.d = (zj) obj;
        } else {
            super.a(i, obj);
        }
    }

    @Override // com.yandex.mobile.ads.impl.ku
    protected final void a(le[] leVarArr, long j) throws kz {
        this.c = j;
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public final void a(long j, long j2) throws kz {
        float[] fArr;
        while (!g() && this.e < 100000 + j) {
            this.a.a();
            if (a(t(), this.a, false) != -4 || this.a.c()) {
                return;
            }
            this.a.i();
            this.e = this.a.d;
            if (this.d != null) {
                ByteBuffer byteBuffer = (ByteBuffer) yw.a(this.a.b);
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    this.b.a(byteBuffer.array(), byteBuffer.limit());
                    this.b.c(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(this.b.p());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    yw.a(this.d);
                }
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public final boolean y() {
        return g();
    }

    @Override // com.yandex.mobile.ads.impl.ku
    protected final void a(long j, boolean z) throws kz {
        this.e = 0L;
    }

    @Override // com.yandex.mobile.ads.impl.ku
    protected final void r() {
        this.e = 0L;
    }
}
