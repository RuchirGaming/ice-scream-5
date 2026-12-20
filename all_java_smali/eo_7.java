package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class eo {
    private final en a;

    public eo(Context context, hg hgVar) {
        this.a = new en(context, hgVar);
    }

    public final void a(String str, aa aaVar, eq eqVar) {
        List<String> listG = aaVar.g();
        if (listG != null) {
            Iterator<String> it = listG.iterator();
            while (it.hasNext()) {
                this.a.a(it.next());
            }
        }
        this.a.a(str, aaVar, eqVar);
    }
}
