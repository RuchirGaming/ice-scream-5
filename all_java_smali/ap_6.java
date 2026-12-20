package com.google.android.play.core.assetpacks;

import android.os.Bundle;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class ap extends ak<AssetPackStates> {
    private final bz c;
    private final az d;

    ap(ar arVar, com.google.android.play.core.tasks.i<AssetPackStates> iVar, bz bzVar, az azVar) {
        super(arVar, iVar);
        this.c = bzVar;
        this.d = azVar;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.play.core.assetpacks.ak, com.google.android.play.core.internal.v
    public final void f(Bundle bundle, Bundle bundle2) {
        super.f(bundle, bundle2);
        this.a.e((T) AssetPackStates.d(bundle, this.c, this.d));
    }
}
