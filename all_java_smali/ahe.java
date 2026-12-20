package com.yandex.mobile.ads.impl;

import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ahe implements agz<String> {
    ahe() {
    }

    @Override // com.yandex.mobile.ads.impl.agz
    public final /* bridge */ /* synthetic */ boolean a(String str) {
        return a2(str);
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    public static boolean a2(String str) {
        return !(TextUtils.isEmpty(str) || "null".equals(str));
    }
}
