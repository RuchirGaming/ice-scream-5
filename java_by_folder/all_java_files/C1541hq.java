package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class C1541hq extends AbstractC1443e {
    public boolean b;
    public int c;
    public int d;
    public int[] e;

    public C1541hq() {
        d();
    }

    public C1541hq d() {
        this.b = false;
        this.c = 0;
        this.d = 0;
        this.e = C1497g.a;
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public void a(C1363b c1363b) throws IOException {
        c1363b.b(1, this.b);
        c1363b.g(2, this.c);
        c1363b.g(3, this.d);
        int[] iArr = this.e;
        if (iArr != null && iArr.length > 0) {
            int i = 0;
            while (true) {
                int[] iArr2 = this.e;
                if (i >= iArr2.length) {
                    break;
                }
                c1363b.d(4, iArr2[i]);
                i++;
            }
        }
        super.a(c1363b);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    protected int a() {
        int iA = super.a() + C1363b.a(1, this.b) + C1363b.c(2, this.c) + C1363b.c(3, this.d);
        int[] iArr = this.e;
        if (iArr == null || iArr.length <= 0) {
            return iA;
        }
        int i = 0;
        int iA2 = 0;
        while (true) {
            int[] iArr2 = this.e;
            if (i < iArr2.length) {
                iA2 += C1363b.a(iArr2[i]);
                i++;
            } else {
                return iA + iA2 + (iArr2.length * 1);
            }
        }
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public C1541hq a(C1336a c1336a) throws IOException {
        while (true) {
            int iR = c1336a.r();
            if (iR == 0) {
                return this;
            }
            if (iR == 8) {
                this.b = c1336a.d();
            } else if (iR == 16) {
                this.c = c1336a.s();
            } else if (iR == 24) {
                this.d = c1336a.s();
            } else if (iR == 32) {
                int iA = C1497g.a(c1336a, 32);
                int[] iArr = this.e;
                int length = iArr == null ? 0 : iArr.length;
                int i = iA + length;
                int[] iArr2 = new int[i];
                if (length != 0) {
                    System.arraycopy(this.e, 0, iArr2, 0, length);
                }
                while (length < i - 1) {
                    iArr2[length] = c1336a.h();
                    c1336a.r();
                    length++;
                }
                iArr2[length] = c1336a.h();
                this.e = iArr2;
            } else if (iR != 34) {
                if (!C1497g.b(c1336a, iR)) {
                    return this;
                }
            } else {
                int iD = c1336a.d(c1336a.m());
                int iB = c1336a.b();
                int i2 = 0;
                while (c1336a.a() > 0) {
                    c1336a.h();
                    i2++;
                }
                c1336a.f(iB);
                int[] iArr3 = this.e;
                int length2 = iArr3 == null ? 0 : iArr3.length;
                int i3 = i2 + length2;
                int[] iArr4 = new int[i3];
                if (length2 != 0) {
                    System.arraycopy(this.e, 0, iArr4, 0, length2);
                }
                while (length2 < i3) {
                    iArr4[length2] = c1336a.h();
                    length2++;
                }
                this.e = iArr4;
                c1336a.c(iD);
            }
        }
    }

    public static C1541hq a(byte[] bArr) throws C1417d {
        return (C1541hq) AbstractC1443e.a(new C1541hq(), bArr);
    }
}
