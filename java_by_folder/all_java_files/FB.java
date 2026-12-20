package com.facebook.ads.redexgen.X;

import android.content.ContentResolver;
import android.content.Intent;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.facebook.proguard.annotations.DoNotStrip;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class FB extends AbstractC1274co {
    public static byte[] A0E;
    public static String[] A0F = {"YJVWhBFSVFKs7NrWmWULGh", "0GvTyPfIpVaCupDTXIuhVv", "vKmpQ0k2zgunQxdAFsx7Wlk6dmYtSCUc", "dqRYVPDeGy45RCRFCWIUPRHRtp9NBigI", "NSweCua6lZ8ChPFZ3cKnaOBscLcsrWLc", "HenZyTRrHhMHTWT00jKprDJGPW9d4C4V", "lvvcgtkpn6JHhS0LrJ19j3FN0lJsZZOv", "GmBDkEWrzwPugE8SLtTHysECIxUFQGpg"};
    public long A00;
    public AnonymousClass12 A01;
    public AnonymousClass13 A02;
    public AnonymousClass16 A03;
    public XT A04;
    public C0678Jb A05;
    public EnumC0706Kd A06;

    @Nullable
    @DoNotStrip
    public C0813On A07;
    public String A08;

    @Nullable
    public String A09;
    public String A0A;
    public final String A0C = UUID.randomUUID().toString();
    public final AtomicBoolean A0D = new AtomicBoolean();
    public boolean A0B = false;

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 126);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A0E = new byte[]{56, 52, 54, 54, 48, 57, 48, 39, 58, 56, 48, 33, 48, 39, 10, 39, 58, 33, 52, 33, 60, 58, 59, 110, 97, 100, 104, 99, 121, 89, 98, 102, 104, 99, 7, Ascii.SI, Ascii.SO, 3, Ascii.VT, Ascii.RS, 3, 5, 4, 46, Ascii.VT, Ascii.RS, Ascii.VT, 89, 69, 72, 74, 76, 68, 76, 71, 93, 96, 77, Ascii.FF, Ascii.SO, Ascii.EM, Ascii.CAN, Ascii.EM, Ascii.SUB, Ascii.NAK, Ascii.DC2, Ascii.EM, Ascii.CAN, 51, Ascii.SO, Ascii.NAK, Ascii.EM, Ascii.DC2, 8, Ascii.GS, 8, Ascii.NAK, 19, Ascii.DC2, 55, Ascii.EM, 5, 85, 66, 86, 82, 66, 84, 83, 115, 78, 74, 66, 4, 19, 1, Ascii.ETB, 4, Ascii.DC2, 37, 19, 4, 0, 19, 4, 35, 36, 58, 104, 127, 109, 123, 104, 126, 127, 126, 76, 115, 126, 127, 117, 91, 126, 94, 123, 110, 123, 88, 111, 116, 126, 118, 127, Ascii.EM, Ascii.SO, Ascii.FS, 10, Ascii.EM, Ascii.SI, Ascii.SO, Ascii.SI, 52, Ascii.GS, 2, Ascii.SI, Ascii.SO, 4, 87, 81, 67, 106, 75, 86, 76, 81, SignedBytes.MAX_POWER_OF_TWO, 124, 103, 96, 120, 124, 108, SignedBytes.MAX_POWER_OF_TWO, 109, 83, 76, SignedBytes.MAX_POWER_OF_TWO, 82, 113, 92, 85, SignedBytes.MAX_POWER_OF_TWO};
    }

    static {
        A08();
    }

    private void A06() {
        C2M c2mA00 = C2M.A00(this.A04);
        AnonymousClass13 anonymousClass13 = this.A02;
        c2mA00.A06(anonymousClass13, anonymousClass13.A00());
    }

    private void A07() {
        if (this.A02 != null) {
            try {
                C2M.A00(this.A04).A05(this.A02);
            } catch (Exception unused) {
            }
        }
    }

    private void A09(Intent intent) {
        int i = super.A00;
        String strA04 = A04(58, 24, 2);
        if (i != -1) {
            ContentResolver contentResolver = this.A04.getContentResolver();
            if (A0F[3].charAt(29) != 'i') {
                throw new RuntimeException();
            }
            String[] strArr = A0F;
            strArr[7] = "ryaiaZaF8EzuUPZd67FeoIG9jUALGHZG";
            strArr[6] = "XITZtpYy2wf6QHmOozCOnY6Xlkm3ca51";
            if (Settings.System.getInt(contentResolver, A04(1, 22, 43), 0) != 1) {
                int i2 = super.A00;
                if (A0F[2].charAt(2) != 'm') {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0F;
                strArr2[1] = "mo2n49jFbf8CHvb7nubztA";
                strArr2[0] = "3h0LYrxRFByrgEG7Z48zJG";
                intent.putExtra(strA04, i2);
                return;
            }
        }
        if (!JD.A0e(this.A04)) {
            intent.putExtra(strA04, 6);
        }
    }

    private void A0A(boolean z) {
        if (this.A06 == EnumC0706Kd.A0B) {
            A0C(z);
            return;
        }
        EnumC0706Kd enumC0706Kd = this.A06;
        String[] strArr = A0F;
        if (strArr[1].length() != strArr[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0F;
        strArr2[4] = "1yOiFacRiwJanRzqDJ6A5hJ77lYfziAe";
        strArr2[5] = "McEelBumOV7dKb1zb6BdvUT5HG6VvrgI";
        if (enumC0706Kd == EnumC0706Kd.A0A) {
            A0B(z);
        } else {
            A0C(z);
        }
    }

    private void A0B(boolean z) {
        C7J c7j = new C7J(this.A04);
        boolean z2 = JD.A1O(this.A04) && C5V.A0A(this.A03.A0Y());
        if (z2) {
            C5V c5v = new C5V(c7j, this.A03.A0Y(), this.A03.A0U(), this.A03.A0V(), z2, new C1280cu(this));
            C0678Jb funnelLoggingHandler = new C0678Jb(this.A03.A0Q(), this.A04.A08());
            c7j.A0b(funnelLoggingHandler);
            c5v.A0B();
            return;
        }
        C02491l.A02(this.A04, this.A03, z, new C1279ct(this));
    }

    private void A0C(boolean isUnifiedAssetsLoaderEnabled) {
        C7J c7j = new C7J(this.A04);
        c7j.A0b(this.A05);
        boolean z = JD.A1O(this.A04) && C5V.A0A(this.A03.A0Y());
        boolean zA0l = this.A03.A0l();
        if (z) {
            new C5V(c7j, this.A03.A0Y(), this.A03.A0U(), this.A03.A0V(), z, new C1282cw(this, zA0l)).A0B();
            return;
        }
        C1265cf c1265cf = (C1265cf) this.A03;
        if (!c1265cf.A0m()) {
            if (TextUtils.isEmpty(c1265cf.A0K().A0D().A08())) {
                this.A01.AC0(this, AdError.INTERNAL_ERROR);
                return;
            }
            C02501m.A02(this.A04, c7j, c1265cf);
        }
        c7j.A0U(new FC(this, isUnifiedAssetsLoaderEnabled, zA0l, c1265cf, this), new C7C(c1265cf.A0V(), A04(133, 14, 21)));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1274co
    public final int A0D() {
        AnonymousClass16 anonymousClass16 = this.A03;
        if (anonymousClass16 != null) {
            return anonymousClass16.A0H();
        }
        String[] strArr = A0F;
        if (strArr[4].charAt(5) == strArr[5].charAt(5)) {
            throw new RuntimeException();
        }
        A0F[3] = "zy8kAWNFspHhc9OUOOhBHMIK4AaCMilm";
        return -1;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1274co
    public final AnonymousClass16 A0E() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1274co
    public final boolean A0F() {
        if (!this.A0D.get()) {
            return false;
        }
        String strA03 = PV.A03(super.A01, this.A0C, this.A08);
        this.A03.A0a(super.A01);
        this.A03.A0e(strA03);
        AdActivityIntent adActivityIntentA04 = L9.A04(this.A04);
        adActivityIntentA04.putExtra(A04(164, 8, 91), this.A06);
        adActivityIntentA04.putExtra(A04(108, 25, 100), this.A03);
        adActivityIntentA04.putExtra(A04(156, 8, 119), this.A0C);
        if (strA03 != null) {
            adActivityIntentA04.putExtra(A04(93, 15, 8), strA03);
        }
        adActivityIntentA04.putExtra(A04(47, 11, 87), this.A0A);
        adActivityIntentA04.putExtra(A04(147, 9, 91), this.A0B);
        adActivityIntentA04.putExtra(A04(82, 11, 89), this.A00);
        String str = this.A09;
        if (str != null) {
            adActivityIntentA04.putExtra(A04(34, 13, 20), str);
        }
        A09(adActivityIntentA04);
        adActivityIntentA04.setFlags(adActivityIntentA04.getFlags() | 268435456);
        adActivityIntentA04.putExtra(A04(23, 11, 115), this.A03.A0Q());
        ActivityUtils.A03(this.A04);
        L9.A09(this.A04, adActivityIntentA04);
        return true;
    }

    public final void A0G(XT xt, AnonymousClass12 anonymousClass12, C02531p c02531p, boolean z, @Nullable String str, @Nullable String str2) {
        this.A0D.set(false);
        this.A04 = xt;
        this.A01 = anonymousClass12;
        this.A0B = C02511n.A02(str);
        this.A0A = c02531p.A02();
        this.A00 = c02531p.A00();
        this.A09 = str2;
        String str3 = this.A0A;
        this.A08 = str3 != null ? str3.split(A04(0, 1, 25))[0] : A04(0, 0, 20);
        this.A03 = C1265cf.A02(c02531p.A03(), this.A04);
        this.A03.A0g(c02531p.A01().A0F());
        this.A03.A0c(str);
        this.A03.A0Z(c02531p.A01().A06());
        this.A05 = new C0678Jb(this.A03.A0Q(), xt.A08());
        if (this.A03.A0l()) {
            this.A06 = this.A03.A0m() ? EnumC0706Kd.A0C : EnumC0706Kd.A04;
            if (this.A03.A0j()) {
                this.A04.A0D().AEX(EnumC02150c.A04);
            } else {
                this.A04.A0D().AEX(EnumC02150c.A06);
            }
        } else {
            int iA0G = this.A03.A0G();
            if (iA0G == 0) {
                this.A06 = EnumC0706Kd.A0B;
                this.A04.A0D().AEX(EnumC02150c.A09);
            } else if (iA0G == 1) {
                this.A06 = EnumC0706Kd.A0A;
                this.A04.A0D().AEX(EnumC02150c.A08);
            }
        }
        this.A02 = new AnonymousClass13(this.A0C, this, anonymousClass12);
        A06();
        if (this.A03.A0m()) {
            this.A03.A0h(new MO(this.A04).A06());
        }
        AnonymousClass16 anonymousClass16 = this.A03;
        String[] strArr = A0F;
        if (strArr[4].charAt(5) == strArr[5].charAt(5)) {
            throw new RuntimeException();
        }
        A0F[2] = "Eum2kzY1KsvV3iHB7OkWnIxnMBSPWXGg";
        if (anonymousClass16.A0n()) {
            this.A0D.set(true);
            this.A01.ABx(this);
        } else {
            A0A(z);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02250n
    public final String A61() {
        return this.A03.A0Q();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02250n
    public final void onDestroy() {
        A07();
    }
}
