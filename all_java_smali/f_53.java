package com.google.android.play.core.appupdate;

import android.content.Context;
import com.google.android.play.core.internal.co;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class f implements co<e> {
    private final co<p> a;
    private final co<a> b;
    private final co<Context> c;

    public f(co<p> coVar, co<a> coVar2, co<Context> coVar3) {
        this.a = coVar;
        this.b = coVar2;
        this.c = coVar3;
    }

    @Override // com.google.android.play.core.internal.co
    public final /* bridge */ /* synthetic */ e a() {
        return new e(this.a.a(), this.b.a(), ((i) this.c).a());
    }
}
