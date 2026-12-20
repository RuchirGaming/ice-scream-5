package com.tapjoy.internal;

import com.ironsource.sdk.constants.Constants;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class kc implements kh {
    private static final Logger a = Logger.getLogger(kc.class.getName());
    private final kh b = new ke() { // from class: com.tapjoy.internal.kc.1
        @Override // com.tapjoy.internal.ke
        protected final void a() {
            final kc kcVar = kc.this;
            new Executor() { // from class: com.tapjoy.internal.kc.2
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    new Thread(runnable, kc.this.getClass().getSimpleName()).start();
                }
            }.execute(new Runnable() { // from class: com.tapjoy.internal.kc.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        kc.this.b();
                        c();
                        if (f() == kh.a.RUNNING) {
                            try {
                                kc.this.d();
                            } catch (Throwable th) {
                                try {
                                    kc.this.c();
                                } catch (Exception e) {
                                    kc.a.log(Level.WARNING, "Error while attempting to shut down the service after failure.", (Throwable) e);
                                }
                                throw th;
                            }
                        }
                        kc.this.c();
                        d();
                    } catch (Throwable th2) {
                        a(th2);
                        throw jt.a(th2);
                    }
                }
            });
        }

        @Override // com.tapjoy.internal.ke
        protected final void b() {
            kc.this.a();
        }
    };

    protected void a() {
    }

    protected void b() {
    }

    protected void c() {
    }

    protected abstract void d();

    public String toString() {
        return getClass().getSimpleName() + " [" + f() + Constants.RequestParameters.RIGHT_BRACKETS;
    }

    @Override // com.tapjoy.internal.kh
    public final kg<kh.a> e() {
        return this.b.e();
    }

    @Override // com.tapjoy.internal.kh
    public final kh.a f() {
        return this.b.f();
    }
}
