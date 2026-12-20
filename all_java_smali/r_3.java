package com.yandex.mobile.ads.nativeads;

import android.text.TextUtils;
import com.yandex.mobile.ads.impl.ala;
import com.yandex.mobile.ads.impl.ale;
import com.yandex.mobile.ads.impl.anj;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class r {
    private final anj a = new anj();

    public static List<String> a(List<ale> list) {
        HashSet hashSet = new HashSet();
        Iterator<ale> it = list.iterator();
        while (it.hasNext()) {
            hashSet.addAll(a(it.next()));
        }
        return new ArrayList(hashSet);
    }

    public static List<String> a(ale aleVar) {
        HashSet hashSet = new HashSet();
        for (ala alaVar : anj.a(aleVar)) {
            if (!TextUtils.isEmpty(alaVar.d())) {
                hashSet.add(alaVar.d());
            }
        }
        return new ArrayList(hashSet);
    }
}
