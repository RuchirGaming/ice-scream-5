package com.yandex.mobile.ads.mediation.nativeads;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
abstract class MediatedNativeAdapter extends com.yandex.mobile.ads.mediation.base.a {
    abstract void loadAd(Context context, MediatedNativeAdapterListener mediatedNativeAdapterListener, Map<String, Object> map, Map<String, String> map2);

    MediatedNativeAdapter() {
    }
}
