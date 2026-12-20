package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class HH {
    public final int A00;
    public final HE A01;

    @Nullable
    public final Object A02;
    public final C0469Ai[] A03;

    public HH(C0469Ai[] c0469AiArr, HD[] hdArr, @Nullable Object obj) {
        this.A03 = c0469AiArr;
        this.A01 = new HE(hdArr);
        this.A02 = obj;
        this.A00 = c0469AiArr.length;
    }

    public final boolean A00(int i) {
        return this.A03[i] != null;
    }

    public final boolean A01(HH hh) {
        if (hh == null || hh.A01.A01 != this.A01.A01) {
            return false;
        }
        for (int i = 0; i < this.A01.A01; i++) {
            if (!A02(hh, i)) {
                return false;
            }
        }
        return true;
    }

    public final boolean A02(HH hh, int i) {
        return hh != null && C0664Il.A0g(this.A03[i], hh.A03[i]) && C0664Il.A0g(this.A01.A00(i), hh.A01.A00(i));
    }
}
