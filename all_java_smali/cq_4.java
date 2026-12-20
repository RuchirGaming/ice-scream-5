package com.google.android.play.core.assetpacks;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class cq implements com.google.android.play.core.internal.co<cp> {
    private final com.google.android.play.core.internal.co<bb> a;
    private final com.google.android.play.core.internal.co<w> b;
    private final com.google.android.play.core.internal.co<bz> c;
    private final com.google.android.play.core.internal.co<Executor> d;

    public cq(com.google.android.play.core.internal.co<bb> coVar, com.google.android.play.core.internal.co<w> coVar2, com.google.android.play.core.internal.co<bz> coVar3, com.google.android.play.core.internal.co<Executor> coVar4) {
        this.a = coVar;
        this.b = coVar2;
        this.c = coVar3;
        this.d = coVar4;
    }

    @Override // com.google.android.play.core.internal.co
    public final /* bridge */ /* synthetic */ cp a() {
        bb bbVarA = this.a.a();
        return new cp(bbVarA, com.google.android.play.core.internal.cm.c(this.b), this.c.a(), com.google.android.play.core.internal.cm.c(this.d));
    }
}
