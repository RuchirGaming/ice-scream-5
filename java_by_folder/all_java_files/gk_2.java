package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class gk extends gn {
    private final gl a;
    private fw b;

    public gk(Context context, az azVar) {
        super(context);
        this.b = new fy();
        this.a = new gl(this, azVar);
    }

    public final void c(String str) {
        this.a.b(str);
    }

    public final void setAspectRatio(float f) {
        this.b = new fx(f);
    }

    @Override // com.yandex.mobile.ads.impl.gn
    protected final void a() {
        this.a.a();
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected final void onMeasure(int i, int i2) {
        fw.a aVarA = this.b.a(i, i2);
        super.onMeasure(aVarA.a, aVarA.b);
    }

    public final void setClickListener(ajf ajfVar) {
        this.a.a(ajfVar);
    }
}
