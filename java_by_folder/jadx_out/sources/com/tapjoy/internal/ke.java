package com.tapjoy.internal;

import com.ironsource.sdk.constants.Constants;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class ke implements kh {
    private final a b;
    private final a c;
    private final ReentrantLock a = new ReentrantLock();
    private kh.a d = kh.a.NEW;
    private boolean e = false;

    protected abstract void a();

    protected abstract void b();

    public ke() {
        byte b = 0;
        this.b = new a(this, b);
        this.c = new a(this, b);
    }

    @Override // com.tapjoy.internal.kh
    public final kg<kh.a> e() {
        this.a.lock();
        try {
            if (this.d == kh.a.NEW) {
                this.d = kh.a.STARTING;
                a();
            }
        } catch (Throwable th) {
            try {
                a(th);
            } finally {
                this.a.unlock();
            }
        }
        return this.b;
    }

    private kg<kh.a> g() {
        this.a.lock();
        try {
            if (this.d == kh.a.NEW) {
                this.d = kh.a.TERMINATED;
                this.b.a(kh.a.TERMINATED);
                this.c.a(kh.a.TERMINATED);
            } else if (this.d == kh.a.STARTING) {
                this.e = true;
                this.b.a(kh.a.STOPPING);
            } else if (this.d == kh.a.RUNNING) {
                this.d = kh.a.STOPPING;
                b();
            }
        } catch (Throwable th) {
            try {
                a(th);
            } finally {
                this.a.unlock();
            }
        }
        return this.c;
    }

    protected final void c() {
        this.a.lock();
        try {
            if (this.d != kh.a.STARTING) {
                IllegalStateException illegalStateException = new IllegalStateException("Cannot notifyStarted() when the service is " + this.d);
                a(illegalStateException);
                throw illegalStateException;
            }
            this.d = kh.a.RUNNING;
            if (this.e) {
                g();
            } else {
                this.b.a(kh.a.RUNNING);
            }
            this.a.unlock();
        } catch (Throwable th) {
            this.a.unlock();
            throw th;
        }
    }

    protected final void d() {
        this.a.lock();
        try {
            if (this.d != kh.a.STOPPING && this.d != kh.a.RUNNING) {
                IllegalStateException illegalStateException = new IllegalStateException("Cannot notifyStopped() when the service is " + this.d);
                a(illegalStateException);
                throw illegalStateException;
            }
            this.d = kh.a.TERMINATED;
            this.c.a(kh.a.TERMINATED);
            this.a.unlock();
        } catch (Throwable th) {
            this.a.unlock();
            throw th;
        }
    }

    protected final void a(Throwable th) {
        jr.a(th);
        this.a.lock();
        try {
            if (this.d == kh.a.STARTING) {
                this.b.a(th);
                this.c.a((Throwable) new Exception("Service failed to start.", th));
            } else if (this.d == kh.a.STOPPING) {
                this.c.a(th);
            } else if (this.d == kh.a.RUNNING) {
                this.c.a((Throwable) new Exception("Service failed while running", th));
            } else if (this.d == kh.a.NEW || this.d == kh.a.TERMINATED) {
                throw new IllegalStateException("Failed while in state:" + this.d, th);
            }
            this.d = kh.a.FAILED;
            this.a.unlock();
        } catch (Throwable th2) {
            this.a.unlock();
            throw th2;
        }
    }

    @Override // com.tapjoy.internal.kh
    public final kh.a f() {
        kh.a aVar;
        this.a.lock();
        try {
            if (this.e && this.d == kh.a.STARTING) {
                aVar = kh.a.STOPPING;
            } else {
                aVar = this.d;
            }
            return aVar;
        } finally {
            this.a.unlock();
        }
    }

    public String toString() {
        return getClass().getSimpleName() + " [" + f() + Constants.RequestParameters.RIGHT_BRACKETS;
    }

    class a extends kd<kh.a> {
        private a() {
        }

        /* synthetic */ a(ke keVar, byte b) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.tapjoy.internal.kd, java.util.concurrent.Future
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public kh.a get(long j, TimeUnit timeUnit) throws TimeoutException {
            try {
                return (kh.a) super.get(j, timeUnit);
            } catch (TimeoutException unused) {
                throw new TimeoutException(ke.this.toString());
            }
        }
    }
}
