package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Z implements Kv {
    final /* synthetic */ C1364ba a;

    Z(C1364ba c1364ba) {
        this.a = c1364ba;
    }

    @Override // com.yandex.metrica.impl.ob.Kv
    public void a(Jv jv) {
        Vu vuB = jv.b();
        if (vuB != null) {
            this.a.g.put("cellular_connection_type", vuB.m());
        }
        this.a.g.put("call_state", Integer.valueOf(jv.a()));
    }
}
