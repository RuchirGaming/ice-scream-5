package com.facebook.ads.redexgen.X;

import android.content.pm.PackageManager;
import android.util.Base64;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0931Tb extends AbstractRunnableC0722Kv {
    public static byte[] A02;
    public final /* synthetic */ KU A00;
    public final /* synthetic */ KX A01;

    static {
        A02();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 119);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{10, 75, 89, 68, 71, 72, 72, 67, 84, 89, 77, 67, 95};
    }

    public C0931Tb(KX kx, KU ku) {
        this.A01 = kx;
        this.A00 = ku;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        C04308v.A08(this.A01.A03);
        C03485h.A07(this.A01.A03);
        boolean z = true;
        Map<String, String> mapA08 = this.A00.A08(C9H.A00().A01(this.A01.A03, true).A6S());
        this.A01.A02 = mapA08;
        try {
            PackageManager packageManager = this.A01.A03.getPackageManager();
            if (packageManager != null) {
                mapA08.put(A00(1, 12, 113), new String(Base64.encode((this.A01.A03.getPackageName() + A00(0, 1, 93) + packageManager.getInstallerPackageName(this.A01.A03.getPackageName())).getBytes(), 2)));
            }
        } catch (Exception unused) {
        }
        try {
            if (this.A00.A05() != K9.A03 && this.A00.A05() != K9.A05 && this.A00.A05() != K9.A04 && this.A00.A05() != null) {
                z = false;
            }
            C0875Qx.A02(z, this.A01.A03).ACu(this.A01.A05, new C0871Qt().A05(this.A01.A02).A08(), this.A01.A03(C0749Ly.A00(), this.A00));
        } catch (Exception e) {
            AdErrorType adErrorType = AdErrorType.AD_REQUEST_FAILED;
            String message = e.getMessage();
            this.A01.A03.A0D().A2j(C0749Ly.A01(this.A01.A00), adErrorType.getErrorCode(), message, adErrorType.isPublicError());
            this.A01.A0D(K3.A01(adErrorType, message));
        }
    }
}
