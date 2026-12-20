package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class jh implements Runnable {
    private static final CopyOnWriteArrayList<ji> a = new CopyOnWriteArrayList<>();
    private final Context b;
    private final Executor c;
    private final ji.a d;
    private final com.yandex.mobile.ads.d e = null;

    jh(Context context, Executor executor, ji.a aVar) {
        this.b = context.getApplicationContext();
        this.c = executor;
        this.d = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final ji jiVar = new ji(this.b, this.c, new ei());
        a.add(jiVar);
        jiVar.a(this.e, new ji.a() { // from class: com.yandex.mobile.ads.impl.jh.1
            @Override // com.yandex.mobile.ads.impl.ji.a
            public final void a(hq hqVar, hr hrVar) {
                jh.a.remove(jiVar);
                jh.this.d.a(hqVar, hrVar);
            }

            @Override // com.yandex.mobile.ads.impl.ji.a
            public final void a(u uVar) {
                jh.a.remove(jiVar);
                jh.this.d.a(uVar);
            }
        });
    }
}
