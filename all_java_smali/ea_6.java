package com.tapjoy.internal;

import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ea implements dz.a {
    private final ArrayDeque<dz> c = new ArrayDeque<>();
    private dz d = null;
    private final BlockingQueue<Runnable> a = new LinkedBlockingQueue();
    private final ThreadPoolExecutor b = new ThreadPoolExecutor(1, 1, 1, TimeUnit.SECONDS, this.a);

    private void b() {
        dz dzVarPoll = this.c.poll();
        this.d = dzVarPoll;
        if (dzVarPoll != null) {
            dzVarPoll.a(this.b);
        }
    }

    @Override // com.tapjoy.internal.dz.a
    public final void a() {
        this.d = null;
        b();
    }

    public final void a(dz dzVar) {
        dzVar.d = this;
        this.c.add(dzVar);
        if (this.d == null) {
            b();
        }
    }
}
