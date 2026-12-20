package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class Y4 implements InterfaceC03766k {
    public static String[] A01 = {"YvgwWocx1FADdeAzbpsmJqKucTKVrLw8", "IN5yo6alVzQxSBDS0LSAMVLc9G2MRZFn", "HAZTu6IPNZsD1qj0M1i9utr9DJx5S0QZ", "N5cGJfQ0ESKW2WKzc5hPaTPWXOaKWBwf", "tNMXMhxZjOCLmtsXwerOChNpJkA4NIz8", "qe3nCZLHllYVPimtyVQbZz0eRg0vYsPF", "hksQgw", "nUQ4NN4k5WyfvhfMBfttwidjpDAXB5K7"};
    public final /* synthetic */ C1053Xw A00;

    public Y4(C1053Xw c1053Xw) {
        this.A00 = c1053Xw;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (this.A00.A00 == null) {
            return this.A00.A07(EnumC03876v.A07);
        }
        if (Build.VERSION.SDK_INT >= 24) {
            C1053Xw c1053Xw = this.A00;
            return c1053Xw.A04(c1053Xw.A00.getVoiceNetworkType());
        }
        C1053Xw c1053Xw2 = this.A00;
        TelephonyManager telephonyManager = c1053Xw2.A00;
        if (A01[2].charAt(0) == 'L') {
            throw new RuntimeException();
        }
        A01[1] = "ynGeEoYIomGmDWEGPoJ89qRpE67tUZnz";
        return c1053Xw2.A04(telephonyManager.getNetworkType());
    }
}
