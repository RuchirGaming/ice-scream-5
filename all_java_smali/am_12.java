package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class am extends ak<List<String>> {
    final /* synthetic */ ar c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    am(ar arVar, com.google.android.play.core.tasks.i<List<String>> iVar) {
        super(arVar, iVar);
        this.c = arVar;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.play.core.assetpacks.ak, com.google.android.play.core.internal.v
    public final void c(List<Bundle> list) {
        super.c(list);
        this.a.e((T) ar.v(this.c, list));
    }
}
