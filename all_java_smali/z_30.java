package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class z {
    private final ArrayList<bv> o;
    private final ArrayList<cx> p;
    private int q = -1;

    private z(cz czVar) {
        ArrayList<bv> arrayList = new ArrayList<>();
        for (cy cyVar : czVar.K("playheadTimerValue")) {
            if (cyVar instanceof bv) {
                arrayList.add((bv) cyVar);
            }
        }
        this.o = arrayList;
        ArrayList<cx> arrayList2 = new ArrayList<>();
        this.p = arrayList2;
        czVar.c(arrayList2);
    }

    public static z a(cz czVar) {
        return new z(czVar);
    }

    private void a(int i, bv bvVar, Context context) {
        int iBB = bvVar.bB();
        int iBC = bvVar.bC();
        if ((iBB <= i && (iBC == 0 || iBC >= i)) && (i - iBB) % bvVar.bD() == 0) {
            String strReplace = bvVar.getUrl().replace("[CONTENTPLAYHEAD]", String.valueOf(i));
            if (TextUtils.isEmpty(strReplace)) {
                return;
            }
            im.o(strReplace, context);
        }
    }

    public void a(int i, int i2, Context context) {
        if (i2 < 0 || i < 0 || i == this.q) {
            return;
        }
        this.q = i;
        if (!this.o.isEmpty() && i != 0) {
            Iterator<bv> it = this.o.iterator();
            while (it.hasNext()) {
                a(i, it.next(), context);
            }
        }
        ArrayList arrayList = new ArrayList();
        while (!this.p.isEmpty()) {
            ArrayList<cx> arrayList2 = this.p;
            if (arrayList2.get(arrayList2.size() - 1).cu() > i) {
                break;
            }
            ArrayList<cx> arrayList3 = this.p;
            arrayList.add(arrayList3.remove(arrayList3.size() - 1));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        im.a(arrayList, context);
    }
}
