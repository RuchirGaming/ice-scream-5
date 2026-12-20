package com.facebook.ads.redexgen.X;

import android.os.Build;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1115a6 implements InterfaceC03766k {
    public static String[] A01 = {"9CH7FUr60fjSOu0uDtam6QWrW1LAXcO0", "MGZ5NGAJYsXrcQ530Rpa4mq072uYsiXm", "FSEpTqAJrXrPXD8Cb", "YDmM9nsCETgUfJB46tzDOSpydcNxEQ3F", "VGv8Kw1xSq2totQkDwmbaDQvoJVXTwia", "PqLjk4LqC3tC9ytXEM059nB67sHSnsxP", "xjbenFCMrkBs7EfKqhSnYCZ0lRG62qii", "xgMaaa53aLKiV09tKVXK6rj7dvlbsjte"};
    public final /* synthetic */ C1112a3 A00;

    public C1115a6(C1112a3 c1112a3) {
        this.A00 = c1112a3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (Build.VERSION.SDK_INT >= 24) {
            if (this.A00.A01 != null) {
                C1112a3 c1112a3 = this.A00;
                return c1112a3.A08(c1112a3.A01.deviceProtectedDataDir);
            }
            return this.A00.A07(EnumC03876v.A07);
        }
        C1112a3 c1112a4 = this.A00;
        EnumC03876v enumC03876v = EnumC03876v.A05;
        String[] strArr = A01;
        if (strArr[4].charAt(20) == strArr[5].charAt(20)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[3] = "fnZh3TS8JAEKtifjP4n7RBztgRvZoar8";
        strArr2[2] = "4XQjD71oxr9tiB6pv";
        return c1112a4.A07(enumC03876v);
    }
}
