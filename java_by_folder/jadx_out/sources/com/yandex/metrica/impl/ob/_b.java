package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.AbstractC1833ss;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class _b<T extends AbstractC1833ss> extends AbstractC1393cc<T, C1525ha.a> {
    private final Ay o;
    private final Gx p;
    private final InterfaceC1468ey q;

    public _b(T t) {
        this(new C1471fa(), new C1865ty(), new Gx(), new C1441dy(), t);
    }

    protected abstract void G();

    protected abstract void H();

    @Override // com.yandex.metrica.impl.ob.Zb
    public void a(byte[] bArr) {
        super.a(bArr);
    }

    public boolean c(byte[] bArr) {
        byte[] bArrA;
        try {
            byte[] bArrA2 = this.p.a(bArr);
            if (bArrA2 == null || (bArrA = this.o.a(bArrA2)) == null) {
                return false;
            }
            a(bArrA);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    public boolean u() {
        boolean zU = super.u();
        a(this.q.a());
        return zU;
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    protected boolean w() {
        C1525ha.a aVarF = F();
        boolean z = aVarF != null && "accepted".equals(aVarF.a);
        if (z) {
            G();
        } else if (r()) {
            H();
        }
        return z;
    }

    public _b(Xb xb, Ay ay, Gx gx, InterfaceC1468ey interfaceC1468ey, T t) {
        super(xb, t);
        this.o = ay;
        this.p = gx;
        this.q = interfaceC1468ey;
        t.a(ay);
    }
}
