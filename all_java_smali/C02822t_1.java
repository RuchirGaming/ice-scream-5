package com.facebook.ads.redexgen.X;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2t, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C02822t extends C0486Ba implements Comparable<C02822t> {
    public long A00;

    public C02822t() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(@NonNull C02822t c02822t) {
        if (A04() != c02822t.A04()) {
            return A04() ? 1 : -1;
        }
        long j = ((WZ) this).A00 - ((WZ) c02822t).A00;
        if (j == 0) {
            j = this.A00 - c02822t.A00;
            if (j == 0) {
                return 0;
            }
        }
        return j > 0 ? 1 : -1;
    }
}
