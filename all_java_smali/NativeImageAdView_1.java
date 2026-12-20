package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.TextView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class NativeImageAdView extends v<bh> {
    private TextView a;
    private MediaView b;

    public NativeImageAdView(Context context) {
        super(context);
    }

    public NativeImageAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public NativeImageAdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Deprecated
    public void setFeedbackView(Button button) {
        this.a = button;
    }

    public void setFeedbackTextView(TextView textView) {
        this.a = textView;
    }

    public void setMediaView(MediaView mediaView) {
        this.b = mediaView;
    }

    final TextView a() {
        return this.a;
    }

    final MediaView b() {
        return this.b;
    }
}
