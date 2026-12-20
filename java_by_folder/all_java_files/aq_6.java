package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class aq extends ak<AssetPackStates> {
    private final List<String> c;
    private final bz d;

    aq(ar arVar, com.google.android.play.core.tasks.i<AssetPackStates> iVar, bz bzVar, List<String> list) {
        super(arVar, iVar);
        this.d = bzVar;
        this.c = list;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.play.core.assetpacks.ak, com.google.android.play.core.internal.v
    public final void b(int i, Bundle bundle) {
        super.b(i, bundle);
        this.a.e((T) AssetPackStates.c(bundle, this.d, this.c));
    }
}
