package com.yandex.mobile.ads.interstitial.template.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.yandex.mobile.ads.impl.ad;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class MediaViewContainer extends FrameLayout {
    private final ad a;

    public MediaViewContainer(Context context) {
        super(context);
        this.a = new ad(1.7777778f);
    }

    public MediaViewContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ad(1.7777778f);
    }

    public MediaViewContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new ad(1.7777778f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.a.b(View.MeasureSpec.getSize(i)), 1073741824));
    }
}
