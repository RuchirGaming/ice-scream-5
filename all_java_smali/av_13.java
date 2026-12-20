package com.yandex.mobile.ads.nativeads;

import com.yandex.mobile.ads.impl.ale;
import com.yandex.mobile.ads.impl.dv;
import com.yandex.mobile.ads.impl.hg;
import com.yandex.mobile.ads.impl.kc;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class av implements kc.a {
    private final hg a;
    private final List<ale> b;
    private final r c = new r();
    private final dv d = new dv();
    private String e;
    private bg.a f;

    av(List<ale> list, hg hgVar) {
        this.b = list;
        this.a = hgVar;
    }

    final void a(bg.a aVar) {
        this.f = aVar;
    }

    final void a(String str) {
        this.e = str;
    }

    @Override // com.yandex.mobile.ads.impl.kc.a
    public final Map<String, Object> a() {
        HashMap map = new HashMap();
        bg.a aVar = this.f;
        if (aVar != null) {
            map.put("bind_type", aVar.c);
        }
        String str = this.e;
        if (str != null) {
            map.put("native_ad_type", str);
        }
        map.putAll(dv.a(this.a.c()));
        List<String> listA = r.a(this.b);
        if (listA.size() > 0) {
            map.put("image_sizes", listA.toArray(new String[listA.size()]));
        }
        return map;
    }
}
