package com.google.android.play.core.splitinstall;

import com.google.android.play.core.internal.br;
import com.google.android.play.core.internal.co;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class ac implements co<SplitInstallManager> {
    private final y a;
    private final co<i> b;

    public ac(y yVar, co<i> coVar) {
        this.a = yVar;
        this.b = coVar;
    }

    @Override // com.google.android.play.core.internal.co
    public final /* bridge */ /* synthetic */ SplitInstallManager a() {
        i iVarA = this.b.a();
        br.j(iVarA);
        return iVarA;
    }
}
