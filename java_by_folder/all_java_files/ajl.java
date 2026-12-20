package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ajl {
    ajl() {
    }

    static void a(com.yandex.mobile.ads.nativeads.q qVar, Map<String, Bitmap> map) {
        for (ale aleVar : qVar.c().c()) {
            List<akx> listC = aleVar.c();
            if (listC != null && !listC.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (akx akxVar : listC) {
                    Object objC = akxVar.c();
                    String strB = akxVar.b();
                    if ("image".equals(strB) && (objC instanceof ala)) {
                        if (a((ala) objC, map)) {
                            arrayList.add(akxVar);
                        }
                    } else if ("media".equals(strB) && (objC instanceof ald) && ((ald) objC).c() != null) {
                        ala alaVarC = ((ald) objC).c();
                        if (alaVarC != null && a(alaVarC, map)) {
                            arrayList.add(akxVar);
                        }
                    } else {
                        arrayList.add(akxVar);
                    }
                }
                aleVar.a(arrayList);
            }
        }
    }

    private static boolean a(ala alaVar, Map<String, Bitmap> map) {
        return a(map.get(alaVar.c()));
    }

    private static boolean a(Bitmap bitmap) {
        return bitmap != null && bitmap.getWidth() > 1 && bitmap.getHeight() > 1;
    }
}
