package com.google.android.play.core.splitinstall;

import android.os.RemoteException;
import com.google.android.play.core.internal.bv;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class af extends com.google.android.play.core.internal.ah {
    final /* synthetic */ List a;
    final /* synthetic */ com.google.android.play.core.tasks.i b;
    final /* synthetic */ av c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    af(av avVar, com.google.android.play.core.tasks.i iVar, List list, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.c = avVar;
        this.a = list;
        this.b = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        try {
            ((bv) this.c.a.c()).g(this.c.d, av.i(this.a), av.l(), new aq(this.c, this.b));
        } catch (RemoteException e) {
            av.b.c(e, "deferredUninstall(%s)", this.a);
            this.b.d(new RuntimeException(e));
        }
    }
}
