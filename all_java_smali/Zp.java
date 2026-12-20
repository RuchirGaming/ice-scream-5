package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Zp extends AbstractC1443e {
    private static volatile Zp[] b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public String h;
    public boolean i;
    public int j;
    public int k;
    public long l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;

    public Zp() {
        d();
    }

    public static Zp[] e() {
        if (b == null) {
            synchronized (C1390c.a) {
                if (b == null) {
                    b = new Zp[0];
                }
            }
        }
        return b;
    }

    public Zp d() {
        this.c = -1;
        this.d = 0;
        this.e = -1;
        this.f = -1;
        this.g = -1;
        this.h = "";
        this.i = false;
        this.j = 0;
        this.k = -1;
        this.l = 0L;
        this.m = Integer.MAX_VALUE;
        this.n = Integer.MAX_VALUE;
        this.o = Integer.MAX_VALUE;
        this.p = -1;
        this.q = -1;
        this.r = -1;
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public void a(C1363b c1363b) throws IOException {
        int i = this.c;
        if (i != -1) {
            c1363b.g(1, i);
        }
        int i2 = this.d;
        if (i2 != 0) {
            c1363b.e(2, i2);
        }
        int i3 = this.e;
        if (i3 != -1) {
            c1363b.g(3, i3);
        }
        int i4 = this.f;
        if (i4 != -1) {
            c1363b.g(4, i4);
        }
        int i5 = this.g;
        if (i5 != -1) {
            c1363b.g(5, i5);
        }
        if (!this.h.equals("")) {
            c1363b.b(6, this.h);
        }
        boolean z = this.i;
        if (z) {
            c1363b.b(7, z);
        }
        int i6 = this.j;
        if (i6 != 0) {
            c1363b.d(8, i6);
        }
        int i7 = this.k;
        if (i7 != -1) {
            c1363b.g(9, i7);
        }
        long j = this.l;
        if (j != 0) {
            c1363b.f(10, j);
        }
        int i8 = this.m;
        if (i8 != Integer.MAX_VALUE) {
            c1363b.e(11, i8);
        }
        int i9 = this.n;
        if (i9 != Integer.MAX_VALUE) {
            c1363b.e(12, i9);
        }
        int i10 = this.o;
        if (i10 != Integer.MAX_VALUE) {
            c1363b.e(13, i10);
        }
        int i11 = this.p;
        if (i11 != -1) {
            c1363b.g(14, i11);
        }
        int i12 = this.q;
        if (i12 != -1) {
            c1363b.g(15, i12);
        }
        int i13 = this.r;
        if (i13 != -1) {
            c1363b.g(16, i13);
        }
        super.a(c1363b);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    protected int a() {
        int iA = super.a();
        int i = this.c;
        if (i != -1) {
            iA += C1363b.c(1, i);
        }
        int i2 = this.d;
        if (i2 != 0) {
            iA += C1363b.b(2, i2);
        }
        int i3 = this.e;
        if (i3 != -1) {
            iA += C1363b.c(3, i3);
        }
        int i4 = this.f;
        if (i4 != -1) {
            iA += C1363b.c(4, i4);
        }
        int i5 = this.g;
        if (i5 != -1) {
            iA += C1363b.c(5, i5);
        }
        if (!this.h.equals("")) {
            iA += C1363b.a(6, this.h);
        }
        boolean z = this.i;
        if (z) {
            iA += C1363b.a(7, z);
        }
        int i6 = this.j;
        if (i6 != 0) {
            iA += C1363b.a(8, i6);
        }
        int i7 = this.k;
        if (i7 != -1) {
            iA += C1363b.c(9, i7);
        }
        long j = this.l;
        if (j != 0) {
            iA += C1363b.c(10, j);
        }
        int i8 = this.m;
        if (i8 != Integer.MAX_VALUE) {
            iA += C1363b.b(11, i8);
        }
        int i9 = this.n;
        if (i9 != Integer.MAX_VALUE) {
            iA += C1363b.b(12, i9);
        }
        int i10 = this.o;
        if (i10 != Integer.MAX_VALUE) {
            iA += C1363b.b(13, i10);
        }
        int i11 = this.p;
        if (i11 != -1) {
            iA += C1363b.c(14, i11);
        }
        int i12 = this.q;
        if (i12 != -1) {
            iA += C1363b.c(15, i12);
        }
        int i13 = this.r;
        return i13 != -1 ? iA + C1363b.c(16, i13) : iA;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public Zp a(C1336a c1336a) throws IOException {
        while (true) {
            int iR = c1336a.r();
            switch (iR) {
                case 0:
                    return this;
                case 8:
                    this.c = c1336a.s();
                    break;
                case 16:
                    this.d = c1336a.o();
                    break;
                case 24:
                    this.e = c1336a.s();
                    break;
                case 32:
                    this.f = c1336a.s();
                    break;
                case 40:
                    this.g = c1336a.s();
                    break;
                case 50:
                    this.h = c1336a.q();
                    break;
                case 56:
                    this.i = c1336a.d();
                    break;
                case 64:
                    int iH = c1336a.h();
                    if (iH == 0 || iH == 1 || iH == 2 || iH == 3 || iH == 4) {
                        this.j = iH;
                    }
                    break;
                case 72:
                    this.k = c1336a.s();
                    break;
                case 80:
                    this.l = c1336a.t();
                    break;
                case 88:
                    this.m = c1336a.o();
                    break;
                case 96:
                    this.n = c1336a.o();
                    break;
                case 104:
                    this.o = c1336a.o();
                    break;
                case 112:
                    this.p = c1336a.s();
                    break;
                case 120:
                    this.q = c1336a.s();
                    break;
                case 128:
                    this.r = c1336a.s();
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
