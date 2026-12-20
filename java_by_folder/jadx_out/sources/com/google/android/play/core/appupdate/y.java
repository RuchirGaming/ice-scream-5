package com.google.android.play.core.appupdate;

import android.content.Context;
import com.google.android.play.core.internal.cm;
import com.google.android.play.core.internal.co;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class y {
    private co<Context> a;
    private co<r> b;
    private co<p> c;
    private co<a> d;
    private co<e> e;
    private co<AppUpdateManager> f;

    /* synthetic */ y(g gVar) {
        i iVar = new i(gVar);
        this.a = iVar;
        co<r> coVarB = cm.b(new s(iVar));
        this.b = coVarB;
        this.c = cm.b(new q(this.a, coVarB));
        co<a> coVarB2 = cm.b(new b(this.a));
        this.d = coVarB2;
        co<e> coVarB3 = cm.b(new f(this.c, coVarB2, this.a));
        this.e = coVarB3;
        this.f = cm.b(new h(coVarB3));
    }

    public final AppUpdateManager a() {
        return this.f.a();
    }
}
