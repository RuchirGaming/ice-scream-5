package com.yandex.mobile.ads.impl;

import android.graphics.Rect;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ga {
    ga() {
    }

    private static List<Integer> b(Rect rect, List<Rect> list) {
        TreeSet treeSet = new TreeSet();
        treeSet.add(Integer.valueOf(rect.top));
        treeSet.add(Integer.valueOf(rect.bottom));
        for (Rect rect2 : list) {
            treeSet.add(Integer.valueOf(rect2.top));
            treeSet.add(Integer.valueOf(rect2.bottom));
        }
        return new ArrayList(treeSet);
    }

    private static void a(Rect rect, List<Integer> list, List<Integer> list2) {
        rect.left = Collections.binarySearch(list, Integer.valueOf(rect.left));
        rect.top = Collections.binarySearch(list2, Integer.valueOf(rect.top));
        rect.right = Collections.binarySearch(list, Integer.valueOf(rect.right));
        rect.bottom = Collections.binarySearch(list2, Integer.valueOf(rect.bottom));
    }

    static int a(Rect rect, List<Rect> list) {
        TreeSet treeSet = new TreeSet();
        treeSet.add(Integer.valueOf(rect.left));
        treeSet.add(Integer.valueOf(rect.right));
        for (Rect rect2 : list) {
            treeSet.add(Integer.valueOf(rect2.left));
            treeSet.add(Integer.valueOf(rect2.right));
        }
        ArrayList arrayList = new ArrayList(treeSet);
        List<Integer> listB = b(rect, list);
        a(rect, arrayList, listB);
        Iterator<Rect> it = list.iterator();
        while (it.hasNext()) {
            a(it.next(), arrayList, listB);
        }
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) byte.class, arrayList.size() - 1, listB.size() - 1);
        for (Rect rect3 : list) {
            for (int i = rect3.left; i < rect3.right; i++) {
                for (int i2 = rect3.top; i2 < rect3.bottom; i2++) {
                    bArr[i][i2] = 1;
                }
            }
        }
        int iIntValue = 0;
        for (int i3 = 0; i3 < arrayList.size() - 1; i3++) {
            for (int i4 = 0; i4 < listB.size() - 1; i4++) {
                if (bArr[i3][i4] == 1) {
                    iIntValue += Integer.valueOf(((Integer) arrayList.get(i3 + 1)).intValue() - ((Integer) arrayList.get(i3)).intValue()).intValue() * Integer.valueOf(listB.get(i4 + 1).intValue() - listB.get(i4).intValue()).intValue();
                }
            }
        }
        return iIntValue;
    }
}
