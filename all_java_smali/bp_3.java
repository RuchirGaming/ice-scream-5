package com.yandex.mobile.ads.nativeads;

import android.graphics.Bitmap;
import com.yandex.mobile.ads.impl.ala;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bp implements j {
    private Map<String, Bitmap> a;

    @Override // com.yandex.mobile.ads.nativeads.j
    public final void a(Map<String, Bitmap> map) {
        this.a = map;
    }

    @Override // com.yandex.mobile.ads.nativeads.j
    public final Bitmap a(ala alaVar) {
        String strC = alaVar.c();
        Map<String, Bitmap> map = this.a;
        if (map != null) {
            return map.get(strC);
        }
        return null;
    }
}
