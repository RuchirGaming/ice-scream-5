package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ar, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0477Ar {
    public final int A00;
    public final FL A01;

    public C0477Ar(int i, FL fl) {
        this.A00 = i;
        this.A01 = fl;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0477Ar c0477Ar = (C0477Ar) obj;
        return this.A00 == c0477Ar.A00 && this.A01.equals(c0477Ar.A01);
    }

    public final int hashCode() {
        return (this.A00 * 31) + this.A01.hashCode();
    }
}
