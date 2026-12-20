package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class cy {
    private final en a;
    private final du b;
    private final List<String> c;

    public cy(Context context, aa aaVar, hg hgVar, List<String> list) {
        this.c = list;
        this.a = new en(context, hgVar);
        this.b = new du(context, aaVar);
    }

    public final void a(kc.a aVar) {
        this.b.a(aVar);
    }

    public final void a() {
        List<String> list = this.c;
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.a.a(it.next());
            }
        }
        this.b.a();
    }
}
