package com.yandex.mobile.ads.impl;

import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class gp {
    private final gn a;
    private final afy b = new afy();

    public gp(gn gnVar) {
        this.a = gnVar;
    }

    public final void a(final Map<String, String> map) {
        this.b.a(new Runnable() { // from class: com.yandex.mobile.ads.impl.gp.1
            @Override // java.lang.Runnable
            public final void run() {
                gp.this.a.setVisibility(0);
                gp.a(gp.this, map);
            }
        });
    }

    static /* synthetic */ void a(gp gpVar, Map map) {
        gj gjVar = gpVar.a.e;
        if (gjVar != null) {
            gjVar.f();
            gjVar.a(gpVar.a, map);
        }
    }
}
