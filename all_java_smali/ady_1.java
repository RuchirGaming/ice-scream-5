package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ady {
    public static Float a(String str) {
        try {
            boolean z = true;
            float fFloatValue = aee.a(str.substring(0, str.length() - 1)).floatValue();
            if (fFloatValue < 0.0f || fFloatValue > 100.0f) {
                z = false;
            }
            if (z) {
                return Float.valueOf(fFloatValue);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
