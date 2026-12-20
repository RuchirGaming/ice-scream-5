package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ik {
    private final List<ie> a = new CopyOnWriteArrayList();
    private final je b;
    private final ij c;

    public interface a {
        void a();
    }

    public ik(je jeVar) {
        this.b = jeVar;
        this.c = new ij(this.b.a());
    }

    public final void a(final a aVar) {
        ig igVarC = this.b.c();
        ie ieVar = new ie() { // from class: com.yandex.mobile.ads.impl.ik.1
            @Override // com.yandex.mobile.ads.impl.ie
            public final void a(ih ihVar) {
                ik.this.a.remove(this);
                ik.this.c.a(ihVar, ik.b(ik.this));
                aVar.a();
            }
        };
        this.a.add(ieVar);
        igVarC.a(ieVar);
    }

    public final void a() {
        ig igVarC = this.b.c();
        Iterator<ie> it = this.a.iterator();
        while (it.hasNext()) {
            igVarC.b(it.next());
        }
    }

    static /* synthetic */ String b(ik ikVar) {
        return ikVar.b.b().a();
    }
}
