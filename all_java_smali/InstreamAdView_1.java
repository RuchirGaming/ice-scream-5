package com.yandex.mobile.ads.instream.player.ad;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.yandex.mobile.ads.instream.view.InstreamAdControlsView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class InstreamAdView extends FrameLayout {
    private InstreamAdControlsView a;

    public InstreamAdView(Context context) {
        super(context);
    }

    public InstreamAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public InstreamAdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public InstreamAdView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    final void a(InstreamAdControlsView instreamAdControlsView) {
        this.a = instreamAdControlsView;
    }

    final InstreamAdControlsView a() {
        return this.a;
    }
}
