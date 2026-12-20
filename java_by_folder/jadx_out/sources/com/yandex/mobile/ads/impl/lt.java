package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class lt {
    public static final lt a = new lt(0, 0);
    public static final lt b = new lt(Long.MAX_VALUE, Long.MAX_VALUE);
    public static final lt c = new lt(Long.MAX_VALUE, 0);
    public static final lt d = new lt(0, Long.MAX_VALUE);
    public static final lt e = a;
    public final long f;
    public final long g;

    public lt(long j, long j2) {
        xu.a(j >= 0);
        xu.a(j2 >= 0);
        this.f = j;
        this.g = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            lt ltVar = (lt) obj;
            if (this.f == ltVar.f && this.g == ltVar.g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f) * 31) + ((int) this.g);
    }
}
