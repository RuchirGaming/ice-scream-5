package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aps {
    private final apu a;

    public aps(Context context, hg hgVar, aa aaVar) {
        this.a = new apu(context, hgVar, aaVar);
    }

    public final apq a(avo<apm> avoVar) {
        apx apxVarA = apw.a().a(avoVar);
        if (apxVarA != null && !apxVarA.h()) {
            return apxVarA;
        }
        apx apxVarA2 = this.a.a();
        apw.a().a(avoVar, apxVarA2);
        return apxVarA2;
    }
}
