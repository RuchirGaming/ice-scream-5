package com.yandex.mobile.ads.mediation.nativeads;

import android.content.Context;
import android.graphics.Bitmap;
import com.yandex.mobile.ads.impl.aa;
import com.yandex.mobile.ads.impl.akx;
import com.yandex.mobile.ads.impl.ale;
import com.yandex.mobile.ads.impl.alf;
import com.yandex.mobile.ads.nativeads.NativeAdType;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class r {
    private final q a;

    r(Context context) {
        this.a = new q(context);
    }

    final aa<alf> a(MediatedNativeAd mediatedNativeAd, Map<String, Bitmap> map, NativeAdType nativeAdType) {
        List<akx> listA = this.a.a(mediatedNativeAd.getMediatedNativeAdAssets(), map);
        ale aleVar = new ale();
        aleVar.a(nativeAdType.getValue());
        aleVar.a(listA);
        alf alfVar = new alf();
        alfVar.b(Collections.singletonList(aleVar));
        return new aa.a().a(alfVar).a();
    }
}
