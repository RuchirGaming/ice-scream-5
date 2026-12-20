package com.google.android.play.core.assetpacks;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class b extends com.google.android.play.core.internal.w {
    private final com.google.android.play.core.internal.ag a = new com.google.android.play.core.internal.ag("AssetPackExtractionService");
    private final Context b;
    private final AssetPackExtractionService c;
    private final bb d;

    b(Context context, AssetPackExtractionService assetPackExtractionService, bb bbVar) {
        this.b = context;
        this.c = assetPackExtractionService;
        this.d = bbVar;
    }

    @Override // com.google.android.play.core.internal.x
    public final void b(Bundle bundle, com.google.android.play.core.internal.z zVar) throws RemoteException {
        this.a.a("updateServiceState AIDL call", new Object[0]);
        if (com.google.android.play.core.internal.bz.a(this.b) && com.google.android.play.core.internal.bz.b(this.b)) {
            zVar.c(this.c.a(bundle), new Bundle());
        } else {
            zVar.d(new Bundle());
            this.c.b();
        }
    }

    @Override // com.google.android.play.core.internal.x
    public final void c(com.google.android.play.core.internal.z zVar) throws RemoteException {
        this.a.a("clearAssetPackStorage AIDL call", new Object[0]);
        if (!com.google.android.play.core.internal.bz.a(this.b) || !com.google.android.play.core.internal.bz.b(this.b)) {
            zVar.d(new Bundle());
        } else {
            this.d.x();
            zVar.e(new Bundle());
        }
    }
}
