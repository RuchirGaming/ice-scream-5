package com.google.android.play.core.splitinstall;

import android.content.Context;
import com.google.android.play.core.internal.cm;
import com.google.android.play.core.internal.co;
import com.google.android.play.core.splitinstall.testing.FakeSplitInstallManager;
import java.io.File;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class c implements m {
    private co<Context> a;
    private co<av> b;
    private co<t> c;
    private co<p> d;
    private co<ax> e;
    private co<w> f;
    private co<File> g;
    private co<FakeSplitInstallManager> h;
    private co<i> i;
    private co<SplitInstallManager> j;

    /* synthetic */ c(y yVar) {
        z zVar = new z(yVar);
        this.a = zVar;
        this.b = cm.b(new aw(zVar));
        this.c = cm.b(new ab(yVar));
        this.d = cm.b(q.b(this.a));
        co<ax> coVarB = cm.b(new ay(this.a));
        this.e = coVarB;
        this.f = cm.b(new x(this.b, this.c, this.d, coVarB));
        co<File> coVarB2 = cm.b(new aa(this.a));
        this.g = coVarB2;
        co<FakeSplitInstallManager> coVarB3 = cm.b(new com.google.android.play.core.splitinstall.testing.l(this.a, coVarB2, this.d));
        this.h = coVarB3;
        co<i> coVarB4 = cm.b(new j(this.f, coVarB3, this.g));
        this.i = coVarB4;
        this.j = cm.b(new ac(yVar, coVarB4));
    }

    @Override // com.google.android.play.core.splitinstall.m
    public final SplitInstallManager a() {
        return this.j.a();
    }

    @Override // com.google.android.play.core.splitinstall.m
    public final File b() {
        return this.g.a();
    }
}
