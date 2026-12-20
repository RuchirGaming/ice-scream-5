package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aoy {
    private final List<akx> a;

    public aoy(List<akx> list) {
        this.a = list;
    }

    public final List<String> a(com.yandex.mobile.ads.nativeads.am amVar) {
        ahm ahmVarA;
        ArrayList arrayList = new ArrayList();
        for (akx akxVar : this.a) {
            if (!akxVar.f() && ((ahmVarA = amVar.a(akxVar)) == null || !ahmVarA.b())) {
                arrayList.add(akxVar.a());
            }
        }
        return arrayList;
    }
}
