package com.yandex.mobile.ads.mediation.nativeads;

import android.graphics.Bitmap;
import com.yandex.mobile.ads.impl.ala;
import com.yandex.mobile.ads.impl.alc;
import com.yandex.mobile.ads.impl.ald;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class d {
    private final a a;

    d(a aVar) {
        this.a = aVar;
    }

    final ald a(Map<String, Bitmap> map, MediatedNativeAdImage mediatedNativeAdImage, MediatedNativeAdMedia mediatedNativeAdMedia) {
        ala alaVarA = this.a.a(map, mediatedNativeAdImage);
        alc alcVar = mediatedNativeAdMedia != null ? new alc(null, mediatedNativeAdMedia.getAspectRatio()) : null;
        if (alaVarA == null && alcVar == null) {
            return null;
        }
        return new ald(alcVar, null, alaVarA);
    }
}
