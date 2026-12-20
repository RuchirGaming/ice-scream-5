package com.google.android.play.core.assetpacks;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class dl implements com.google.android.play.core.internal.co<dk> {
    private final com.google.android.play.core.internal.co<bb> a;
    private final com.google.android.play.core.internal.co<w> b;
    private final com.google.android.play.core.internal.co<cp> c;
    private final com.google.android.play.core.internal.co<Executor> d;
    private final com.google.android.play.core.internal.co<bz> e;
    private final com.google.android.play.core.internal.co<com.google.android.play.core.common.a> f;

    public dl(com.google.android.play.core.internal.co<bb> coVar, com.google.android.play.core.internal.co<w> coVar2, com.google.android.play.core.internal.co<cp> coVar3, com.google.android.play.core.internal.co<Executor> coVar4, com.google.android.play.core.internal.co<bz> coVar5, com.google.android.play.core.internal.co<com.google.android.play.core.common.a> coVar6) {
        this.a = coVar;
        this.b = coVar2;
        this.c = coVar3;
        this.d = coVar4;
        this.e = coVar5;
        this.f = coVar6;
    }

    @Override // com.google.android.play.core.internal.co
    public final /* bridge */ /* synthetic */ dk a() {
        return new dk(this.a.a(), com.google.android.play.core.internal.cm.c(this.b), this.c.a(), com.google.android.play.core.internal.cm.c(this.d), this.e.a(), this.f.a());
    }
}
