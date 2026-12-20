package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.RewardData;
import com.facebook.ads.S2SRewardedVideoAdExtendedListener;
import com.facebook.ads.internal.api.AdCompanionView;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.c8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1234c8 implements InterfaceC02601w {
    public static byte[] A0B;
    public static String[] A0C = {"gd6Snq8TqC5qGLc", "5Vo8FrFWo5Fl4YG5W1yHT6ZfMsOXSACT", "HYpFHiAeuVvng5d4eXQK0awgijL0SEef", "zgL9OdntC9Jt", "c4pha1QVXZPHNWU", "oPtBq8V8zceab2K03f0YSkruz1vfGvQp", "tGZii7gSURWSZ1CI0FSKqsks", "YmWpveYB3lCv"};
    public static final String A0D;

    @Nullable
    public AnonymousClass16 A02;

    @Nullable
    public F4 A03;

    @Nullable
    public C1194bN A04;

    @Nullable
    public String A06;
    public final XT A08;
    public final S2SRewardedVideoAdExtendedListener A09;
    public final AnonymousClass21 A0A;
    public int A00 = 0;
    public boolean A07 = false;
    public long A01 = -1;
    public C0750Lz A05 = new C0750Lz();

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 93);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A0B = new byte[]{120, 87, Ascii.EM, 88, 93, Ascii.EM, 85, 86, 88, 93, Ascii.EM, 80, 74, Ascii.EM, 88, 85, 75, 92, 88, 93, SignedBytes.MAX_POWER_OF_TWO, Ascii.EM, 80, 87, Ascii.EM, 73, 75, 86, 94, 75, 92, 74, 74, Ascii.ETB, Ascii.EM, 96, 86, 76, Ascii.EM, 74, 81, 86, 76, 85, 93, Ascii.EM, 78, 88, 80, 77, Ascii.EM, 95, 86, 75, Ascii.EM, 88, 93, 117, 86, 88, 93, 92, 93, 17, Ascii.DLE, Ascii.EM, 77, 86, Ascii.EM, 91, 92, Ascii.EM, 90, 88, 85, 85, 92, 93, 47, Ascii.CAN, Ascii.CAN, 5, Ascii.CAN, 74, 6, 5, Ascii.VT, Ascii.SO, 3, 4, Ascii.CR, 74, Ascii.CAN, Ascii.SI, Ascii.GS, Ascii.VT, Ascii.CAN, Ascii.SO, Ascii.SI, Ascii.SO, 74, Ascii.FS, 3, Ascii.SO, Ascii.SI, 5, 74, Ascii.VT, Ascii.SO, 92, 77, 84};
        if (A0C[6].length() != 24) {
            throw new RuntimeException();
        }
        String[] strArr = A0C;
        strArr[4] = "OGOVhUIoezz1oHK";
        strArr[0] = "xl2MkcRK0CWEWUY";
    }

    static {
        A08();
        A0D = C1234c8.class.getSimpleName();
    }

    public C1234c8(AnonymousClass21 anonymousClass21, AnonymousClass24 anonymousClass24, String str) {
        this.A0A = anonymousClass21;
        this.A08 = anonymousClass21.A0B;
        this.A09 = new c1(str, anonymousClass24, this, anonymousClass21);
    }

    private void A0A(@Nullable String str, @Nullable AdExperienceType adExperienceType, boolean z) {
        if (!this.A07 && this.A03 != null) {
            Log.w(A0D, A06(0, 78, 100));
        }
        A0B(false);
        this.A07 = false;
        C02521o c02521o = new C02521o(this.A0A.A0C, K9.A06, AdPlacementType.REWARDED_VIDEO, K8.A07, 1);
        c02521o.A07(z);
        c02521o.A05(this.A0A.A06);
        c02521o.A06(this.A0A.A07);
        this.A03 = new F4(this.A0A.A0B, c02521o);
        this.A03.A0M(new C1236cA(this));
        this.A03.A0Q(str, adExperienceType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0B(boolean z) {
        F4 f4 = this.A03;
        if (f4 != null) {
            f4.A0M(new C1235c9(this));
            this.A03.A0R(z);
            this.A03 = null;
        }
    }

    public final long A0D() {
        F4 f4 = this.A03;
        if (f4 != null) {
            return f4.A0B();
        }
        return -1L;
    }

    public final void A0E() {
        A0B(true);
    }

    public final void A0F() {
        C1194bN c1194bN = this.A04;
        if (c1194bN != null) {
            c1194bN.A02();
        }
    }

    public final void A0G(RewardData rewardData) {
        F4 f4;
        this.A0A.A03 = rewardData;
        if (this.A07 && (f4 = this.A03) != null) {
            f4.A0U(rewardData);
        }
    }

    public final void A0H(AdCompanionView adCompanionView) {
        AnonymousClass16 anonymousClass16;
        this.A04 = (C1194bN) adCompanionView.getAdCompanionViewApi();
        XT xt = this.A08;
        if (xt != null && (anonymousClass16 = this.A02) != null) {
            this.A04.A03(xt, anonymousClass16);
        }
    }

    public final void A0I(@Nullable String str, @Nullable AdExperienceType adExperienceType, boolean z) {
        this.A01 = System.currentTimeMillis();
        try {
            A0A(str, adExperienceType, z);
        } catch (Exception e) {
            Log.e(A0D, A06(78, 31, 55), e);
            this.A0A.A0B.A06().A8q(A06(109, 3, 96), C04218m.A0T, new C04228n(e));
            AdError adErrorInternalError = AdError.internalError(2004);
            this.A0A.A0B.A0D().A2a(C0749Ly.A01(this.A01), adErrorInternalError.getErrorCode(), adErrorInternalError.getErrorMessage());
            this.A09.onError(this.A0A.A00(), adErrorInternalError);
        }
    }

    public final boolean A0J() {
        F4 f4 = this.A03;
        return f4 == null || f4.A0S();
    }

    public final boolean A0K() {
        return this.A07;
    }

    public final boolean A0L(int i) {
        if (!this.A07) {
            this.A09.onError(this.A0A.A00(), AdError.SHOW_CALLED_BEFORE_LOAD_ERROR);
            String[] strArr = A0C;
            if (strArr[4].length() != strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[2] = "i4TgsteijYTgF3ZXWgh52CAoLdUIST6S";
            strArr2[1] = "KfQZimx5EO3wO5BoFkpX8kIEmrokSzla";
            return false;
        }
        F4 f4 = this.A03;
        if (f4 != null) {
            f4.A07.A02(i);
            this.A03.A0G();
            this.A07 = false;
            return true;
        }
        this.A07 = false;
        return false;
    }
}
