package com.yandex.metrica.impl.ob;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Sp extends AbstractC1443e {
    public Wp b;
    public Qp c;
    public String d;
    public int e;
    public Up[] f;
    public int g;
    public a h;

    public static final class a extends AbstractC1443e {
        public byte[] b;

        public a() {
            d();
        }

        public a d() {
            this.b = C1497g.h;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            if (!Arrays.equals(this.b, C1497g.h)) {
                c1363b.b(1, this.b);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            return !Arrays.equals(this.b, C1497g.h) ? iA + C1363b.a(1, this.b) : iA;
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
                    this.b = c1336a.e();
                }
            }
        }
    }

    public Sp() {
        d();
    }

    public Sp d() {
        this.b = null;
        this.c = null;
        this.d = "";
        this.e = -1;
        this.f = Up.e();
        this.g = 0;
        this.h = null;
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
        int i3 = this.g;
        if (i3 != 0) {
            c1363b.d(6, i3);
        }
        a aVar = this.h;
        if (aVar != null) {
            c1363b.b(7, aVar);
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
        int i3 = this.g;
        if (i3 != 0) {
            iA += C1363b.a(6, i3);
        }
        a aVar = this.h;
        return aVar != null ? iA + C1363b.a(7, aVar) : iA;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public Sp a(C1336a c1336a) throws IOException {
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
            } else if (iR == 48) {
                int iH2 = c1336a.h();
                if (iH2 == 0 || iH2 == 1) {
                    this.g = iH2;
                }
            } else if (iR != 58) {
                if (!C1497g.b(c1336a, iR)) {
                    return this;
                }
            } else {
                if (this.h == null) {
                    this.h = new a();
                }
                c1336a.a(this.h);
            }
        }
    }
}
