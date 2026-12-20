package com.yandex.mobile.ads.impl;

import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aka {
    private static final List<as.a> a = new ArrayList<as.a>() { // from class: com.yandex.mobile.ads.impl.aka.1
        {
            add(as.a.SUCCESS);
            add(as.a.APPLICATION_INACTIVE);
            add(as.a.NOT_ADDED_TO_HIERARCHY);
        }
    };
    private final akb b = new akb();

    public final void a(as asVar, FrameLayout frameLayout) {
        this.b.a(asVar, frameLayout, !a.contains(asVar.b()));
    }

    public final void a(FrameLayout frameLayout) {
        this.b.a(frameLayout);
    }
}
