package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class C1621kq extends AbstractC1443e {
    public a[] b;
    public String[] c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kq$a */
    public static final class a extends AbstractC1443e {
        private static volatile a[] b;
        public String c;
        public String d;
        public String e;
        public C0190a[] f;
        public long g;
        public int[] h;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kq$a$a, reason: collision with other inner class name */
        public static final class C0190a extends AbstractC1443e {
            private static volatile C0190a[] b;
            public String c;
            public String d;

            public C0190a() {
                d();
            }

            public static C0190a[] e() {
                if (b == null) {
                    synchronized (C1390c.a) {
                        if (b == null) {
                            b = new C0190a[0];
                        }
                    }
                }
                return b;
            }

            public C0190a d() {
                this.c = "";
                this.d = "";
                this.a = -1;
                return this;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            public void a(C1363b c1363b) throws IOException {
                c1363b.b(1, this.c);
                c1363b.b(2, this.d);
                super.a(c1363b);
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            protected int a() {
                return super.a() + C1363b.a(1, this.c) + C1363b.a(2, this.d);
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            public C0190a a(C1336a c1336a) throws IOException {
                while (true) {
                    int iR = c1336a.r();
                    if (iR == 0) {
                        return this;
                    }
                    if (iR == 10) {
                        this.c = c1336a.q();
                    } else if (iR != 18) {
                        if (!C1497g.b(c1336a, iR)) {
                            return this;
                        }
                    } else {
                        this.d = c1336a.q();
                    }
                }
            }
        }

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
            this.c = "";
            this.d = "";
            this.e = "";
            this.f = C0190a.e();
            this.g = 0L;
            this.h = C1497g.a;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c1363b.b(1, this.c);
            c1363b.b(2, this.d);
            c1363b.b(3, this.e);
            C0190a[] c0190aArr = this.f;
            int i = 0;
            if (c0190aArr != null && c0190aArr.length > 0) {
                int i2 = 0;
                while (true) {
                    C0190a[] c0190aArr2 = this.f;
                    if (i2 >= c0190aArr2.length) {
                        break;
                    }
                    C0190a c0190a = c0190aArr2[i2];
                    if (c0190a != null) {
                        c1363b.b(4, c0190a);
                    }
                    i2++;
                }
            }
            c1363b.f(5, this.g);
            int[] iArr = this.h;
            if (iArr != null && iArr.length > 0) {
                while (true) {
                    int[] iArr2 = this.h;
                    if (i >= iArr2.length) {
                        break;
                    }
                    c1363b.d(6, iArr2[i]);
                    i++;
                }
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a() + C1363b.a(1, this.c) + C1363b.a(2, this.d) + C1363b.a(3, this.e);
            C0190a[] c0190aArr = this.f;
            int i = 0;
            if (c0190aArr != null && c0190aArr.length > 0) {
                int i2 = 0;
                while (true) {
                    C0190a[] c0190aArr2 = this.f;
                    if (i2 >= c0190aArr2.length) {
                        break;
                    }
                    C0190a c0190a = c0190aArr2[i2];
                    if (c0190a != null) {
                        iA += C1363b.a(4, c0190a);
                    }
                    i2++;
                }
            }
            int iC = iA + C1363b.c(5, this.g);
            int[] iArr = this.h;
            if (iArr == null || iArr.length <= 0) {
                return iC;
            }
            int iA2 = 0;
            while (true) {
                int[] iArr2 = this.h;
                if (i < iArr2.length) {
                    iA2 += C1363b.a(iArr2[i]);
                    i++;
                } else {
                    return iC + iA2 + (iArr2.length * 1);
                }
            }
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public a a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 10) {
                    this.c = c1336a.q();
                } else if (iR == 18) {
                    this.d = c1336a.q();
                } else if (iR == 26) {
                    this.e = c1336a.q();
                } else if (iR == 34) {
                    int iA = C1497g.a(c1336a, 34);
                    C0190a[] c0190aArr = this.f;
                    int length = c0190aArr == null ? 0 : c0190aArr.length;
                    int i = iA + length;
                    C0190a[] c0190aArr2 = new C0190a[i];
                    if (length != 0) {
                        System.arraycopy(this.f, 0, c0190aArr2, 0, length);
                    }
                    while (length < i - 1) {
                        c0190aArr2[length] = new C0190a();
                        c1336a.a(c0190aArr2[length]);
                        c1336a.r();
                        length++;
                    }
                    c0190aArr2[length] = new C0190a();
                    c1336a.a(c0190aArr2[length]);
                    this.f = c0190aArr2;
                } else if (iR == 40) {
                    this.g = c1336a.t();
                } else if (iR == 48) {
                    int iA2 = C1497g.a(c1336a, 48);
                    int[] iArr = new int[iA2];
                    int i2 = 0;
                    for (int i3 = 0; i3 < iA2; i3++) {
                        if (i3 != 0) {
                            c1336a.r();
                        }
                        int iH = c1336a.h();
                        if (iH == 1 || iH == 2) {
                            iArr[i2] = iH;
                            i2++;
                        }
                    }
                    if (i2 != 0) {
                        int[] iArr2 = this.h;
                        int length2 = iArr2 == null ? 0 : iArr2.length;
                        if (length2 == 0 && i2 == iA2) {
                            this.h = iArr;
                        } else {
                            int[] iArr3 = new int[length2 + i2];
                            if (length2 != 0) {
                                System.arraycopy(this.h, 0, iArr3, 0, length2);
                            }
                            System.arraycopy(iArr, 0, iArr3, length2, i2);
                            this.h = iArr3;
                        }
                    }
                } else if (iR != 50) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    int iD = c1336a.d(c1336a.m());
                    int iB = c1336a.b();
                    int i4 = 0;
                    while (c1336a.a() > 0) {
                        int iH2 = c1336a.h();
                        if (iH2 == 1 || iH2 == 2) {
                            i4++;
                        }
                    }
                    if (i4 != 0) {
                        c1336a.f(iB);
                        int[] iArr4 = this.h;
                        int length3 = iArr4 == null ? 0 : iArr4.length;
                        int[] iArr5 = new int[i4 + length3];
                        if (length3 != 0) {
                            System.arraycopy(this.h, 0, iArr5, 0, length3);
                        }
                        while (c1336a.a() > 0) {
                            int iH3 = c1336a.h();
                            if (iH3 == 1 || iH3 == 2) {
                                iArr5[length3] = iH3;
                                length3++;
                            }
                        }
                        this.h = iArr5;
                    }
                    c1336a.c(iD);
                }
            }
        }
    }

    public C1621kq() {
        d();
    }

    public C1621kq d() {
        this.b = a.e();
        this.c = C1497g.f;
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public void a(C1363b c1363b) throws IOException {
        a[] aVarArr = this.b;
        int i = 0;
        if (aVarArr != null && aVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                a[] aVarArr2 = this.b;
                if (i2 >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i2];
                if (aVar != null) {
                    c1363b.b(1, aVar);
                }
                i2++;
            }
        }
        String[] strArr = this.c;
        if (strArr != null && strArr.length > 0) {
            while (true) {
                String[] strArr2 = this.c;
                if (i >= strArr2.length) {
                    break;
                }
                String str = strArr2[i];
                if (str != null) {
                    c1363b.b(2, str);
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
        int i = 0;
        if (aVarArr != null && aVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                a[] aVarArr2 = this.b;
                if (i2 >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i2];
                if (aVar != null) {
                    iA += C1363b.a(1, aVar);
                }
                i2++;
            }
        }
        String[] strArr = this.c;
        if (strArr == null || strArr.length <= 0) {
            return iA;
        }
        int iA2 = 0;
        int i3 = 0;
        while (true) {
            String[] strArr2 = this.c;
            if (i >= strArr2.length) {
                return iA + iA2 + (i3 * 1);
            }
            String str = strArr2[i];
            if (str != null) {
                i3++;
                iA2 += C1363b.a(str);
            }
            i++;
        }
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public C1621kq a(C1336a c1336a) throws IOException {
        while (true) {
            int iR = c1336a.r();
            if (iR == 0) {
                return this;
            }
            if (iR == 10) {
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
            } else if (iR != 18) {
                if (!C1497g.b(c1336a, iR)) {
                    return this;
                }
            } else {
                int iA2 = C1497g.a(c1336a, 18);
                String[] strArr = this.c;
                int length2 = strArr == null ? 0 : strArr.length;
                int i2 = iA2 + length2;
                String[] strArr2 = new String[i2];
                if (length2 != 0) {
                    System.arraycopy(this.c, 0, strArr2, 0, length2);
                }
                while (length2 < i2 - 1) {
                    strArr2[length2] = c1336a.q();
                    c1336a.r();
                    length2++;
                }
                strArr2[length2] = c1336a.q();
                this.c = strArr2;
            }
        }
    }

    public static C1621kq a(byte[] bArr) throws C1417d {
        return (C1621kq) AbstractC1443e.a(new C1621kq(), bArr);
    }
}
