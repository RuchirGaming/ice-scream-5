package com.google.android.play.core.assetpacks;

import android.os.RemoteException;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class aj extends com.google.android.play.core.internal.ah {
    final /* synthetic */ com.google.android.play.core.tasks.i a;
    final /* synthetic */ ar b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    aj(ar arVar, com.google.android.play.core.tasks.i iVar, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.b = arVar;
        this.a = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        try {
            ((com.google.android.play.core.internal.t) this.b.f.c()).i(this.b.c, ar.C(), new an(this.b, this.a));
        } catch (RemoteException e) {
            ar.a.c(e, "keepAlive", new Object[0]);
        }
    }
}
