package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import com.yandex.mobile.ads.InitializationListener;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class jf implements InitializationListener {
    private final InitializationListener a;
    private final Handler b = new Handler(Looper.getMainLooper());

    jf(InitializationListener initializationListener) {
        this.a = initializationListener;
    }

    @Override // com.yandex.mobile.ads.InitializationListener
    public final void onInitializationCompleted() {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.jf.1
            @Override // java.lang.Runnable
            public final void run() {
                jf.this.a.onInitializationCompleted();
            }
        });
    }
}
