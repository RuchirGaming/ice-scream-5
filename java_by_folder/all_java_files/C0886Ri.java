package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ri, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0886Ri implements OY {
    public final /* synthetic */ C0885Rh A00;

    public C0886Ri(C0885Rh c0885Rh) {
        this.A00 = c0885Rh;
    }

    @Override // com.facebook.ads.redexgen.X.OY
    public final void ACV(View view) {
        if (this.A00.A09) {
            this.A00.A07 = false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.OY
    public final void ACX(View view) {
        SJ sj = (SJ) view;
        sj.A0g();
        if (this.A00.A09) {
            this.A00.A07 = true;
        }
        if (this.A00.A04.A0Z() && ((Integer) sj.getTag(-1593835536)).intValue() == 0) {
            this.A00.A04.A0U();
        }
    }
}
