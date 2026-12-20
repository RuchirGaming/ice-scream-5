package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class C1675mq extends AbstractC1443e {
    public a[] b;
    public String c;
    public long d;
    public boolean e;
    public boolean f;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mq$a */
    public static final class a extends AbstractC1443e {
        private static volatile a[] b;
        public String c;
        public String[] d;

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
            this.d = C1497g.f;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c1363b.b(1, this.c);
            String[] strArr = this.d;
            if (strArr != null && strArr.length > 0) {
                int i = 0;
                while (true) {
                    String[] strArr2 = this.d;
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
            int iA = super.a() + C1363b.a(1, this.c);
            String[] strArr = this.d;
            if (strArr == null || strArr.length <= 0) {
                return iA;
            }
            int i = 0;
            int iA2 = 0;
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.d;
                if (i >= strArr2.length) {
                    return iA + iA2 + (i2 * 1);
                }
                String str = strArr2[i];
                if (str != null) {
                    i2++;
                    iA2 += C1363b.a(str);
                }
                i++;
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
                } else if (iR != 18) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    int iA = C1497g.a(c1336a, 18);
                    String[] strArr = this.d;
                    int length = strArr == null ? 0 : strArr.length;
                    int i = iA + length;
                    String[] strArr2 = new String[i];
                    if (length != 0) {
                        System.arraycopy(this.d, 0, strArr2, 0, length);
                    }
                    while (length < i - 1) {
                        strArr2[length] = c1336a.q();
                        c1336a.r();
                        length++;
                    }
                    strArr2[length] = c1336a.q();
                    this.d = strArr2;
                }
            }
        }
    }

    public C1675mq() {
        d();
    }

    public C1675mq d() {
        this.b = a.e();
        this.c = "";
        this.d = 0L;
        this.e = false;
        this.f = false;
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
        c1363b.b(2, this.c);
        c1363b.d(3, this.d);
        c1363b.b(4, this.e);
        c1363b.b(5, this.f);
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
        return iA + C1363b.a(2, this.c) + C1363b.a(3, this.d) + C1363b.a(4, this.e) + C1363b.a(5, this.f);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public C1675mq a(C1336a c1336a) throws IOException {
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
            } else if (iR == 18) {
                this.c = c1336a.q();
            } else if (iR == 24) {
                this.d = c1336a.i();
            } else if (iR == 32) {
                this.e = c1336a.d();
            } else if (iR != 40) {
                if (!C1497g.b(c1336a, iR)) {
                    return this;
                }
            } else {
                this.f = c1336a.d();
            }
        }
    }

    public static C1675mq a(byte[] bArr) throws C1417d {
        return (C1675mq) AbstractC1443e.a(new C1675mq(), bArr);
    }
}
