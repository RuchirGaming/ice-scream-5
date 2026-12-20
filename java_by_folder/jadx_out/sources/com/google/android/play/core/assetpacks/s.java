package com.google.android.play.core.assetpacks;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class s implements com.google.android.play.core.internal.co<Context> {
    private final n a;

    public s(n nVar) {
        this.a = nVar;
    }

    public static Context c(n nVar) {
        Context contextA = nVar.a();
        com.google.android.play.core.internal.br.j(contextA);
        return contextA;
    }

    @Override // com.google.android.play.core.internal.co
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Context a() {
        return c(this.a);
    }
}
