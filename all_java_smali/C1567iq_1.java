package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.iq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class C1567iq extends AbstractC1443e {
    public a[] b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.iq$a */
    public static final class a extends AbstractC1443e {
        private static volatile a[] b;
        public String c;
        public boolean d;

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
        public a a(C1336a c1336a) throws IOException {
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

    public C1567iq() {
        d();
    }

    public C1567iq d() {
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
    public C1567iq a(C1336a c1336a) throws IOException {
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

    public static C1567iq a(byte[] bArr) throws C1417d {
        return (C1567iq) AbstractC1443e.a(new C1567iq(), bArr);
    }
}
