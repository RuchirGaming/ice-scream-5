package com.google.android.play.core.appupdate;

import android.content.Context;
import com.google.android.play.core.internal.co;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class q implements co<p> {
    private final co<Context> a;
    private final co<r> b;

    public q(co<Context> coVar, co<r> coVar2) {
        this.a = coVar;
        this.b = coVar2;
    }

    @Override // com.google.android.play.core.internal.co
    public final /* bridge */ /* synthetic */ p a() {
        return new p(((i) this.a).a(), this.b.a());
    }
}
