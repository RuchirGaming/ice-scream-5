package com.facebook.ads.redexgen.X;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class SW implements InterfaceC0795Nt {
    public final WeakReference<C04569v> A00;

    public SW(C04569v c04569v) {
        this.A00 = new WeakReference<>(c04569v);
    }

    public /* synthetic */ SW(C04569v c04569v, A0 a0) {
        this(c04569v);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0795Nt
    public final void AAi(boolean z) {
        C04569v c04569v = this.A00.get();
        if (c04569v != null) {
            c04569v.A04 = z;
            c04569v.A02();
        }
    }
}
