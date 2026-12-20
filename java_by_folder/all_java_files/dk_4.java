package com.google.android.play.core.assetpacks;

import java.io.File;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class dk {
    private final bb a;
    private final com.google.android.play.core.internal.ck<w> b;
    private final cp c;
    private final com.google.android.play.core.internal.ck<Executor> d;
    private final bz e;
    private final com.google.android.play.core.common.a f;

    dk(bb bbVar, com.google.android.play.core.internal.ck<w> ckVar, cp cpVar, com.google.android.play.core.internal.ck<Executor> ckVar2, bz bzVar, com.google.android.play.core.common.a aVar) {
        this.a = bbVar;
        this.b = ckVar;
        this.c = cpVar;
        this.d = ckVar2;
        this.e = bzVar;
        this.f = aVar;
    }

    public final void a(final dh dhVar) {
        Executor executorA;
        Runnable runnableA;
        File fileJ = this.a.j(dhVar.k, dhVar.a, dhVar.b);
        File fileP = this.a.p(dhVar.k, dhVar.a, dhVar.b);
        if (!fileJ.exists() || !fileP.exists()) {
            throw new bv(String.format("Cannot find pack files to move for pack %s.", dhVar.k), dhVar.j);
        }
        File fileF = this.a.f(dhVar.k, dhVar.a, dhVar.b);
        fileF.mkdirs();
        if (!fileJ.renameTo(fileF)) {
            throw new bv("Cannot move merged pack files to final location.", dhVar.j);
        }
        new File(this.a.f(dhVar.k, dhVar.a, dhVar.b), "merge.tmp").delete();
        File fileG = this.a.g(dhVar.k, dhVar.a, dhVar.b);
        fileG.mkdirs();
        if (!fileP.renameTo(fileG)) {
            throw new bv("Cannot move metadata files to final location.", dhVar.j);
        }
        if (this.f.a()) {
            executorA = this.d.a();
            runnableA = new Runnable(this, dhVar) { // from class: com.google.android.play.core.assetpacks.di
                private final dk a;
                private final dh b;

                {
                    this.a = this;
                    this.b = dhVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b(this.b);
                }
            };
        } else {
            executorA = this.d.a();
            bb bbVar = this.a;
            bbVar.getClass();
            runnableA = dj.a(bbVar);
        }
        executorA.execute(runnableA);
        this.c.f(dhVar.k, dhVar.a, dhVar.b);
        this.e.a(dhVar.k);
        this.b.a().f(dhVar.j, dhVar.k);
    }

    final /* synthetic */ void b(dh dhVar) {
        this.a.r(dhVar.k, dhVar.a, dhVar.b);
    }
}
