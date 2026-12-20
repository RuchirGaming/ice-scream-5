package com.facebook.ads.redexgen.X;

import android.view.View;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdExtendedListener;
import com.google.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1238cD extends AbstractC02260o {
    public static byte[] A01;
    public static String[] A02 = {"", "lR4UvBki6PSdVcLREjEHAbqRd1OmLUQf", "DjKPGQUWmMf7x", "ODfaPUPPzX7KhktdCz15RADFZIjUcUTH", "SOtQhTlfKwNvvZXzwoqU2I3z2iEV30z7", "BHtVd6ktyCMEATMZK8J5wjGrCvXYI9tG", "P8UTzFKpwpJ94", "IxNcf87J3g"};
    public final /* synthetic */ C1237cB A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 126);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{99, 114, 107, Ascii.GS, 17, Ascii.DLE, 10, Ascii.FF, 17, Ascii.DC2, Ascii.DC2, Ascii.ESC, Ascii.FF, 94, Ascii.ETB, Ascii.CR, 94, Ascii.DLE, Ascii.VT, Ascii.DC2, Ascii.DC2};
    }

    static {
        A01();
    }

    public C1238cD(C1237cB c1237cB) {
        this.A00 = c1237cB;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A02() {
        this.A00.A05 = false;
        this.A00.A08.onInterstitialActivityDestroyed();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A04() {
        this.A00.A05 = false;
        if (this.A00.A02 != null) {
            this.A00.A02.A0M(new C1239cE(this));
            this.A00.A02.A0H();
            this.A00.A02 = null;
        }
        this.A00.A08.onInterstitialDismissed(this.A00.A09.A01());
        this.A00.A04.A05();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A05() {
        this.A00.A08.onInterstitialDisplayed(this.A00.A09.A01());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A06() {
        this.A00.A08.onRewardedAdServerFailed();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A07() {
        this.A00.A08.onRewardedAdServerSucceeded();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A08() {
        this.A00.A08.onRewardedAdCompleted();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A0C() {
        this.A00.A07.A0D().A2X();
        this.A00.A08.onAdClicked(this.A00.A09.A01());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A0D() {
        this.A00.A08.onLoggingImpression(this.A00.A09.A01());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A0E(View view) {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A0F(InterfaceC02250n interfaceC02250n) {
        if (this.A00.A02 != null) {
            this.A00.A06 = true;
            C1237cB c1237cB = this.A00;
            c1237cB.A01 = c1237cB.A02.A0T();
            InterstitialAdExtendedListener interstitialAdExtendedListener = this.A00.A08;
            InterstitialAd interstitialAdA01 = this.A00.A09.A01();
            String[] strArr = A02;
            if (strArr[6].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[1] = "VeASnUkJuhfeOmGjJqk9CbDFf3FFhRFx";
            strArr2[5] = "TZLIDWk0RuIbUDThQePy8NEYvQ7OtG1H";
            interstitialAdExtendedListener.onAdLoaded(interstitialAdA01);
            return;
        }
        this.A00.A07.A06().A8q(A00(0, 3, 124), C04218m.A0F, new C04228n(A00(3, 18, 0)));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A0G(K3 k3) {
        this.A00.A07.A0D().A2a(C0749Ly.A01(this.A00.A00), k3.A03().getErrorCode(), k3.A04());
        this.A00.A08.onError(this.A00.A09.A01(), LK.A00(k3));
    }
}
