package com.facebook.ads.redexgen.X;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1072Yp implements InterfaceC03766k {
    public final /* synthetic */ C1070Yn A00;

    public C1072Yp(C1070Yn c1070Yn) {
        this.A00 = c1070Yn;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (Build.VERSION.SDK_INT < 21) {
            return this.A00.A07(EnumC03876v.A05);
        }
        return this.A00.A08(Locale.getDefault().getScript());
    }
}
