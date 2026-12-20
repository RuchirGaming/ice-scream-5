package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class hs {
    private static final Object a = new Object();
    private static volatile hs b;
    private ht c;
    private Boolean e;
    private boolean g;
    private boolean f = true;
    private asm d = new aso();

    public static hs a() {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    b = new hs();
                }
            }
        }
        return b;
    }

    private hs() {
    }

    public final ht a(Context context) {
        ht htVar;
        synchronized (a) {
            if (this.c == null) {
                this.c = kk.b(context);
            }
            htVar = this.c;
        }
        return htVar;
    }

    public final void a(Context context, ht htVar) {
        synchronized (a) {
            this.c = htVar;
            kk.a(context, htVar);
        }
    }

    public final boolean b() {
        boolean z;
        synchronized (a) {
            z = this.f;
        }
        return z;
    }

    public final synchronized asm c() {
        asm asmVar;
        synchronized (a) {
            asmVar = this.d;
        }
        return asmVar;
    }

    public final void a(boolean z) {
        synchronized (a) {
            this.g = z;
        }
    }

    public final boolean d() {
        boolean z;
        synchronized (a) {
            z = this.g;
        }
        return z;
    }

    public final void b(boolean z) {
        synchronized (a) {
            this.e = Boolean.valueOf(z);
        }
    }

    public final Boolean e() {
        Boolean bool;
        synchronized (a) {
            bool = this.e;
        }
        return bool;
    }
}
