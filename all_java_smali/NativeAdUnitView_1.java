package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class NativeAdUnitView extends v<ah> {
    private TextView a;

    public NativeAdUnitView(Context context) {
        super(context);
    }

    public NativeAdUnitView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public NativeAdUnitView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void setSponsoredView(TextView textView) {
        this.a = textView;
    }

    final TextView a() {
        return this.a;
    }

    @Override // com.yandex.mobile.ads.nativeads.v
    public ah getNativeAd() {
        return (ah) super.getNativeAd();
    }
}
