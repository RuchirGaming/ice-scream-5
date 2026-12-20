package com.tapjoy.internal;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class id {
    public float a;
    public int b;

    public static id a(String str) {
        if (js.c(str)) {
            return null;
        }
        try {
            id idVar = new id();
            int length = str.length() - 1;
            char cCharAt = str.charAt(length);
            if (cCharAt == 'w') {
                idVar.a = Float.valueOf(str.substring(0, length)).floatValue();
                idVar.b = 1;
            } else if (cCharAt == 'h') {
                idVar.a = Float.valueOf(str.substring(0, length)).floatValue();
                idVar.b = 2;
            } else {
                idVar.a = Float.valueOf(str).floatValue();
                idVar.b = 0;
            }
            return idVar;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public final float a(float f, float f2) {
        int i = this.b;
        if (i == 1) {
            return (this.a * f) / 100.0f;
        }
        if (i == 2) {
            return (this.a * f2) / 100.0f;
        }
        return this.a;
    }
}
