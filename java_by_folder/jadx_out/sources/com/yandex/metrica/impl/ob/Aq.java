package com.yandex.metrica.impl.ob;

import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Aq implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ List b;
    final /* synthetic */ Sq c;

    Aq(Sq sq, String str, List list) {
        this.c = sq;
        this.a = str;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.b().reportEvent(this.a, C1818sd.a(this.b));
    }
}
