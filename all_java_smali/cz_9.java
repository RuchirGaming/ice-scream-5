package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class cz implements cx.b {
    private final cy a;
    private final cx b;
    private final w c;
    private boolean d;

    public cz(Context context, cw cwVar, aa aaVar, hg hgVar, w wVar, List<String> list) {
        this.c = wVar;
        this.a = new cy(context, aaVar, hgVar, list);
        this.b = new cx(cwVar, this);
    }

    public final void b() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.b.a();
    }

    public final void c() {
        this.d = false;
        this.b.b();
    }

    public final void a(kc.a aVar) {
        this.a.a(aVar);
    }

    @Override // com.yandex.mobile.ads.impl.cx.b
    public final void a() {
        this.a.a();
        this.c.b();
    }
}
