package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import com.facebook.proguard.annotations.DoNotStrip;
import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1b, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C02391b {
    public static byte[] A05;
    public static String[] A06 = {"jJreqFAWfQsm2UlBXjWleQZy51A8w9r3", "B5vxrqY9e1pfFDILbPSJEQZe5Zep9JAF", "7hwRhDIA2xM98ucsNVPICP0872", "8yYdfjKxcW1uK5E8nS4F9bT", "cwoTvwLLOWGZrFwonmn2qn9xu", "wuc4L", "VoE60CbUCih", "1JGxuEjawtyxaKItdz1AQ1lnM"};

    @Nullable
    public C7J A00;
    public EnumC0797Nv A01 = EnumC0797Nv.A06;

    @Nullable
    @DoNotStrip
    public C0813On A02;
    public final C1269cj A03;
    public final InterfaceC02381a A04;

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 96);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A05 = new byte[]{-97, -39, -27, -34, -35, -81, -44, -38, -53, -40, -44, -57, -46, -122, -85, -40, -40, -43, -40, -122, -104, -106, -106, -100, -122, -35, -49, -38, -50, -43, -37, -38, -122, -57, -122, -36, -57, -46, -49, -54, -122, -89, -54, -81, -44, -52, -43, -108, Ascii.US, 34, Ascii.GS, 34, Ascii.US, 50, Ascii.US, Ascii.GS, 32, 51, 44, 34, 42, 35, -45, -30, -37, -53, -48, -42, -57, -44, -43, -42, -53, -42, -53, -61, -50};
    }

    static {
        A07();
    }

    public C02391b(XT xt, C02531p c02531p, InterfaceC02381a interfaceC02381a, @Nullable String str) {
        this.A03 = A02(xt, c02531p, str, c02531p.A03());
        this.A04 = interfaceC02381a;
    }

    @Nullable
    private AdError A00(XT xt) {
        if (this.A03.A0X().isEmpty()) {
            xt.A06().A8q(A06(62, 3, 18), C04218m.A0R, new C04228n(A06(5, 43, 6)));
            return AdError.internalError(2006);
        }
        return null;
    }

    public static C1269cj A02(XT xt, C02531p c02531p, @Nullable String str, JSONObject jSONObject) {
        C1269cj adDataBundle = C1269cj.A02(jSONObject, xt);
        adDataBundle.A0c(str);
        AnonymousClass95 anonymousClass95A01 = c02531p.A01();
        if (anonymousClass95A01 != null) {
            adDataBundle.A0Z(anonymousClass95A01.A06());
        }
        return adDataBundle;
    }

    private C7J A04(XT xt) {
        C7J c7j = this.A00;
        return c7j != null ? c7j : new C7J(xt);
    }

    private void A08(XT xt) {
        C1U c1uA06 = this.A03.A0K().A0D().A06();
        A0A(c1uA06 != null ? c1uA06.A0A() : EnumC0797Nv.A06);
        C1260ca c1260ca = new C1260ca(this);
        C7J c7j = new C7J(xt);
        boolean z = JD.A1O(xt) && C5V.A0A(this.A03.A0Y());
        String[] strArr = A06;
        if (strArr[7].length() != strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[6] = "rsw451NGt86";
        strArr2[2] = "Yd4DtCWl7E1Fg10XBidxjBNo2K";
        if (z) {
            C5V c5v = new C5V(c7j, this.A03.A0Y(), this.A03.A0U(), this.A03.A0V(), z, new C1259cZ(this));
            C0678Jb funnelLoggingHandler = new C0678Jb(this.A03.A0Q(), xt.A08());
            c7j.A0b(funnelLoggingHandler);
            c5v.A0B();
            return;
        }
        C1269cj c1269cj = this.A03;
        String[] strArr3 = A06;
        if (strArr3[1].charAt(24) != strArr3[0].charAt(24)) {
            C02491l.A02(xt, c1269cj, true, c1260ca);
            return;
        }
        String[] strArr4 = A06;
        strArr4[6] = "NvwaqOE8NtZ";
        strArr4[2] = "Mi75BUZiVIPk9FHJPOQQgiG4jh";
        C02491l.A02(xt, c1269cj, true, c1260ca);
    }

    private void A09(XT xt, EnumSet<CacheFlag> enumSet) {
        boolean cacheVideos = this.A03.A0l();
        C7J c7jA04 = A04(xt);
        C0678Jb funnelLoggingHandler = new C0678Jb(this.A03.A0Q(), xt.A08());
        c7jA04.A0b(funnelLoggingHandler);
        boolean z = JD.A1O(xt) && C5V.A0A(this.A03.A0Y());
        if (z) {
            new C5V(c7jA04, this.A03.A0Y(), this.A03.A0U(), this.A03.A0V(), z, new C1263cd(this, xt, cacheVideos)).A0B();
            return;
        }
        String strA06 = A06(65, 12, 2);
        if (cacheVideos) {
            C7I c7i = new C7I(this.A03.A0R(), this.A03.A0V(), strA06);
            c7i.A04 = true;
            c7i.A03 = A06(0, 5, 17);
            c7jA04.A0X(c7i);
        }
        c7jA04.A0W(new C7G(this.A03.A0N().A01(), PD.A04, PD.A04, this.A03.A0V(), A06(65, 12, 2)));
        boolean zContains = enumSet.contains(CacheFlag.VIDEO);
        int i = 0;
        boolean zA1y = JD.A1y(xt, QJ.A03());
        Iterator<AnonymousClass19> it = this.A03.A0X().iterator();
        while (useExoPlayerCacheForDSL) {
            AnonymousClass19 adInfo = it.next();
            C7G c7g = new C7G(adInfo.A0D().A07(), C02451h.A00(adInfo.A0D()), C02451h.A01(adInfo.A0D()), this.A03.A0V(), A06(65, 12, 2));
            if (i == 0) {
                c7jA04.A0V(c7g);
            } else {
                c7jA04.A0W(c7g);
            }
            Iterator<String> it2 = adInfo.A0G().A00().iterator();
            while (isDSL) {
                c7jA04.A0W(new C7G(it2.next(), -1, -1, this.A03.A0V(), A06(65, 12, 2)));
            }
            if (zContains) {
                boolean isDSL = TextUtils.isEmpty(adInfo.A0D().A08());
                if (!isDSL) {
                    C7I c7i2 = new C7I(adInfo.A0D().A08(), this.A03.A0V(), A06(65, 12, 2), adInfo.A0D().A05());
                    c7i2.A04 = false;
                    if (i == 0) {
                        if (cacheVideos && !zA1y) {
                            c7jA04.A0X(c7i2);
                        } else {
                            c7jA04.A0a(c7i2);
                        }
                    } else if (cacheVideos && !zA1y) {
                        c7jA04.A0Y(c7i2);
                    } else {
                        c7jA04.A0Z(c7i2);
                    }
                }
            }
            i++;
        }
        c7jA04.A0U(new C1261cb(this, xt, cacheVideos), new C7C(this.A03.A0V(), strA06));
    }

    private void A0A(EnumC0797Nv enumC0797Nv) {
        this.A01 = enumC0797Nv;
    }

    public final AnonymousClass16 A0B() {
        return this.A03;
    }

    public final EnumC0706Kd A0C() {
        if (this.A03.A0l()) {
            return EnumC0706Kd.A03;
        }
        int size = this.A03.A0X().size();
        String[] strArr = A06;
        if (strArr[6].length() != strArr[2].length()) {
            A06[3] = "f4kXngrP8CD5dz";
            if (size > 1) {
                return EnumC0706Kd.A06;
            }
            if (this.A03.A0K().A0D().A06() != null) {
                EnumC0706Kd enumC0706Kd = EnumC0706Kd.A08;
                String[] strArr2 = A06;
                if (strArr2[7].length() == strArr2[4].length()) {
                    A06[3] = "ny";
                    return enumC0706Kd;
                }
            } else {
                if (A0I()) {
                    EnumC0706Kd enumC0706Kd2 = EnumC0706Kd.A09;
                    String[] strArr3 = A06;
                    if (strArr3[6].length() == strArr3[2].length()) {
                        throw new RuntimeException();
                    }
                    A06[3] = "JH";
                    return enumC0706Kd2;
                }
                EnumC0706Kd enumC0706Kd3 = EnumC0706Kd.A07;
                if (A06[3].length() == 32) {
                    A06[3] = "ySAy4b6nQ";
                    return enumC0706Kd3;
                }
                String[] strArr4 = A06;
                strArr4[1] = "93R6MUXHMTxUt8WfLt1oZ3ea5zubl3sl";
                strArr4[0] = "9xXPI1nVQC4CSUB4soKlPH985bh9DAt9";
                return enumC0706Kd3;
            }
        }
        throw new RuntimeException();
    }

    public final EnumC0797Nv A0D() {
        return this.A01;
    }

    public final String A0E() {
        return this.A03.A0Q();
    }

    public final void A0F() {
        this.A04.AF5();
    }

    public final void A0G(Intent intent, RewardData rewardData, String str) {
        this.A03.A0a(rewardData);
        this.A03.A0e(str);
        intent.putExtra(A06(48, 14, 94), this.A03);
    }

    public final void A0H(XT xt, EnumSet<CacheFlag> enumSet) {
        AdError adErrorA00 = A00(xt);
        if (adErrorA00 != null) {
            this.A04.A9i(adErrorA00);
            return;
        }
        this.A04.ADP();
        if (A0C() == EnumC0706Kd.A08) {
            A08(xt);
        } else {
            A09(xt, enumSet);
        }
    }

    public final boolean A0I() {
        return !TextUtils.isEmpty(this.A03.A0K().A0D().A08());
    }

    public final boolean A0J() {
        return this.A03.A0j();
    }
}
