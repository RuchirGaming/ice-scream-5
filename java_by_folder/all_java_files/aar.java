package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class aar implements aao {
    private final zw a;

    aar(zw zwVar) {
        this.a = zwVar;
    }

    @Override // com.yandex.mobile.ads.impl.aao
    public final void a(RelativeLayout relativeLayout) {
        if (Build.VERSION.SDK_INT >= 16) {
            relativeLayout.setBackground(aas.b.b);
        } else {
            relativeLayout.setBackgroundDrawable(aas.b.b);
        }
    }

    @Override // com.yandex.mobile.ads.impl.aao
    public final View a(View view, aa<String> aaVar) {
        Context context = view.getContext();
        RelativeLayout.LayoutParams layoutParamsA = aas.d.a();
        RelativeLayout relativeLayoutA = aas.c.a(context);
        relativeLayoutA.setLayoutParams(layoutParamsA);
        relativeLayoutA.addView(view, aas.d.a());
        relativeLayoutA.addView(this.a.a(), aas.d.a(context, view));
        return relativeLayoutA;
    }

    @Override // com.yandex.mobile.ads.impl.aao
    public final void a() {
        this.a.b();
    }

    @Override // com.yandex.mobile.ads.impl.aao
    public final void a(boolean z) {
        this.a.a(z);
    }
}
