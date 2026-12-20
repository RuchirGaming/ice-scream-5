package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import com.yandex.mobile.ads.instream.InstreamAdBreakEventListener;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class adh implements InstreamAdBreakEventListener {
    private final Object a = new Object();
    private final Handler b = new Handler(Looper.getMainLooper());
    private InstreamAdBreakEventListener c;

    public final void a(InstreamAdBreakEventListener instreamAdBreakEventListener) {
        synchronized (this.a) {
            this.c = instreamAdBreakEventListener;
        }
    }

    @Override // com.yandex.mobile.ads.instream.InstreamAdBreakEventListener
    public final void onInstreamAdBreakPrepared() {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.adh.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (adh.this.a) {
                    if (adh.this.c != null) {
                        adh.this.c.onInstreamAdBreakPrepared();
                    }
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.instream.InstreamAdBreakEventListener
    public final void onInstreamAdBreakStarted() {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.adh.2
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (adh.this.a) {
                    if (adh.this.c != null) {
                        adh.this.c.onInstreamAdBreakStarted();
                    }
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.instream.InstreamAdBreakEventListener
    public final void onInstreamAdBreakCompleted() {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.adh.3
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (adh.this.a) {
                    if (adh.this.c != null) {
                        adh.this.c.onInstreamAdBreakCompleted();
                    }
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.instream.InstreamAdBreakEventListener
    public final void onInstreamAdBreakError(final String str) {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.adh.4
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (adh.this.a) {
                    if (adh.this.c != null) {
                        adh.this.c.onInstreamAdBreakError(str);
                    }
                }
            }
        });
    }
}
