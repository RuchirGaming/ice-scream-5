package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aqb {
    private final aim a;
    private final ard c;
    private final aop b = new aop();
    private final aqf d = new aqf();

    public aqb(aim aimVar, aqd aqdVar) {
        this.a = aimVar;
        this.c = new ard(aimVar, aqdVar);
    }

    public final void a() {
        final aqo aqoVarA = this.a.a();
        if (aqoVarA != null) {
            final aqv aqvVarB = aqoVarA.c().b();
            this.c.a(aqvVarB);
            this.b.a(aqoVarA.b().getBitmap(), new aop.b() { // from class: com.yandex.mobile.ads.impl.aqb.1
                @Override // com.yandex.mobile.ads.impl.aop.b
                public final void a(Bitmap bitmap) {
                    aqf.a(aqoVarA, aqvVarB, bitmap);
                }
            });
        }
    }
}
