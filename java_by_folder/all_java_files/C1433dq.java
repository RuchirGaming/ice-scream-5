package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class C1433dq extends AbstractC1443e {
    public String b;
    public long c;
    public long d;

    public C1433dq() {
        d();
    }

    public C1433dq d() {
        this.b = "";
        this.c = 0L;
        this.d = 0L;
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public void a(C1363b c1363b) throws IOException {
        if (!this.b.equals("")) {
            c1363b.b(1, this.b);
        }
        long j = this.c;
        if (j != 0) {
            c1363b.f(2, j);
        }
        long j2 = this.d;
        if (j2 != 0) {
            c1363b.f(3, j2);
        }
        super.a(c1363b);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    protected int a() {
        int iA = super.a();
        if (!this.b.equals("")) {
            iA += C1363b.a(1, this.b);
        }
        long j = this.c;
        if (j != 0) {
            iA += C1363b.c(2, j);
        }
        long j2 = this.d;
        return j2 != 0 ? iA + C1363b.c(3, j2) : iA;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public C1433dq a(C1336a c1336a) throws IOException {
        while (true) {
            int iR = c1336a.r();
            if (iR == 0) {
                return this;
            }
            if (iR == 10) {
                this.b = c1336a.q();
            } else if (iR == 16) {
                this.c = c1336a.t();
            } else if (iR != 24) {
                if (!C1497g.b(c1336a, iR)) {
                    return this;
                }
            } else {
                this.d = c1336a.t();
            }
        }
    }

    public static C1433dq a(byte[] bArr) throws C1417d {
        return (C1433dq) AbstractC1443e.a(new C1433dq(), bArr);
    }
}
