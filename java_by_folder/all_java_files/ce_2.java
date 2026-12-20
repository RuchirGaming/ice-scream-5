package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ce {
    public static arn a(Context context, int i) {
        arr.a("Yandex Mobile Ads");
        arr.b = false;
        asa asaVar = new asa(new asl(context, new ass()).a());
        File fileA = ca.a(context, "mobileads-volley-cache");
        return new arn(new asc(fileA, (int) fi.a(fileA, 10485760L)), asaVar, i);
    }
}
