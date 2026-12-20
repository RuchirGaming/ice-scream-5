package com.fyber.inneractive.sdk.player.c.j.a;

import com.fyber.inneractive.sdk.player.c.j.q;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class e implements com.fyber.inneractive.sdk.player.c.j.g.a {
    private final a a;
    private final com.fyber.inneractive.sdk.player.c.j.g.a b;
    private final com.fyber.inneractive.sdk.player.c.j.g.a c;
    private final com.fyber.inneractive.sdk.player.c.j.f.a d;
    private final int e;
    private final d.a f;

    public e(a aVar, com.fyber.inneractive.sdk.player.c.j.g.a aVar2) {
        this(aVar, aVar2, new q(), new c(aVar));
    }

    private e(a aVar, com.fyber.inneractive.sdk.player.c.j.g.a aVar2, com.fyber.inneractive.sdk.player.c.j.g.a aVar3, com.fyber.inneractive.sdk.player.c.j.f.a aVar4) {
        this.a = aVar;
        this.b = aVar2;
        this.c = aVar3;
        this.d = aVar4;
        this.e = 2;
        this.f = null;
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.g.a
    public final /* synthetic */ com.fyber.inneractive.sdk.player.c.j.g a() {
        a aVar = this.a;
        com.fyber.inneractive.sdk.player.c.j.g gVarA = this.b.a();
        com.fyber.inneractive.sdk.player.c.j.g gVarA2 = this.c.a();
        com.fyber.inneractive.sdk.player.c.j.f.a aVar2 = this.d;
        return new d(aVar, gVarA, gVarA2, aVar2 != null ? aVar2.a() : null, this.e, this.f);
    }
}
