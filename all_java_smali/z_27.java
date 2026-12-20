package com.google.android.play.core.splitinstall;

import android.content.Context;
import com.google.android.play.core.internal.br;
import com.google.android.play.core.internal.co;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class z implements co<Context> {
    private final y a;

    public z(y yVar) {
        this.a = yVar;
    }

    @Override // com.google.android.play.core.internal.co
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Context a() {
        Context contextB = this.a.b();
        br.j(contextB);
        return contextB;
    }
}
