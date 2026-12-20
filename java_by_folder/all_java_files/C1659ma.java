package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.Lf;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ma, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1659ma<C extends Lf> extends C1715od<C> {
    private final Sf e;
    private final Jj f;
    private boolean g;

    public C1659ma(C c, InterfaceC1598ju interfaceC1598ju, Sf sf, Jj jj) {
        super(c, interfaceC1598ju);
        this.g = false;
        this.e = sf;
        this.f = jj;
    }

    public void a(W w) {
        if (this.g) {
            return;
        }
        super.d();
        a(new Nf(c(), w, this.e, this.f));
    }

    @Override // com.yandex.metrica.impl.ob.C1715od, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.g = true;
    }
}
