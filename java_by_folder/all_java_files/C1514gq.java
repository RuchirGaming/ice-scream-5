package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class C1514gq extends AbstractC1443e {
    public b[] b;
    public a c;
    public String[] d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gq$a */
    public static final class a extends AbstractC1443e {
        public int b;
        public int c;

        public a() {
            d();
        }

        public a d() {
            this.b = 0;
            this.c = -1;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c1363b.d(2, this.b);
            c1363b.d(3, this.c);
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            return super.a() + C1363b.a(2, this.b) + C1363b.a(3, this.c);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public a a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 16) {
                    int iH = c1336a.h();
                    if (iH == 0 || iH == 1 || iH == 2 || iH == 3 || iH == 4) {
                        this.b = iH;
                    }
                } else if (iR != 24) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    int iH2 = c1336a.h();
                    if (iH2 == -1 || iH2 == 0 || iH2 == 1) {
                        this.c = iH2;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gq$b */
    public static final class b extends AbstractC1443e {
        private static volatile b[] b;
        public String c;
        public boolean d;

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
            this.c = "";
            this.d = false;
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
        public b a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 10) {
                    this.c = c1336a.q();
                } else if (iR != 16) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    this.d = c1336a.d();
                }
            }
        }
    }

    public C1514gq() {
        d();
    }

    public C1514gq d() {
        this.b = b.e();
        this.c = null;
        this.d = C1497g.f;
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
        a aVar = this.c;
        if (aVar != null) {
            c1363b.b(2, aVar);
        }
        String[] strArr = this.d;
        if (strArr != null && strArr.length > 0) {
            while (true) {
                String[] strArr2 = this.d;
                if (i >= strArr2.length) {
                    break;
                }
                String str = strArr2[i];
                if (str != null) {
                    c1363b.b(3, str);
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
        a aVar = this.c;
        if (aVar != null) {
            iA += C1363b.a(2, aVar);
        }
        String[] strArr = this.d;
        if (strArr == null || strArr.length <= 0) {
            return iA;
        }
        int iA2 = 0;
        int i3 = 0;
        while (true) {
            String[] strArr2 = this.d;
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
    public C1514gq a(C1336a c1336a) throws IOException {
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
            } else if (iR == 18) {
                if (this.c == null) {
                    this.c = new a();
                }
                c1336a.a(this.c);
            } else if (iR != 26) {
                if (!C1497g.b(c1336a, iR)) {
                    return this;
                }
            } else {
                int iA2 = C1497g.a(c1336a, 26);
                String[] strArr = this.d;
                int length2 = strArr == null ? 0 : strArr.length;
                int i2 = iA2 + length2;
                String[] strArr2 = new String[i2];
                if (length2 != 0) {
                    System.arraycopy(this.d, 0, strArr2, 0, length2);
                }
                while (length2 < i2 - 1) {
                    strArr2[length2] = c1336a.q();
                    c1336a.r();
                    length2++;
                }
                strArr2[length2] = c1336a.q();
                this.d = strArr2;
            }
        }
    }

    public static C1514gq a(byte[] bArr) throws C1417d {
        return (C1514gq) AbstractC1443e.a(new C1514gq(), bArr);
    }
}
