package com.yandex.mobile.ads.impl;

import com.ironsource.sdk.constants.Constants;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class oo {
    public static final oo a = new oo(0, 0);
    public final long b;
    public final long c;

    public oo(long j, long j2) {
        this.b = j;
        this.c = j2;
    }

    public final String toString() {
        return "[timeUs=" + this.b + ", position=" + this.c + Constants.RequestParameters.RIGHT_BRACKETS;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            oo ooVar = (oo) obj;
            if (this.b == ooVar.b && this.c == ooVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.b) * 31) + ((int) this.c);
    }
}
