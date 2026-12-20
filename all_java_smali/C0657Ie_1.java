package com.facebook.ads.redexgen.X;

import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ie, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0657Ie implements Comparator<C0658If> {
    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compare(C0658If c0658If, C0658If c0658If2) {
        if (c0658If.A00 < c0658If2.A00) {
            return -1;
        }
        return c0658If2.A00 < c0658If.A00 ? 1 : 0;
    }
}
