package com.google.android.play.core.review;

import android.os.RemoteException;
import com.google.android.play.core.common.PlayCoreVersion;
import com.google.android.play.core.internal.ac;
import com.google.android.play.core.internal.ah;
import com.google.android.play.core.tasks.i;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class e extends ah {
    final /* synthetic */ i a;
    final /* synthetic */ h b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    e(h hVar, i iVar, i iVar2) {
        super(iVar);
        this.b = hVar;
        this.a = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        try {
            ((ac) this.b.a.c()).c(this.b.c, PlayCoreVersion.b("review"), new g(this.b, this.a));
        } catch (RemoteException e) {
            h.b.c(e, "error requesting in-app review for %s", this.b.c);
            this.a.d(new RuntimeException(e));
        }
    }
}
