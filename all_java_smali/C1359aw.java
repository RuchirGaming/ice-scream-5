package com.yandex.metrica.impl.ob;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.aw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1359aw {
    private final Map<Float, Integer> a = new HashMap();

    public C1359aw(TreeSet<Float> treeSet) {
        Iterator<Float> it = treeSet.descendingSet().iterator();
        int i = 0;
        while (it.hasNext()) {
            this.a.put(it.next(), Integer.valueOf(i));
            i++;
        }
    }

    public void a(Sw sw) {
        sw.s = this.a.get(sw.m);
    }
}
