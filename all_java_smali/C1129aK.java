package com.facebook.ads.redexgen.X;

import com.yodo1.android.ops.constants.Yodo1ErrorCode;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1129aK implements InterfaceC03766k {
    public static String[] A01 = {"Yjf", "XOVitfQUgjced3EP4pTxR9JfCPrZNimg", "oba6yDpI8JhOkZT1tW78u2uvc0qfjLnV", "P0DudR6QiRsnBUUKuogjXBQdTc93lhW3", "bGr8mOattKCTE", "1b5SBqQWJyWOe", "v908sogRF2eWxcHJkGHFI", "Zt6OKsa3VoJXRparXiRDL2uvOYm8XqDs"};
    public final /* synthetic */ C1112a3 A00;

    public C1129aK(C1112a3 c1112a3) {
        this.A00 = c1112a3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() throws Exception {
        String strA06 = this.A00.A03.A06(Yodo1ErrorCode.YODO1_ERRORCODE_IMAGE_TOO_LARGE);
        if (strA06 != null) {
            C1112a3 c1112a3 = this.A00;
            if (A01[0].length() != 3) {
                throw new RuntimeException();
            }
            A01[1] = "utTbKSFu34D38IEG5HgAcdNNoC6CJDRH";
            return c1112a3.A08(strA06);
        }
        return this.A00.A07(EnumC03876v.A07);
    }
}
