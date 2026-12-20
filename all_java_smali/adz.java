package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class adz {
    public static Integer a(String str) {
        boolean z = true;
        try {
            int i = Integer.parseInt(str.substring(1));
            if (i <= 0) {
                z = false;
            }
            if (z) {
                return Integer.valueOf(i);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
