package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Qt implements InterfaceC1357au {
    final /* synthetic */ Rt a;

    Qt(Rt rt) {
        this.a = rt;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1357au
    public void a(String str, C1411cu c1411cu) {
        List<Zt> listA;
        synchronized (this.a.b) {
            this.a.c = c1411cu;
            listA = a(str);
        }
        Iterator<Zt> it = listA.iterator();
        while (it.hasNext()) {
            it.next().a(c1411cu);
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1357au
    public void a(String str, Tt tt, C1411cu c1411cu) {
        List<Zt> listA;
        synchronized (this.a.b) {
            listA = a(str);
        }
        Iterator<Zt> it = listA.iterator();
        while (it.hasNext()) {
            it.next().a(tt, c1411cu);
        }
    }

    public List<Zt> a(String str) {
        Collection collectionA = this.a.a.a(str);
        if (collectionA == null) {
            return new ArrayList();
        }
        return new ArrayList(collectionA);
    }
}
