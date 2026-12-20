package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class XF implements InterfaceC0713Kl {
    @Override // com.facebook.ads.redexgen.X.InterfaceC0713Kl
    public final void ADg(Throwable th, Object obj) {
        if (obj instanceof C8H) {
            XT xtA5Y = ((C8H) obj).A5Y();
            if (xtA5Y != null) {
                xtA5Y.A0H(th);
                return;
            }
            return;
        }
        if (!(obj instanceof View)) {
            return;
        }
        Context context = ((View) obj).getContext();
        if (!(context instanceof XT)) {
            return;
        }
        ((XT) context).A0H(th);
    }
}
