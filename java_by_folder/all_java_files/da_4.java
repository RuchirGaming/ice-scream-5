package com.google.android.play.core.assetpacks;

import android.content.Context;
import java.io.File;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class da implements com.google.android.play.core.internal.co<cz> {
    private final com.google.android.play.core.internal.co<String> a;
    private final com.google.android.play.core.internal.co<aw> b;
    private final com.google.android.play.core.internal.co<bz> c;
    private final com.google.android.play.core.internal.co<Context> d;
    private final com.google.android.play.core.internal.co<dm> e;
    private final com.google.android.play.core.internal.co<Executor> f;

    public da(com.google.android.play.core.internal.co<String> coVar, com.google.android.play.core.internal.co<aw> coVar2, com.google.android.play.core.internal.co<bz> coVar3, com.google.android.play.core.internal.co<Context> coVar4, com.google.android.play.core.internal.co<dm> coVar5, com.google.android.play.core.internal.co<Executor> coVar6) {
        this.a = coVar;
        this.b = coVar2;
        this.c = coVar3;
        this.d = coVar4;
        this.e = coVar5;
        this.f = coVar6;
    }

    @Override // com.google.android.play.core.internal.co
    public final /* bridge */ /* synthetic */ cz a() {
        String strA = this.a.a();
        aw awVarA = this.b.a();
        bz bzVarA = this.c.a();
        Context contextA = ((s) this.d).a();
        dm dmVarA = this.e.a();
        return new cz(strA != null ? new File(contextA.getExternalFilesDir(null), strA) : contextA.getExternalFilesDir(null), awVarA, bzVarA, contextA, dmVarA, com.google.android.play.core.internal.cm.c(this.f));
    }
}
