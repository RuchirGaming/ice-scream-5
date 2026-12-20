package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aie extends ain<TextView, aky> {
    @Override // com.yandex.mobile.ads.impl.ain
    public final /* synthetic */ void a(View view) {
        TextView textView = (TextView) view;
        textView.setText("");
        super.a(textView);
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* synthetic */ boolean a(View view, aky akyVar) {
        TextView textView = (TextView) view;
        aky akyVar2 = akyVar;
        if (com.yandex.mobile.ads.nativeads.bb.a.TEXT == akyVar2.b()) {
            return textView.getText().toString().equals(akyVar2.a());
        }
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* synthetic */ void b(View view, aky akyVar) {
        TextView textView = (TextView) view;
        aky akyVar2 = akyVar;
        if (com.yandex.mobile.ads.nativeads.bb.a.TEXT == akyVar2.b()) {
            textView.setText(akyVar2.a());
        }
    }

    public aie(TextView textView) {
        super(textView);
    }
}
