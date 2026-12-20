package com.yandex.mobile.ads.impl;

import android.R;
import android.app.ActivityManager;
import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class anr {
    private final int a;

    public anr(Context context) {
        this.a = a(context);
    }

    private static int a(Context context) {
        int iRound = Math.round(context.getResources().getDimension(R.dimen.app_icon_size));
        try {
            return ((ActivityManager) context.getSystemService("activity")).getLauncherLargeIconSize();
        } catch (Exception unused) {
            return iRound;
        }
    }

    public final List<ala> a(ale aleVar) {
        ArrayList arrayList = new ArrayList();
        a(aleVar.a(), arrayList);
        List<akx> listC = aleVar.c();
        if (listC != null) {
            Iterator<akx> it = listC.iterator();
            while (it.hasNext()) {
                a(it.next().d(), arrayList);
            }
        }
        return arrayList;
    }

    private List<ala> a(alb albVar, List<ala> list) {
        List<ali> listA;
        if (albVar != null && (listA = albVar.a()) != null) {
            for (ali aliVar : listA) {
                if (aliVar instanceof all) {
                    list.add(a(((all) aliVar).b()));
                }
            }
        }
        return list;
    }

    final ala a(String str) {
        ala alaVar = new ala();
        alaVar.a(str);
        alaVar.b(this.a);
        alaVar.a(this.a);
        return alaVar;
    }
}
