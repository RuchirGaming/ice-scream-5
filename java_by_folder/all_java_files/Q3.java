package com.facebook.ads.redexgen.X;

import android.graphics.Paint;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class Q3 extends Paint {
    public final /* synthetic */ Q4 A00;
    public final /* synthetic */ boolean A01;

    public Q3(Q4 q4, boolean z) {
        this.A00 = q4;
        this.A01 = z;
        setStyle(Paint.Style.FILL_AND_STROKE);
        setStrokeCap(Paint.Cap.ROUND);
        setStrokeWidth(3.0f);
        setAntiAlias(true);
        setColor(this.A01 ? -1 : -10066330);
    }
}
