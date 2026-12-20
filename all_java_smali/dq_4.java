package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class dq implements com.google.android.play.core.internal.co<dp> {
    private final com.google.android.play.core.internal.co<bb> a;
    private final com.google.android.play.core.internal.co<w> b;

    public dq(com.google.android.play.core.internal.co<bb> coVar, com.google.android.play.core.internal.co<w> coVar2) {
        this.a = coVar;
        this.b = coVar2;
    }

    @Override // com.google.android.play.core.internal.co
    public final /* bridge */ /* synthetic */ dp a() {
        return new dp(this.a.a(), com.google.android.play.core.internal.cm.c(this.b));
    }
}
