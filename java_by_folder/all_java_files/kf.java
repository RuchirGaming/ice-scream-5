package com.tapjoy.internal;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class kf {
    private static final Logger a = Logger.getLogger(kf.class.getName());
    private final Queue<a> b = new LinkedList();
    private boolean c = false;

    public final void a() {
        synchronized (this.b) {
            if (this.c) {
                return;
            }
            this.c = true;
            while (!this.b.isEmpty()) {
                this.b.poll().a();
            }
        }
    }

    static class a {
        final Runnable a;
        final Executor b;

        final void a() {
            try {
                this.b.execute(this.a);
            } catch (RuntimeException e) {
                kf.a.log(Level.SEVERE, "RuntimeException while executing runnable " + this.a + " with executor " + this.b, (Throwable) e);
            }
        }
    }
}
