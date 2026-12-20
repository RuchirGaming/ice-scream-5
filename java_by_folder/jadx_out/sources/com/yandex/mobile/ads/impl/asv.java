package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class asv {
    private final com.yandex.mobile.ads.rewarded.a a;

    public asv(com.yandex.mobile.ads.rewarded.a aVar) {
        this.a = aVar;
    }

    public final asu a(Context context, hg hgVar, aa<String> aaVar) {
        by byVarR = aaVar != null ? aaVar.r() : null;
        if (byVarR == null) {
            return null;
        }
        if (byVarR.c()) {
            bz bzVarB = byVarR.b();
            if (bzVarB != null) {
                return new asw(context, hgVar, bzVarB);
            }
            return null;
        }
        bx bxVarA = byVarR.a();
        if (bxVarA != null) {
            return new ast(bxVarA, this.a);
        }
        return null;
    }
}
