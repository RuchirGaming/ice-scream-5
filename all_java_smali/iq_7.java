package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class iq {
    private final Object a = new Object();
    private final List<iw> b = new CopyOnWriteArrayList();

    public final void a(Context context, iw iwVar) {
        synchronized (this.a) {
            this.b.add(iwVar);
            ip.a(context).a(iwVar);
        }
    }

    public final void a(Context context) {
        synchronized (this.a) {
            ip ipVarA = ip.a(context);
            Iterator<iw> it = this.b.iterator();
            while (it.hasNext()) {
                ipVarA.b(it.next());
            }
            this.b.clear();
        }
    }
}
