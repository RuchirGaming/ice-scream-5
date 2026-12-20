package com.facebook.ads.redexgen.X;

import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class RY extends QY {
    public final /* synthetic */ AnonymousClass84 A00;

    public RY(AnonymousClass84 anonymousClass84) {
        this.A00 = anonymousClass84;
    }

    @Override // com.facebook.ads.redexgen.X.QY
    public final void A03() {
        if (!this.A00.A0D.A07()) {
            AnonymousClass84 anonymousClass84 = this.A00;
            anonymousClass84.setImpressionRecordingFlag(anonymousClass84.A0D);
            if (!TextUtils.isEmpty(this.A00.A0A)) {
                ((T4) ((T4) this.A00)).A0A.A8v(this.A00.A0A, new C0796Nu().A03(this.A00.A09).A02(this.A00.A0D).A04(((T4) ((T4) this.A00)).A08.A0T()).A05());
                this.A00.A0C.A0D().A2Y();
                AnonymousClass26.A00(this.A00.A03.A0S());
            }
        }
    }
}
