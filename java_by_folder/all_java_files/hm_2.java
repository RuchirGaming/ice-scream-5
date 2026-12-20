package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class hm {
    private final hl b;
    private final Object a = new Object();
    private final List<hp> c = new CopyOnWriteArrayList();

    public hm(hi hiVar) {
        this.b = new hl(hiVar);
    }

    public final void a(Context context, ho hoVar, hp hpVar) {
        synchronized (this.a) {
            boolean zA = hi.a(context);
            ht htVarA = hs.a().a(context);
            if (!(aw.b() && !zA && htVarA != null && htVarA.l())) {
                hpVar.a(null);
            } else {
                synchronized (this.a) {
                    this.c.add(hpVar);
                    hoVar.b(hpVar);
                }
            }
        }
    }

    public final void a(ho hoVar) {
        synchronized (this.a) {
            Iterator<hp> it = this.c.iterator();
            while (it.hasNext()) {
                hoVar.a(it.next());
            }
            this.c.clear();
        }
    }
}
