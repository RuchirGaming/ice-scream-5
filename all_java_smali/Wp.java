package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Wp extends AbstractC1443e {
    private static volatile Wp[] b;
    public String c;
    public String d;
    public Up[] e;
    public Wp f;
    public Wp[] g;

    public Wp() {
        d();
    }

    public static Wp[] e() {
        if (b == null) {
            synchronized (C1390c.a) {
                if (b == null) {
                    b = new Wp[0];
                }
            }
        }
        return b;
    }

    public Wp d() {
        this.c = "";
        this.d = "";
        this.e = Up.e();
        this.f = null;
        this.g = e();
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public void a(C1363b c1363b) throws IOException {
        c1363b.b(1, this.c);
        if (!this.d.equals("")) {
            c1363b.b(2, this.d);
        }
        Up[] upArr = this.e;
        int i = 0;
        if (upArr != null && upArr.length > 0) {
            int i2 = 0;
            while (true) {
                Up[] upArr2 = this.e;
                if (i2 >= upArr2.length) {
                    break;
                }
                Up up = upArr2[i2];
                if (up != null) {
                    c1363b.b(3, up);
                }
                i2++;
            }
        }
        Wp wp = this.f;
        if (wp != null) {
            c1363b.b(4, wp);
        }
        Wp[] wpArr = this.g;
        if (wpArr != null && wpArr.length > 0) {
            while (true) {
                Wp[] wpArr2 = this.g;
                if (i >= wpArr2.length) {
                    break;
                }
                Wp wp2 = wpArr2[i];
                if (wp2 != null) {
                    c1363b.b(5, wp2);
                }
                i++;
            }
        }
        super.a(c1363b);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    protected int a() {
        int iA = super.a() + C1363b.a(1, this.c);
        if (!this.d.equals("")) {
            iA += C1363b.a(2, this.d);
        }
        Up[] upArr = this.e;
        int i = 0;
        if (upArr != null && upArr.length > 0) {
            int i2 = 0;
            while (true) {
                Up[] upArr2 = this.e;
                if (i2 >= upArr2.length) {
                    break;
                }
                Up up = upArr2[i2];
                if (up != null) {
                    iA += C1363b.a(3, up);
                }
                i2++;
            }
        }
        Wp wp = this.f;
        if (wp != null) {
            iA += C1363b.a(4, wp);
        }
        Wp[] wpArr = this.g;
        if (wpArr != null && wpArr.length > 0) {
            while (true) {
                Wp[] wpArr2 = this.g;
                if (i >= wpArr2.length) {
                    break;
                }
                Wp wp2 = wpArr2[i];
                if (wp2 != null) {
                    iA += C1363b.a(5, wp2);
                }
                i++;
            }
        }
        return iA;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public Wp a(C1336a c1336a) throws IOException {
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
                int iA = C1497g.a(c1336a, 26);
                Up[] upArr = this.e;
                int length = upArr == null ? 0 : upArr.length;
                int i = iA + length;
                Up[] upArr2 = new Up[i];
                if (length != 0) {
                    System.arraycopy(this.e, 0, upArr2, 0, length);
                }
                while (length < i - 1) {
                    upArr2[length] = new Up();
                    c1336a.a(upArr2[length]);
                    c1336a.r();
                    length++;
                }
                upArr2[length] = new Up();
                c1336a.a(upArr2[length]);
                this.e = upArr2;
            } else if (iR == 34) {
                if (this.f == null) {
                    this.f = new Wp();
                }
                c1336a.a(this.f);
            } else if (iR != 42) {
                if (!C1497g.b(c1336a, iR)) {
                    return this;
                }
            } else {
                int iA2 = C1497g.a(c1336a, 42);
                Wp[] wpArr = this.g;
                int length2 = wpArr == null ? 0 : wpArr.length;
                int i2 = iA2 + length2;
                Wp[] wpArr2 = new Wp[i2];
                if (length2 != 0) {
                    System.arraycopy(this.g, 0, wpArr2, 0, length2);
                }
                while (length2 < i2 - 1) {
                    wpArr2[length2] = new Wp();
                    c1336a.a(wpArr2[length2]);
                    c1336a.r();
                    length2++;
                }
                wpArr2[length2] = new Wp();
                c1336a.a(wpArr2[length2]);
                this.g = wpArr2;
            }
        }
    }
}
