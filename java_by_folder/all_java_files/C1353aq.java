package com.yandex.metrica.impl.ob;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.aq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class C1353aq extends AbstractC1443e {
    public e[] b;
    public d c;
    public a[] d;
    public c[] e;
    public String[] f;
    public f[] g;
    public String[] h;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.aq$a */
    public static final class a extends AbstractC1443e {
        private static volatile a[] b;
        public String c;
        public String d;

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

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.aq$b */
    public static final class b extends AbstractC1443e {
        public double b;
        public double c;
        public long d;
        public int e;
        public int f;
        public int g;
        public int h;
        public int i;
        public String j;

        public b() {
            d();
        }

        public b d() {
            this.b = 0.0d;
            this.c = 0.0d;
            this.d = 0L;
            this.e = 0;
            this.f = 0;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.j = "";
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c1363b.b(1, this.b);
            c1363b.b(2, this.c);
            long j = this.d;
            if (j != 0) {
                c1363b.f(3, j);
            }
            int i = this.e;
            if (i != 0) {
                c1363b.g(4, i);
            }
            int i2 = this.f;
            if (i2 != 0) {
                c1363b.g(5, i2);
            }
            int i3 = this.g;
            if (i3 != 0) {
                c1363b.g(6, i3);
            }
            int i4 = this.h;
            if (i4 != 0) {
                c1363b.d(7, i4);
            }
            int i5 = this.i;
            if (i5 != 0) {
                c1363b.d(8, i5);
            }
            if (!this.j.equals("")) {
                c1363b.b(9, this.j);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a() + C1363b.a(1, this.b) + C1363b.a(2, this.c);
            long j = this.d;
            if (j != 0) {
                iA += C1363b.c(3, j);
            }
            int i = this.e;
            if (i != 0) {
                iA += C1363b.c(4, i);
            }
            int i2 = this.f;
            if (i2 != 0) {
                iA += C1363b.c(5, i2);
            }
            int i3 = this.g;
            if (i3 != 0) {
                iA += C1363b.c(6, i3);
            }
            int i4 = this.h;
            if (i4 != 0) {
                iA += C1363b.a(7, i4);
            }
            int i5 = this.i;
            if (i5 != 0) {
                iA += C1363b.a(8, i5);
            }
            return !this.j.equals("") ? iA + C1363b.a(9, this.j) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public b a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 9) {
                    this.b = c1336a.f();
                } else if (iR == 17) {
                    this.c = c1336a.f();
                } else if (iR == 24) {
                    this.d = c1336a.t();
                } else if (iR == 32) {
                    this.e = c1336a.s();
                } else if (iR == 40) {
                    this.f = c1336a.s();
                } else if (iR == 48) {
                    this.g = c1336a.s();
                } else if (iR == 56) {
                    this.h = c1336a.h();
                } else if (iR == 64) {
                    int iH = c1336a.h();
                    if (iH == 0 || iH == 1 || iH == 2) {
                        this.i = iH;
                    }
                } else if (iR != 74) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    this.j = c1336a.q();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.aq$c */
    public static final class c extends AbstractC1443e {
        private static volatile c[] b;
        public String c;
        public String d;

        public c() {
            d();
        }

        public static c[] e() {
            if (b == null) {
                synchronized (C1390c.a) {
                    if (b == null) {
                        b = new c[0];
                    }
                }
            }
            return b;
        }

        public c d() {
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
        public c a(C1336a c1336a) throws IOException {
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

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.aq$d */
    public static final class d extends AbstractC1443e {
        public String b;
        public String c;
        public String d;
        public int e;
        public String f;
        public String g;
        public boolean h;
        public int i;
        public String j;
        public String k;
        public String l;
        public int m;
        public a[] n;
        public String o;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.aq$d$a */
        public static final class a extends AbstractC1443e {
            private static volatile a[] b;
            public String c;
            public long d;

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
                this.d = 0L;
                this.a = -1;
                return this;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            public void a(C1363b c1363b) throws IOException {
                c1363b.b(1, this.c);
                c1363b.f(2, this.d);
                super.a(c1363b);
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            protected int a() {
                return super.a() + C1363b.a(1, this.c) + C1363b.c(2, this.d);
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
                        this.d = c1336a.t();
                    }
                }
            }
        }

        public d() {
            d();
        }

        public d d() {
            this.b = "";
            this.c = "";
            this.d = "";
            this.e = 0;
            this.f = "";
            this.g = "";
            this.h = false;
            this.i = 0;
            this.j = "";
            this.k = "";
            this.l = "";
            this.m = 0;
            this.n = a.e();
            this.o = "";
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
            if (!this.d.equals("")) {
                c1363b.b(4, this.d);
            }
            int i = this.e;
            if (i != 0) {
                c1363b.g(5, i);
            }
            if (!this.f.equals("")) {
                c1363b.b(10, this.f);
            }
            if (!this.g.equals("")) {
                c1363b.b(15, this.g);
            }
            boolean z = this.h;
            if (z) {
                c1363b.b(17, z);
            }
            int i2 = this.i;
            if (i2 != 0) {
                c1363b.g(18, i2);
            }
            if (!this.j.equals("")) {
                c1363b.b(19, this.j);
            }
            if (!this.k.equals("")) {
                c1363b.b(20, this.k);
            }
            if (!this.l.equals("")) {
                c1363b.b(21, this.l);
            }
            int i3 = this.m;
            if (i3 != 0) {
                c1363b.g(22, i3);
            }
            a[] aVarArr = this.n;
            if (aVarArr != null && aVarArr.length > 0) {
                int i4 = 0;
                while (true) {
                    a[] aVarArr2 = this.n;
                    if (i4 >= aVarArr2.length) {
                        break;
                    }
                    a aVar = aVarArr2[i4];
                    if (aVar != null) {
                        c1363b.b(23, aVar);
                    }
                    i4++;
                }
            }
            if (!this.o.equals("")) {
                c1363b.b(24, this.o);
            }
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
            if (!this.d.equals("")) {
                iA += C1363b.a(4, this.d);
            }
            int i = this.e;
            if (i != 0) {
                iA += C1363b.c(5, i);
            }
            if (!this.f.equals("")) {
                iA += C1363b.a(10, this.f);
            }
            if (!this.g.equals("")) {
                iA += C1363b.a(15, this.g);
            }
            boolean z = this.h;
            if (z) {
                iA += C1363b.a(17, z);
            }
            int i2 = this.i;
            if (i2 != 0) {
                iA += C1363b.c(18, i2);
            }
            if (!this.j.equals("")) {
                iA += C1363b.a(19, this.j);
            }
            if (!this.k.equals("")) {
                iA += C1363b.a(20, this.k);
            }
            if (!this.l.equals("")) {
                iA += C1363b.a(21, this.l);
            }
            int i3 = this.m;
            if (i3 != 0) {
                iA += C1363b.c(22, i3);
            }
            a[] aVarArr = this.n;
            if (aVarArr != null && aVarArr.length > 0) {
                int i4 = 0;
                while (true) {
                    a[] aVarArr2 = this.n;
                    if (i4 >= aVarArr2.length) {
                        break;
                    }
                    a aVar = aVarArr2[i4];
                    if (aVar != null) {
                        iA += C1363b.a(23, aVar);
                    }
                    i4++;
                }
            }
            return !this.o.equals("") ? iA + C1363b.a(24, this.o) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public d a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                switch (iR) {
                    case 0:
                        return this;
                    case 10:
                        this.b = c1336a.q();
                        break;
                    case 18:
                        this.c = c1336a.q();
                        break;
                    case 34:
                        this.d = c1336a.q();
                        break;
                    case 40:
                        this.e = c1336a.s();
                        break;
                    case 82:
                        this.f = c1336a.q();
                        break;
                    case 122:
                        this.g = c1336a.q();
                        break;
                    case 136:
                        this.h = c1336a.d();
                        break;
                    case 144:
                        this.i = c1336a.s();
                        break;
                    case 154:
                        this.j = c1336a.q();
                        break;
                    case 162:
                        this.k = c1336a.q();
                        break;
                    case 170:
                        this.l = c1336a.q();
                        break;
                    case 176:
                        this.m = c1336a.s();
                        break;
                    case 186:
                        int iA = C1497g.a(c1336a, 186);
                        a[] aVarArr = this.n;
                        int length = aVarArr == null ? 0 : aVarArr.length;
                        int i = iA + length;
                        a[] aVarArr2 = new a[i];
                        if (length != 0) {
                            System.arraycopy(this.n, 0, aVarArr2, 0, length);
                        }
                        while (length < i - 1) {
                            aVarArr2[length] = new a();
                            c1336a.a(aVarArr2[length]);
                            c1336a.r();
                            length++;
                        }
                        aVarArr2[length] = new a();
                        c1336a.a(aVarArr2[length]);
                        this.n = aVarArr2;
                        break;
                    case 194:
                        this.o = c1336a.q();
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

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.aq$e */
    public static final class e extends AbstractC1443e {
        private static volatile e[] b;
        public long c;
        public b d;
        public a[] e;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.aq$e$a */
        public static final class a extends AbstractC1443e {
            private static volatile a[] b;
            public long c;
            public long d;
            public int e;
            public String f;
            public byte[] g;
            public b h;
            public b i;
            public String j;
            public C0187a k;
            public int l;
            public int m;
            public int n;
            public byte[] o;
            public int p;
            public long q;
            public long r;
            public int s;
            public int t;
            public int u;
            public int v;

            /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.aq$e$a$a, reason: collision with other inner class name */
            public static final class C0187a extends AbstractC1443e {
                public String b;
                public String c;
                public String d;

                public C0187a() {
                    d();
                }

                public C0187a d() {
                    this.b = "";
                    this.c = "";
                    this.d = "";
                    this.a = -1;
                    return this;
                }

                @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                public void a(C1363b c1363b) throws IOException {
                    c1363b.b(1, this.b);
                    if (!this.c.equals("")) {
                        c1363b.b(2, this.c);
                    }
                    if (!this.d.equals("")) {
                        c1363b.b(3, this.d);
                    }
                    super.a(c1363b);
                }

                @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                protected int a() {
                    int iA = super.a() + C1363b.a(1, this.b);
                    if (!this.c.equals("")) {
                        iA += C1363b.a(2, this.c);
                    }
                    return !this.d.equals("") ? iA + C1363b.a(3, this.d) : iA;
                }

                @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                public C0187a a(C1336a c1336a) throws IOException {
                    while (true) {
                        int iR = c1336a.r();
                        if (iR == 0) {
                            return this;
                        }
                        if (iR == 10) {
                            this.b = c1336a.q();
                        } else if (iR == 18) {
                            this.c = c1336a.q();
                        } else if (iR != 26) {
                            if (!C1497g.b(c1336a, iR)) {
                                return this;
                            }
                        } else {
                            this.d = c1336a.q();
                        }
                    }
                }
            }

            /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.aq$e$a$b */
            public static final class b extends AbstractC1443e {
                public Zp[] b;
                public C1380bq[] c;
                public int d;
                public String e;
                public C0188a f;

                /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.aq$e$a$b$a, reason: collision with other inner class name */
                public static final class C0188a extends AbstractC1443e {
                    public String b;
                    public int c;

                    public C0188a() {
                        d();
                    }

                    public C0188a d() {
                        this.b = "";
                        this.c = 0;
                        this.a = -1;
                        return this;
                    }

                    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                    public void a(C1363b c1363b) throws IOException {
                        c1363b.b(1, this.b);
                        int i = this.c;
                        if (i != 0) {
                            c1363b.d(2, i);
                        }
                        super.a(c1363b);
                    }

                    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                    protected int a() {
                        int iA = super.a() + C1363b.a(1, this.b);
                        int i = this.c;
                        return i != 0 ? iA + C1363b.a(2, i) : iA;
                    }

                    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                    public C0188a a(C1336a c1336a) throws IOException {
                        while (true) {
                            int iR = c1336a.r();
                            if (iR == 0) {
                                return this;
                            }
                            if (iR == 10) {
                                this.b = c1336a.q();
                            } else if (iR != 16) {
                                if (!C1497g.b(c1336a, iR)) {
                                    return this;
                                }
                            } else {
                                int iH = c1336a.h();
                                if (iH == 0 || iH == 1 || iH == 2) {
                                    this.c = iH;
                                }
                            }
                        }
                    }
                }

                public b() {
                    d();
                }

                public b d() {
                    this.b = Zp.e();
                    this.c = C1380bq.e();
                    this.d = 2;
                    this.e = "";
                    this.f = null;
                    this.a = -1;
                    return this;
                }

                @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                public void a(C1363b c1363b) throws IOException {
                    Zp[] zpArr = this.b;
                    int i = 0;
                    if (zpArr != null && zpArr.length > 0) {
                        int i2 = 0;
                        while (true) {
                            Zp[] zpArr2 = this.b;
                            if (i2 >= zpArr2.length) {
                                break;
                            }
                            Zp zp = zpArr2[i2];
                            if (zp != null) {
                                c1363b.b(1, zp);
                            }
                            i2++;
                        }
                    }
                    C1380bq[] c1380bqArr = this.c;
                    if (c1380bqArr != null && c1380bqArr.length > 0) {
                        while (true) {
                            C1380bq[] c1380bqArr2 = this.c;
                            if (i >= c1380bqArr2.length) {
                                break;
                            }
                            C1380bq c1380bq = c1380bqArr2[i];
                            if (c1380bq != null) {
                                c1363b.b(2, c1380bq);
                            }
                            i++;
                        }
                    }
                    int i3 = this.d;
                    if (i3 != 2) {
                        c1363b.d(3, i3);
                    }
                    if (!this.e.equals("")) {
                        c1363b.b(4, this.e);
                    }
                    C0188a c0188a = this.f;
                    if (c0188a != null) {
                        c1363b.b(5, c0188a);
                    }
                    super.a(c1363b);
                }

                @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                protected int a() {
                    int iA = super.a();
                    Zp[] zpArr = this.b;
                    int i = 0;
                    if (zpArr != null && zpArr.length > 0) {
                        int i2 = 0;
                        while (true) {
                            Zp[] zpArr2 = this.b;
                            if (i2 >= zpArr2.length) {
                                break;
                            }
                            Zp zp = zpArr2[i2];
                            if (zp != null) {
                                iA += C1363b.a(1, zp);
                            }
                            i2++;
                        }
                    }
                    C1380bq[] c1380bqArr = this.c;
                    if (c1380bqArr != null && c1380bqArr.length > 0) {
                        while (true) {
                            C1380bq[] c1380bqArr2 = this.c;
                            if (i >= c1380bqArr2.length) {
                                break;
                            }
                            C1380bq c1380bq = c1380bqArr2[i];
                            if (c1380bq != null) {
                                iA += C1363b.a(2, c1380bq);
                            }
                            i++;
                        }
                    }
                    int i3 = this.d;
                    if (i3 != 2) {
                        iA += C1363b.a(3, i3);
                    }
                    if (!this.e.equals("")) {
                        iA += C1363b.a(4, this.e);
                    }
                    C0188a c0188a = this.f;
                    return c0188a != null ? iA + C1363b.a(5, c0188a) : iA;
                }

                @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                public b a(C1336a c1336a) throws IOException {
                    while (true) {
                        int iR = c1336a.r();
                        if (iR == 0) {
                            return this;
                        }
                        if (iR == 10) {
                            int iA = C1497g.a(c1336a, 10);
                            Zp[] zpArr = this.b;
                            int length = zpArr == null ? 0 : zpArr.length;
                            int i = iA + length;
                            Zp[] zpArr2 = new Zp[i];
                            if (length != 0) {
                                System.arraycopy(this.b, 0, zpArr2, 0, length);
                            }
                            while (length < i - 1) {
                                zpArr2[length] = new Zp();
                                c1336a.a(zpArr2[length]);
                                c1336a.r();
                                length++;
                            }
                            zpArr2[length] = new Zp();
                            c1336a.a(zpArr2[length]);
                            this.b = zpArr2;
                        } else if (iR == 18) {
                            int iA2 = C1497g.a(c1336a, 18);
                            C1380bq[] c1380bqArr = this.c;
                            int length2 = c1380bqArr == null ? 0 : c1380bqArr.length;
                            int i2 = iA2 + length2;
                            C1380bq[] c1380bqArr2 = new C1380bq[i2];
                            if (length2 != 0) {
                                System.arraycopy(this.c, 0, c1380bqArr2, 0, length2);
                            }
                            while (length2 < i2 - 1) {
                                c1380bqArr2[length2] = new C1380bq();
                                c1336a.a(c1380bqArr2[length2]);
                                c1336a.r();
                                length2++;
                            }
                            c1380bqArr2[length2] = new C1380bq();
                            c1336a.a(c1380bqArr2[length2]);
                            this.c = c1380bqArr2;
                        } else if (iR == 24) {
                            int iH = c1336a.h();
                            switch (iH) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                    this.d = iH;
                                    break;
                            }
                        } else if (iR == 34) {
                            this.e = c1336a.q();
                        } else if (iR != 42) {
                            if (!C1497g.b(c1336a, iR)) {
                                return this;
                            }
                        } else {
                            if (this.f == null) {
                                this.f = new C0188a();
                            }
                            c1336a.a(this.f);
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
                this.c = 0L;
                this.d = 0L;
                this.e = 0;
                this.f = "";
                byte[] bArr = C1497g.h;
                this.g = bArr;
                this.h = null;
                this.i = null;
                this.j = "";
                this.k = null;
                this.l = 0;
                this.m = 0;
                this.n = -1;
                this.o = bArr;
                this.p = -1;
                this.q = 0L;
                this.r = 0L;
                this.s = 0;
                this.t = 0;
                this.u = -1;
                this.v = 0;
                this.a = -1;
                return this;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            public void a(C1363b c1363b) throws IOException {
                c1363b.f(1, this.c);
                c1363b.f(2, this.d);
                c1363b.g(3, this.e);
                if (!this.f.equals("")) {
                    c1363b.b(4, this.f);
                }
                if (!Arrays.equals(this.g, C1497g.h)) {
                    c1363b.b(5, this.g);
                }
                b bVar = this.h;
                if (bVar != null) {
                    c1363b.b(6, bVar);
                }
                b bVar2 = this.i;
                if (bVar2 != null) {
                    c1363b.b(7, bVar2);
                }
                if (!this.j.equals("")) {
                    c1363b.b(8, this.j);
                }
                C0187a c0187a = this.k;
                if (c0187a != null) {
                    c1363b.b(9, c0187a);
                }
                int i = this.l;
                if (i != 0) {
                    c1363b.g(10, i);
                }
                int i2 = this.m;
                if (i2 != 0) {
                    c1363b.d(12, i2);
                }
                int i3 = this.n;
                if (i3 != -1) {
                    c1363b.d(13, i3);
                }
                if (!Arrays.equals(this.o, C1497g.h)) {
                    c1363b.b(14, this.o);
                }
                int i4 = this.p;
                if (i4 != -1) {
                    c1363b.d(15, i4);
                }
                long j = this.q;
                if (j != 0) {
                    c1363b.f(16, j);
                }
                long j2 = this.r;
                if (j2 != 0) {
                    c1363b.f(17, j2);
                }
                int i5 = this.s;
                if (i5 != 0) {
                    c1363b.d(18, i5);
                }
                int i6 = this.t;
                if (i6 != 0) {
                    c1363b.d(19, i6);
                }
                int i7 = this.u;
                if (i7 != -1) {
                    c1363b.d(20, i7);
                }
                int i8 = this.v;
                if (i8 != 0) {
                    c1363b.d(21, i8);
                }
                super.a(c1363b);
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            protected int a() {
                int iA = super.a() + C1363b.c(1, this.c) + C1363b.c(2, this.d) + C1363b.c(3, this.e);
                if (!this.f.equals("")) {
                    iA += C1363b.a(4, this.f);
                }
                if (!Arrays.equals(this.g, C1497g.h)) {
                    iA += C1363b.a(5, this.g);
                }
                b bVar = this.h;
                if (bVar != null) {
                    iA += C1363b.a(6, bVar);
                }
                b bVar2 = this.i;
                if (bVar2 != null) {
                    iA += C1363b.a(7, bVar2);
                }
                if (!this.j.equals("")) {
                    iA += C1363b.a(8, this.j);
                }
                C0187a c0187a = this.k;
                if (c0187a != null) {
                    iA += C1363b.a(9, c0187a);
                }
                int i = this.l;
                if (i != 0) {
                    iA += C1363b.c(10, i);
                }
                int i2 = this.m;
                if (i2 != 0) {
                    iA += C1363b.a(12, i2);
                }
                int i3 = this.n;
                if (i3 != -1) {
                    iA += C1363b.a(13, i3);
                }
                if (!Arrays.equals(this.o, C1497g.h)) {
                    iA += C1363b.a(14, this.o);
                }
                int i4 = this.p;
                if (i4 != -1) {
                    iA += C1363b.a(15, i4);
                }
                long j = this.q;
                if (j != 0) {
                    iA += C1363b.c(16, j);
                }
                long j2 = this.r;
                if (j2 != 0) {
                    iA += C1363b.c(17, j2);
                }
                int i5 = this.s;
                if (i5 != 0) {
                    iA += C1363b.a(18, i5);
                }
                int i6 = this.t;
                if (i6 != 0) {
                    iA += C1363b.a(19, i6);
                }
                int i7 = this.u;
                if (i7 != -1) {
                    iA += C1363b.a(20, i7);
                }
                int i8 = this.v;
                return i8 != 0 ? iA + C1363b.a(21, i8) : iA;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            public a a(C1336a c1336a) throws IOException {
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
                            this.e = c1336a.s();
                            break;
                        case 34:
                            this.f = c1336a.q();
                            break;
                        case 42:
                            this.g = c1336a.e();
                            break;
                        case 50:
                            if (this.h == null) {
                                this.h = new b();
                            }
                            c1336a.a(this.h);
                            break;
                        case 58:
                            if (this.i == null) {
                                this.i = new b();
                            }
                            c1336a.a(this.i);
                            break;
                        case 66:
                            this.j = c1336a.q();
                            break;
                        case 74:
                            if (this.k == null) {
                                this.k = new C0187a();
                            }
                            c1336a.a(this.k);
                            break;
                        case 80:
                            this.l = c1336a.s();
                            break;
                        case 96:
                            int iH = c1336a.h();
                            if (iH == 0 || iH == 1 || iH == 2) {
                                this.m = iH;
                            }
                            break;
                        case 104:
                            int iH2 = c1336a.h();
                            if (iH2 == -1 || iH2 == 0 || iH2 == 1) {
                                this.n = iH2;
                            }
                            break;
                        case 114:
                            this.o = c1336a.e();
                            break;
                        case 120:
                            int iH3 = c1336a.h();
                            if (iH3 == -1 || iH3 == 0 || iH3 == 1) {
                                this.p = iH3;
                            }
                            break;
                        case 128:
                            this.q = c1336a.t();
                            break;
                        case 136:
                            this.r = c1336a.t();
                            break;
                        case 144:
                            int iH4 = c1336a.h();
                            if (iH4 == 0 || iH4 == 1 || iH4 == 2 || iH4 == 3 || iH4 == 4) {
                                this.s = iH4;
                            }
                            break;
                        case 152:
                            int iH5 = c1336a.h();
                            if (iH5 == 0 || iH5 == 1 || iH5 == 2 || iH5 == 3) {
                                this.t = iH5;
                            }
                            break;
                        case 160:
                            int iH6 = c1336a.h();
                            if (iH6 == -1 || iH6 == 0 || iH6 == 1) {
                                this.u = iH6;
                            }
                            break;
                        case 168:
                            int iH7 = c1336a.h();
                            if (iH7 == 0 || iH7 == 1 || iH7 == 2 || iH7 == 3) {
                                this.v = iH7;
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

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.aq$e$b */
        public static final class b extends AbstractC1443e {
            public g b;
            public String c;
            public int d;

            public b() {
                d();
            }

            public b d() {
                this.b = null;
                this.c = "";
                this.d = 0;
                this.a = -1;
                return this;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            public void a(C1363b c1363b) throws IOException {
                g gVar = this.b;
                if (gVar != null) {
                    c1363b.b(1, gVar);
                }
                c1363b.b(2, this.c);
                int i = this.d;
                if (i != 0) {
                    c1363b.d(5, i);
                }
                super.a(c1363b);
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            protected int a() {
                int iA = super.a();
                g gVar = this.b;
                if (gVar != null) {
                    iA += C1363b.a(1, gVar);
                }
                int iA2 = iA + C1363b.a(2, this.c);
                int i = this.d;
                return i != 0 ? iA2 + C1363b.a(5, i) : iA2;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            public b a(C1336a c1336a) throws IOException {
                while (true) {
                    int iR = c1336a.r();
                    if (iR == 0) {
                        return this;
                    }
                    if (iR == 10) {
                        if (this.b == null) {
                            this.b = new g();
                        }
                        c1336a.a(this.b);
                    } else if (iR == 18) {
                        this.c = c1336a.q();
                    } else if (iR != 40) {
                        if (!C1497g.b(c1336a, iR)) {
                            return this;
                        }
                    } else {
                        int iH = c1336a.h();
                        if (iH == 0 || iH == 1 || iH == 2) {
                            this.d = iH;
                        }
                    }
                }
            }
        }

        public e() {
            d();
        }

        public static e[] e() {
            if (b == null) {
                synchronized (C1390c.a) {
                    if (b == null) {
                        b = new e[0];
                    }
                }
            }
            return b;
        }

        public e d() {
            this.c = 0L;
            this.d = null;
            this.e = a.e();
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c1363b.f(1, this.c);
            b bVar = this.d;
            if (bVar != null) {
                c1363b.b(2, bVar);
            }
            a[] aVarArr = this.e;
            if (aVarArr != null && aVarArr.length > 0) {
                int i = 0;
                while (true) {
                    a[] aVarArr2 = this.e;
                    if (i >= aVarArr2.length) {
                        break;
                    }
                    a aVar = aVarArr2[i];
                    if (aVar != null) {
                        c1363b.b(3, aVar);
                    }
                    i++;
                }
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a() + C1363b.c(1, this.c);
            b bVar = this.d;
            if (bVar != null) {
                iA += C1363b.a(2, bVar);
            }
            a[] aVarArr = this.e;
            if (aVarArr != null && aVarArr.length > 0) {
                int i = 0;
                while (true) {
                    a[] aVarArr2 = this.e;
                    if (i >= aVarArr2.length) {
                        break;
                    }
                    a aVar = aVarArr2[i];
                    if (aVar != null) {
                        iA += C1363b.a(3, aVar);
                    }
                    i++;
                }
            }
            return iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public e a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 8) {
                    this.c = c1336a.t();
                } else if (iR == 18) {
                    if (this.d == null) {
                        this.d = new b();
                    }
                    c1336a.a(this.d);
                } else if (iR != 26) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    int iA = C1497g.a(c1336a, 26);
                    a[] aVarArr = this.e;
                    int length = aVarArr == null ? 0 : aVarArr.length;
                    int i = iA + length;
                    a[] aVarArr2 = new a[i];
                    if (length != 0) {
                        System.arraycopy(this.e, 0, aVarArr2, 0, length);
                    }
                    while (length < i - 1) {
                        aVarArr2[length] = new a();
                        c1336a.a(aVarArr2[length]);
                        c1336a.r();
                        length++;
                    }
                    aVarArr2[length] = new a();
                    c1336a.a(aVarArr2[length]);
                    this.e = aVarArr2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.aq$f */
    public static final class f extends AbstractC1443e {
        private static volatile f[] b;
        public int c;
        public int d;
        public String e;
        public boolean f;
        public String g;

        public f() {
            d();
        }

        public static f[] e() {
            if (b == null) {
                synchronized (C1390c.a) {
                    if (b == null) {
                        b = new f[0];
                    }
                }
            }
            return b;
        }

        public f d() {
            this.c = 0;
            this.d = 0;
            this.e = "";
            this.f = false;
            this.g = "";
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            int i = this.c;
            if (i != 0) {
                c1363b.g(1, i);
            }
            int i2 = this.d;
            if (i2 != 0) {
                c1363b.g(2, i2);
            }
            if (!this.e.equals("")) {
                c1363b.b(3, this.e);
            }
            boolean z = this.f;
            if (z) {
                c1363b.b(4, z);
            }
            if (!this.g.equals("")) {
                c1363b.b(5, this.g);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            int i = this.c;
            if (i != 0) {
                iA += C1363b.c(1, i);
            }
            int i2 = this.d;
            if (i2 != 0) {
                iA += C1363b.c(2, i2);
            }
            if (!this.e.equals("")) {
                iA += C1363b.a(3, this.e);
            }
            boolean z = this.f;
            if (z) {
                iA += C1363b.a(4, z);
            }
            return !this.g.equals("") ? iA + C1363b.a(5, this.g) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public f a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 8) {
                    this.c = c1336a.s();
                } else if (iR == 16) {
                    this.d = c1336a.s();
                } else if (iR == 26) {
                    this.e = c1336a.q();
                } else if (iR == 32) {
                    this.f = c1336a.d();
                } else if (iR != 42) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    this.g = c1336a.q();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.aq$g */
    public static final class g extends AbstractC1443e {
        public long b;
        public int c;
        public long d;
        public boolean e;

        public g() {
            d();
        }

        public g d() {
            this.b = 0L;
            this.c = 0;
            this.d = 0L;
            this.e = false;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c1363b.f(1, this.b);
            c1363b.e(2, this.c);
            long j = this.d;
            if (j != 0) {
                c1363b.d(3, j);
            }
            boolean z = this.e;
            if (z) {
                c1363b.b(4, z);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a() + C1363b.c(1, this.b) + C1363b.b(2, this.c);
            long j = this.d;
            if (j != 0) {
                iA += C1363b.a(3, j);
            }
            boolean z = this.e;
            return z ? iA + C1363b.a(4, z) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public g a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 8) {
                    this.b = c1336a.t();
                } else if (iR == 16) {
                    this.c = c1336a.o();
                } else if (iR == 24) {
                    this.d = c1336a.i();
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

    public C1353aq() {
        d();
    }

    public C1353aq d() {
        this.b = e.e();
        this.c = null;
        this.d = a.e();
        this.e = c.e();
        this.f = C1497g.f;
        this.g = f.e();
        this.h = C1497g.f;
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public void a(C1363b c1363b) throws IOException {
        e[] eVarArr = this.b;
        int i = 0;
        if (eVarArr != null && eVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                e[] eVarArr2 = this.b;
                if (i2 >= eVarArr2.length) {
                    break;
                }
                e eVar = eVarArr2[i2];
                if (eVar != null) {
                    c1363b.b(3, eVar);
                }
                i2++;
            }
        }
        d dVar = this.c;
        if (dVar != null) {
            c1363b.b(4, dVar);
        }
        a[] aVarArr = this.d;
        if (aVarArr != null && aVarArr.length > 0) {
            int i3 = 0;
            while (true) {
                a[] aVarArr2 = this.d;
                if (i3 >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i3];
                if (aVar != null) {
                    c1363b.b(7, aVar);
                }
                i3++;
            }
        }
        c[] cVarArr = this.e;
        if (cVarArr != null && cVarArr.length > 0) {
            int i4 = 0;
            while (true) {
                c[] cVarArr2 = this.e;
                if (i4 >= cVarArr2.length) {
                    break;
                }
                c cVar = cVarArr2[i4];
                if (cVar != null) {
                    c1363b.b(8, cVar);
                }
                i4++;
            }
        }
        String[] strArr = this.f;
        if (strArr != null && strArr.length > 0) {
            int i5 = 0;
            while (true) {
                String[] strArr2 = this.f;
                if (i5 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i5];
                if (str != null) {
                    c1363b.b(9, str);
                }
                i5++;
            }
        }
        f[] fVarArr = this.g;
        if (fVarArr != null && fVarArr.length > 0) {
            int i6 = 0;
            while (true) {
                f[] fVarArr2 = this.g;
                if (i6 >= fVarArr2.length) {
                    break;
                }
                f fVar = fVarArr2[i6];
                if (fVar != null) {
                    c1363b.b(10, fVar);
                }
                i6++;
            }
        }
        String[] strArr3 = this.h;
        if (strArr3 != null && strArr3.length > 0) {
            while (true) {
                String[] strArr4 = this.h;
                if (i >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i];
                if (str2 != null) {
                    c1363b.b(11, str2);
                }
                i++;
            }
        }
        super.a(c1363b);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    protected int a() {
        int iA = super.a();
        e[] eVarArr = this.b;
        int i = 0;
        if (eVarArr != null && eVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                e[] eVarArr2 = this.b;
                if (i2 >= eVarArr2.length) {
                    break;
                }
                e eVar = eVarArr2[i2];
                if (eVar != null) {
                    iA += C1363b.a(3, eVar);
                }
                i2++;
            }
        }
        d dVar = this.c;
        if (dVar != null) {
            iA += C1363b.a(4, dVar);
        }
        a[] aVarArr = this.d;
        if (aVarArr != null && aVarArr.length > 0) {
            int i3 = 0;
            while (true) {
                a[] aVarArr2 = this.d;
                if (i3 >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i3];
                if (aVar != null) {
                    iA += C1363b.a(7, aVar);
                }
                i3++;
            }
        }
        c[] cVarArr = this.e;
        if (cVarArr != null && cVarArr.length > 0) {
            int i4 = 0;
            while (true) {
                c[] cVarArr2 = this.e;
                if (i4 >= cVarArr2.length) {
                    break;
                }
                c cVar = cVarArr2[i4];
                if (cVar != null) {
                    iA += C1363b.a(8, cVar);
                }
                i4++;
            }
        }
        String[] strArr = this.f;
        if (strArr != null && strArr.length > 0) {
            int i5 = 0;
            int iA2 = 0;
            int i6 = 0;
            while (true) {
                String[] strArr2 = this.f;
                if (i5 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i5];
                if (str != null) {
                    i6++;
                    iA2 += C1363b.a(str);
                }
                i5++;
            }
            iA = iA + iA2 + (i6 * 1);
        }
        f[] fVarArr = this.g;
        if (fVarArr != null && fVarArr.length > 0) {
            int i7 = 0;
            while (true) {
                f[] fVarArr2 = this.g;
                if (i7 >= fVarArr2.length) {
                    break;
                }
                f fVar = fVarArr2[i7];
                if (fVar != null) {
                    iA += C1363b.a(10, fVar);
                }
                i7++;
            }
        }
        String[] strArr3 = this.h;
        if (strArr3 == null || strArr3.length <= 0) {
            return iA;
        }
        int iA3 = 0;
        int i8 = 0;
        while (true) {
            String[] strArr4 = this.h;
            if (i >= strArr4.length) {
                return iA + iA3 + (i8 * 1);
            }
            String str2 = strArr4[i];
            if (str2 != null) {
                i8++;
                iA3 += C1363b.a(str2);
            }
            i++;
        }
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public C1353aq a(C1336a c1336a) throws IOException {
        while (true) {
            int iR = c1336a.r();
            if (iR == 0) {
                return this;
            }
            if (iR == 26) {
                int iA = C1497g.a(c1336a, 26);
                e[] eVarArr = this.b;
                int length = eVarArr == null ? 0 : eVarArr.length;
                int i = iA + length;
                e[] eVarArr2 = new e[i];
                if (length != 0) {
                    System.arraycopy(this.b, 0, eVarArr2, 0, length);
                }
                while (length < i - 1) {
                    eVarArr2[length] = new e();
                    c1336a.a(eVarArr2[length]);
                    c1336a.r();
                    length++;
                }
                eVarArr2[length] = new e();
                c1336a.a(eVarArr2[length]);
                this.b = eVarArr2;
            } else if (iR == 34) {
                if (this.c == null) {
                    this.c = new d();
                }
                c1336a.a(this.c);
            } else if (iR == 58) {
                int iA2 = C1497g.a(c1336a, 58);
                a[] aVarArr = this.d;
                int length2 = aVarArr == null ? 0 : aVarArr.length;
                int i2 = iA2 + length2;
                a[] aVarArr2 = new a[i2];
                if (length2 != 0) {
                    System.arraycopy(this.d, 0, aVarArr2, 0, length2);
                }
                while (length2 < i2 - 1) {
                    aVarArr2[length2] = new a();
                    c1336a.a(aVarArr2[length2]);
                    c1336a.r();
                    length2++;
                }
                aVarArr2[length2] = new a();
                c1336a.a(aVarArr2[length2]);
                this.d = aVarArr2;
            } else if (iR == 66) {
                int iA3 = C1497g.a(c1336a, 66);
                c[] cVarArr = this.e;
                int length3 = cVarArr == null ? 0 : cVarArr.length;
                int i3 = iA3 + length3;
                c[] cVarArr2 = new c[i3];
                if (length3 != 0) {
                    System.arraycopy(this.e, 0, cVarArr2, 0, length3);
                }
                while (length3 < i3 - 1) {
                    cVarArr2[length3] = new c();
                    c1336a.a(cVarArr2[length3]);
                    c1336a.r();
                    length3++;
                }
                cVarArr2[length3] = new c();
                c1336a.a(cVarArr2[length3]);
                this.e = cVarArr2;
            } else if (iR == 74) {
                int iA4 = C1497g.a(c1336a, 74);
                String[] strArr = this.f;
                int length4 = strArr == null ? 0 : strArr.length;
                int i4 = iA4 + length4;
                String[] strArr2 = new String[i4];
                if (length4 != 0) {
                    System.arraycopy(this.f, 0, strArr2, 0, length4);
                }
                while (length4 < i4 - 1) {
                    strArr2[length4] = c1336a.q();
                    c1336a.r();
                    length4++;
                }
                strArr2[length4] = c1336a.q();
                this.f = strArr2;
            } else if (iR == 82) {
                int iA5 = C1497g.a(c1336a, 82);
                f[] fVarArr = this.g;
                int length5 = fVarArr == null ? 0 : fVarArr.length;
                int i5 = iA5 + length5;
                f[] fVarArr2 = new f[i5];
                if (length5 != 0) {
                    System.arraycopy(this.g, 0, fVarArr2, 0, length5);
                }
                while (length5 < i5 - 1) {
                    fVarArr2[length5] = new f();
                    c1336a.a(fVarArr2[length5]);
                    c1336a.r();
                    length5++;
                }
                fVarArr2[length5] = new f();
                c1336a.a(fVarArr2[length5]);
                this.g = fVarArr2;
            } else if (iR != 90) {
                if (!C1497g.b(c1336a, iR)) {
                    return this;
                }
            } else {
                int iA6 = C1497g.a(c1336a, 90);
                String[] strArr3 = this.h;
                int length6 = strArr3 == null ? 0 : strArr3.length;
                int i6 = iA6 + length6;
                String[] strArr4 = new String[i6];
                if (length6 != 0) {
                    System.arraycopy(this.h, 0, strArr4, 0, length6);
                }
                while (length6 < i6 - 1) {
                    strArr4[length6] = c1336a.q();
                    c1336a.r();
                    length6++;
                }
                strArr4[length6] = c1336a.q();
                this.h = strArr4;
            }
        }
    }
}
