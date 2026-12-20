package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class ar extends au<SplitInstallSessionState> {
    ar(av avVar, com.google.android.play.core.tasks.i<SplitInstallSessionState> iVar) {
        super(avVar, iVar);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.play.core.splitinstall.au, com.google.android.play.core.internal.bx
    public final void g(int i, Bundle bundle) throws RemoteException {
        super.g(i, bundle);
        this.a.e((T) SplitInstallSessionState.d(bundle));
    }
}
