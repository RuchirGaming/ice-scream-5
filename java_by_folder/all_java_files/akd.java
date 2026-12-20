package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class akd {
    static akc a(com.yandex.mobile.ads.nativeads.bk bkVar, List<bw> list) {
        int i;
        if (list.isEmpty()) {
            i = 50;
        } else {
            int iC = list.get(0).c();
            Iterator<bw> it = list.iterator();
            while (it.hasNext()) {
                iC = Math.max(iC, it.next().c());
            }
            i = iC;
        }
        return new akc(bkVar, i);
    }
}
