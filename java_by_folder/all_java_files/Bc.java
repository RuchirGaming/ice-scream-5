package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import com.yandex.metrica.DeferredDeeplinkListener;
import com.yandex.metrica.DeferredDeeplinkParametersListener;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Bc {
    private final boolean a;
    private final Rc b;
    private final Ij c;
    private String d;
    private final C1632la e;
    private final Cc f;

    public Bc(Rc rc, Ij ij, Gy gy) {
        this(rc, ij, gy, ij.p());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        if ((this.a || TextUtils.isEmpty(str)) || !TextUtils.isEmpty(this.d)) {
            return;
        }
        synchronized (this) {
            this.d = str;
            this.c.r(str);
            this.e.a(this.f.a(str));
        }
    }

    private Bc(Rc rc, Ij ij, Gy gy, boolean z) {
        this(rc, ij, new C1355as(rc.b()), gy, z, new C1632la(z), new Cc());
    }

    @Deprecated
    public void a(String str) {
        this.b.a(str);
        b(str);
    }

    public synchronized void a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        try {
            this.e.a(deferredDeeplinkParametersListener);
            this.c.r();
        } catch (Throwable th) {
            this.c.r();
            throw th;
        }
    }

    Bc(Rc rc, Ij ij, C1355as c1355as, Gy gy, boolean z, C1632la c1632la, Cc cc) {
        this.b = rc;
        this.c = ij;
        String strL = ij.l();
        this.d = strL;
        this.a = z;
        this.e = c1632la;
        this.f = cc;
        if (z) {
            this.c.r(null);
            this.d = null;
        } else {
            c1632la.a(cc.a(strL));
        }
        if (this.c.q()) {
            return;
        }
        gy.execute(new Ac(this, c1355as));
    }

    public synchronized void a(DeferredDeeplinkListener deferredDeeplinkListener) {
        try {
            this.e.a(deferredDeeplinkListener);
            this.c.r();
        } catch (Throwable th) {
            this.c.r();
            throw th;
        }
    }
}
