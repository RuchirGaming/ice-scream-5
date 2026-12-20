package com.yandex.mobile.ads.impl;

import android.widget.ImageView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class alu extends asg {
    private final alt a;
    private final alv b;

    alu(arn arnVar, asg.b bVar, alt altVar, alv alvVar) {
        super(arnVar, bVar);
        this.a = altVar;
        this.b = alvVar;
    }

    @Override // com.yandex.mobile.ads.impl.asg
    public final asg.c a(String str, asg.d dVar, int i, int i2) {
        return super.a(str, dVar, this.b.a(i), i2);
    }

    @Override // com.yandex.mobile.ads.impl.asg
    public final String a(String str, int i, int i2, ImageView.ScaleType scaleType) {
        return alt.a(str, scaleType);
    }
}
