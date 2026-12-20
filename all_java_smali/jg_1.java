package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.InitializationListener;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class jg {
    private static final Object a = new Object();
    private static volatile jg b;
    private final Executor c = aj.a().b();
    private volatile boolean d;

    static /* synthetic */ boolean a(jg jgVar) {
        jgVar.d = false;
        return false;
    }

    private jg() {
    }

    public static jg a() {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    b = new jg();
                }
            }
        }
        return b;
    }

    public final void a(Context context, InitializationListener initializationListener) {
        synchronized (a) {
            jf jfVar = new jf(initializationListener);
            if (!this.d) {
                this.d = true;
                this.c.execute(new jh(context, this.c, new a(jfVar)));
            } else {
                jfVar.onInitializationCompleted();
            }
        }
    }

    private class a implements ji.a {
        private final InitializationListener b;

        a(InitializationListener initializationListener) {
            this.b = initializationListener;
        }

        @Override // com.yandex.mobile.ads.impl.ji.a
        public final void a(hq hqVar, hr hrVar) {
            synchronized (jg.a) {
                this.b.onInitializationCompleted();
            }
        }

        @Override // com.yandex.mobile.ads.impl.ji.a
        public final void a(u uVar) {
            synchronized (jg.a) {
                this.b.onInitializationCompleted();
                jg.a(jg.this);
            }
        }
    }
}
