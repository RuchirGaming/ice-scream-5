package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aex implements aeu {
    private final aev a;
    private final afb b;
    private final afa c;
    private final aez d;
    private boolean e;

    aex(aev aevVar, afb afbVar, afa afaVar, aez aezVar) {
        this.a = aevVar;
        this.b = afbVar;
        this.c = afaVar;
        this.d = aezVar;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        this.e = true;
        this.a.a(this);
        this.a.a();
    }

    public final void b() {
        if (this.e) {
            this.a.a((aeu) null);
            this.a.b();
            this.e = false;
        }
    }

    @Override // com.yandex.mobile.ads.impl.aeu
    public final void a(long j) {
        com.yandex.mobile.ads.instream.model.b bVarA = this.b.a(j);
        if (bVarA != null) {
            this.d.a(bVarA);
            return;
        }
        com.yandex.mobile.ads.instream.model.b bVarA2 = this.c.a(j);
        if (bVarA2 != null) {
            this.d.b(bVarA2);
        }
    }
}
