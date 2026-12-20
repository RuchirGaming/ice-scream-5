package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.text.TextUtils;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class en {
    private static final ExecutorService a = Executors.newCachedThreadPool(new fj("YandexMobileAds.UrlTracker"));
    private final Context b;
    private hg c;

    public en(Context context, hg hgVar) {
        this.b = context.getApplicationContext();
        this.c = hgVar;
    }

    public final void a(String str) {
        a(str, new ew(this.b));
    }

    public final void a(String str, aa aaVar, eq eqVar) {
        a(str, aaVar, eqVar, new dp(this.b, aaVar, this.c, null));
    }

    public final void a(String str, aa aaVar, eq eqVar, dc dcVar) {
        a(str, new ex(this.b, aaVar, dcVar, eqVar));
    }

    private static void a(String str, ey eyVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a.execute(new a(str, eyVar));
    }

    private static class a implements Runnable {
        private final String a;
        private final ey b;

        a(String str, ey eyVar) {
            this.a = str;
            this.b = eyVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (TextUtils.isEmpty(this.a)) {
                return;
            }
            this.b.a(this.a);
        }
    }
}
