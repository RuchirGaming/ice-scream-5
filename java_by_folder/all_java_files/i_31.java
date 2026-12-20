package com.google.android.play.core.appupdate;

import android.content.Context;
import com.google.android.play.core.internal.br;
import com.google.android.play.core.internal.co;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class i implements co<Context> {
    private final g a;

    public i(g gVar) {
        this.a = gVar;
    }

    @Override // com.google.android.play.core.internal.co
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Context a() {
        Context contextA = this.a.a();
        br.j(contextA);
        return contextA;
    }
}
