package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ajz {
    private final akc b;
    private final akf a = new akf();
    private final aka c = new aka();
    private final Handler d = new Handler(Looper.getMainLooper());

    public ajz(com.yandex.mobile.ads.nativeads.bk bkVar, List<bw> list) {
        this.b = akd.a(bkVar, list);
    }

    public final void a() {
        this.d.removeCallbacksAndMessages(null);
    }

    public final void a(com.yandex.mobile.ads.nativeads.am amVar) {
        a();
        View viewC = amVar.c();
        if (viewC instanceof FrameLayout) {
            this.c.a((FrameLayout) viewC);
        }
    }

    private class a implements Runnable {
        private final com.yandex.mobile.ads.nativeads.am b;

        a(com.yandex.mobile.ads.nativeads.am amVar) {
            this.b = amVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            View viewC = this.b.c();
            if (viewC instanceof FrameLayout) {
                ajz.this.c.a(ajz.this.b.a(viewC.getContext()), (FrameLayout) viewC);
                ajz.this.d.postDelayed(ajz.this.new a(this.b), 300L);
            }
        }
    }

    public final void a(Context context, com.yandex.mobile.ads.nativeads.am amVar) {
        boolean zBooleanValue;
        hs hsVarA = hs.a();
        ht htVarA = hsVarA.a(context);
        Boolean boolN = htVarA != null ? htVarA.n() : null;
        boolean zD = hsVarA.d();
        if (boolN != null) {
            zBooleanValue = boolN.booleanValue();
        } else {
            zBooleanValue = zD && kk.a(context);
        }
        if (zBooleanValue) {
            this.d.post(new a(amVar));
        }
    }
}
