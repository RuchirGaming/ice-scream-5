package com.yandex.metrica.impl.ob;

import java.util.Comparator;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1603jz implements Comparator<Map.Entry<String, String>> {
    final /* synthetic */ C1630kz a;

    C1603jz(C1630kz c1630kz) {
        this.a = c1630kz;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Map.Entry<String, String> entry, Map.Entry<String, String> entry2) {
        String value = entry.getValue();
        String value2 = entry2.getValue();
        int iD = C1662md.d(value);
        int iD2 = C1662md.d(value2);
        if (iD < iD2) {
            return -1;
        }
        return iD == iD2 ? 0 : 1;
    }
}
