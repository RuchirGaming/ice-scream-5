package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import androidx.annotation.Nullable;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
@SuppressLint({"HardcodedIPAddressUse"})
public abstract class AbstractC1252cS implements KW {
    public static byte[] A0D;
    public static String[] A0E = {"4yJhIog9RzpC9w4XHjq79o6hmz2pMXrt", "bLneqHgNlbzxjE", "P7gevZ65hMGDm5VmgpkLcWEi46YxYduR", "Pajg2XTKXpS0pN0AoGLcPnQoa2IWF6Z7", "YyJRdl3XxpBTstTmsw", "OvgbPt0JG7dlaj99kqPbJKVmb9CPKTVr", "21VbiQWRKHmC0d4xB3zoTsbqXtN2ZOxw", "Q3Y9mBD7X4l0uaedlY7FP5X0xCsXbtIX"};
    public static final Handler A0F;
    public static final C02300s A0G = null;

    @SuppressLint({"StaticFieldLeak"})
    public static final KX A0H = null;
    public static final String A0I;

    @Nullable
    public InterfaceC02250n A00;
    public InterfaceC02250n A01;
    public AnonymousClass94 A04;
    public KU A05;
    public AbstractC02260o A06;
    public final C02521o A07;
    public final JT A08;
    public final C02300s A09;
    public final KX A0A;
    public final XT A0B;
    public volatile boolean A0C;
    public long A03 = -1;

    @Nullable
    public String A02 = null;

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 8);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0D = new byte[]{75, 110, 107, 122, 126, 111, 120, 42, 110, 101, 111, 121, 42, 100, 101, 126, 42, 111, 114, 99, 121, 126, 78, 107, 110, 127, 123, 106, 125, 47, 102, 124, 47, 97, 122, 99, 99, 47, 96, 97, 47, 124, 123, 110, 125, 123, 78, 107, 62, Ascii.EM, 17, Ascii.DC4, Ascii.GS, Ascii.FS, 88, Ascii.FF, Ascii.ETB, 88, 17, Ascii.SYN, 17, Ascii.FF, 17, Ascii.EM, Ascii.DC4, 17, 2, Ascii.GS, 88, 59, Ascii.ETB, Ascii.ETB, 19, 17, Ascii.GS, 53, Ascii.EM, Ascii.SYN, Ascii.EM, Ascii.US, Ascii.GS, 10, 86, 34, 3, 76, 1, 3, Ascii.RS, 9, 76, Ascii.CR, 8, 76, Ascii.SI, Ascii.CR, 2, 8, 5, 8, Ascii.CR, Ascii.CAN, 9, Ascii.US, 66, 88, 125, 96, 97, 104, 47, 110, 107, 110, 127, 123, 106, 125, 47, 123, 118, 127, 106, 33, 42, 47, 107, 42, 39, 57, 46, 42, 47, 50, 107, 56, 63, 42, 57, 63, 46, 47, 76, 93, 68, 44, 59, 91, 94, 75, 94, 112, 93, 85, 90, 92, 75, Ascii.US, 86, 76, Ascii.US, 81, 74, 83, 83, 48, 59, 54, 39, 44, 37, 33, 48, 49, 10, 60, 49, Ascii.FS, Ascii.ETB, Ascii.SI, Ascii.DLE, Ascii.VT, Ascii.SYN, Ascii.ETB, Ascii.DC4, Ascii.FS, Ascii.ETB, Ascii.CR, 89, Ascii.DLE, 10, 89, Ascii.FS, Ascii.DC4, 9, Ascii.CR, 0, 73, 93, 74, 94, 90, 74, 65, 76, 86, 112, 76, 78, 95, 95, 70, 65, 72, 71, SignedBytes.MAX_POWER_OF_TWO, 88, 79, 66, 71, 74, Ascii.SO, 94, 66, 79, 77, 75, 67, 75, SignedBytes.MAX_POWER_OF_TWO, 90, Ascii.SO, 71, SignedBytes.MAX_POWER_OF_TWO, Ascii.SO, 92, 75, 93, 94, 65, SignedBytes.MAX_POWER_OF_TWO, 93, 75, 47, 44, 34, 39, Ascii.FS, 55, 42, 46, 38, Ascii.FS, 46, 48, 109, 122, 110, 106, 122, 108, 107, SignedBytes.MAX_POWER_OF_TWO, 118, 123};
    }

    public abstract void A0J();

    public abstract void A0L(InterfaceC02250n interfaceC02250n, AnonymousClass94 anonymousClass94, AnonymousClass92 anonymousClass92, C02531p c02531p);

    static {
        A07();
        M7.A02();
        A0I = AbstractC1252cS.class.getSimpleName();
        A0F = new Handler(Looper.getMainLooper());
    }

    public AbstractC1252cS(XT xt, C02521o c02521o) {
        this.A0B = xt;
        this.A07 = c02521o;
        KX kx = A0H;
        if (kx != null) {
            this.A0A = kx;
        } else {
            this.A0A = new KX(this.A0B);
        }
        this.A0A.A0O(this);
        C02300s c02300s = A0G;
        if (c02300s != null) {
            this.A09 = c02300s;
        } else {
            this.A09 = new C02300s();
        }
        if (JD.A0m(this.A0B)) {
            try {
                CookieManager.getInstance();
                if (Build.VERSION.SDK_INT < 21) {
                    CookieSyncManager.createInstance(this.A0B);
                }
            } catch (Exception e) {
                Log.w(A0I, A06(48, 35, 112), e);
            }
        }
        DynamicLoaderFactory.makeLoader(this.A0B).getInitApi().onAdLoadInvoked(this.A0B);
        this.A08 = xt.A08();
        this.A0B.A0D().A4V();
    }

    private void A08(TW tw) {
        AnonymousClass94 anonymousClass94A00 = tw.A00();
        if (anonymousClass94A00 == null || anonymousClass94A00.A05() == null) {
            String strA06 = A06(214, 29, 38);
            K3 k3 = new K3(AdErrorType.NO_AD_PLACEMENT, strA06);
            this.A0B.A0D().A4X(k3.A03().getErrorCode(), strA06);
            this.A06.A0G(k3);
            return;
        }
        this.A04 = anonymousClass94A00;
        this.A00 = null;
        AnonymousClass94 anonymousClass94 = this.A04;
        AnonymousClass92 anonymousClass92A04 = anonymousClass94.A04();
        String strA07 = A06(0, 0, 73);
        if (anonymousClass92A04 == null) {
            K3 k3A01 = K3.A01(AdErrorType.NO_FILL, strA07);
            this.A0B.A0D().A4X(k3A01.A03().getErrorCode(), A06(83, 22, 100));
            this.A06.A0G(k3A01);
            return;
        }
        String strA02 = anonymousClass92A04.A02();
        InterfaceC02250n interfaceC02250nA00 = this.A09.A00(anonymousClass94.A05().A0D());
        if (interfaceC02250nA00 == null) {
            this.A0B.A06().A8q(A06(142, 3, 37), C04218m.A0S, new C04228n(A06(0, 22, 2), strA02));
            AAW(K3.A00(AdErrorType.INTERNAL_ERROR));
            return;
        }
        AdPlacementType adPlacementTypeA00 = this.A07.A00();
        AdPlacementType adapterType = interfaceC02250nA00.A75();
        if (adPlacementTypeA00 != adapterType) {
            K3 k3A02 = K3.A01(AdErrorType.INTERNAL_ERROR, strA07);
            this.A0B.A0D().A4X(k3A02.A03().getErrorCode(), A06(105, 19, 7));
            this.A06.A0G(k3A02);
            return;
        }
        this.A00 = interfaceC02250nA00;
        AnonymousClass95 anonymousClass95A05 = anonymousClass94.A05();
        if (anonymousClass95A05.A0F()) {
            this.A0B.A0D().AE0();
        }
        JSONObject jSONObjectA04 = anonymousClass92A04.A04();
        if (jSONObjectA04 != null) {
            String strOptString = jSONObjectA04.optString(A06(255, 10, 23));
            this.A0B.A0D().AEV(strOptString);
            this.A0B.A0B(strOptString);
            XS xsA00 = C8I.A00();
            if (xsA00 != null) {
                xsA00.A0B(strOptString);
            }
            String requestId = A06(197, 17, 39);
            A0A(jSONObjectA04.optJSONObject(requestId));
            C02531p c02531p = new C02531p(jSONObjectA04, anonymousClass95A05, this.A07.A08, anonymousClass95A05.A0C());
            if (this.A05 == null) {
                String strA08 = A06(177, 20, 113);
                K3 k3A03 = K3.A01(AdErrorType.UNKNOWN_ERROR, strA08);
                this.A0B.A0D().A4X(k3A03.A03().getErrorCode(), strA08);
                this.A06.A0G(k3A03);
                return;
            }
            A0L(interfaceC02250nA00, anonymousClass94, anonymousClass92A04, c02531p);
            return;
        }
        String strA09 = A06(147, 18, 55);
        K3 error = K3.A01(AdErrorType.UNKNOWN_ERROR, strA09);
        this.A0B.A0D().A4X(error.A03().getErrorCode(), strA09);
        this.A06.A0G(error);
    }

    private final void A09(@Nullable String str, @Nullable AdExperienceType adExperienceType) {
        this.A0B.A0D().A4Y(str != null);
        this.A03 = System.currentTimeMillis();
        if (Build.VERSION.SDK_INT < 17) {
            AAW(new K3(AdErrorType.API_NOT_SUPPORTED, A06(0, 0, 73)));
            return;
        }
        try {
            this.A05 = this.A07.A01(this.A0B, new KE(this.A0B, str, this.A07.A08, this.A07.A07), adExperienceType);
            if (A0E[6].charAt(21) == '6') {
                throw new RuntimeException();
            }
            String[] strArr = A0E;
            strArr[4] = "3q2wB1pMY3UXfOrLgu";
            strArr[1] = "CsXqAZILgfX2KA";
            this.A0A.A0N(this.A05);
        } catch (K4 e) {
            AAW(K3.A02(e));
        }
    }

    private void A0A(@Nullable JSONObject jSONObject) {
        if (jSONObject != null) {
            this.A02 = jSONObject.optString(A06(165, 12, 93));
            C02320u.A0G(jSONObject);
        }
    }

    public final long A0B() {
        AnonymousClass94 anonymousClass94 = this.A04;
        if (anonymousClass94 != null) {
            return anonymousClass94.A03();
        }
        return -1L;
    }

    public final Handler A0C() {
        return A0F;
    }

    public final AnonymousClass95 A0D() {
        AnonymousClass94 anonymousClass94 = this.A04;
        if (anonymousClass94 == null) {
            return null;
        }
        return anonymousClass94.A05();
    }

    @Nullable
    public final String A0E() {
        InterfaceC02250n interfaceC02250n = this.A01;
        if (interfaceC02250n == null) {
            return null;
        }
        return interfaceC02250n.A61();
    }

    public final void A0F() {
        this.A0B.A0D().A2e(C0749Ly.A01(this.A03));
        if (this.A01 == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(A06(243, 12, 75), C0749Ly.A04(this.A03));
        new C0678Jb(this.A01.A61(), this.A08).A02(EnumC0677Ja.A08, map);
    }

    public final void A0G() {
        InterfaceC02250n interfaceC02250n = this.A01;
        String strA06 = A06(142, 3, 37);
        if (interfaceC02250n == null) {
            String strA07 = A06(22, 26, 7);
            this.A0B.A06().A8q(strA06, C04218m.A0I, new C04228n(strA07));
            AdErrorType adErrorType = AdErrorType.INTERNAL_ERROR;
            this.A0B.A0D().A4X(adErrorType.getErrorCode(), strA07);
            this.A06.A0G(K3.A01(adErrorType, adErrorType.getDefaultErrorMessage()));
            this.A0B.A0D().A4a();
            return;
        }
        if (this.A0C) {
            String strA08 = A06(124, 18, 67);
            this.A0B.A06().A8q(strA06, C04218m.A0E, new C04228n(strA08));
            AdErrorType adErrorType2 = AdErrorType.AD_ALREADY_STARTED;
            this.A0B.A0D().A4X(adErrorType2.getErrorCode(), strA08);
            this.A06.A0G(K3.A01(adErrorType2, adErrorType2.getDefaultErrorMessage()));
            this.A0B.A0D().A4Z();
            return;
        }
        if (!TextUtils.isEmpty(this.A01.A61())) {
            this.A08.A99(this.A01.A61());
        }
        this.A0B.A0D().A4b();
        this.A0C = true;
        A0J();
    }

    public final void A0H() {
        A0R(false);
    }

    public final void A0I() {
        String str = this.A02;
        if (str != null) {
            C02320u.A0D(str);
        }
    }

    public final void A0K(InterfaceC02250n interfaceC02250n) {
        if (interfaceC02250n != null) {
            interfaceC02250n.onDestroy();
        }
    }

    public final void A0M(AbstractC02260o abstractC02260o) {
        this.A06 = abstractC02260o;
    }

    public final void A0N(C02531p c02531p) {
        this.A0B.A0D().A4U();
        String strOptString = c02531p.A03().optString(A06(145, 2, 71));
        if (!TextUtils.isEmpty(strOptString)) {
            new C0678Jb(strOptString, this.A08).A02(EnumC0677Ja.A04, null);
        }
    }

    public void A0O(@Nullable String str) {
        A09(str, null);
    }

    public final void A0P(@Nullable String str) {
        A0O(str);
    }

    public final void A0Q(@Nullable String str, @Nullable AdExperienceType adExperienceType) {
        A09(str, adExperienceType);
    }

    public void A0R(boolean z) {
        if (!z && !this.A0C) {
            return;
        }
        this.A0B.A0D().A4c();
        A0K(this.A01);
        this.A0C = false;
    }

    public final boolean A0S() {
        AnonymousClass94 anonymousClass94 = this.A04;
        return anonymousClass94 == null || anonymousClass94.A0A();
    }

    @Override // com.facebook.ads.redexgen.X.KW
    public final synchronized void AAW(K3 k3) {
        A0C().post(new C1253cT(this, k3));
    }

    @Override // com.facebook.ads.redexgen.X.KW
    @SuppressLint({"CatchGeneralException"})
    public final synchronized void ACC(TW tw) {
        try {
            A08(tw);
        } catch (Exception e) {
            this.A0B.A06().A8q(A06(142, 3, 37), C04218m.A0L, new C04228n(e));
        }
    }
}
