package com.yandex.metrica.impl.ob;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.eq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class C1460eq extends AbstractC1443e {
    public int b;
    public double c;
    public byte[] d;
    public byte[] e;
    public byte[] f;
    public a g;
    public long h;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.eq$a */
    public static final class a extends AbstractC1443e {
        public byte[] b;
        public byte[] c;

        public a() {
            d();
        }

        public a d() {
            byte[] bArr = C1497g.h;
            this.b = bArr;
            this.c = bArr;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            if (!Arrays.equals(this.b, C1497g.h)) {
                c1363b.b(1, this.b);
            }
            if (!Arrays.equals(this.c, C1497g.h)) {
                c1363b.b(2, this.c);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            if (!Arrays.equals(this.b, C1497g.h)) {
                iA += C1363b.a(1, this.b);
            }
            return !Arrays.equals(this.c, C1497g.h) ? iA + C1363b.a(2, this.c) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public a a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 10) {
                    this.b = c1336a.e();
                } else if (iR != 18) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    this.c = c1336a.e();
                }
            }
        }
    }

    public C1460eq() {
        d();
    }

    public C1460eq d() {
        this.b = 1;
        this.c = 0.0d;
        byte[] bArr = C1497g.h;
        this.d = bArr;
        this.e = bArr;
        this.f = bArr;
        this.g = null;
        this.h = 0L;
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public void a(C1363b c1363b) throws IOException {
        int i = this.b;
        if (i != 1) {
            c1363b.g(1, i);
        }
        if (Double.doubleToLongBits(this.c) != Double.doubleToLongBits(0.0d)) {
            c1363b.b(2, this.c);
        }
        c1363b.b(3, this.d);
        if (!Arrays.equals(this.e, C1497g.h)) {
            c1363b.b(4, this.e);
        }
        if (!Arrays.equals(this.f, C1497g.h)) {
            c1363b.b(5, this.f);
        }
        a aVar = this.g;
        if (aVar != null) {
            c1363b.b(6, aVar);
        }
        long j = this.h;
        if (j != 0) {
            c1363b.d(7, j);
        }
        super.a(c1363b);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    protected int a() {
        int iA = super.a();
        int i = this.b;
        if (i != 1) {
            iA += C1363b.c(1, i);
        }
        if (Double.doubleToLongBits(this.c) != Double.doubleToLongBits(0.0d)) {
            iA += C1363b.a(2, this.c);
        }
        int iA2 = iA + C1363b.a(3, this.d);
        if (!Arrays.equals(this.e, C1497g.h)) {
            iA2 += C1363b.a(4, this.e);
        }
        if (!Arrays.equals(this.f, C1497g.h)) {
            iA2 += C1363b.a(5, this.f);
        }
        a aVar = this.g;
        if (aVar != null) {
            iA2 += C1363b.a(6, aVar);
        }
        long j = this.h;
        return j != 0 ? iA2 + C1363b.a(7, j) : iA2;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public C1460eq a(C1336a c1336a) throws IOException {
        while (true) {
            int iR = c1336a.r();
            if (iR == 0) {
                return this;
            }
            if (iR == 8) {
                this.b = c1336a.s();
            } else if (iR == 17) {
                this.c = c1336a.f();
            } else if (iR == 26) {
                this.d = c1336a.e();
            } else if (iR == 34) {
                this.e = c1336a.e();
            } else if (iR == 42) {
                this.f = c1336a.e();
            } else if (iR == 50) {
                if (this.g == null) {
                    this.g = new a();
                }
                c1336a.a(this.g);
            } else if (iR != 56) {
                if (!C1497g.b(c1336a, iR)) {
                    return this;
                }
            } else {
                this.h = c1336a.i();
            }
        }
    }
}
