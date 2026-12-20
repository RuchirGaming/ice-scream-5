package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aif extends ain<TextView, akz> {
    private final com.yandex.mobile.ads.nativeads.j a;
    private final aiv b;

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* bridge */ /* synthetic */ void a(View view) {
        super.a((TextView) view);
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* synthetic */ boolean a(View view, akz akzVar) {
        TextView textView = (TextView) view;
        ala alaVarA = akzVar.a();
        if (alaVarA == null) {
            return true;
        }
        return this.b.a(textView.getBackground(), alaVarA);
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* synthetic */ void b(View view, akz akzVar) {
        Bitmap bitmapA;
        TextView textView = (TextView) view;
        ala alaVarA = akzVar.a();
        if (alaVarA == null || (bitmapA = this.a.a(alaVarA)) == null) {
            return;
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(textView.getResources(), bitmapA);
        if (Build.VERSION.SDK_INT >= 16) {
            textView.setBackground(bitmapDrawable);
        } else {
            textView.setBackgroundDrawable(bitmapDrawable);
        }
    }

    public aif(TextView textView, com.yandex.mobile.ads.nativeads.j jVar) {
        super(textView);
        this.a = jVar;
        this.b = new aiv(jVar);
    }
}
