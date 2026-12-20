package com.yandex.mobile.ads.impl;

import android.graphics.RectF;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class hb implements hc {
    private final RectF a;
    private final int b;

    public hb(int i, RectF rectF) {
        this.b = i;
        this.a = rectF;
    }

    @Override // com.yandex.mobile.ads.impl.hc
    public final String a() {
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(this.b);
        RectF rectF = this.a;
        objArr[1] = rectF != null ? String.format("{x:%s,y:%s,width:%s,height:%s}", Float.valueOf(rectF.left), Float.valueOf(rectF.top), Float.valueOf(rectF.width()), Float.valueOf(rectF.height())) : null;
        return String.format("exposure:{exposedPercentage:%s,visibleRectangle:%s,occlusionRectangles:[]}", objArr);
    }
}
