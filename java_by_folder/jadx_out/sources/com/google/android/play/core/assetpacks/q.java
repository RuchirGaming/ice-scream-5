package com.google.android.play.core.assetpacks;

import android.content.ComponentName;
import android.content.Context;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class q implements com.google.android.play.core.internal.co<AssetPackManager> {
    private final com.google.android.play.core.internal.co<j> a;
    private final com.google.android.play.core.internal.co<Context> b;

    public q(com.google.android.play.core.internal.co<j> coVar, com.google.android.play.core.internal.co<Context> coVar2) {
        this.a = coVar;
        this.b = coVar2;
    }

    @Override // com.google.android.play.core.internal.co
    public final /* bridge */ /* synthetic */ AssetPackManager a() {
        j jVarA = this.a.a();
        Context contextA = ((s) this.b).a();
        j jVar = jVarA;
        com.google.android.play.core.internal.br.g(contextA.getPackageManager(), new ComponentName(contextA.getPackageName(), "com.google.android.play.core.assetpacks.AssetPackExtractionService"), 4);
        PlayCoreDialogWrapperActivity.a(contextA);
        com.google.android.play.core.internal.br.j(jVar);
        return jVar;
    }
}
