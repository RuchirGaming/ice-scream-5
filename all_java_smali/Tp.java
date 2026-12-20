package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Tp extends AbstractC1443e {
    public Wp b;
    public Qp c;
    public String d;
    public int e;
    public Up[] f;
    public String g;
    public int h;
    public a i;

    public static final class a extends AbstractC1443e {
        public String b;

        public a() {
            d();
        }

        public a d() {
            this.b = "";
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c1363b.b(1, this.b);
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            return super.a() + C1363b.a(1, this.b);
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
                    this.b = c1336a.q();
                }
            }
        }
    }

    public Tp() {
        d();
    }

    public Tp d() {
        this.b = null;
        this.c = null;
        this.d = "";
        this.e = -1;
        this.f = Up.e();
        this.g = "";
        this.h = 0;
        this.i = null;
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public void a(C1363b c1363b) throws IOException {
        Wp wp = this.b;
        if (wp != null) {
            c1363b.b(1, wp);
        }
        Qp qp = this.c;
        if (qp != null) {
            c1363b.b(2, qp);
        }
        if (!this.d.equals("")) {
            c1363b.b(3, this.d);
        }
        int i = this.e;
        if (i != -1) {
            c1363b.d(4, i);
        }
        Up[] upArr = this.f;
        if (upArr != null && upArr.length > 0) {
            int i2 = 0;
            while (true) {
                Up[] upArr2 = this.f;
                if (i2 >= upArr2.length) {
                    break;
                }
                Up up = upArr2[i2];
                if (up != null) {
                    c1363b.b(5, up);
                }
                i2++;
            }
        }
        if (!this.g.equals("")) {
            c1363b.b(6, this.g);
        }
        int i3 = this.h;
        if (i3 != 0) {
            c1363b.d(7, i3);
        }
        a aVar = this.i;
        if (aVar != null) {
            c1363b.b(8, aVar);
        }
        super.a(c1363b);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    protected int a() {
        int iA = super.a();
        Wp wp = this.b;
        if (wp != null) {
            iA += C1363b.a(1, wp);
        }
        Qp qp = this.c;
        if (qp != null) {
            iA += C1363b.a(2, qp);
        }
        if (!this.d.equals("")) {
            iA += C1363b.a(3, this.d);
        }
        int i = this.e;
        if (i != -1) {
            iA += C1363b.a(4, i);
        }
        Up[] upArr = this.f;
        if (upArr != null && upArr.length > 0) {
            int i2 = 0;
            while (true) {
                Up[] upArr2 = this.f;
                if (i2 >= upArr2.length) {
                    break;
                }
                Up up = upArr2[i2];
                if (up != null) {
                    iA += C1363b.a(5, up);
                }
                i2++;
            }
        }
        if (!this.g.equals("")) {
            iA += C1363b.a(6, this.g);
        }
        int i3 = this.h;
        if (i3 != 0) {
            iA += C1363b.a(7, i3);
        }
        a aVar = this.i;
        return aVar != null ? iA + C1363b.a(8, aVar) : iA;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public Tp a(C1336a c1336a) throws IOException {
        while (true) {
            int iR = c1336a.r();
            if (iR == 0) {
                return this;
            }
            if (iR == 10) {
                if (this.b == null) {
                    this.b = new Wp();
                }
                c1336a.a(this.b);
            } else if (iR == 18) {
                if (this.c == null) {
                    this.c = new Qp();
                }
                c1336a.a(this.c);
            } else if (iR == 26) {
                this.d = c1336a.q();
            } else if (iR == 32) {
                int iH = c1336a.h();
                if (iH == -1 || iH == 0 || iH == 1) {
                    this.e = iH;
                }
            } else if (iR == 42) {
                int iA = C1497g.a(c1336a, 42);
                Up[] upArr = this.f;
                int length = upArr == null ? 0 : upArr.length;
                int i = iA + length;
                Up[] upArr2 = new Up[i];
                if (length != 0) {
                    System.arraycopy(this.f, 0, upArr2, 0, length);
                }
                while (length < i - 1) {
                    upArr2[length] = new Up();
                    c1336a.a(upArr2[length]);
                    c1336a.r();
                    length++;
                }
                upArr2[length] = new Up();
                c1336a.a(upArr2[length]);
                this.f = upArr2;
            } else if (iR == 50) {
                this.g = c1336a.q();
            } else if (iR == 56) {
                int iH2 = c1336a.h();
                if (iH2 == 0 || iH2 == 1) {
                    this.h = iH2;
                }
            } else if (iR != 66) {
                if (!C1497g.b(c1336a, iR)) {
                    return this;
                }
            } else {
                if (this.i == null) {
                    this.i = new a();
                }
                c1336a.a(this.i);
            }
        }
    }

    public static Tp a(byte[] bArr) throws C1417d {
        return (Tp) AbstractC1443e.a(new Tp(), bArr);
    }
}
