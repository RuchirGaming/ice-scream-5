package com.google.android.play.core.assetpacks;

import android.os.RemoteException;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class ah extends com.google.android.play.core.internal.ah {
    final /* synthetic */ int a;
    final /* synthetic */ com.google.android.play.core.tasks.i b;
    final /* synthetic */ ar c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ah(ar arVar, com.google.android.play.core.tasks.i iVar, int i, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.c = arVar;
        this.a = i;
        this.b = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        try {
            ((com.google.android.play.core.internal.t) this.c.e.c()).h(this.c.c, ar.B(this.a), ar.C(), new ak(this.c, this.b, (int[]) null));
        } catch (RemoteException e) {
            ar.a.c(e, "notifySessionFailed", new Object[0]);
        }
    }
}
