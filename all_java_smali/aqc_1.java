package com.yandex.mobile.ads.impl;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aqc implements View.OnClickListener {
    private final aim a;
    private final aqd b;
    private final ard c;

    public aqc(aim aimVar, aqd aqdVar, ard ardVar) {
        this.a = aimVar;
        this.b = aqdVar;
        this.c = ardVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        aqo aqoVarA = this.a.a();
        if (aqoVarA != null) {
            aqv aqvVarB = aqoVarA.c().b();
            aqvVarB.setBackground(null);
            aqvVarB.setVisibility(8);
            aqvVarB.a().setOnClickListener(null);
            this.b.a();
        }
    }
}
