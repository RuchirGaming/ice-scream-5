package com.google.android.play.core.review;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.play.core.internal.ag;
import com.google.android.play.core.tasks.i;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class g extends f<ReviewInfo> {
    g(h hVar, i iVar) {
        super(hVar, new ag("OnRequestInstallCallback"), iVar);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.play.core.review.f, com.google.android.play.core.internal.ae
    public final void b(Bundle bundle) throws RemoteException {
        super.b(bundle);
        this.b.e((T) ReviewInfo.b((PendingIntent) bundle.get("confirmation_intent")));
    }
}
