package com.yandex.mobile.ads.impl;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class lm {
    public static final lm a = new lm();
    public final float b;
    public final float c;
    public final boolean d;
    private final int e;

    private lm() {
        this(1.0f, 1.0f, false);
    }

    public lm(float f, float f2, boolean z) {
        xu.a(f > 0.0f);
        xu.a(f2 > 0.0f);
        this.b = f;
        this.c = f2;
        this.d = z;
        this.e = Math.round(f * 1000.0f);
    }

    public final long a(long j) {
        return j * ((long) this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            lm lmVar = (lm) obj;
            if (this.b == lmVar.b && this.c == lmVar.c && this.d == lmVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Float.floatToRawIntBits(this.b) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + Float.floatToRawIntBits(this.c)) * 31) + (this.d ? 1 : 0);
    }
}
