package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import android.graphics.Bitmap;
import com.yandex.mobile.ads.impl.ala;
import com.yandex.mobile.ads.impl.alw;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class e implements j {
    private final Context a;

    @Override // com.yandex.mobile.ads.nativeads.j
    public final void a(Map<String, Bitmap> map) {
    }

    public e(Context context) {
        this.a = context.getApplicationContext();
    }

    @Override // com.yandex.mobile.ads.nativeads.j
    public final Bitmap a(ala alaVar) {
        alw.b bVarA = alw.a(this.a).a();
        String strC = alaVar.c();
        if (strC == null) {
            return null;
        }
        Bitmap bitmapA = bVarA.a(strC);
        if (bitmapA == null || bitmapA.getWidth() != 1 || bitmapA.getHeight() != 1) {
            return bitmapA;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapA, alaVar.a(), alaVar.b(), false);
        bVarA.a(strC, bitmapCreateScaledBitmap);
        return bitmapCreateScaledBitmap;
    }
}
