package com.google.android.play.core.assetpacks;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class bc implements com.google.android.play.core.internal.co<bb> {
    private final com.google.android.play.core.internal.co<Context> a;
    private final com.google.android.play.core.internal.co<dm> b;

    public bc(com.google.android.play.core.internal.co<Context> coVar, com.google.android.play.core.internal.co<dm> coVar2) {
        this.a = coVar;
        this.b = coVar2;
    }

    @Override // com.google.android.play.core.internal.co
    public final /* bridge */ /* synthetic */ bb a() {
        return new bb(((s) this.a).a(), this.b.a());
    }
}
