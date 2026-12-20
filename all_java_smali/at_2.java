package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class at {
    private final av a = av.a();
    private final au b = new au();

    public final String a(Context context) {
        return a(context, this.a.b());
    }

    public final String b(Context context) {
        return a(context, this.a.c());
    }

    private static String a(Context context, List list) {
        return TextUtils.join(",", list.subList(list.size() - Math.min(au.a(context), list.size()), list.size()));
    }
}
