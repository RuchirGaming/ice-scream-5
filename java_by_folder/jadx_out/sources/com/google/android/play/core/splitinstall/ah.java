package com.google.android.play.core.splitinstall;

import android.os.RemoteException;
import com.google.android.play.core.internal.bv;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class ah extends com.google.android.play.core.internal.ah {
    final /* synthetic */ List a;
    final /* synthetic */ com.google.android.play.core.tasks.i b;
    final /* synthetic */ av c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ah(av avVar, com.google.android.play.core.tasks.i iVar, List list, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.c = avVar;
        this.a = list;
        this.b = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        try {
            ((bv) this.c.a.c()).i(this.c.d, av.j(this.a), av.l(), new ao(this.c, this.b));
        } catch (RemoteException e) {
            av.b.c(e, "deferredLanguageInstall(%s)", this.a);
            this.b.d(new RuntimeException(e));
        }
    }
}
