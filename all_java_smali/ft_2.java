package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import com.yandex.mobile.ads.VideoEventListener;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ft implements fu {
    private final Object a = new Object();
    private final Handler b = new Handler(Looper.getMainLooper());
    private VideoEventListener c;

    public final void a(VideoEventListener videoEventListener) {
        synchronized (this.a) {
            this.c = videoEventListener;
        }
    }

    @Override // com.yandex.mobile.ads.impl.fu
    public final void a() {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.ft.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (ft.this.a) {
                    if (ft.this.c != null) {
                        ft.this.c.onVideoComplete();
                    }
                }
            }
        });
    }
}
