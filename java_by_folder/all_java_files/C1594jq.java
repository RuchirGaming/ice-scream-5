package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class C1594jq extends AbstractC1443e {
    public a b;
    public b[] c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jq$a */
    public static final class a extends AbstractC1443e {
        public String b;
        public String c;
        public boolean d;
        public boolean e;
        public int f;

        public a() {
            d();
        }

        public a d() {
            this.b = "";
            this.c = "";
            this.d = false;
            this.e = false;
            this.f = 0;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            if (!this.b.equals("")) {
                c1363b.b(1, this.b);
            }
            if (!this.c.equals("")) {
                c1363b.b(2, this.c);
            }
            boolean z = this.d;
            if (z) {
                c1363b.b(3, z);
            }
            boolean z2 = this.e;
            if (z2) {
                c1363b.b(4, z2);
            }
            c1363b.d(5, this.f);
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            if (!this.b.equals("")) {
                iA += C1363b.a(1, this.b);
            }
            if (!this.c.equals("")) {
                iA += C1363b.a(2, this.c);
            }
            boolean z = this.d;
            if (z) {
                iA += C1363b.a(3, z);
            }
            boolean z2 = this.e;
            if (z2) {
                iA += C1363b.a(4, z2);
            }
            return iA + C1363b.a(5, this.f);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public a a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 10) {
                    this.b = c1336a.q();
                } else if (iR == 18) {
                    this.c = c1336a.q();
                } else if (iR == 24) {
                    this.d = c1336a.d();
                } else if (iR == 32) {
                    this.e = c1336a.d();
                } else if (iR != 40) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    int iH = c1336a.h();
                    if (iH == 0 || iH == 1 || iH == 2 || iH == 3) {
                        this.f = iH;
                    }
                }
            }
        }

        public static a a(byte[] bArr) throws C1417d {
            return (a) AbstractC1443e.a(new a(), bArr);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jq$b */
    public static final class b extends AbstractC1443e {
        private static volatile b[] b;
        public String c;
        public String d;
        public int e;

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
            this.d = "";
            this.e = 0;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            if (!this.c.equals("")) {
                c1363b.b(1, this.c);
            }
            if (!this.d.equals("")) {
                c1363b.b(2, this.d);
            }
            c1363b.d(3, this.e);
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            if (!this.c.equals("")) {
                iA += C1363b.a(1, this.c);
            }
            if (!this.d.equals("")) {
                iA += C1363b.a(2, this.d);
            }
            return iA + C1363b.a(3, this.e);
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
                } else if (iR == 18) {
                    this.d = c1336a.q();
                } else if (iR != 24) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    int iH = c1336a.h();
                    if (iH == 0 || iH == 1 || iH == 2 || iH == 3) {
                        this.e = iH;
                    }
                }
            }
        }
    }

    public C1594jq() {
        d();
    }

    public C1594jq d() {
        this.b = null;
        this.c = b.e();
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public void a(C1363b c1363b) throws IOException {
        a aVar = this.b;
        if (aVar != null) {
            c1363b.b(1, aVar);
        }
        b[] bVarArr = this.c;
        if (bVarArr != null && bVarArr.length > 0) {
            int i = 0;
            while (true) {
                b[] bVarArr2 = this.c;
                if (i >= bVarArr2.length) {
                    break;
                }
                b bVar = bVarArr2[i];
                if (bVar != null) {
                    c1363b.b(2, bVar);
                }
                i++;
            }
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
        b[] bVarArr = this.c;
        if (bVarArr != null && bVarArr.length > 0) {
            int i = 0;
            while (true) {
                b[] bVarArr2 = this.c;
                if (i >= bVarArr2.length) {
                    break;
                }
                b bVar = bVarArr2[i];
                if (bVar != null) {
                    iA += C1363b.a(2, bVar);
                }
                i++;
            }
        }
        return iA;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public C1594jq a(C1336a c1336a) throws IOException {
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
            } else if (iR != 18) {
                if (!C1497g.b(c1336a, iR)) {
                    return this;
                }
            } else {
                int iA = C1497g.a(c1336a, 18);
                b[] bVarArr = this.c;
                int length = bVarArr == null ? 0 : bVarArr.length;
                int i = iA + length;
                b[] bVarArr2 = new b[i];
                if (length != 0) {
                    System.arraycopy(this.c, 0, bVarArr2, 0, length);
                }
                while (length < i - 1) {
                    bVarArr2[length] = new b();
                    c1336a.a(bVarArr2[length]);
                    c1336a.r();
                    length++;
                }
                bVarArr2[length] = new b();
                c1336a.a(bVarArr2[length]);
                this.c = bVarArr2;
            }
        }
    }

    public static C1594jq a(byte[] bArr) throws C1417d {
        return (C1594jq) AbstractC1443e.a(new C1594jq(), bArr);
    }
}
