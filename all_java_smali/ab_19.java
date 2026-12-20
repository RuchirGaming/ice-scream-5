package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class ab extends com.google.android.play.core.internal.ah {
    final /* synthetic */ List a;
    final /* synthetic */ Map b;
    final /* synthetic */ com.google.android.play.core.tasks.i c;
    final /* synthetic */ List d;
    final /* synthetic */ ar e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ab(ar arVar, com.google.android.play.core.tasks.i iVar, List list, Map map, com.google.android.play.core.tasks.i iVar2, List list2) {
        super(iVar);
        this.e = arVar;
        this.a = list;
        this.b = map;
        this.c = iVar2;
        this.d = list2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        ArrayList arrayListK = ar.k(this.a);
        try {
            com.google.android.play.core.internal.t tVar = (com.google.android.play.core.internal.t) this.e.e.c();
            String str = this.e.c;
            Bundle bundleM = ar.m(this.b);
            ar arVar = this.e;
            tVar.c(str, arrayListK, bundleM, new aq(arVar, this.c, arVar.d, this.d));
        } catch (RemoteException e) {
            ar.a.c(e, "startDownload(%s)", this.a);
            this.c.d(new RuntimeException(e));
        }
    }
}
