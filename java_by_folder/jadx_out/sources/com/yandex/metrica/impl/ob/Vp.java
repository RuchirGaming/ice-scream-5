package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Vp extends AbstractC1443e {
    private static volatile Vp[] b;
    public String c;
    public int d;
    public long e;
    public String f;
    public int g;
    public Up[] h;

    public Vp() {
        d();
    }

    public static Vp[] e() {
        if (b == null) {
            synchronized (C1390c.a) {
                if (b == null) {
                    b = new Vp[0];
                }
            }
        }
        return b;
    }

    public Vp d() {
        this.c = "";
        this.d = 0;
        this.e = 0L;
        this.f = "";
        this.g = 0;
        this.h = Up.e();
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public void a(C1363b c1363b) throws IOException {
        c1363b.b(1, this.c);
        c1363b.e(2, this.d);
        c1363b.e(3, this.e);
        if (!this.f.equals("")) {
            c1363b.b(4, this.f);
        }
        int i = this.g;
        if (i != 0) {
            c1363b.g(5, i);
        }
        Up[] upArr = this.h;
        if (upArr != null && upArr.length > 0) {
            int i2 = 0;
            while (true) {
                Up[] upArr2 = this.h;
                if (i2 >= upArr2.length) {
                    break;
                }
                Up up = upArr2[i2];
                if (up != null) {
                    c1363b.b(6, up);
                }
                i2++;
            }
        }
        super.a(c1363b);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    protected int a() {
        int iA = super.a() + C1363b.a(1, this.c) + C1363b.b(2, this.d) + C1363b.b(3, this.e);
        if (!this.f.equals("")) {
            iA += C1363b.a(4, this.f);
        }
        int i = this.g;
        if (i != 0) {
            iA += C1363b.c(5, i);
        }
        Up[] upArr = this.h;
        if (upArr != null && upArr.length > 0) {
            int i2 = 0;
            while (true) {
                Up[] upArr2 = this.h;
                if (i2 >= upArr2.length) {
                    break;
                }
                Up up = upArr2[i2];
                if (up != null) {
                    iA += C1363b.a(6, up);
                }
                i2++;
            }
        }
        return iA;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public Vp a(C1336a c1336a) throws IOException {
        while (true) {
            int iR = c1336a.r();
            if (iR == 0) {
                return this;
            }
            if (iR == 10) {
                this.c = c1336a.q();
            } else if (iR == 16) {
                this.d = c1336a.o();
            } else if (iR == 24) {
                this.e = c1336a.p();
            } else if (iR == 34) {
                this.f = c1336a.q();
            } else if (iR == 40) {
                this.g = c1336a.s();
            } else if (iR != 50) {
                if (!C1497g.b(c1336a, iR)) {
                    return this;
                }
            } else {
                int iA = C1497g.a(c1336a, 50);
                Up[] upArr = this.h;
                int length = upArr == null ? 0 : upArr.length;
                int i = iA + length;
                Up[] upArr2 = new Up[i];
                if (length != 0) {
                    System.arraycopy(this.h, 0, upArr2, 0, length);
                }
                while (length < i - 1) {
                    upArr2[length] = new Up();
                    c1336a.a(upArr2[length]);
                    c1336a.r();
                    length++;
                }
                upArr2[length] = new Up();
                c1336a.a(upArr2[length]);
                this.h = upArr2;
            }
        }
    }
}
