package com.my.target;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ad extends d<cu> {
    private ad() {
    }

    public static ad m() {
        return new ad();
    }

    @Override // com.my.target.d
    public cu a(cu cuVar, a aVar, Context context) {
        ck ckVarCr = cuVar.cr();
        if (ckVarCr == null) {
            cl clVarBQ = cuVar.bQ();
            if (clVarBQ == null || !clVarBQ.bL()) {
                return null;
            }
            return cuVar;
        }
        bo adChoices = ckVarCr.getAdChoices();
        if (adChoices == null) {
            return cuVar;
        }
        ia.b(adChoices.getIcon()).aa(context);
        return cuVar;
    }
}
