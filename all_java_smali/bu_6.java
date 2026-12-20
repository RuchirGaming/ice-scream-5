package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class bu implements com.google.android.play.core.internal.co<bt> {
    private final com.google.android.play.core.internal.co<bb> a;
    private final com.google.android.play.core.internal.co<w> b;
    private final com.google.android.play.core.internal.co<aw> c;
    private final com.google.android.play.core.internal.co<bz> d;

    public bu(com.google.android.play.core.internal.co<bb> coVar, com.google.android.play.core.internal.co<w> coVar2, com.google.android.play.core.internal.co<aw> coVar3, com.google.android.play.core.internal.co<bz> coVar4) {
        this.a = coVar;
        this.b = coVar2;
        this.c = coVar3;
        this.d = coVar4;
    }

    @Override // com.google.android.play.core.internal.co
    public final /* bridge */ /* synthetic */ bt a() {
        return new bt(this.a.a(), com.google.android.play.core.internal.cm.c(this.b), com.google.android.play.core.internal.cm.c(this.c), this.d.a());
    }
}
