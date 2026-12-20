package com.facebook.ads.redexgen.X;

import android.app.ActivityManager;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1144aZ implements InterfaceC03766k {
    public static String[] A01 = {"ks6FgoJovve7iHM2pZkl", "wha53u", "49wSJ7V8XkDKZTUcjMDnpoSn", "1JQ5I5ad77Yrp3ewkirQ0oRutiEmvr6i", "jAt3ZHaaMbDXz0fIQiir7V", "EKdcAjdCbYFTR4bnYqi4SV", "MwtlcC", "w1RouBmka6J1zGDRhikmrfItH78owLWg"};
    public final /* synthetic */ C1133aO A00;

    public C1144aZ(C1133aO c1133aO) {
        this.A00 = c1133aO;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (this.A00.A02 != null) {
            return this.A00.A0F(ActivityManager.isUserAMonkey());
        }
        C1133aO c1133aO = this.A00;
        EnumC03876v enumC03876v = EnumC03876v.A07;
        if (A01[2].length() == 23) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[3] = "MHidzBjnmsHNQkooJipxy3AaWgleVPOv";
        strArr[7] = "EW2Ra62KpqEXQLSIkiFDqiivYFqdEGvM";
        return c1133aO.A07(enumC03876v);
    }
}
