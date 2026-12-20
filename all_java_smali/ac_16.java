package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class ac extends com.google.android.play.core.internal.ah {
    final /* synthetic */ List a;
    final /* synthetic */ com.google.android.play.core.tasks.i b;
    final /* synthetic */ ar c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ac(ar arVar, com.google.android.play.core.tasks.i iVar, List list, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.c = arVar;
        this.a = list;
        this.b = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        try {
            ((com.google.android.play.core.internal.t) this.c.e.c()).d(this.c.c, ar.k(this.a), ar.C(), new ak(this.c, this.b, (byte[]) null));
        } catch (RemoteException e) {
            ar.a.c(e, "cancelDownloads(%s)", this.a);
        }
    }
}
