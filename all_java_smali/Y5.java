package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class Y5 implements InterfaceC03766k {
    public static String[] A01 = {"fhgAKr3d26sPe206xi", "SjffeijJA1Vv6PcXWUgct", "EsQusZwl1jUwipz2lU1dtOeOynoqp4qu", "0VpWGFYwNM1shdn7oayU", "oGsU7X9gn8B3aKKKnK6Um4C", "3PuUzv37NfYax6hYz8jf", "w27NqvUy0J9VzwNZKDXUsnO8qh2oDxhJ", "FZXbTPmbge4RvKyxAzubgHD8Txvy8Otv"};
    public final /* synthetic */ C1053Xw A00;

    public Y5(C1053Xw c1053Xw) {
        this.A00 = c1053Xw;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (this.A00.A00 == null) {
            AbstractC03916z abstractC03916zA07 = this.A00.A07(EnumC03876v.A07);
            if (A01[6].charAt(19) != 'U') {
                throw new RuntimeException();
            }
            A01[6] = "mdGsZgeczhjsROxHbS4UhtOI0ggMdB2A";
            return abstractC03916zA07;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            C1053Xw c1053Xw = this.A00;
            TelephonyManager telephonyManager = c1053Xw.A00;
            String[] strArr = A01;
            if (strArr[3].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[1] = "gYbGBXsMnQLVbPxH35aVX";
            strArr2[4] = "c9uQZVFrEkdSbUXAtWNBNx9";
            return c1053Xw.A04(telephonyManager.getDataNetworkType());
        }
        C1053Xw c1053Xw2 = this.A00;
        String[] strArr3 = A01;
        if (strArr3[2].length() != strArr3[0].length()) {
            A01[6] = "dEMR1C0fCLJEsmN6YStUhJGVUagFQ5EF";
            return c1053Xw2.A04(c1053Xw2.A00.getNetworkType());
        }
        A01[7] = "IeVVB4pQAR4pX23W54Z95CGRKG6wHZI8";
        return c1053Xw2.A04(c1053Xw2.A00.getNetworkType());
    }
}
