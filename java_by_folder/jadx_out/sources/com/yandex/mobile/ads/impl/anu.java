package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class anu {
    public static List<ala> a(ale aleVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(a(aleVar.a()));
        arrayList.addAll(a(aleVar.c()));
        return arrayList;
    }

    private static List<ala> a(List<akx> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<akx> it = list.iterator();
            while (it.hasNext()) {
                arrayList.addAll(a(it.next().d()));
            }
        }
        return arrayList;
    }

    private static List<ala> a(alb albVar) {
        List<ali> listA;
        ArrayList arrayList = new ArrayList();
        if (albVar != null && (listA = albVar.a()) != null) {
            for (ali aliVar : listA) {
                if (aliVar instanceof alo) {
                    arrayList.addAll(a((alo) aliVar));
                }
            }
        }
        return arrayList;
    }

    private static List<ala> a(alo aloVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<alp> it = aloVar.b().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().c().a());
        }
        return arrayList;
    }
}
