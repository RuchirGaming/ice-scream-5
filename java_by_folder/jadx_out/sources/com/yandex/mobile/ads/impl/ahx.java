package com.yandex.mobile.ads.impl;

import android.widget.FrameLayout;
import android.widget.ImageView;
import com.yandex.mobile.ads.nativeads.MediaView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ahx implements ahv {
    private final aia a;
    private final ahy b = new ahy();
    private final ahz c = new ahz();

    public ahx(aa<?> aaVar) {
        this.a = new aia(aaVar);
    }

    @Override // com.yandex.mobile.ads.impl.ahv
    public final aih a(MediaView mediaView, hg hgVar, com.yandex.mobile.ads.nativeads.j jVar, az azVar, ald aldVar) {
        aih aipVar;
        if (aldVar != null) {
            if (aldVar.b() != null) {
                return this.a.a(mediaView, hgVar);
            }
            if (aldVar.a() == null) {
                if (aldVar.c() != null) {
                    ImageView imageView = new ImageView(mediaView.getContext());
                    mediaView.removeAllViews();
                    imageView.setAdjustViewBounds(true);
                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    mediaView.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
                    aipVar = new aip(mediaView, new aig(imageView, jVar));
                }
            } else {
                gk gkVar = new gk(mediaView.getContext(), azVar);
                mediaView.removeAllViews();
                mediaView.addView(gkVar, new FrameLayout.LayoutParams(-1, -1));
                aipVar = new aiq(mediaView, new aij(gkVar));
            }
            return aipVar;
        }
        return null;
    }
}
