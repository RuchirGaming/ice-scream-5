package com.yandex.mobile.ads.nativeads.template;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class c {
    static final int a = Color.parseColor("#eaeaea");
    private final ImageView[] b;

    c(ImageView... imageViewArr) {
        this.b = imageViewArr;
        b();
    }

    final void a() {
        for (ImageView imageView : this.b) {
            ColorDrawable colorDrawable = (ColorDrawable) imageView.getBackground();
            Drawable drawable = imageView.getDrawable();
            if (drawable != null && colorDrawable.getAlpha() == 255) {
                a(colorDrawable, 255, 0).start();
                a(drawable, 0, 255).start();
            }
        }
    }

    private void b() {
        for (ImageView imageView : this.b) {
            if (imageView != null) {
                if (imageView.getDrawable() != null) {
                    imageView.setBackgroundColor(0);
                } else {
                    imageView.setBackgroundColor(a);
                }
            }
        }
    }

    private static ObjectAnimator a(Drawable drawable, int i, int i2) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(drawable, PropertyValuesHolder.ofInt("alpha", i, i2));
        objectAnimatorOfPropertyValuesHolder.setTarget(drawable);
        objectAnimatorOfPropertyValuesHolder.setDuration(500L);
        return objectAnimatorOfPropertyValuesHolder;
    }
}
