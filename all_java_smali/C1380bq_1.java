package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class C1380bq extends AbstractC1443e {
    private static volatile C1380bq[] b;
    public String c;
    public int d;
    public String e;
    public boolean f;
    public long g;

    public C1380bq() {
        d();
    }

    public static C1380bq[] e() {
        if (b == null) {
            synchronized (C1390c.a) {
                if (b == null) {
                    b = new C1380bq[0];
                }
            }
        }
        return b;
    }

    public C1380bq d() {
        this.c = "";
        this.d = 0;
        this.e = "";
        this.f = false;
        this.g = 0L;
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public void a(C1363b c1363b) throws IOException {
        c1363b.b(1, this.c);
        int i = this.d;
        if (i != 0) {
            c1363b.e(2, i);
        }
        if (!this.e.equals("")) {
            c1363b.b(3, this.e);
        }
        boolean z = this.f;
        if (z) {
            c1363b.b(4, z);
        }
        long j = this.g;
        if (j != 0) {
            c1363b.f(5, j);
        }
        super.a(c1363b);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    protected int a() {
        int iA = super.a() + C1363b.a(1, this.c);
        int i = this.d;
        if (i != 0) {
            iA += C1363b.b(2, i);
        }
        if (!this.e.equals("")) {
            iA += C1363b.a(3, this.e);
        }
        boolean z = this.f;
        if (z) {
            iA += C1363b.a(4, z);
        }
        long j = this.g;
        return j != 0 ? iA + C1363b.c(5, j) : iA;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public C1380bq a(C1336a c1336a) throws IOException {
        while (true) {
            int iR = c1336a.r();
            if (iR == 0) {
                return this;
            }
            if (iR == 10) {
                this.c = c1336a.q();
            } else if (iR == 16) {
                this.d = c1336a.o();
            } else if (iR == 26) {
                this.e = c1336a.q();
            } else if (iR == 32) {
                this.f = c1336a.d();
            } else if (iR != 40) {
                if (!C1497g.b(c1336a, iR)) {
                    return this;
                }
            } else {
                this.g = c1336a.t();
            }
        }
    }
}
