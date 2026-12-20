package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class acv {
    private final acw a;
    private final aem b = new aem();
    private afk c;

    public acv(acw acwVar) {
        this.a = acwVar;
    }

    public final afk a() {
        if (this.c == null) {
            com.yandex.mobile.ads.instream.model.a aVarA = this.a.a();
            ArrayList arrayList = new ArrayList();
            com.yandex.mobile.ads.instream.model.b bVarA = aVarA.a();
            if (bVarA != null) {
                arrayList.add(bVarA);
            }
            Iterator<com.yandex.mobile.ads.instream.model.d> it = aVarA.b().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().a());
            }
            com.yandex.mobile.ads.instream.model.b bVarC = aVarA.c();
            if (bVarC != null) {
                arrayList.add(bVarC);
            }
            this.c = new afk(arrayList);
        }
        return this.c;
    }
}
