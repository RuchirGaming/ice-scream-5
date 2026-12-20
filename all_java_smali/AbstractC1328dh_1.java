package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
@Nullsafe(Nullsafe.Mode.LOCAL)
public abstract class AbstractC1328dh {

    @Nullable
    public InterfaceC1329di A00;

    public final void A00() {
        InterfaceC1329di interfaceC1329di = this.A00;
        if (interfaceC1329di != null) {
            interfaceC1329di.onStart();
        }
    }

    public final void A01() {
        InterfaceC1329di interfaceC1329di = this.A00;
        if (interfaceC1329di != null) {
            interfaceC1329di.onStop();
        }
    }

    public final void A02(InterfaceC1329di interfaceC1329di) {
        this.A00 = interfaceC1329di;
    }
}
