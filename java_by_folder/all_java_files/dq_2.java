package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.applovin.impl.adview.activity.FullscreenAdService;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class dq {
    private final dv a = new dv();
    private final ka b;
    private final aa c;
    private final hg d;
    private final kc.a e;

    public dq(Context context, hg hgVar, aa aaVar, kc.a aVar) {
        this.d = hgVar;
        this.c = aaVar;
        this.e = aVar;
        this.b = ka.a(context);
    }

    private static String[] b(List<alp> list) {
        String[] strArr = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            strArr[i] = list.get(i).b();
        }
        return strArr;
    }

    public final void a(List<alp> list) {
        fl flVar = new fl(new HashMap());
        com.yandex.mobile.ads.b bVarA = this.c.a();
        if (bVarA != null) {
            flVar.a("ad_type", bVarA.a());
        } else {
            flVar.a("ad_type");
        }
        flVar.a("block_id", this.c.d());
        flVar.a("adapter", "Yandex");
        flVar.a("ad_type_format", this.c.b());
        flVar.a("product_type", this.c.c());
        flVar.a(FullscreenAdService.DATA_KEY_AD_SOURCE, this.c.l());
        flVar.a("social_actions", b(list));
        flVar.a(dv.a(this.d.c()));
        kc.a aVar = this.e;
        if (aVar != null) {
            flVar.a(aVar.a());
        }
        this.b.a(new kc(kc.b.SHOW_SOCIAL_ACTIONS, flVar.a()));
    }
}
