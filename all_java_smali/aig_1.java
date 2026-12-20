package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aig extends ain<ImageView, ala> {
    private final com.yandex.mobile.ads.nativeads.j a;
    private final aiv b;

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* synthetic */ boolean a(View view, ala alaVar) {
        Drawable drawable = ((ImageView) view).getDrawable();
        return this.b.a(drawable, alaVar);
    }

    public aig(ImageView imageView, com.yandex.mobile.ads.nativeads.j jVar) {
        super(imageView);
        this.a = jVar;
        this.b = new aiv(jVar);
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final void a(ImageView imageView) {
        imageView.setImageDrawable(null);
        super.a(imageView);
    }

    @Override // com.yandex.mobile.ads.impl.ain
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void b(ImageView imageView, ala alaVar) {
        Bitmap bitmapA = this.a.a(alaVar);
        if (bitmapA != null) {
            imageView.setImageBitmap(bitmapA);
        }
    }
}
