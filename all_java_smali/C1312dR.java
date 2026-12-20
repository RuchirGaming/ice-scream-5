package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
@Nullsafe(Nullsafe.Mode.LOCAL)
public final class C1312dR {
    public final C1323dc A00;
    public final C1321da A01;

    public C1312dR(AbstractC1328dh abstractC1328dh, C1321da c1321da, C1323dc c1323dc) {
        this.A00 = c1323dc;
        this.A01 = c1321da;
        abstractC1328dh.A02(new G2(c1321da));
    }

    public static C1312dR A00(AbstractC1328dh abstractC1328dh, InterfaceC1332dl interfaceC1332dl, G3 g3) {
        C1323dc c1323dc = new C1323dc();
        return new C1312dR(abstractC1328dh, new C1321da(interfaceC1332dl, new G6(), g3, c1323dc, new Handler()), c1323dc);
    }

    public final void A01(View view) {
        this.A00.A01(view);
    }

    public final void A02(View view, C1330dj c1330dj) {
        this.A00.A02(view, c1330dj);
    }

    public final void A03(@Nullable InterfaceC1327dg interfaceC1327dg) {
        this.A01.A0B(interfaceC1327dg);
    }

    public final void A04(@Nullable InterfaceC1325de interfaceC1325de) {
        this.A01.A0C(interfaceC1325de);
    }
}
