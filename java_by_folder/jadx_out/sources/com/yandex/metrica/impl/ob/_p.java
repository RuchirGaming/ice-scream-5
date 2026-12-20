package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class _p extends AbstractC1443e {
    public b[] b;
    public a[] c;

    public static final class a extends AbstractC1443e {
        private static volatile a[] b;
        public long c;
        public long d;
        public Zp[] e;
        public C1380bq[] f;
        public long g;
        public int h;
        public int i;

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
            this.c = 0L;
            this.d = 0L;
            this.e = Zp.e();
            this.f = C1380bq.e();
            this.g = 0L;
            this.h = 0;
            this.i = 0;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c1363b.f(1, this.c);
            c1363b.f(2, this.d);
            Zp[] zpArr = this.e;
            int i = 0;
            if (zpArr != null && zpArr.length > 0) {
                int i2 = 0;
                while (true) {
                    Zp[] zpArr2 = this.e;
                    if (i2 >= zpArr2.length) {
                        break;
                    }
                    Zp zp = zpArr2[i2];
                    if (zp != null) {
                        c1363b.b(3, zp);
                    }
                    i2++;
                }
            }
            C1380bq[] c1380bqArr = this.f;
            if (c1380bqArr != null && c1380bqArr.length > 0) {
                while (true) {
                    C1380bq[] c1380bqArr2 = this.f;
                    if (i >= c1380bqArr2.length) {
                        break;
                    }
                    C1380bq c1380bq = c1380bqArr2[i];
                    if (c1380bq != null) {
                        c1363b.b(4, c1380bq);
                    }
                    i++;
                }
            }
            long j = this.g;
            if (j != 0) {
                c1363b.f(5, j);
            }
            int i3 = this.h;
            if (i3 != 0) {
                c1363b.d(6, i3);
            }
            int i4 = this.i;
            if (i4 != 0) {
                c1363b.d(7, i4);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a() + C1363b.c(1, this.c) + C1363b.c(2, this.d);
            Zp[] zpArr = this.e;
            int i = 0;
            if (zpArr != null && zpArr.length > 0) {
                int i2 = 0;
                while (true) {
                    Zp[] zpArr2 = this.e;
                    if (i2 >= zpArr2.length) {
                        break;
                    }
                    Zp zp = zpArr2[i2];
                    if (zp != null) {
                        iA += C1363b.a(3, zp);
                    }
                    i2++;
                }
            }
            C1380bq[] c1380bqArr = this.f;
            if (c1380bqArr != null && c1380bqArr.length > 0) {
                while (true) {
                    C1380bq[] c1380bqArr2 = this.f;
                    if (i >= c1380bqArr2.length) {
                        break;
                    }
                    C1380bq c1380bq = c1380bqArr2[i];
                    if (c1380bq != null) {
                        iA += C1363b.a(4, c1380bq);
                    }
                    i++;
                }
            }
            long j = this.g;
            if (j != 0) {
                iA += C1363b.c(5, j);
            }
            int i3 = this.h;
            if (i3 != 0) {
                iA += C1363b.a(6, i3);
            }
            int i4 = this.i;
            return i4 != 0 ? iA + C1363b.a(7, i4) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public a a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 8) {
                    this.c = c1336a.t();
                } else if (iR == 16) {
                    this.d = c1336a.t();
                } else if (iR == 26) {
                    int iA = C1497g.a(c1336a, 26);
                    Zp[] zpArr = this.e;
                    int length = zpArr == null ? 0 : zpArr.length;
                    int i = iA + length;
                    Zp[] zpArr2 = new Zp[i];
                    if (length != 0) {
                        System.arraycopy(this.e, 0, zpArr2, 0, length);
                    }
                    while (length < i - 1) {
                        zpArr2[length] = new Zp();
                        c1336a.a(zpArr2[length]);
                        c1336a.r();
                        length++;
                    }
                    zpArr2[length] = new Zp();
                    c1336a.a(zpArr2[length]);
                    this.e = zpArr2;
                } else if (iR == 34) {
                    int iA2 = C1497g.a(c1336a, 34);
                    C1380bq[] c1380bqArr = this.f;
                    int length2 = c1380bqArr == null ? 0 : c1380bqArr.length;
                    int i2 = iA2 + length2;
                    C1380bq[] c1380bqArr2 = new C1380bq[i2];
                    if (length2 != 0) {
                        System.arraycopy(this.f, 0, c1380bqArr2, 0, length2);
                    }
                    while (length2 < i2 - 1) {
                        c1380bqArr2[length2] = new C1380bq();
                        c1336a.a(c1380bqArr2[length2]);
                        c1336a.r();
                        length2++;
                    }
                    c1380bqArr2[length2] = new C1380bq();
                    c1336a.a(c1380bqArr2[length2]);
                    this.f = c1380bqArr2;
                } else if (iR == 40) {
                    this.g = c1336a.t();
                } else if (iR == 48) {
                    int iH = c1336a.h();
                    if (iH == 0 || iH == 1 || iH == 2 || iH == 3 || iH == 4) {
                        this.h = iH;
                    }
                } else if (iR != 56) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    int iH2 = c1336a.h();
                    if (iH2 == 0 || iH2 == 1 || iH2 == 2 || iH2 == 3) {
                        this.i = iH2;
                    }
                }
            }
        }
    }

    public static final class b extends AbstractC1443e {
        private static volatile b[] b;
        public long c;
        public long d;
        public long e;
        public double f;
        public double g;
        public int h;
        public int i;
        public int j;
        public int k;
        public int l;
        public int m;
        public long n;
        public int o;

        public b() {
            d();
        }

        public static b[] e() {
            if (b == null) {
                synchronized (C1390c.a) {
                    if (b == null) {
                        b = new b[0];
                    }
                }
            }
            return b;
        }

        public b d() {
            this.c = 0L;
            this.d = 0L;
            this.e = 0L;
            this.f = 0.0d;
            this.g = 0.0d;
            this.h = 0;
            this.i = 0;
            this.j = 0;
            this.k = 0;
            this.l = 0;
            this.m = 0;
            this.n = 0L;
            this.o = 0;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c1363b.f(1, this.c);
            c1363b.f(2, this.d);
            long j = this.e;
            if (j != 0) {
                c1363b.f(3, j);
            }
            c1363b.b(4, this.f);
            c1363b.b(5, this.g);
            int i = this.h;
            if (i != 0) {
                c1363b.g(6, i);
            }
            int i2 = this.i;
            if (i2 != 0) {
                c1363b.g(7, i2);
            }
            int i3 = this.j;
            if (i3 != 0) {
                c1363b.g(8, i3);
            }
            int i4 = this.k;
            if (i4 != 0) {
                c1363b.d(9, i4);
            }
            int i5 = this.l;
            if (i5 != 0) {
                c1363b.d(10, i5);
            }
            int i6 = this.m;
            if (i6 != 0) {
                c1363b.d(11, i6);
            }
            long j2 = this.n;
            if (j2 != 0) {
                c1363b.f(12, j2);
            }
            int i7 = this.o;
            if (i7 != 0) {
                c1363b.d(13, i7);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a() + C1363b.c(1, this.c) + C1363b.c(2, this.d);
            long j = this.e;
            if (j != 0) {
                iA += C1363b.c(3, j);
            }
            int iA2 = iA + C1363b.a(4, this.f) + C1363b.a(5, this.g);
            int i = this.h;
            if (i != 0) {
                iA2 += C1363b.c(6, i);
            }
            int i2 = this.i;
            if (i2 != 0) {
                iA2 += C1363b.c(7, i2);
            }
            int i3 = this.j;
            if (i3 != 0) {
                iA2 += C1363b.c(8, i3);
            }
            int i4 = this.k;
            if (i4 != 0) {
                iA2 += C1363b.a(9, i4);
            }
            int i5 = this.l;
            if (i5 != 0) {
                iA2 += C1363b.a(10, i5);
            }
            int i6 = this.m;
            if (i6 != 0) {
                iA2 += C1363b.a(11, i6);
            }
            long j2 = this.n;
            if (j2 != 0) {
                iA2 += C1363b.c(12, j2);
            }
            int i7 = this.o;
            return i7 != 0 ? iA2 + C1363b.a(13, i7) : iA2;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public b a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                switch (iR) {
                    case 0:
                        return this;
                    case 8:
                        this.c = c1336a.t();
                        break;
                    case 16:
                        this.d = c1336a.t();
                        break;
                    case 24:
                        this.e = c1336a.t();
                        break;
                    case 33:
                        this.f = c1336a.f();
                        break;
                    case 41:
                        this.g = c1336a.f();
                        break;
                    case 48:
                        this.h = c1336a.s();
                        break;
                    case 56:
                        this.i = c1336a.s();
                        break;
                    case 64:
                        this.j = c1336a.s();
                        break;
                    case 72:
                        this.k = c1336a.h();
                        break;
                    case 80:
                        int iH = c1336a.h();
                        if (iH == 0 || iH == 1 || iH == 2 || iH == 3) {
                            this.l = iH;
                        }
                        break;
                    case 88:
                        int iH2 = c1336a.h();
                        if (iH2 == 0 || iH2 == 1 || iH2 == 2 || iH2 == 3) {
                            this.m = iH2;
                        }
                        break;
                    case 96:
                        this.n = c1336a.t();
                        break;
                    case 104:
                        int iH3 = c1336a.h();
                        if (iH3 == 0 || iH3 == 1 || iH3 == 2 || iH3 == 3 || iH3 == 4) {
                            this.o = iH3;
                        }
                        break;
                    default:
                        if (!C1497g.b(c1336a, iR)) {
                            return this;
                        }
                        break;
                        break;
                }
            }
        }
    }

    public _p() {
        d();
    }

    public _p d() {
        this.b = b.e();
        this.c = a.e();
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public void a(C1363b c1363b) throws IOException {
        b[] bVarArr = this.b;
        int i = 0;
        if (bVarArr != null && bVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                b[] bVarArr2 = this.b;
                if (i2 >= bVarArr2.length) {
                    break;
                }
                b bVar = bVarArr2[i2];
                if (bVar != null) {
                    c1363b.b(1, bVar);
                }
                i2++;
            }
        }
        a[] aVarArr = this.c;
        if (aVarArr != null && aVarArr.length > 0) {
            while (true) {
                a[] aVarArr2 = this.c;
                if (i >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i];
                if (aVar != null) {
                    c1363b.b(2, aVar);
                }
                i++;
            }
        }
        super.a(c1363b);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    protected int a() {
        int iA = super.a();
        b[] bVarArr = this.b;
        int i = 0;
        if (bVarArr != null && bVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                b[] bVarArr2 = this.b;
                if (i2 >= bVarArr2.length) {
                    break;
                }
                b bVar = bVarArr2[i2];
                if (bVar != null) {
                    iA += C1363b.a(1, bVar);
                }
                i2++;
            }
        }
        a[] aVarArr = this.c;
        if (aVarArr != null && aVarArr.length > 0) {
            while (true) {
                a[] aVarArr2 = this.c;
                if (i >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i];
                if (aVar != null) {
                    iA += C1363b.a(2, aVar);
                }
                i++;
            }
        }
        return iA;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public _p a(C1336a c1336a) throws IOException {
        while (true) {
            int iR = c1336a.r();
            if (iR == 0) {
                return this;
            }
            if (iR == 10) {
                int iA = C1497g.a(c1336a, 10);
                b[] bVarArr = this.b;
                int length = bVarArr == null ? 0 : bVarArr.length;
                int i = iA + length;
                b[] bVarArr2 = new b[i];
                if (length != 0) {
                    System.arraycopy(this.b, 0, bVarArr2, 0, length);
                }
                while (length < i - 1) {
                    bVarArr2[length] = new b();
                    c1336a.a(bVarArr2[length]);
                    c1336a.r();
                    length++;
                }
                bVarArr2[length] = new b();
                c1336a.a(bVarArr2[length]);
                this.b = bVarArr2;
            } else if (iR != 18) {
                if (!C1497g.b(c1336a, iR)) {
                    return this;
                }
            } else {
                int iA2 = C1497g.a(c1336a, 18);
                a[] aVarArr = this.c;
                int length2 = aVarArr == null ? 0 : aVarArr.length;
                int i2 = iA2 + length2;
                a[] aVarArr2 = new a[i2];
                if (length2 != 0) {
                    System.arraycopy(this.c, 0, aVarArr2, 0, length2);
                }
                while (length2 < i2 - 1) {
                    aVarArr2[length2] = new a();
                    c1336a.a(aVarArr2[length2]);
                    c1336a.r();
                    length2++;
                }
                aVarArr2[length2] = new a();
                c1336a.a(aVarArr2[length2]);
                this.c = aVarArr2;
            }
        }
    }
}
