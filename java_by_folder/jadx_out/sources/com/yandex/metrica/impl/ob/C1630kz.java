package com.yandex.metrica.impl.ob;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1630kz extends AbstractC1469ez<Map<String, String>, Uy> {
    private final C1550hz b;
    private final C1550hz c;
    private Comparator<Map.Entry<String, String>> d;

    public C1630kz(int i, int i2, int i3) {
        this(i, new C1550hz(i2), new C1550hz(i3));
    }

    private Map.Entry<String, String>[] b(Map<String, String> map) {
        Set<Map.Entry<String, String>> setEntrySet = map.entrySet();
        Map.Entry<String, String>[] entryArr = (Map.Entry[]) setEntrySet.toArray(new Map.Entry[setEntrySet.size()]);
        Arrays.sort(entryArr, this.d);
        return entryArr;
    }

    public C1630kz(int i, C1550hz c1550hz, C1550hz c1550hz2) {
        super(i);
        this.d = new C1603jz(this);
        this.b = c1550hz;
        this.c = c1550hz2;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1576iz
    public C1442dz<Map<String, String>, Uy> a(Map<String, String> map) {
        HashMap map2;
        int iA;
        int i = 0;
        if (map != null) {
            map2 = new HashMap();
            Map.Entry<String, String>[] entryArrB = b(map);
            int length = entryArrB.length;
            iA = 0;
            int i2 = 0;
            boolean z = false;
            int iA2 = 0;
            while (i < length) {
                Map.Entry<String, String> entry = entryArrB[i];
                C1442dz<String, Sy> c1442dzA = this.b.a(entry.getKey());
                C1442dz<String, Sy> c1442dzA2 = this.c.a(entry.getValue());
                int iA3 = a(entry.getKey()) + a(entry.getValue());
                int iA4 = a(c1442dzA.a) + a(c1442dzA2.a);
                if (z || iA4 + iA2 > a()) {
                    i2++;
                    iA += iA3;
                    z = true;
                } else {
                    iA = iA + c1442dzA.a() + c1442dzA2.a();
                    iA2 += a(c1442dzA.a) + a(c1442dzA2.a);
                    map2.put(c1442dzA.a, c1442dzA2.a);
                }
                i++;
            }
            i = i2;
        } else {
            map2 = null;
            iA = 0;
        }
        return new C1442dz<>(map2, new Uy(i, iA));
    }

    private int a(String str) {
        return C1662md.d(str);
    }
}
