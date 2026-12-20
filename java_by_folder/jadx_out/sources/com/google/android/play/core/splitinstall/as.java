package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class as extends au<List<SplitInstallSessionState>> {
    as(av avVar, com.google.android.play.core.tasks.i<List<SplitInstallSessionState>> iVar) {
        super(avVar, iVar);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.play.core.splitinstall.au, com.google.android.play.core.internal.bx
    public final void h(List<Bundle> list) throws RemoteException {
        super.h(list);
        List arrayList = new ArrayList(list.size());
        Iterator<Bundle> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(SplitInstallSessionState.d(it.next()));
        }
        this.a.e((T) arrayList);
    }
}
