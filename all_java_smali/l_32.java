package com.google.android.play.core.splitinstall.testing;

import android.content.Context;
import com.google.android.play.core.internal.co;
import com.google.android.play.core.splitinstall.p;
import com.google.android.play.core.splitinstall.z;
import java.io.File;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class l implements co<FakeSplitInstallManager> {
    private final co<Context> a;
    private final co<File> b;
    private final co<p> c;

    public l(co<Context> coVar, co<File> coVar2, co<p> coVar3) {
        this.a = coVar;
        this.b = coVar2;
        this.c = coVar3;
    }

    @Override // com.google.android.play.core.internal.co
    public final /* bridge */ /* synthetic */ FakeSplitInstallManager a() {
        return new FakeSplitInstallManager(((z) this.a).a(), this.b.a(), this.c.a());
    }
}
