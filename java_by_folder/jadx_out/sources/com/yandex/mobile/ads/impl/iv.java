package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class iv {
    private final Executor a = Executors.newSingleThreadExecutor(new fj("YandexMobileAds.AdvertisingId"));
    private final ir b;
    private final ir c;

    iv(Context context) {
        this.b = new ix(context);
        this.c = new com.yandex.mobile.ads.core.identifiers.ad.huawei.a(context);
    }

    final void a(final it itVar) {
        this.a.execute(new Runnable() { // from class: com.yandex.mobile.ads.impl.iv.1
            @Override // java.lang.Runnable
            public final void run() {
                io ioVarA = iv.a(iv.this);
                if (ioVarA.a() != null || ioVarA.b() != null) {
                    itVar.a(ioVarA);
                } else {
                    itVar.a();
                }
            }
        });
    }

    static /* synthetic */ io a(iv ivVar) {
        return new io(ivVar.b.a(), ivVar.c.a());
    }
}
