package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.nativeads.NativeAdType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aod {
    private final com.yandex.mobile.ads.nativeads.r a = new com.yandex.mobile.ads.nativeads.r();

    public static List<String> a(aa<alf> aaVar) {
        List<ale> listD = d(aaVar);
        ArrayList arrayList = new ArrayList();
        Iterator<ale> it = listD.iterator();
        while (it.hasNext()) {
            arrayList.addAll(com.yandex.mobile.ads.nativeads.r.a(it.next()));
        }
        return arrayList;
    }

    public static List<String> b(aa<alf> aaVar) {
        List<ale> listD = d(aaVar);
        ArrayList arrayList = new ArrayList();
        Iterator<ale> it = listD.iterator();
        while (it.hasNext()) {
            NativeAdType nativeAdTypeB = it.next().b();
            if (nativeAdTypeB != null) {
                arrayList.add(nativeAdTypeB.getValue());
            }
        }
        return arrayList;
    }

    public static List<String> c(aa<alf> aaVar) {
        List<ale> listD = d(aaVar);
        ArrayList arrayList = new ArrayList();
        Iterator<ale> it = listD.iterator();
        while (it.hasNext()) {
            String strE = it.next().e();
            if (strE != null) {
                arrayList.add(strE);
            }
        }
        return arrayList;
    }

    private static List<ale> d(aa<alf> aaVar) {
        alf alfVarS = aaVar.s();
        List<ale> listC = alfVarS != null ? alfVarS.c() : null;
        return listC != null ? listC : new ArrayList();
    }
}
