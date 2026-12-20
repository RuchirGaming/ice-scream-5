package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class alc {
    private final String a;
    private final float b;

    public alc(String str, float f) {
        this.a = str;
        this.b = f;
    }

    public final String a() {
        return this.a;
    }

    public final float b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        alc alcVar = (alc) obj;
        if (Float.compare(alcVar.b, this.b) != 0) {
            return false;
        }
        return this.a.equals(alcVar.a);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        float f = this.b;
        return iHashCode + (f != 0.0f ? Float.floatToIntBits(f) : 0);
    }
}
