package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import com.yandex.mobile.ads.impl.ale;
import com.yandex.mobile.ads.impl.alf;
import com.yandex.mobile.ads.impl.aok;
import com.yandex.mobile.ads.impl.aol;
import com.yandex.mobile.ads.impl.aom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class p {
    public static bn a(q qVar, ale aleVar) {
        return new bn(aleVar.c(), a(aleVar.d(), qVar.c().e()), a(aleVar.f(), qVar.c().f()), aleVar.e());
    }

    public static d a(q qVar, bn bnVar, bl blVar, u uVar, aok aokVar) {
        return new d(qVar, new al(new n(bnVar.a(), au.a())), bnVar, blVar, uVar, new aol(aokVar));
    }

    public static NativeAdUnit a(Context context, q qVar, j jVar, u uVar) {
        aok aokVar = new aok();
        ArrayList arrayList = new ArrayList();
        List<ale> listC = qVar.c().c();
        bm bmVarC = uVar.c();
        for (ale aleVar : listC) {
            bl blVarA = bmVarC.a(aleVar);
            ab abVar = new ab(context, aleVar, jVar, blVarA);
            d dVarA = a(qVar, new bn(aleVar.c(), a(aleVar.d(), (List<com.yandex.mobile.ads.impl.bw>) null), a(aleVar.f(), (List<String>) null), aleVar.e()), blVarA, uVar, aokVar);
            if (NativeAdType.CONTENT == aleVar.b()) {
                arrayList.add(new bc(context, aleVar, abVar, jVar, dVarA));
            } else if (NativeAdType.APP_INSTALL == aleVar.b()) {
                arrayList.add(new aw(context, aleVar, abVar, jVar, dVarA));
            } else if (NativeAdType.IMAGE == aleVar.b()) {
                arrayList.add(new bh(context, aleVar, abVar, jVar, dVarA));
            }
        }
        List<bg> listA = a(arrayList);
        alf alfVarC = qVar.c();
        bn bnVar = new bn(alfVarC.b(), a((Object) null, alfVarC.e()), a((Object) null, alfVarC.f()), "ad_unit");
        return new ah(context, arrayList, jVar, new d(qVar, new ai(listA, new ag(bnVar.a(), au.a())), bnVar, new ak(bnVar.a()), uVar, new aom(aokVar)));
    }

    private static List<bg> a(List<? extends NativeGenericAd> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<? extends NativeGenericAd> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((bg) ((NativeGenericAd) it.next()));
        }
        return arrayList;
    }

    private static <T> List<T> a(T t, List<T> list) {
        ArrayList arrayList = new ArrayList();
        if (t != null) {
            arrayList.add(t);
        }
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }
}
