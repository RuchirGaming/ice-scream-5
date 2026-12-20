package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.webkit.WebSettings;
import java.io.File;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class zv extends aav {
    private final gp a;

    public zv(Context context, aa aaVar) {
        super(context, aaVar);
        this.a = new gp(this);
    }

    @Override // com.yandex.mobile.ads.impl.gn, com.yandex.mobile.ads.impl.af
    protected final void a_(Context context) {
        super.a_(context);
        WebSettings settings = getSettings();
        settings.setAppCachePath(new File(getContext().getCacheDir(), "com.yandex.mobile.ads.cache").getAbsolutePath());
        settings.setDatabasePath(getContext().getDatabasePath("com.yandex.mobile.ads.db").getAbsolutePath());
        settings.setAppCacheMaxSize(8388608L);
        settings.setAppCacheEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setCacheMode(-1);
    }

    @Override // com.yandex.mobile.ads.impl.aav
    protected final void a(Context context) {
        addJavascriptInterface(new aav.a(context), "AdPerformActionsJSI");
    }

    @Override // com.yandex.mobile.ads.impl.gn
    protected final void a() {
        this.a.a(j());
    }
}
