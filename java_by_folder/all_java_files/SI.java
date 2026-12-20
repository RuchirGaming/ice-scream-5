package com.facebook.ads.redexgen.X;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class SI implements InterfaceC0795Nt {
    public final WeakReference<AbstractC04479m> A00;

    public SI(AbstractC04479m abstractC04479m) {
        this.A00 = new WeakReference<>(abstractC04479m);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0795Nt
    public final void AAi(boolean z) {
        AbstractC04479m abstractC04479m = this.A00.get();
        if (abstractC04479m != null) {
            abstractC04479m.A06 = z;
            abstractC04479m.A01();
        }
    }
}
