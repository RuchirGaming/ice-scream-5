package com.yandex.mobile.ads.mediation.nativeads;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.yandex.mobile.ads.impl.ala;
import com.yandex.mobile.ads.impl.aow;
import com.yandex.mobile.ads.impl.fk;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class h {
    private final aow a = new aow();
    private final c b = new c();
    private final Point c;

    h(Context context) {
        this.c = fk.j(context);
    }

    static Map<String, Bitmap> a(List<MediatedNativeAdImage> list) {
        Bitmap bitmapA;
        HashMap map = new HashMap();
        for (MediatedNativeAdImage mediatedNativeAdImage : list) {
            Drawable drawable = mediatedNativeAdImage.getDrawable();
            String url = mediatedNativeAdImage.getUrl();
            if (drawable != null && !TextUtils.isEmpty(url) && (bitmapA = aow.a(drawable)) != null) {
                map.put(url, bitmapA);
            }
        }
        return map;
    }

    final Set<ala> b(List<MediatedNativeAdImage> list) {
        HashSet hashSet = new HashSet();
        for (MediatedNativeAdImage mediatedNativeAdImage : list) {
            String url = mediatedNativeAdImage.getUrl();
            int width = mediatedNativeAdImage.getWidth();
            int height = mediatedNativeAdImage.getHeight();
            if (!TextUtils.isEmpty(url) && !c.a(width, height)) {
                ala alaVar = new ala();
                alaVar.a(url);
                alaVar.a(this.c.x);
                alaVar.b(this.c.y);
                hashSet.add(alaVar);
            }
        }
        return hashSet;
    }
}
