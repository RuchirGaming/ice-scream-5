package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Qp extends AbstractC1443e {
    public Vp b;
    public Vp[] c;
    public String d;

    public Qp() {
        d();
    }

    public Qp d() {
        this.b = null;
        this.c = Vp.e();
        this.d = "";
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public void a(C1363b c1363b) throws IOException {
        Vp vp = this.b;
        if (vp != null) {
            c1363b.b(1, vp);
        }
        Vp[] vpArr = this.c;
        if (vpArr != null && vpArr.length > 0) {
            int i = 0;
            while (true) {
                Vp[] vpArr2 = this.c;
                if (i >= vpArr2.length) {
                    break;
                }
                Vp vp2 = vpArr2[i];
                if (vp2 != null) {
                    c1363b.b(2, vp2);
                }
                i++;
            }
        }
        if (!this.d.equals("")) {
            c1363b.b(3, this.d);
        }
        super.a(c1363b);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    protected int a() {
        int iA = super.a();
        Vp vp = this.b;
        if (vp != null) {
            iA += C1363b.a(1, vp);
        }
        Vp[] vpArr = this.c;
        if (vpArr != null && vpArr.length > 0) {
            int i = 0;
            while (true) {
                Vp[] vpArr2 = this.c;
                if (i >= vpArr2.length) {
                    break;
                }
                Vp vp2 = vpArr2[i];
                if (vp2 != null) {
                    iA += C1363b.a(2, vp2);
                }
                i++;
            }
        }
        return !this.d.equals("") ? iA + C1363b.a(3, this.d) : iA;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public Qp a(C1336a c1336a) throws IOException {
        while (true) {
            int iR = c1336a.r();
            if (iR == 0) {
                return this;
            }
            if (iR == 10) {
                if (this.b == null) {
                    this.b = new Vp();
                }
                c1336a.a(this.b);
            } else if (iR == 18) {
                int iA = C1497g.a(c1336a, 18);
                Vp[] vpArr = this.c;
                int length = vpArr == null ? 0 : vpArr.length;
                int i = iA + length;
                Vp[] vpArr2 = new Vp[i];
                if (length != 0) {
                    System.arraycopy(this.c, 0, vpArr2, 0, length);
                }
                while (length < i - 1) {
                    vpArr2[length] = new Vp();
                    c1336a.a(vpArr2[length]);
                    c1336a.r();
                    length++;
                }
                vpArr2[length] = new Vp();
                c1336a.a(vpArr2[length]);
                this.c = vpArr2;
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
