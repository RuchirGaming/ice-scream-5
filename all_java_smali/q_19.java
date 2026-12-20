package com.google.android.play.core.splitinstall;

import android.content.Context;
import com.google.android.play.core.internal.co;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class q implements co<p> {
    private final co<Context> a;

    public q(co<Context> coVar) {
        this.a = coVar;
    }

    public static q b(co<Context> coVar) {
        return new q(coVar);
    }

    @Override // com.google.android.play.core.internal.co
    public final /* bridge */ /* synthetic */ p a() {
        return new p(this.a.a());
    }
}
