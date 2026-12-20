package com.yandex.metrica.impl.ob;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Yp extends AbstractC1443e {
    public byte[] b;

    public Yp() {
        d();
    }

    public Yp d() {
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
    public Yp a(C1336a c1336a) throws IOException {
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
