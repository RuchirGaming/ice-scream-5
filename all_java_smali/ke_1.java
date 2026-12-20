package com.yandex.mobile.ads.impl;

import android.os.Build;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ke implements kg {
    private final ki a = new ki();

    ke() {
    }

    @Override // com.yandex.mobile.ads.impl.kg
    public final String a() {
        String strA;
        StringBuilder sb = new StringBuilder();
        sb.append("com.yandex.mobile.metrica.ads.sdk/" + fr.a() + ".9999");
        StringBuilder sb2 = new StringBuilder("(");
        if (Build.MODEL.startsWith(Build.MANUFACTURER)) {
            strA = ko.a(Build.MODEL);
        } else {
            strA = ko.a(Build.MANUFACTURER) + " " + Build.MODEL;
        }
        sb2.append(strA);
        sb2.append("; Android ");
        sb2.append(Build.VERSION.RELEASE);
        sb2.append(")");
        sb.append(sb2.toString());
        return sb.toString();
    }
}
