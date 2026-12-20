package com.google.android.play.core.splitinstall;

import android.content.Context;
import com.google.android.play.core.internal.co;
import java.io.File;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class aa implements co<File> {
    private final co<Context> a;

    public aa(co<Context> coVar) {
        this.a = coVar;
    }

    @Override // com.google.android.play.core.internal.co
    public final /* bridge */ /* synthetic */ File a() {
        return y.c(((z) this.a).a());
    }
}
