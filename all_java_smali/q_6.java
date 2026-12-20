package com.yandex.mobile.ads.mediation.nativeads;

import android.content.Context;
import android.graphics.Bitmap;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.ironsource.sdk.constants.Constants;
import com.yandex.mobile.ads.impl.agt;
import com.yandex.mobile.ads.impl.agz;
import com.yandex.mobile.ads.impl.aha;
import com.yandex.mobile.ads.impl.akx;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class q {
    private final a a;
    private final d b;
    private final agt c;
    private final aha d;

    q(Context context) {
        a aVar = new a(context, new c());
        this.a = aVar;
        this.b = new d(aVar);
        this.c = new agt();
        this.d = new aha();
    }

    final List<akx> a(MediatedNativeAdAssets mediatedNativeAdAssets, Map<String, Bitmap> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(a("age", mediatedNativeAdAssets.getAge()));
        arrayList.add(a(TtmlNode.TAG_BODY, mediatedNativeAdAssets.getBody()));
        arrayList.add(a("call_to_action", mediatedNativeAdAssets.getCallToAction()));
        arrayList.add(a(Constants.RequestParameters.DOMAIN, mediatedNativeAdAssets.getDomain()));
        arrayList.add(a("favicon", this.a.a(map, mediatedNativeAdAssets.getFavicon())));
        arrayList.add(a(InMobiNetworkValues.ICON, this.a.a(map, mediatedNativeAdAssets.getIcon())));
        arrayList.add(a("media", this.b.a(map, mediatedNativeAdAssets.getImage(), mediatedNativeAdAssets.getMedia())));
        arrayList.add(a("price", mediatedNativeAdAssets.getPrice()));
        arrayList.add(a(InMobiNetworkValues.RATING, String.valueOf(mediatedNativeAdAssets.getRating())));
        arrayList.add(a("review_count", mediatedNativeAdAssets.getReviewCount()));
        arrayList.add(a("sponsored", mediatedNativeAdAssets.getSponsored()));
        arrayList.add(a("title", mediatedNativeAdAssets.getTitle()));
        arrayList.add(a("warning", mediatedNativeAdAssets.getWarning()));
        return a(arrayList);
    }

    private static List<akx> a(List<akx> list) {
        ArrayList arrayList = new ArrayList();
        for (akx akxVar : list) {
            if (akxVar != null) {
                arrayList.add(akxVar);
            }
        }
        return arrayList;
    }

    private static <T> akx a(String str, T t) {
        agz agzVarA = aha.a(str);
        if (t == null || !agzVarA.a(t)) {
            return null;
        }
        return agt.a(str).a(str, t);
    }
}
