package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aox {
    private final ka a;
    private final dv b;
    private final hg c;
    private final List<akx> d;

    public aox(Context context, hg hgVar, List<akx> list) {
        this.c = hgVar;
        this.d = list == null ? Collections.emptyList() : list;
        this.a = ka.a(context);
        this.b = new dv();
    }

    public final void a(List<String> list) {
        List<akx> list2 = this.d;
        ArrayList arrayList = new ArrayList();
        Iterator<akx> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().a());
        }
        ArrayList arrayList2 = new ArrayList(list);
        arrayList2.removeAll(arrayList);
        if (arrayList2.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        String strD = this.c.d();
        if (strD != null) {
            map.put("block_id", strD);
        }
        map.put("assets", arrayList2.toArray());
        map.putAll(dv.a(this.c.c()));
        this.a.a(new kc(kc.b.REQUIRED_ASSET_MISSING, map));
    }
}
