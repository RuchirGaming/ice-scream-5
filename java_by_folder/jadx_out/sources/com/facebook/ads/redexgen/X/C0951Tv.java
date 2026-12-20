package com.facebook.ads.redexgen.X;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0951Tv implements InterfaceC0687Jk {
    public WeakReference<C0939Tj> A00;

    public C0951Tv(C0939Tj c0939Tj) {
        this.A00 = new WeakReference<>(c0939Tj);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0687Jk
    public final void ABV(boolean z) {
        if (this.A00.get() != null) {
            this.A00.get().A1a(z, false);
        }
    }
}
