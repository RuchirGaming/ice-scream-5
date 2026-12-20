package com.google.android.play.core.assetpacks;

import android.os.RemoteException;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class ag extends com.google.android.play.core.internal.ah {
    final /* synthetic */ int a;
    final /* synthetic */ String b;
    final /* synthetic */ com.google.android.play.core.tasks.i c;
    final /* synthetic */ int d;
    final /* synthetic */ ar e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ag(ar arVar, com.google.android.play.core.tasks.i iVar, int i, String str, com.google.android.play.core.tasks.i iVar2, int i2) {
        super(iVar);
        this.e = arVar;
        this.a = i;
        this.b = str;
        this.c = iVar2;
        this.d = i2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        try {
            ((com.google.android.play.core.internal.t) this.e.e.c()).g(this.e.c, ar.A(this.a, this.b), ar.C(), new ao(this.e, this.c, this.a, this.b, this.d));
        } catch (RemoteException e) {
            ar.a.c(e, "notifyModuleCompleted", new Object[0]);
        }
    }
}
