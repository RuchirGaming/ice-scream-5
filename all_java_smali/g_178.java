package com.yandex.mobile.ads.nativeads.template;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RatingBar;
import com.yandex.mobile.ads.nativeads.Rating;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class g extends RatingBar implements Rating {
    public g(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public g(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public g(Context context) {
        super(context);
    }

    @Override // com.yandex.mobile.ads.nativeads.Rating
    public void setRating(Float f) {
        super.setRating(f.floatValue());
    }

    @Override // android.widget.RatingBar, com.yandex.mobile.ads.nativeads.Rating
    public float getRating() {
        return super.getRating();
    }
}
