package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.yandex.mobile.ads.video.RequestListener;
import com.yandex.mobile.ads.video.models.vmap.Vmap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class att {
    private final cv a = new cv();
    private final awo b = new awo();
    private final atr c = new atr();

    public final arm<Vmap> a(Context context, hg hgVar, ata ataVar, Object obj, RequestListener<Vmap> requestListener) {
        String strA = ataVar.a();
        String strC = ataVar.c();
        String strB = ataVar.b();
        Map<String, String> mapA = cv.a(ataVar.d());
        hr hrVarF = hgVar.f();
        String strB2 = hrVarF.b();
        String strC2 = hrVarF.c();
        String strD = hrVarF.d();
        if (TextUtils.isEmpty(strD)) {
            strD = "https://mobile.yandexadexchange.net";
        }
        Uri.Builder builderAppendQueryParameter = Uri.parse(strD).buildUpon().appendPath(strA).appendPath("vmap").appendPath(strC).appendQueryParameter("video-category-id", strB);
        atr.a(builderAppendQueryParameter, "uuid", strB2);
        atr.a(builderAppendQueryParameter, "mauid", strC2);
        if (mapA != null) {
            for (Map.Entry<String, String> entry : mapA.entrySet()) {
                builderAppendQueryParameter.appendQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        new atq(context, hgVar).a(context, builderAppendQueryParameter);
        atx atxVar = new atx(context, builderAppendQueryParameter.build().toString(), new atp.b(requestListener), ataVar, this.b);
        atxVar.a(obj);
        return atxVar;
    }
}
