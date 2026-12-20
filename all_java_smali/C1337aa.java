package com.yandex.metrica.impl.ob;

import java.util.Collection;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.aa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1337aa implements Wu {
    final /* synthetic */ LinkedList a;
    final /* synthetic */ C1364ba b;

    C1337aa(C1364ba c1364ba, LinkedList linkedList) {
        this.b = c1364ba;
        this.a = linkedList;
    }

    @Override // com.yandex.metrica.impl.ob.Wu
    public void a(Collection<Vu> collection) {
        this.a.add(collection);
    }
}
