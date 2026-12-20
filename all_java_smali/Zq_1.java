package com.yandex.metrica.impl.ob;

import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Zq extends Yx {
    final /* synthetic */ int a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;
    final /* synthetic */ Map d;
    final /* synthetic */ C1434dr e;

    Zq(C1434dr c1434dr, int i, String str, String str2, Map map) {
        this.e = c1434dr;
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = map;
    }

    @Override // com.yandex.metrica.impl.ob.Yx
    public void a() throws Exception {
        this.e.a.d().d().a(this.a, this.b, this.c, this.d);
    }
}
