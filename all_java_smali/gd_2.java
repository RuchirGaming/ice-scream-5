package com.yandex.mobile.ads.impl;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class gd {
    gd() {
    }

    private List<View> b(View view) {
        ArrayList arrayList = new ArrayList();
        if (!fo.d(view)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (fo.h(viewGroup)) {
                    arrayList.add(viewGroup);
                } else {
                    arrayList.addAll(a(viewGroup));
                }
            } else {
                arrayList.add(view);
            }
        }
        return arrayList;
    }

    private List<View> a(ViewGroup viewGroup) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            arrayList.addAll(b(viewGroup.getChildAt(i)));
        }
        return arrayList;
    }

    private static List<View> a(View view, List<View> list) {
        if (Build.VERSION.SDK_INT < 21) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        float z = view.getZ();
        for (View view2 : list) {
            if (z <= view2.getZ()) {
                arrayList.add(view2);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v6 */
    final List<View> a(View view) {
        ArrayList arrayList = new ArrayList();
        ?? r2 = view;
        for (?? G = fo.g(view); G != 0; G = fo.g((View) G)) {
            int iIndexOfChild = G.indexOfChild(r2);
            while (true) {
                iIndexOfChild++;
                if (iIndexOfChild < G.getChildCount()) {
                    arrayList.addAll(b(G.getChildAt(iIndexOfChild)));
                }
            }
            r2 = G;
        }
        return a(view, arrayList);
    }
}
