package com.yandex.mobile.ads.mediation.nativeads;

import android.content.Context;
import android.graphics.Bitmap;
import com.yandex.mobile.ads.impl.aa;
import com.yandex.mobile.ads.impl.alf;
import com.yandex.mobile.ads.nativeads.NativeAdType;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class g {
    private final com.yandex.mobile.ads.nativeads.i a;
    private final h b;
    private final r c;

    interface a {
        void a(aa<alf> aaVar);
    }

    g(Context context, com.yandex.mobile.ads.nativeads.i iVar, h hVar) {
        this.a = iVar;
        this.b = hVar;
        this.c = new r(context);
    }

    final void a(final MediatedNativeAd mediatedNativeAd, final NativeAdType nativeAdType, List<MediatedNativeAdImage> list, final a aVar) {
        this.a.a(this.b.b(list), new com.yandex.mobile.ads.nativeads.k() { // from class: com.yandex.mobile.ads.mediation.nativeads.g.1
            @Override // com.yandex.mobile.ads.nativeads.k
            public final void a(Map<String, Bitmap> map) {
                g.a(g.this, mediatedNativeAd, map, nativeAdType, aVar);
            }
        });
    }

    static /* synthetic */ void a(g gVar, MediatedNativeAd mediatedNativeAd, Map map, NativeAdType nativeAdType, a aVar) {
        aVar.a(gVar.c.a(mediatedNativeAd, map, nativeAdType));
    }
}
