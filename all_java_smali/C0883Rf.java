package com.facebook.ads.redexgen.X;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0883Rf extends QY {
    public final /* synthetic */ AnonymousClass85 A00;

    public C0883Rf(AnonymousClass85 anonymousClass85) {
        this.A00 = anonymousClass85;
    }

    @Override // com.facebook.ads.redexgen.X.QY
    public final void A03() {
        if (!this.A00.A0H.A07()) {
            AnonymousClass85 anonymousClass85 = this.A00;
            anonymousClass85.setImpressionRecordingFlag(anonymousClass85.A0H);
            if (!TextUtils.isEmpty(this.A00.A0C)) {
                ((T4) ((T4) this.A00)).A0A.A8v(this.A00.A0C, new C0796Nu().A03(this.A00.A0B).A02(this.A00.A0H).A04(((T4) ((T4) this.A00)).A08.A0T()).A05());
                this.A00.A0G.A0D().A2Y();
                AnonymousClass26.A00(this.A00.A04.A0S());
            }
        }
    }
}
