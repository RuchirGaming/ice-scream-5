package com.yandex.mobile.ads.mediation.banner;

import android.content.Context;
import com.yandex.mobile.ads.impl.ar;
import com.yandex.mobile.ads.impl.bo;
import com.yandex.mobile.ads.impl.hg;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class f extends bo {
    f(hg hgVar) {
        super(hgVar);
    }

    @Override // com.yandex.mobile.ads.impl.bo, com.yandex.mobile.ads.impl.bi
    public final Map<String, Object> a(Context context) {
        Map<String, Object> mapA = super.a(context);
        ar arVarB = this.a.b();
        if (arVarB != null) {
            mapA.put("width", Integer.valueOf(arVarB.b(context)));
            mapA.put("height", Integer.valueOf(arVarB.a(context)));
        }
        return mapA;
    }
}
