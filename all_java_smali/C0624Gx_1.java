package com.facebook.ads.redexgen.X;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0624Gx implements Comparable<C0624Gx> {
    public final int A00;
    public final C0620Gt A01;

    public C0624Gx(int i, C0620Gt c0620Gt) {
        this.A00 = i;
        this.A01 = c0620Gt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(@NonNull C0624Gx c0624Gx) {
        return this.A00 - c0624Gx.A00;
    }
}
