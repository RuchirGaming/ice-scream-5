package com.yandex.metrica.impl.ob;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class C1487fq extends AbstractC1443e {
    public a[] b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fq$a */
    public static final class a extends AbstractC1443e {
        private static volatile a[] b;
        public byte[] c;
        public int d;
        public b e;
        public c f;

        public a() {
            d();
        }

        public static a[] e() {
            if (b == null) {
                synchronized (C1390c.a) {
                    if (b == null) {
                        b = new a[0];
                    }
                }
            }
            return b;
        }

        public a d() {
            this.c = C1497g.h;
            this.d = 0;
            this.e = null;
            this.f = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c1363b.b(1, this.c);
            c1363b.d(2, this.d);
            b bVar = this.e;
            if (bVar != null) {
                c1363b.b(3, bVar);
            }
            c cVar = this.f;
            if (cVar != null) {
                c1363b.b(4, cVar);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a() + C1363b.a(1, this.c) + C1363b.a(2, this.d);
            b bVar = this.e;
            if (bVar != null) {
                iA += C1363b.a(3, bVar);
            }
            c cVar = this.f;
            return cVar != null ? iA + C1363b.a(4, cVar) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public a a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 10) {
                    this.c = c1336a.e();
                } else if (iR == 16) {
                    int iH = c1336a.h();
                    if (iH == 0 || iH == 1 || iH == 2 || iH == 3) {
                        this.d = iH;
                    }
                } else if (iR == 26) {
                    if (this.e == null) {
                        this.e = new b();
                    }
                    c1336a.a(this.e);
                } else if (iR != 34) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    if (this.f == null) {
                        this.f = new c();
                    }
                    c1336a.a(this.f);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fq$b */
    public static final class b extends AbstractC1443e {
        public boolean b;
        public boolean c;

        public b() {
            d();
        }

        public b d() {
            this.b = false;
            this.c = false;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            boolean z = this.b;
            if (z) {
                c1363b.b(1, z);
            }
            boolean z2 = this.c;
            if (z2) {
                c1363b.b(2, z2);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            boolean z = this.b;
            if (z) {
                iA += C1363b.a(1, z);
            }
            boolean z2 = this.c;
            return z2 ? iA + C1363b.a(2, z2) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public b a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 8) {
                    this.b = c1336a.d();
                } else if (iR != 16) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    this.c = c1336a.d();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fq$c */
    public static final class c extends AbstractC1443e {
        public byte[] b;
        public double c;
        public double d;
        public boolean e;

        public c() {
            d();
        }

        public c d() {
            this.b = C1497g.h;
            this.c = 0.0d;
            this.d = 0.0d;
            this.e = false;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            if (!Arrays.equals(this.b, C1497g.h)) {
                c1363b.b(1, this.b);
            }
            if (Double.doubleToLongBits(this.c) != Double.doubleToLongBits(0.0d)) {
                c1363b.b(2, this.c);
            }
            if (Double.doubleToLongBits(this.d) != Double.doubleToLongBits(0.0d)) {
                c1363b.b(3, this.d);
            }
            boolean z = this.e;
            if (z) {
                c1363b.b(4, z);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            if (!Arrays.equals(this.b, C1497g.h)) {
                iA += C1363b.a(1, this.b);
            }
            if (Double.doubleToLongBits(this.c) != Double.doubleToLongBits(0.0d)) {
                iA += C1363b.a(2, this.c);
            }
            if (Double.doubleToLongBits(this.d) != Double.doubleToLongBits(0.0d)) {
                iA += C1363b.a(3, this.d);
            }
            boolean z = this.e;
            return z ? iA + C1363b.a(4, z) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public c a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 10) {
                    this.b = c1336a.e();
                } else if (iR == 17) {
                    this.c = c1336a.f();
                } else if (iR == 25) {
                    this.d = c1336a.f();
                } else if (iR != 32) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    this.e = c1336a.d();
                }
            }
        }
    }

    public C1487fq() {
        d();
    }

    public C1487fq d() {
        this.b = a.e();
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public void a(C1363b c1363b) throws IOException {
        a[] aVarArr = this.b;
        if (aVarArr != null && aVarArr.length > 0) {
            int i = 0;
            while (true) {
                a[] aVarArr2 = this.b;
                if (i >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i];
                if (aVar != null) {
                    c1363b.b(1, aVar);
                }
                i++;
            }
        }
        super.a(c1363b);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    protected int a() {
        int iA = super.a();
        a[] aVarArr = this.b;
        if (aVarArr != null && aVarArr.length > 0) {
            int i = 0;
            while (true) {
                a[] aVarArr2 = this.b;
                if (i >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i];
                if (aVar != null) {
                    iA += C1363b.a(1, aVar);
                }
                i++;
            }
        }
        return iA;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public C1487fq a(C1336a c1336a) throws IOException {
        while (true) {
            int iR = c1336a.r();
            if (iR == 0) {
                return this;
            }
            if (iR != 10) {
                if (!C1497g.b(c1336a, iR)) {
                    return this;
                }
            } else {
                int iA = C1497g.a(c1336a, 10);
                a[] aVarArr = this.b;
                int length = aVarArr == null ? 0 : aVarArr.length;
                int i = iA + length;
                a[] aVarArr2 = new a[i];
                if (length != 0) {
                    System.arraycopy(this.b, 0, aVarArr2, 0, length);
                }
                while (length < i - 1) {
                    aVarArr2[length] = new a();
                    c1336a.a(aVarArr2[length]);
                    c1336a.r();
                    length++;
                }
                aVarArr2[length] = new a();
                c1336a.a(aVarArr2[length]);
                this.b = aVarArr2;
            }
        }
    }
}
