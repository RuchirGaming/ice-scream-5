package com.google.android.play.core.assetpacks;

import android.os.RemoteException;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class aa extends com.google.android.play.core.internal.ah {
    final /* synthetic */ String a;
    final /* synthetic */ com.google.android.play.core.tasks.i b;
    final /* synthetic */ ar c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    aa(ar arVar, com.google.android.play.core.tasks.i iVar, String str, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.c = arVar;
        this.a = str;
        this.b = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        try {
            ((com.google.android.play.core.internal.t) this.c.e.c()).l(this.c.c, ar.A(0, this.a), ar.C(), new ak(this.c, this.b, (short[]) null));
        } catch (RemoteException e) {
            ar.a.c(e, "removePack(%s)", this.a);
        }
    }
}
