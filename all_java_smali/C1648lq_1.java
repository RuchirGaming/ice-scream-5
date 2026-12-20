package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class C1648lq extends AbstractC1443e {
    public a b;
    public boolean c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lq$a */
    public static final class a extends AbstractC1443e {
        public C0191a[] b;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lq$a$a, reason: collision with other inner class name */
        public static final class C0191a extends AbstractC1443e {
            private static volatile C0191a[] b;
            public String c;
            public String d;

            public C0191a() {
                d();
            }

            public static C0191a[] e() {
                if (b == null) {
                    synchronized (C1390c.a) {
                        if (b == null) {
                            b = new C0191a[0];
                        }
                    }
                }
                return b;
            }

            public C0191a d() {
                this.c = "";
                this.d = "";
                this.a = -1;
                return this;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            public void a(C1363b c1363b) throws IOException {
                c1363b.b(1, this.c);
                if (!this.d.equals("")) {
                    c1363b.b(2, this.d);
                }
                super.a(c1363b);
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            protected int a() {
                int iA = super.a() + C1363b.a(1, this.c);
                return !this.d.equals("") ? iA + C1363b.a(2, this.d) : iA;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            public C0191a a(C1336a c1336a) throws IOException {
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

        public a d() {
            this.b = C0191a.e();
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            C0191a[] c0191aArr = this.b;
            if (c0191aArr != null && c0191aArr.length > 0) {
                int i = 0;
                while (true) {
                    C0191a[] c0191aArr2 = this.b;
                    if (i >= c0191aArr2.length) {
                        break;
                    }
                    C0191a c0191a = c0191aArr2[i];
                    if (c0191a != null) {
                        c1363b.b(1, c0191a);
                    }
                    i++;
                }
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            C0191a[] c0191aArr = this.b;
            if (c0191aArr != null && c0191aArr.length > 0) {
                int i = 0;
                while (true) {
                    C0191a[] c0191aArr2 = this.b;
                    if (i >= c0191aArr2.length) {
                        break;
                    }
                    C0191a c0191a = c0191aArr2[i];
                    if (c0191a != null) {
                        iA += C1363b.a(1, c0191a);
                    }
                    i++;
                }
            }
            return iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public a a(C1336a c1336a) throws IOException {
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
                    C0191a[] c0191aArr = this.b;
                    int length = c0191aArr == null ? 0 : c0191aArr.length;
                    int i = iA + length;
                    C0191a[] c0191aArr2 = new C0191a[i];
                    if (length != 0) {
                        System.arraycopy(this.b, 0, c0191aArr2, 0, length);
                    }
                    while (length < i - 1) {
                        c0191aArr2[length] = new C0191a();
                        c1336a.a(c0191aArr2[length]);
                        c1336a.r();
                        length++;
                    }
                    c0191aArr2[length] = new C0191a();
                    c1336a.a(c0191aArr2[length]);
                    this.b = c0191aArr2;
                }
            }
        }
    }

    public C1648lq() {
        d();
    }

    public C1648lq d() {
        this.b = null;
        this.c = false;
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public void a(C1363b c1363b) throws IOException {
        a aVar = this.b;
        if (aVar != null) {
            c1363b.b(1, aVar);
        }
        boolean z = this.c;
        if (z) {
            c1363b.b(2, z);
        }
        super.a(c1363b);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    protected int a() {
        int iA = super.a();
        a aVar = this.b;
        if (aVar != null) {
            iA += C1363b.a(1, aVar);
        }
        boolean z = this.c;
        return z ? iA + C1363b.a(2, z) : iA;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public C1648lq a(C1336a c1336a) throws IOException {
        while (true) {
            int iR = c1336a.r();
            if (iR == 0) {
                return this;
            }
            if (iR == 10) {
                if (this.b == null) {
                    this.b = new a();
                }
                c1336a.a(this.b);
            } else if (iR != 16) {
                if (!C1497g.b(c1336a, iR)) {
                    return this;
                }
            } else {
                this.c = c1336a.d();
            }
        }
    }

    public static C1648lq a(byte[] bArr) throws C1417d {
        return (C1648lq) AbstractC1443e.a(new C1648lq(), bArr);
    }
}
