package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ajp {
    private final Executor a = Executors.newSingleThreadExecutor(new fj("YandexMobileAds.BaseController"));
    private final hg b;
    private final ajq c;
    private final ajt d;
    private final boolean e;

    public ajp(Context context, hg hgVar, ei eiVar, boolean z) {
        this.b = hgVar;
        this.e = z;
        this.c = new ajq(hgVar);
        this.d = new ajt(eiVar, this.c, new com.yandex.mobile.ads.nativeads.i(context));
    }

    public final void a(Context context, aa aaVar, alf alfVar, com.yandex.mobile.ads.nativeads.u uVar, ajo ajoVar) {
        this.a.execute(new a(context, aaVar, alfVar, uVar, ajoVar));
    }

    class a implements Runnable {
        private final com.yandex.mobile.ads.nativeads.u b;
        private final WeakReference<Context> c;
        private final aa d;
        private final alf e;
        private final ajo f;

        a(Context context, aa aaVar, alf alfVar, com.yandex.mobile.ads.nativeads.u uVar, ajo ajoVar) {
            this.d = aaVar;
            this.e = alfVar;
            this.b = uVar;
            this.c = new WeakReference<>(context);
            this.f = ajoVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context context = this.c.get();
            if (context != null) {
                try {
                    if (this.e == null) {
                        this.f.a(y.e);
                        return;
                    }
                    if (kk.a(this.e.c())) {
                        this.f.a(y.j);
                        return;
                    }
                    com.yandex.mobile.ads.nativeads.q qVar = new com.yandex.mobile.ads.nativeads.q(this.e, this.d, ajp.this.b);
                    ajo ajoVar = this.f;
                    if (ajp.this.e) {
                        ajp.this.d.a(context, qVar, new com.yandex.mobile.ads.nativeads.bp(), this.b, ajoVar);
                    } else {
                        ajp.this.c.a(context, qVar, new com.yandex.mobile.ads.nativeads.e(context), this.b, ajoVar);
                    }
                } catch (Exception unused) {
                    this.f.a(y.e);
                }
            }
        }
    }
}
