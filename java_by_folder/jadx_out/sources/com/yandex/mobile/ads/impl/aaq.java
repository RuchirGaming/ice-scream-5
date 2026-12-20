package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class aaq implements aao {
    private final zw a;

    aaq(zw zwVar) {
        this.a = zwVar;
    }

    @Override // com.yandex.mobile.ads.impl.aao
    public final void a(RelativeLayout relativeLayout) {
        if (Build.VERSION.SDK_INT >= 16) {
            relativeLayout.setBackground(aas.b.a);
        } else {
            relativeLayout.setBackgroundDrawable(aas.b.a);
        }
    }

    @Override // com.yandex.mobile.ads.impl.aao
    public final View a(View view, aa aaVar) {
        Context context = view.getContext();
        RelativeLayout relativeLayoutA = aas.c.a(context);
        RelativeLayout.LayoutParams layoutParamsA = aas.d.a(context, aaVar);
        int iA = fo.a(context, 45.0f);
        layoutParamsA.width = Math.min(layoutParamsA.width + iA, fo.a(context));
        layoutParamsA.height = Math.min(layoutParamsA.height + iA, fo.b(context));
        relativeLayoutA.setLayoutParams(layoutParamsA);
        relativeLayoutA.addView(view, aas.d.a(context, aaVar));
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
