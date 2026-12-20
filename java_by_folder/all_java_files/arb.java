package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class arb {
    private final a a;

    public arb(apq apqVar, apk apkVar) {
        this.a = new a(apqVar, apkVar);
    }

    public final void a(aqr aqrVar) {
        Button buttonA = aqrVar.a();
        buttonA.setOnClickListener(this.a);
        buttonA.setVisibility(0);
        aqrVar.b().setVisibility(0);
        aqrVar.setVisibility(0);
    }

    public static void b(aqr aqrVar) {
        Button buttonA = aqrVar.a();
        buttonA.setOnClickListener(null);
        buttonA.setVisibility(8);
        TextView textViewB = aqrVar.b();
        textViewB.setText((CharSequence) null);
        textViewB.setVisibility(8);
        aqrVar.setVisibility(8);
    }

    private static class a implements View.OnClickListener {
        private final apt a;
        private final ara b = new ara();
        private boolean c;

        a(apq apqVar, apk apkVar) {
            this.c = apkVar.a();
            this.a = new apt(apqVar);
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            boolean z = !this.c;
            this.c = z;
            this.a.a(z);
            ara.a(view, this.c);
        }
    }
}
