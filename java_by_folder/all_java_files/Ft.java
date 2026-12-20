package com.yandex.metrica.impl.ob;

import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ft {
    public boolean a(Map<String, String> map, C1411cu c1411cu, D d) {
        Map<String, String> map2 = d.a(map).a;
        if (C1818sd.c(map2)) {
            return true;
        }
        return map2.equals(C1388by.a(c1411cu.p));
    }

    public boolean a(Map<String, String> map, String str) {
        Map<String, String> mapA = C1388by.a(str);
        if (C1818sd.c(map)) {
            return C1818sd.c(mapA);
        }
        return mapA.equals(map);
    }

    public boolean a(Map<String, String> map, Map<String, String> map2) {
        if (C1818sd.c(map)) {
            return C1818sd.c(map2);
        }
        return map.equals(map2);
    }
}
