package com.facebook.ads.redexgen.X;

import com.yodo1.android.ops.constants.Yodo1ErrorCode;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1128aJ implements InterfaceC03766k {
    public final /* synthetic */ C1112a3 A00;

    public C1128aJ(C1112a3 c1112a3) {
        this.A00 = c1112a3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() throws Exception {
        String strA06 = this.A00.A03.A06(Yodo1ErrorCode.YODO1_ERRORCODE_SNS_UNAUTHORIZED);
        if (strA06 != null) {
            return this.A00.A08(strA06);
        }
        return this.A00.A07(EnumC03876v.A07);
    }
}
