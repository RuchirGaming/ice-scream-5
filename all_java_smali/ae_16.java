package com.google.android.play.core.splitinstall;

import android.os.RemoteException;
import com.google.android.play.core.internal.bv;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class ae extends com.google.android.play.core.internal.ah {
    final /* synthetic */ Collection a;
    final /* synthetic */ Collection b;
    final /* synthetic */ com.google.android.play.core.tasks.i c;
    final /* synthetic */ av d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ae(av avVar, com.google.android.play.core.tasks.i iVar, Collection collection, Collection collection2, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.d = avVar;
        this.a = collection;
        this.b = collection2;
        this.c = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        ArrayList arrayListI = av.i(this.a);
        arrayListI.addAll(av.j(this.b));
        try {
            ((bv) this.d.a.c()).c(this.d.d, arrayListI, av.l(), new at(this.d, this.c));
        } catch (RemoteException e) {
            av.b.c(e, "startInstall(%s,%s)", this.a, this.b);
            this.c.d(new RuntimeException(e));
        }
    }
}
