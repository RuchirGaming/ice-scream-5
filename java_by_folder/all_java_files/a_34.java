package com.yandex.mobile.ads.mediation.nativeads;

import android.content.Context;
import android.graphics.Bitmap;
import com.yandex.mobile.ads.impl.ala;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class a {
    private final c a;
    private final b b;

    a(Context context, c cVar) {
        this.a = cVar;
        this.b = new b(context);
    }

    final ala a(Map<String, Bitmap> map, MediatedNativeAdImage mediatedNativeAdImage) {
        if (mediatedNativeAdImage != null) {
            String url = mediatedNativeAdImage.getUrl();
            int width = mediatedNativeAdImage.getWidth();
            int height = mediatedNativeAdImage.getHeight();
            if (c.a(width, height)) {
                return a(width, height, url, this.b.a(width, height));
            }
            Bitmap bitmap = map.get(url);
            if (bitmap != null) {
                int width2 = bitmap.getWidth();
                int height2 = bitmap.getHeight();
                return a(width2, height2, url, this.b.a(width2, height2));
            }
        }
        return null;
    }

    private static ala a(int i, int i2, String str, String str2) {
        ala alaVar = new ala();
        alaVar.a(str);
        alaVar.a(i);
        alaVar.b(i2);
        alaVar.b(str2);
        return alaVar;
    }
}
