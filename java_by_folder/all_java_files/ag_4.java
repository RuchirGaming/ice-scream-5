package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: UiRunnable.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
abstract class ag<T> extends t<r> {
    abstract void a(T t);

    ag(r rVar, byte b) {
        super(rVar, b);
    }

    final void b(final T t) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.media.ag.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                ag.this.a(t);
            }
        });
    }
}
