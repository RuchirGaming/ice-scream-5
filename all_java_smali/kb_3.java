package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.metrica.IReporter;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class kb implements ap.a {
    private final ib a = new ib();
    private final hs b = hs.a();
    private IReporter c;

    public kb(ap apVar) {
        apVar.a(this);
    }

    final boolean a(Context context) {
        ht htVarA = this.b.a(context);
        return htVarA != null && htVarA.d();
    }

    final void a(IReporter iReporter) {
        this.c = iReporter;
    }

    @Override // com.yandex.mobile.ads.impl.ap.a
    public final void a(Context context, ht htVar) {
        if (this.c != null) {
            this.c.setStatisticsSending(htVar.d());
        }
        boolean z = a(context) && this.b.b();
        try {
            if (km.b(com.yandex.metrica.p.class, "slte", context)) {
                com.yandex.metrica.p.slte(context, z);
            }
        } catch (Throwable unused) {
        }
    }
}
