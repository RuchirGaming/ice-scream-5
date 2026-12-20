package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.MobileAds;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fq {
    public static fs a() {
        String[] strArrSplit = MobileAds.getLibraryVersion().split("\\.");
        return new fs(a(strArrSplit, 0), a(strArrSplit, 1), a(strArrSplit, 2));
    }

    private static int a(String[] strArr, int i) {
        if (i < 0 || strArr.length <= i) {
            return 0;
        }
        return fc.b(strArr[i]);
    }
}
