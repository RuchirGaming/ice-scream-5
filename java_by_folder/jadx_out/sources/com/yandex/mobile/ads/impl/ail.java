package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ail extends ain<TextView, String> {
    @Override // com.yandex.mobile.ads.impl.ain
    public final /* synthetic */ void a(View view) {
        TextView textView = (TextView) view;
        textView.setText("");
        super.a(textView);
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* synthetic */ boolean a(View view, String str) {
        return ((TextView) view).getText().toString().equalsIgnoreCase(str);
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* synthetic */ void b(View view, String str) {
        ((TextView) view).setText(str);
    }

    public ail(TextView textView) {
        super(textView);
    }
}
