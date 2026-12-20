package com.yandex.metrica.impl.ob;

import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Er implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ List b;
    final /* synthetic */ Gr c;

    Er(Gr gr, String str, List list) {
        this.c = gr;
        this.a = str;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.h().reportEvent(this.a, C1818sd.a(this.b));
    }
}
