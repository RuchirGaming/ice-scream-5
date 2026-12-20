package com.facebook.ads.redexgen.X;

import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class OF extends C9P<C04097v> {
    public final /* synthetic */ C7x A00;

    public OF(C7x c7x) {
        this.A00 = c7x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C9P
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(C04097v c04097v) {
        int iA00 = c04097v.A00();
        int iA01 = c04097v.A01();
        if (this.A00.A00 > 0 && iA00 == iA01 && iA01 > this.A00.A00) {
            return;
        }
        if (iA01 < iA00 + TJAdUnitConstants.DEFAULT_VOLUME_CHECK_INTERVAL) {
            if (iA01 == 0) {
                C7x c7x = this.A00;
                c7x.A0d(c7x.A00);
                return;
            } else {
                this.A00.A0d(iA01);
                return;
            }
        }
        this.A00.A0d(iA00);
    }

    @Override // com.facebook.ads.redexgen.X.C9P
    public final Class<C04097v> A01() {
        return C04097v.class;
    }
}
