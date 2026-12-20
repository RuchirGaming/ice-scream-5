package com.fyber.inneractive.sdk.player.c.d.a;

import com.fyber.inneractive.sdk.player.c.d.n;
import com.fyber.inneractive.sdk.player.c.k.k;
import com.fyber.inneractive.sdk.player.c.l;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
abstract class d {
    protected final n b;

    protected abstract void a(k kVar, long j) throws l;

    protected abstract boolean a(k kVar) throws l;

    public static final class a extends l {
        public a(String str) {
            super(str);
        }
    }

    protected d(n nVar) {
        this.b = nVar;
    }

    public final void b(k kVar, long j) throws l {
        if (a(kVar)) {
            a(kVar, j);
        }
    }
}
