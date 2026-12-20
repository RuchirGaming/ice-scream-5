package com.facebook.ads.redexgen.X;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ba, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1206ba implements InterfaceC03264l {
    public final /* synthetic */ C0569Eq A00;

    public C1206ba(C0569Eq c0569Eq) {
        this.A00 = c0569Eq;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03264l
    public final void AD3(AbstractC03194e abstractC03194e, C4H c4h, C4H c4h2) {
        this.A00.A1n(abstractC03194e, c4h, c4h2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03264l
    public final void AD5(AbstractC03194e abstractC03194e, @NonNull C4H c4h, @Nullable C4H c4h2) {
        this.A00.A0r.A0c(abstractC03194e);
        this.A00.A1o(abstractC03194e, c4h, c4h2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03264l
    public final void AD7(AbstractC03194e abstractC03194e, @NonNull C4H c4h, @NonNull C4H c4h2) {
        abstractC03194e.A0Z(false);
        if (this.A00.A0C) {
            if (this.A00.A05.A0H(abstractC03194e, abstractC03194e, c4h, c4h2)) {
                this.A00.A1N();
            }
        } else {
            if (!this.A00.A05.A0G(abstractC03194e, c4h, c4h2)) {
                return;
            }
            this.A00.A1N();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03264l
    public final void AF7(AbstractC03194e abstractC03194e) {
        this.A00.A06.A1D(abstractC03194e.A0H, this.A00.A0r);
    }
}
