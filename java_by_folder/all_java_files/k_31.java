package com.google.android.play.core.assetpacks;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class k implements com.google.android.play.core.internal.co<j> {
    private final com.google.android.play.core.internal.co<bb> a;
    private final com.google.android.play.core.internal.co<w> b;
    private final com.google.android.play.core.internal.co<aw> c;
    private final com.google.android.play.core.internal.co<com.google.android.play.core.splitinstall.p> d;
    private final com.google.android.play.core.internal.co<cp> e;
    private final com.google.android.play.core.internal.co<bz> f;
    private final com.google.android.play.core.internal.co<bn> g;
    private final com.google.android.play.core.internal.co<Executor> h;
    private final com.google.android.play.core.internal.co<com.google.android.play.core.common.a> i;

    public k(com.google.android.play.core.internal.co<bb> coVar, com.google.android.play.core.internal.co<w> coVar2, com.google.android.play.core.internal.co<aw> coVar3, com.google.android.play.core.internal.co<com.google.android.play.core.splitinstall.p> coVar4, com.google.android.play.core.internal.co<cp> coVar5, com.google.android.play.core.internal.co<bz> coVar6, com.google.android.play.core.internal.co<bn> coVar7, com.google.android.play.core.internal.co<Executor> coVar8, com.google.android.play.core.internal.co<com.google.android.play.core.common.a> coVar9) {
        this.a = coVar;
        this.b = coVar2;
        this.c = coVar3;
        this.d = coVar4;
        this.e = coVar5;
        this.f = coVar6;
        this.g = coVar7;
        this.h = coVar8;
        this.i = coVar9;
    }

    @Override // com.google.android.play.core.internal.co
    public final /* bridge */ /* synthetic */ j a() {
        return new j(this.a.a(), com.google.android.play.core.internal.cm.c(this.b), this.c.a(), this.d.a(), this.e.a(), this.f.a(), this.g.a(), com.google.android.play.core.internal.cm.c(this.h), this.i.a());
    }
}
