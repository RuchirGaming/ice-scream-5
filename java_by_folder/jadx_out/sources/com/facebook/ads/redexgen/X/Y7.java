package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.os.Build;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class Y7 implements InterfaceC03766k {
    public static String[] A01 = {"Zr9pMbCXDOnIQia1rxNbs", "xgHdKmUla89dgoNlEUmYBSdthljERTVN", "t0eJ9CzsilrQTJZ3mBY5uHdLOToWpPD0", "xn7Df6Bsn6N8b", "nuXOesuXOGqaff6jWjDzzwB48Mr7m9Ru", "HD4PNhpjIErL9f7FhF1L2XB0w8jmfy8z", "GFJMAbd7JtPv78Iw3eZ5GKABpr6j7C", "a6D5eDw1EZzTAa7WvhZLV0FGc6KUpGTS"};
    public final /* synthetic */ C1053Xw A00;

    public Y7(C1053Xw c1053Xw) {
        this.A00 = c1053Xw;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    @SuppressLint({"MissingPermission"})
    public final AbstractC03916z A5G() {
        if (Build.VERSION.SDK_INT < 17) {
            return this.A00.A07(EnumC03876v.A05);
        }
        boolean zA0D = AnonymousClass78.A0D();
        if (A01[2].charAt(7) != 's') {
            throw new RuntimeException();
        }
        A01[4] = "7cAAgCcjwnswSonydGODzEoLsKghCJb5";
        if (zA0D) {
            boolean zA0C = AnonymousClass78.A0C();
            if (A01[1].charAt(23) == 'I') {
                throw new RuntimeException();
            }
            A01[7] = "A1O8dvsw8NjieGbBncMIJ1M47KAaXmaM";
            if (zA0C) {
                return this.A00.A07(EnumC03876v.A07);
            }
        }
        if (this.A00.A00 != null) {
            C1053Xw c1053Xw = this.A00;
            return c1053Xw.A04(C1053Xw.A01(c1053Xw.A00.getAllCellInfo().get(0)));
        }
        C1053Xw c1053Xw2 = this.A00;
        EnumC03876v enumC03876v = EnumC03876v.A07;
        String[] strArr = A01;
        if (strArr[3].length() == strArr[6].length()) {
            return c1053Xw2.A07(enumC03876v);
        }
        String[] strArr2 = A01;
        strArr2[3] = "coCM9MFponCPc";
        strArr2[6] = "NV1iD8UH9ErBba9OnjbAeyrfSpL8qw";
        return c1053Xw2.A07(enumC03876v);
    }
}
