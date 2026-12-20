package com.tapjoy.internal;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.AbstractQueuedSynchronizer;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class kd<V> implements kg<V> {
    private final a<V> a = new a<>();
    private final kf b = new kf();

    @Override // java.util.concurrent.Future
    public V get(long j, TimeUnit timeUnit) throws TimeoutException {
        a<V> aVar = this.a;
        if (!aVar.tryAcquireSharedNanos(-1, timeUnit.toNanos(j))) {
            throw new TimeoutException("Timeout waiting for task.");
        }
        return aVar.a();
    }

    @Override // java.util.concurrent.Future
    public V get() {
        a<V> aVar = this.a;
        aVar.acquireSharedInterruptibly(-1);
        return aVar.a();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.a.b();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.a.c();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        if (!this.a.a(null, null, 4)) {
            return false;
        }
        this.b.a();
        return true;
    }

    protected final boolean a(@Nullable V v) {
        boolean zA = this.a.a(v, null, 2);
        if (zA) {
            this.b.a();
        }
        return zA;
    }

    protected final boolean a(Throwable th) {
        boolean zA = this.a.a(null, (Throwable) jr.a(th), 2);
        if (zA) {
            this.b.a();
        }
        if (th instanceof Error) {
            throw ((Error) th);
        }
        return zA;
    }

    static final class a<V> extends AbstractQueuedSynchronizer {
        private V a;
        private Throwable b;

        a() {
        }

        @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
        protected final int tryAcquireShared(int i) {
            return b() ? 1 : -1;
        }

        @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
        protected final boolean tryReleaseShared(int i) {
            setState(i);
            return true;
        }

        final V a() throws ExecutionException {
            int state = getState();
            if (state != 2) {
                if (state == 4) {
                    throw new CancellationException("Task was cancelled.");
                }
                throw new IllegalStateException("Error, synchronizer in invalid state: ".concat(String.valueOf(state)));
            }
            if (this.b != null) {
                throw new ExecutionException(this.b);
            }
            return this.a;
        }

        final boolean b() {
            return (getState() & 6) != 0;
        }

        final boolean c() {
            return getState() == 4;
        }

        final boolean a(@Nullable V v, @Nullable Throwable th, int i) {
            boolean zCompareAndSetState = compareAndSetState(0, 1);
            if (zCompareAndSetState) {
                this.a = v;
                this.b = th;
                releaseShared(i);
            } else if (getState() == 1) {
                acquireShared(-1);
            }
            return zCompareAndSetState;
        }
    }
}
