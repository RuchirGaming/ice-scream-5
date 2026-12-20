package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class agj {
    public static agi a(aa<String> aaVar) {
        bu buVarQ = aaVar.q();
        if (buVarQ != null) {
            return new agk(aaVar, buVarQ);
        }
        if (bt.NATIVE.equals(aaVar.o())) {
            return new agm();
        }
        return new agl();
    }
}
