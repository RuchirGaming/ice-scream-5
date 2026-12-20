package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import com.google.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1250cQ implements InterfaceC02350x {
    public static byte[] A02;
    public static String[] A03 = {"CodBKn6Rx4Nd2NCJ9VlYeJoUvBmT0K9p", "5Rf8WjvcJZOUdeEvkpnEyeT6h0OK8cqO", "9H9umRBAwWbsUQsHVAjP1GvoefoGWKiv", "nqryT6E7", "BkgpBj4q", "vUmBCwuwnOwC6wDkIlhiKnb32h6Srhe1", "47HB5bdSxtP74yDXUEGozfNjn4WOkRGN", "xids5JFtyjlo4uGEh5DI8Wwgi7h0jVQM"};
    public final /* synthetic */ F7 A00;
    public final /* synthetic */ Runnable A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            int i5 = (bArrCopyOfRange[i4] ^ i3) ^ 34;
            String[] strArr = A03;
            if (strArr[5].charAt(5) == strArr[1].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[5] = "sVZQ6Ml9fBzEITS5ybXWTtwXQoWqWbAN";
            strArr2[1] = "MwEMOJFXQFuJpU8zWQ85tYeWswvxAO3B";
            bArrCopyOfRange[i4] = (byte) i5;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{106, 56, 107, 63, 57, 106, 110, Ascii.SI, 42, 47, 62, 58, 43, 60, 110, 39, 61, 110, 32, 59, 34, 34, 110, 33, 32, 110, 34, 33, 47, 42, 7, 32, 58, 43, 60, 61, 58, 39, 58, 39, 47, 34, Ascii.SI, 42, 93, 122, 96, 113, 102, 103, 96, 125, 96, 125, 117, 120, 52, 125, 121, 100, 102, 113, 103, 103, 125, 123, 122, 52, 114, 125, 102, 113, 112, 106, 101, 111, 121, 100, 98, 111, 37, 98, 101, 127, 110, 101, 127, 37, 106, 104, 127, 98, 100, 101, 37, 93, 66, 78, 92, 47, 62, 39, 96, 97, 70, 97, 123, 106, 125, 124, 123, 102, 123, 102, 110, 99, 67, 96, 104, 104, 102, 97, 104, 70, 98, 127, 125, 106, 124, 124, 102, 96, 97};
    }

    static {
        A01();
    }

    public C1250cQ(F7 f7, Runnable runnable) {
        this.A00 = f7;
        this.A01 = runnable;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02350x
    public final void AAm(C1286d0 c1286d0, String str, boolean z) {
        this.A00.A06.A0C();
        boolean z2 = !TextUtils.isEmpty(str);
        if (z && z2) {
            Intent intent = new Intent(A00(73, 26, 41));
            intent.setData(Uri.parse(str));
            L9.A0B(this.A00.A0B, intent);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02350x
    public final void AAn(C1286d0 c1286d0) {
        this.A00.A06.A04();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02350x
    public final void AAo(C1286d0 c1286d0) {
        this.A00.A06.A05();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02350x
    public final void AAp(C1286d0 c1286d0) {
        if (c1286d0 != this.A00.A00) {
            return;
        }
        if (c1286d0 == null) {
            this.A00.A0B.A06().A8q(A00(99, 3, 108), C04218m.A0P, new C04228n(A00(7, 37, 108)));
            AAq(c1286d0, AdError.internalError(2004));
            return;
        }
        this.A00.A0C().removeCallbacks(this.A01);
        F7 f7 = this.A00;
        f7.A01 = c1286d0;
        f7.A0F();
        this.A00.A06.A0F(c1286d0);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02350x
    public final void AAq(C1286d0 c1286d0, AdError adError) {
        if (c1286d0 != this.A00.A00) {
            return;
        }
        this.A00.A0C().removeCallbacks(this.A01);
        this.A00.A0K(c1286d0);
        this.A00.A0B.A0D().A4X(adError.getErrorCode(), adError.getErrorMessage());
        this.A00.A06.A0G(new K3(adError.getErrorCode(), adError.getErrorMessage()));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02350x
    public final void AAr(C1286d0 c1286d0) {
        KI.A05(A00(102, 31, 45), A00(44, 29, 54), A00(0, 7, 121));
        this.A00.A06.A0D();
        this.A00.A0I();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02350x
    public final void AAs() {
        this.A00.A06.A08();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02350x
    public final void AAt() {
        this.A00.A06.A06();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02350x
    public final void AAu() {
        this.A00.A06.A07();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02350x
    public final void onInterstitialActivityDestroyed() {
        this.A00.A06.A02();
    }
}
