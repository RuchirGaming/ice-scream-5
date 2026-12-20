package com.google.android.play.core.splitinstall;

import android.os.RemoteException;
import com.google.android.play.core.internal.bv;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class al extends com.google.android.play.core.internal.ah {
    final /* synthetic */ int a;
    final /* synthetic */ com.google.android.play.core.tasks.i b;
    final /* synthetic */ av c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    al(av avVar, com.google.android.play.core.tasks.i iVar, int i, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.c = avVar;
        this.a = i;
        this.b = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        try {
            ((bv) this.c.a.c()).d(this.c.d, this.a, av.l(), new am(this.c, this.b));
        } catch (RemoteException e) {
            av.b.c(e, "cancelInstall(%d)", Integer.valueOf(this.a));
            this.b.d(new RuntimeException(e));
        }
    }
}
