package com.facebook.ads.redexgen.X;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0909Sf extends AbstractRunnableC0722Kv {
    public final WeakReference<QZ> A00;

    public C0909Sf(QZ qz) {
        this.A00 = new WeakReference<>(qz);
    }

    public C0909Sf(WeakReference<QZ> weakReference) {
        this.A00 = weakReference;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        QZ qz = this.A00.get();
        if (qz != null) {
            qz.A0U();
        }
    }
}
