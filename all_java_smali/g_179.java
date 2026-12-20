package com.yandex.mobile.ads.video.models.ad;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class g {
    g() {
    }

    private static Set<String> a(Creative creative) {
        HashSet hashSet = new HashSet();
        Iterator<Icon> it = creative.getIcons().iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getProgram());
        }
        return hashSet;
    }

    static List<Icon> a(Creative creative, List<Creative> list) {
        ArrayList<Icon> arrayList = new ArrayList();
        Iterator<Creative> it = list.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getIcons());
        }
        Set<String> setA = a(creative);
        ArrayList arrayList2 = new ArrayList();
        for (Icon icon : arrayList) {
            String program = icon.getProgram();
            if (!setA.contains(program)) {
                arrayList2.add(icon);
                setA.add(program);
            }
        }
        return arrayList2;
    }
}
