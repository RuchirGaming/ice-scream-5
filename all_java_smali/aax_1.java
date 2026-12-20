package com.yandex.mobile.ads.impl;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aax {

    public interface a {
        boolean h();
    }

    public static <T extends View & a> boolean a(T t) {
        return t.h() && t.hasWindowFocus() && !fo.d(t);
    }
}
