package com.applovin.impl.adview;

import android.content.Context;
import android.widget.VideoView;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class AppLovinVideoView extends VideoView {
    public AppLovinVideoView(Context context, com.applovin.impl.sdk.k kVar) {
        super(context, null, 0);
    }

    public void setVideoSize(int i, int i2) {
        getHolder().setFixedSize(i, i2);
        requestLayout();
        invalidate();
    }
}
