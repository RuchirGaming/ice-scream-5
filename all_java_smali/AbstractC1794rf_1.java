package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class AbstractC1794rf implements InterfaceC1898vf {
    private final Context a;
    private final Cif b;
    private final Nn c;

    public AbstractC1794rf(Context context, Cif cif) {
        this(context, cif, new Nn(C1618kn.a(context), Ba.g().t(), Cd.a(context), Ba.g().r()));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1898vf
    public void a(W w, Ge ge) {
        b(w, ge);
    }

    public Cif b() {
        return this.b;
    }

    protected abstract void b(W w, Ge ge);

    public Nn c() {
        return this.c;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1898vf
    public void a() {
        this.b.b(this);
        this.c.b(this);
    }

    AbstractC1794rf(Context context, Cif cif, Nn nn) {
        this.a = context.getApplicationContext();
        this.b = cif;
        this.c = nn;
        cif.a(this);
        this.c.a(this);
    }
}
