package com.yandex.mobile.ads.impl;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class yb<T> {
    private final CopyOnWriteArrayList<b<T>> a = new CopyOnWriteArrayList<>();

    public interface a<T> {
        void sendTo(T t);
    }

    public final void a(Handler handler, T t) {
        xu.a((handler == null || t == null) ? false : true);
        a(t);
        this.a.add(new b<>(handler, t));
    }

    public final void a(T t) {
        for (b<T> bVar : this.a) {
            if (((b) bVar).b == t) {
                bVar.a();
                this.a.remove(bVar);
            }
        }
    }

    public final void a(a<T> aVar) {
        Iterator<b<T>> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class b<T> {
        private final Handler a;
        private final T b;
        private boolean c;

        public b(Handler handler, T t) {
            this.a = handler;
            this.b = t;
        }

        public final void a() {
            this.c = true;
        }

        public final void a(final a<T> aVar) {
            this.a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$yb$b$fAW4swG7a8wf418QeIDrnzN52DI
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b(aVar);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(a aVar) {
            if (this.c) {
                return;
            }
            aVar.sendTo(this.b);
        }
    }
}
