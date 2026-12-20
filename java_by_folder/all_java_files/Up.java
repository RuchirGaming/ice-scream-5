package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Up extends AbstractC1443e {
    private static volatile Up[] b;
    public String c;
    public String d;
    public int e;
    public String f;
    public boolean g;

    public Up() {
        d();
    }

    public static Up[] e() {
        if (b == null) {
            synchronized (C1390c.a) {
                if (b == null) {
                    b = new Up[0];
                }
            }
        }
        return b;
    }

    public Up d() {
        this.c = "";
        this.d = "";
        this.e = 0;
        this.f = "";
        this.g = false;
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public void a(C1363b c1363b) throws IOException {
        c1363b.b(1, this.c);
        if (!this.d.equals("")) {
            c1363b.b(2, this.d);
        }
        c1363b.e(3, this.e);
        c1363b.b(4, this.f);
        c1363b.b(5, this.g);
        super.a(c1363b);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    protected int a() {
        int iA = super.a() + C1363b.a(1, this.c);
        if (!this.d.equals("")) {
            iA += C1363b.a(2, this.d);
        }
        return iA + C1363b.b(3, this.e) + C1363b.a(4, this.f) + C1363b.a(5, this.g);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public Up a(C1336a c1336a) throws IOException {
        while (true) {
            int iR = c1336a.r();
            if (iR == 0) {
                return this;
            }
            if (iR == 10) {
                this.c = c1336a.q();
            } else if (iR == 18) {
                this.d = c1336a.q();
            } else if (iR == 24) {
                this.e = c1336a.o();
            } else if (iR == 34) {
                this.f = c1336a.q();
            } else if (iR != 40) {
                if (!C1497g.b(c1336a, iR)) {
                    return this;
                }
            } else {
                this.g = c1336a.d();
            }
        }
    }
}
