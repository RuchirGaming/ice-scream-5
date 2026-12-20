package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.TextureView;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aqo extends FrameLayout {
    private fw a;
    private final aqy b;
    private final TextureView c;
    private final aqn d;

    aqo(Context context, aqy aqyVar, TextureView textureView, aqn aqnVar) {
        super(context);
        this.b = aqyVar;
        this.c = textureView;
        this.d = aqnVar;
        this.a = new fy();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected final void onMeasure(int i, int i2) {
        fw.a aVarA = this.a.a(i, i2);
        super.onMeasure(aVarA.a, aVarA.b);
    }

    public final void setAspectRatio(float f) {
        this.a = new fx(f);
    }

    public final aqy a() {
        return this.b;
    }

    public final TextureView b() {
        return this.c;
    }

    public final aqn c() {
        return this.d;
    }
}
