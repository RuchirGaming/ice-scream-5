package com.google.android.play.core.assetpacks;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class r implements com.google.android.play.core.internal.co<w> {
    private final com.google.android.play.core.internal.co<Context> a;
    private final com.google.android.play.core.internal.co<ar> b;
    private final com.google.android.play.core.internal.co<cz> c;

    public r(com.google.android.play.core.internal.co<Context> coVar, com.google.android.play.core.internal.co<ar> coVar2, com.google.android.play.core.internal.co<cz> coVar3) {
        this.a = coVar;
        this.b = coVar2;
        this.c = coVar3;
    }

    @Override // com.google.android.play.core.internal.co
    public final /* bridge */ /* synthetic */ w a() {
        w wVar = (w) (n.b(((s) this.a).a()) == null ? com.google.android.play.core.internal.cm.c(this.b).a() : com.google.android.play.core.internal.cm.c(this.c).a());
        com.google.android.play.core.internal.br.j(wVar);
        return wVar;
    }
}
