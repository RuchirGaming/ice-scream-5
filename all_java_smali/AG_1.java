package com.facebook.ads.redexgen.X;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class AG implements Comparable<AG> {
    public int A00;
    public long A01;

    @Nullable
    public Object A02;
    public final C0466Af A03;

    public AG(C0466Af c0466Af) {
        this.A03 = c0466Af;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(@NonNull AG ag) {
        if ((this.A02 == null) != (ag.A02 == null)) {
            return this.A02 != null ? -1 : 1;
        }
        if (this.A02 == null) {
            return 0;
        }
        int i = this.A00 - ag.A00;
        if (i != 0) {
            return i;
        }
        return C0664Il.A07(this.A01, ag.A01);
    }

    public final void A01(int i, long j, Object obj) {
        this.A00 = i;
        this.A01 = j;
        this.A02 = obj;
    }
}
