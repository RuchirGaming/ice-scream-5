package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class ad extends com.google.android.play.core.internal.ah {
    final /* synthetic */ Map a;
    final /* synthetic */ com.google.android.play.core.tasks.i b;
    final /* synthetic */ ar c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ad(ar arVar, com.google.android.play.core.tasks.i iVar, Map map, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.c = arVar;
        this.a = map;
        this.b = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        try {
            ((com.google.android.play.core.internal.t) this.c.e.c()).e(this.c.c, ar.m(this.a), new am(this.c, this.b));
        } catch (RemoteException e) {
            ar.a.c(e, "syncPacks", new Object[0]);
            this.b.d(new RuntimeException(e));
        }
    }
}
