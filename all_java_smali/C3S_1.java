package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3S, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C3S {
    public static final C3R A01;
    public final Object A00;

    static {
        if (Build.VERSION.SDK_INT >= 19) {
            A01 = new C0573Ew();
        } else if (Build.VERSION.SDK_INT >= 16) {
            A01 = new C0574Ex();
        } else {
            A01 = new C1214bi();
        }
    }

    public C3S() {
        this.A00 = A01.A9W(this);
    }

    public C3S(Object obj) {
        this.A00 = obj;
    }

    @Nullable
    public final C3Q A00(int i) {
        return null;
    }

    @Nullable
    public final C3Q A01(int i) {
        return null;
    }

    public final Object A02() {
        return this.A00;
    }

    @Nullable
    public final List<C3Q> A03(String str, int i) {
        return null;
    }

    public final boolean A04(int i, int i2, Bundle bundle) {
        return false;
    }
}
