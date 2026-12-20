package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Rp extends AbstractC1443e {
    public Qp b;
    public String c;
    public int d;

    public Rp() {
        d();
    }

    public Rp d() {
        this.b = null;
        this.c = "";
        this.d = -1;
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public void a(C1363b c1363b) throws IOException {
        Qp qp = this.b;
        if (qp != null) {
            c1363b.b(1, qp);
        }
        if (!this.c.equals("")) {
            c1363b.b(2, this.c);
        }
        int i = this.d;
        if (i != -1) {
            c1363b.d(3, i);
        }
        super.a(c1363b);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    protected int a() {
        int iA = super.a();
        Qp qp = this.b;
        if (qp != null) {
            iA += C1363b.a(1, qp);
        }
        if (!this.c.equals("")) {
            iA += C1363b.a(2, this.c);
        }
        int i = this.d;
        return i != -1 ? iA + C1363b.a(3, i) : iA;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public Rp a(C1336a c1336a) throws IOException {
        while (true) {
            int iR = c1336a.r();
            if (iR == 0) {
                return this;
            }
            if (iR == 10) {
                if (this.b == null) {
                    this.b = new Qp();
                }
                c1336a.a(this.b);
            } else if (iR == 18) {
                this.c = c1336a.q();
            } else if (iR != 24) {
                if (!C1497g.b(c1336a, iR)) {
                    return this;
                }
            } else {
                int iH = c1336a.h();
                if (iH == -1 || iH == 0 || iH == 1) {
                    this.d = iH;
                }
            }
        }
    }
}
