package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class xf implements wi.a {
    private final xb a;
    private final wi.a b;
    private final wi.a c;
    private final int d;
    private final wh.a e;
    private final xe.a f;
    private final xj g;

    public xf(xb xbVar, wi.a aVar) {
        this(xbVar, aVar, (byte) 0);
    }

    private xf(xb xbVar, wi.a aVar, byte b) {
        this(xbVar, aVar, new ws.a(), new xd(xbVar));
    }

    private xf(xb xbVar, wi.a aVar, wi.a aVar2, wh.a aVar3) {
        this(xbVar, aVar, aVar2, aVar3, (byte) 0);
    }

    private xf(xb xbVar, wi.a aVar, wi.a aVar2, wh.a aVar3, byte b) {
        this.a = xbVar;
        this.b = aVar;
        this.c = aVar2;
        this.e = aVar3;
        this.d = 0;
        this.f = null;
        this.g = null;
    }

    @Override // com.yandex.mobile.ads.impl.wi.a
    public final /* synthetic */ wi a() {
        xb xbVar = this.a;
        wi wiVarA = this.b.a();
        wi wiVarA2 = this.c.a();
        wh.a aVar = this.e;
        return new xe(xbVar, wiVarA, wiVarA2, aVar == null ? null : aVar.a(), this.d, this.f, this.g);
    }
}
