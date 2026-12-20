package com.yandex.mobile.ads.mediation.nativeads;

import android.content.Context;
import com.yandex.mobile.ads.impl.aa;
import com.yandex.mobile.ads.impl.ahi;
import com.yandex.mobile.ads.impl.ahk;
import com.yandex.mobile.ads.impl.ahl;
import com.yandex.mobile.ads.impl.alf;
import com.yandex.mobile.ads.impl.bs;
import com.yandex.mobile.ads.impl.eh;
import com.yandex.mobile.ads.impl.kc;
import com.yandex.mobile.ads.nativeads.w;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class u implements t {
    private final WeakReference<w> a;
    private final ahi b = new ahi();
    private final bs c;
    private final kc.a d;

    public u(w wVar) {
        this.a = new WeakReference<>(wVar);
        this.c = new bs(wVar.s());
        this.d = new ahk(wVar.s());
    }

    @Override // com.yandex.mobile.ads.mediation.nativeads.t
    public final void a(Context context, aa<alf> aaVar) {
        w wVar = this.a.get();
        if (wVar != null) {
            wVar.D().a(eh.ADAPTER_LOADING);
            ahl ahlVar = new ahl(aaVar.s());
            this.c.a(context, aaVar, this.d);
            this.c.b(context, aaVar, ahlVar);
            wVar.a(aaVar, ahi.a(aaVar), "Yandex");
        }
    }
}
