package com.google.android.play.core.assetpacks;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class ax implements com.google.android.play.core.internal.co<aw> {
    private final com.google.android.play.core.internal.co<Context> a;
    private final com.google.android.play.core.internal.co<cp> b;
    private final com.google.android.play.core.internal.co<bw> c;
    private final com.google.android.play.core.internal.co<w> d;
    private final com.google.android.play.core.internal.co<bz> e;
    private final com.google.android.play.core.internal.co<bn> f;
    private final com.google.android.play.core.internal.co<Executor> g;
    private final com.google.android.play.core.internal.co<Executor> h;

    public ax(com.google.android.play.core.internal.co<Context> coVar, com.google.android.play.core.internal.co<cp> coVar2, com.google.android.play.core.internal.co<bw> coVar3, com.google.android.play.core.internal.co<w> coVar4, com.google.android.play.core.internal.co<bz> coVar5, com.google.android.play.core.internal.co<bn> coVar6, com.google.android.play.core.internal.co<Executor> coVar7, com.google.android.play.core.internal.co<Executor> coVar8) {
        this.a = coVar;
        this.b = coVar2;
        this.c = coVar3;
        this.d = coVar4;
        this.e = coVar5;
        this.f = coVar6;
        this.g = coVar7;
        this.h = coVar8;
    }

    @Override // com.google.android.play.core.internal.co
    public final /* bridge */ /* synthetic */ aw a() {
        return new aw(((s) this.a).a(), this.b.a(), this.c.a(), com.google.android.play.core.internal.cm.c(this.d), this.e.a(), this.f.a(), com.google.android.play.core.internal.cm.c(this.g), com.google.android.play.core.internal.cm.c(this.h));
    }
}
