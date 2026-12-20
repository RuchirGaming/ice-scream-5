package com.facebook.ads.redexgen.X;

import android.icu.util.TimeZone;
import android.os.Build;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1052Xv implements InterfaceC03766k {
    public final /* synthetic */ C1049Xs A00;

    public C1052Xv(C1049Xs c1049Xs) {
        this.A00 = c1049Xs;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (Build.VERSION.SDK_INT < 24) {
            return this.A00.A07(EnumC03876v.A05);
        }
        return this.A00.A08(TimeZone.getDefault().getID());
    }
}
