package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class at extends au<Integer> {
    at(av avVar, com.google.android.play.core.tasks.i<Integer> iVar) {
        super(avVar, iVar);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.play.core.splitinstall.au, com.google.android.play.core.internal.bx
    public final void i(int i, Bundle bundle) throws RemoteException {
        super.i(i, bundle);
        this.a.e((T) Integer.valueOf(i));
    }
}
