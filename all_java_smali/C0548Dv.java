package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0548Dv {
    public final String A00;
    public final boolean A01;

    public C0548Dv(String str, boolean z) {
        this.A00 = str;
        this.A01 = z;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != C0548Dv.class) {
            return false;
        }
        C0548Dv c0548Dv = (C0548Dv) obj;
        return TextUtils.equals(this.A00, c0548Dv.A00) && this.A01 == c0548Dv.A01;
    }

    public final int hashCode() {
        int i = 1 * 31;
        String str = this.A00;
        int result = str == null ? 0 : str.hashCode();
        int result2 = (i + result) * 31;
        int result3 = this.A01 ? 1231 : 1237;
        return result2 + result3;
    }
}
