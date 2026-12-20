package com.fyber.inneractive.sdk.util;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class j<T> {
    private final Queue<T> a = new ConcurrentLinkedQueue();
    private a<T> b;

    public interface a<TT> {
        TT a();
    }

    public j(int i, a<T> aVar) {
        for (int i2 = 0; i2 < i; i2++) {
            this.a.offer(aVar.a());
        }
        this.b = aVar;
    }

    public final T a() {
        T tPoll = this.a.poll();
        return tPoll == null ? this.b.a() : tPoll;
    }

    public final void a(T t) {
        this.a.offer(t);
    }
}
