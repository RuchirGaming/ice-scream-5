package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class lr {
    public static final lr a = new lr(0);
    public final int b;

    public lr(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.b == ((lr) obj).b;
    }

    public final int hashCode() {
        return this.b;
    }
}
