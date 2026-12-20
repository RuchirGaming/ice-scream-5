package com.yandex.mobile.ads.impl;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class akr {
    private final akq a;

    public akr(hg hgVar, aa aaVar, dc dcVar, akn aknVar, com.yandex.mobile.ads.nativeads.am amVar, com.yandex.mobile.ads.nativeads.s sVar, kc.a aVar) {
        this.a = new akq(hgVar, aaVar, dcVar, aknVar, amVar, sVar, aVar);
    }

    public final void a(View view, List<ali> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (ali aliVar : list) {
            akp akpVarA = this.a.a(view.getContext(), aliVar);
            if (akpVarA != null) {
                akpVarA.a(view, aliVar);
            }
        }
    }
}
