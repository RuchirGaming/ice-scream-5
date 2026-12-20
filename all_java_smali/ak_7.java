package com.google.android.play.core.splitinstall;

import android.os.RemoteException;
import com.google.android.play.core.internal.bv;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class ak extends com.google.android.play.core.internal.ah {
    final /* synthetic */ com.google.android.play.core.tasks.i a;
    final /* synthetic */ av b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ak(av avVar, com.google.android.play.core.tasks.i iVar, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.b = avVar;
        this.a = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        try {
            ((bv) this.b.a.c()).f(this.b.d, new as(this.b, this.a));
        } catch (RemoteException e) {
            av.b.c(e, "getSessionStates", new Object[0]);
            this.a.d(new RuntimeException(e));
        }
    }
}
