package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.Window;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.internal.api.AudienceNetworkActivityApi;
import com.facebook.ads.internal.context.Repairable;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderImpl;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.52, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class AnonymousClass52 implements AudienceNetworkActivityApi, Repairable {
    public static byte[] A0Q;
    public static String[] A0R = {"6hyfNvrTK6t0uOk4ZUiKTcly4lO9QIT3", "Cx5XWQG9gTlQcsVl0OO6K9WlulTSTZ", "4fLDdlgMQ2q", "AM05mUF2qaDkDYU3MyDNTK", "rN7iVf06fBiMXo1UDWoI2bEJDxOmVmjv", "9bqAz3M9pAQkcUJXzFdGLS", "1D1uNCEUmAwDpqE", "h0QQnxfLOYpp7kAK6sPhgGYv8wQTA65G"};
    public int A00;
    public int A02;
    public long A03;
    public long A04;
    public Intent A05;
    public RelativeLayout A06;
    public C0678Jb A07;
    public EnumC0706Kd A08;

    @Nullable
    public MV A09;
    public N1 A0A;
    public C0794Ns A0B;

    @Nullable
    public PM A0C;
    public String A0D;
    public String A0E;

    @Nullable
    public String A0F;
    public boolean A0H;
    public boolean A0I;
    public boolean A0K;
    public boolean A0L;
    public final AudienceNetworkActivity A0M;
    public final AudienceNetworkActivityApi A0N;
    public final XT A0O;
    public final List<AnonymousClass50> A0P = new ArrayList();
    public int A01 = -1;
    public boolean A0G = false;
    public boolean A0J = false;

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0Q, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 111);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0Q = new byte[]{-37, 7, 40, 37, 56, 42, 55, 80, 67, 68, 78, 71, 2, 86, 81, 2, 75, 80, 72, 71, 84, 2, 88, 75, 71, 89, 54, 91, 82, 71, 2, 72, 84, 81, 79, 2, 75, 80, 86, 71, 80, 86, 2, 81, 84, 2, 85, 67, 88, 71, 70, 43, 80, 85, 86, 67, 80, 69, 71, 53, 86, 67, 86, 71, -24, -11, -26, -24, -22, -5, -16, -3, -16, -5, 0, -10, -1, -4, -8, 1, 7, -25, 2, -2, -8, 1, -44, -32, -34, -97, -41, -46, -44, -42, -45, -32, -32, -36, -97, -46, -43, -28, -97, -46, -43, -29, -42, -31, -32, -29, -27, -38, -33, -40, -97, -73, -70, -65, -70, -60, -71, -48, -78, -75, -48, -61, -74, -63, -64, -61, -59, -70, -65, -72, -48, -73, -67, -64, -56, 1, Ascii.CR, Ascii.VT, -52, 4, -1, 1, 3, 0, Ascii.CR, Ascii.CR, 9, -52, -1, 2, 17, -52, 7, Ascii.FF, Ascii.DC2, 3, Ascii.DLE, 17, Ascii.DC2, 7, Ascii.DC2, 7, -1, 10, -52, -1, 1, Ascii.DC2, 7, Ascii.DC4, 7, Ascii.DC2, Ascii.ETB, -3, 2, 3, 17, Ascii.DC2, Ascii.DLE, Ascii.CR, Ascii.ETB, 3, 2, -32, -20, -22, -85, -29, -34, -32, -30, -33, -20, -20, -24, -85, -34, -31, -16, -85, -26, -21, -15, -30, -17, -16, -15, -26, -15, -26, -34, -23, -85, -31, -26, -16, -22, -26, -16, -16, -30, -31, Ascii.SI, Ascii.ESC, Ascii.EM, -38, Ascii.DC2, Ascii.CR, Ascii.SI, 17, Ascii.SO, Ascii.ESC, Ascii.ESC, Ascii.ETB, -38, Ascii.CR, Ascii.DLE, Ascii.US, -38, Ascii.NAK, Ascii.SUB, 32, 17, Ascii.RS, Ascii.US, 32, Ascii.NAK, 32, Ascii.NAK, Ascii.CR, Ascii.CAN, -38, Ascii.DLE, Ascii.NAK, Ascii.US, Ascii.FS, Ascii.CAN, Ascii.CR, 37, 17, Ascii.DLE, -23, -11, -13, -76, -20, -25, -23, -21, -24, -11, -11, -15, -76, -25, -22, -7, -76, -17, -12, -6, -21, -8, -7, -6, -17, -6, -17, -25, -14, -76, -21, -8, -8, -11, -8, Ascii.DLE, Ascii.FS, Ascii.SUB, -37, 19, Ascii.SO, Ascii.DLE, Ascii.DC2, Ascii.SI, Ascii.FS, Ascii.FS, Ascii.CAN, -37, Ascii.SO, 17, 32, -37, Ascii.SYN, Ascii.ESC, 33, Ascii.DC2, Ascii.US, 32, 33, Ascii.SYN, 33, Ascii.SYN, Ascii.SO, Ascii.EM, -37, 19, Ascii.SYN, Ascii.ESC, Ascii.SYN, 32, Ascii.NAK, Ascii.FF, Ascii.SO, Ascii.DLE, 33, Ascii.SYN, 35, Ascii.SYN, 33, 38, 54, 66, SignedBytes.MAX_POWER_OF_TWO, 1, 57, 52, 54, 56, 53, 66, 66, 62, 1, 52, 55, 70, 1, 60, 65, 71, 56, 69, 70, 71, 60, 71, 60, 52, 63, 1, 60, SignedBytes.MAX_POWER_OF_TWO, 67, 69, 56, 70, 70, 60, 66, 65, 1, 63, 66, 58, 58, 56, 55, 77, 94, 77, 86, 92, 49, 38, 51, 41, 56, 40, 38, 53, 42, 69, 61, 60, 65, 57, 76, 65, 71, 70, Ascii.FS, 57, 76, 57, Ascii.DC2, Ascii.SO, 3, 5, 7, Ascii.SI, 7, Ascii.DLE, Ascii.SYN, -21, 6, -7, -8, -5, -3, -5, -22, -14, -3, 87, 89, 76, 75, 76, 77, 80, 85, 76, 75, 54, 89, 80, 76, 85, 91, 72, 91, 80, 86, 85, 50, 76, 96, 78, 65, 77, 81, 65, 79, 80, 48, 69, 73, 65, -8, -6, -20, -43, -12, -7, -17, -6, -21, 44, 36, 34, 41, -6, Ascii.US, 45, Ascii.RS, 43, Ascii.FF, Ascii.RS, Ascii.FS, 40, 39, Ascii.GS, 44, -12, -17, -33, -17, -14, -23, -27, -18, -12, -31, -12, -23, -17, -18, 57, 50, 45, 53, 57, 41, Ascii.CR, 40, 90, 77, 73, 91, 56, 93, 84, 73};
    }

    static {
        A07();
    }

    public AnonymousClass52(AudienceNetworkActivity audienceNetworkActivity, AudienceNetworkActivityApi audienceNetworkActivityApi) {
        this.A0M = audienceNetworkActivity;
        this.A0N = audienceNetworkActivityApi;
        this.A0O = AnonymousClass59.A01(audienceNetworkActivity);
        this.A0O.A0G(this);
    }

    @Nullable
    private MV A01(Intent intent) {
        C03404z c03404z = new C03404z(this, intent, this.A0O.A08(), this.A0O, null);
        if (this.A08 == null) {
            return null;
        }
        switch (this.A08) {
            case A05:
                return c03404z.A0C(this.A06);
            case A0B:
                return c03404z.A0A();
            case A0A:
                return c03404z.A0B();
            case A02:
                return c03404z.A03();
            case A09:
                return c03404z.A09();
            case A07:
                MV mvA07 = c03404z.A07();
                if (A0R[1].length() != 0) {
                    A0R[1] = "wwrXZHO6We2";
                    return mvA07;
                }
                A0R[1] = "bd05r2lrBXgQHiU8zhW56DndFWzJq";
                return mvA07;
            case A06:
                return c03404z.A06();
            case A08:
                MV mvA08 = c03404z.A08();
                if (A0R[2].length() == 25) {
                    throw new RuntimeException();
                }
                A0R[7] = "st3v0TpfdqXoPWlO02nQcse4uCAIapoF";
                return mvA08;
            case A03:
                return c03404z.A04();
            case A04:
                MV mvA05 = c03404z.A05();
                if (A0R[7].charAt(27) == 'B') {
                    throw new RuntimeException();
                }
                A0R[1] = "x";
                return mvA05;
            case A0C:
                return c03404z.A02();
            default:
                return null;
        }
    }

    private void A05() {
        String str = this.A0F;
        if (str != null) {
            this.A0C = PL.A01(this.A0O, str);
            if (this.A0C != null) {
                this.A06.addView(this.A0C, new RelativeLayout.LayoutParams(-1, -1));
            }
        }
    }

    private void A06() {
        if (!this.A0K) {
            if (A0G()) {
                A0D(EnumC0838Pm.A03.A02());
            } else {
                A0D(A04(139, 48, 47));
            }
            this.A0K = true;
        }
    }

    private void A08(Intent intent) {
        if (JD.A0u(this.A0M)) {
            EnumC0706Kd enumC0706Kd = this.A08;
            EnumC0706Kd enumC0706Kd2 = EnumC0706Kd.A02;
            if (A0R[2].length() == 25) {
                throw new RuntimeException();
            }
            A0R[1] = "ROWUzhbvPevH2";
            if (enumC0706Kd != enumC0706Kd2 && Build.VERSION.SDK_INT >= 18) {
                this.A0B = new C0794Ns();
                this.A0B.A0C(intent.getStringExtra(A04(419, 11, 51)));
                this.A0B.A0B(this.A0M.getPackageName());
                long longExtra = intent.getLongExtra(A04(462, 11, 109), 0L);
                if (longExtra != 0) {
                    this.A0B.A09(longExtra);
                }
                TextView textView = new TextView(this.A0M);
                textView.setText(A04(1, 5, 84));
                textView.setTextColor(-1);
                M5.A0M(textView, Color.argb(160, 0, 0, 0));
                textView.setPadding(5, 5, 5, 5);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(12, -1);
                layoutParams.addRule(11, -1);
                textView.setLayoutParams(layoutParams);
                AnonymousClass51 anonymousClass51 = new AnonymousClass51(this);
                textView.setOnLongClickListener(anonymousClass51);
                this.A06.setOnLongClickListener(anonymousClass51);
                this.A06.getOverlay().add(this.A0B);
            }
        }
    }

    private void A09(Intent intent, @Nullable Bundle bundle) {
        String strA04 = A04(IronSourceError.ERROR_NO_INTERNET_CONNECTION, 8, 117);
        String strA05 = A04(512, 8, 85);
        String strA06 = A04(438, 24, 120);
        if (bundle != null) {
            Bundle adnwSavedStateBundle = L9.A02(bundle, DynamicLoaderImpl.class.getClassLoader());
            this.A01 = adnwSavedStateBundle.getInt(strA06, -1);
            this.A0D = adnwSavedStateBundle.getString(strA05);
            this.A08 = (EnumC0706Kd) adnwSavedStateBundle.getSerializable(strA04);
            return;
        }
        this.A01 = intent.getIntExtra(strA06, -1);
        this.A0D = intent.getStringExtra(strA05);
        this.A08 = (EnumC0706Kd) intent.getSerializableExtra(strA04);
        this.A02 = intent.getIntExtra(A04(482, 16, 74), 0) * 1000;
        this.A0J = intent.getBooleanExtra(A04(473, 9, 23), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x005a  */
    public void A0D(String str) {
        if (A04(345, 47, 100).equals(str) || EnumC0838Pm.A0A.A02().equals(str)) {
            this.A0I = true;
        }
        if (!A04(265, 35, 23).equals(str)) {
            String strA02 = EnumC0838Pm.A09.A02();
            if (A0R[6].length() != 15) {
                throw new RuntimeException();
            }
            String[] strArr = A0R;
            strArr[5] = "BsUqgJlN3izr4734FAkiK4";
            strArr[3] = "DZ4pb9dksBh2p0w2isnwDh";
            if (strA02.equals(str)) {
                this.A0H = true;
            }
        } else {
            this.A0H = true;
        }
        if (A04(86, 53, 2).equals(str)) {
            finish(9);
        } else if (A04(300, 45, 62).equals(str)) {
            finish(10);
        } else {
            A0F(str, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0E(String str, C1S c1s) {
        if (this.A09 == null) {
            return;
        }
        if (this.A0A == null) {
            XT xt = this.A0O;
            this.A0A = N2.A02(xt, xt.A08(), str, c1s, this.A09, new C1192bL(this));
            this.A0A.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        }
        M5.A0J(this.A0A);
        M5.A0T(this.A06);
        this.A06.addView(this.A0A);
        this.A0A.A0J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0F(String str, @Nullable C9N c9n) {
        Intent intent = new Intent(str + A04(0, 1, 50) + this.A0D);
        if (c9n != null) {
            intent.putExtra(A04(392, 5, 121), c9n);
        }
        C2M.A00(this.A0M).A07(intent);
    }

    private boolean A0G() {
        return this.A08 == EnumC0706Kd.A0B || this.A08 == EnumC0706Kd.A0A || this.A08 == EnumC0706Kd.A04 || this.A08 == EnumC0706Kd.A0C;
    }

    public final AudienceNetworkActivity A0H() {
        return this.A0M;
    }

    public final XT A0I() {
        return this.A0O;
    }

    @VisibleForTesting
    public final void A0J() {
        if (A0G()) {
            A0D(EnumC0838Pm.A09.A02());
        } else {
            A0D(A04(265, 35, 23));
        }
    }

    public final void A0K(AnonymousClass50 anonymousClass50) {
        this.A0P.add(anonymousClass50);
    }

    public final void A0L(AnonymousClass50 anonymousClass50) {
        this.A0P.remove(anonymousClass50);
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void finish(int i) {
        this.A0O.A0D().A2Q(String.valueOf(A0H().hashCode()), i);
        if (this.A0M.isFinishing()) {
            return;
        }
        if (JD.A1C(this.A0O) && !this.A0I && !this.A0H) {
            this.A0O.A0D().A9X();
            A0J();
        }
        if (A0G() && !this.A0G) {
            A0D(EnumC0838Pm.A05.A02());
        } else {
            A0D(A04(187, 39, 14));
        }
        A06();
        this.A0N.finish(i);
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onActivityResult(int i, int i2, Intent intent) {
        MV mv = this.A09;
        if (mv != null && mv.onActivityResult(i, i2, intent)) {
            return;
        }
        C0916Sm.A0A(i, i2, intent);
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onBackPressed() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.A03 += jCurrentTimeMillis - this.A04;
        this.A04 = jCurrentTimeMillis;
        if (this.A03 > this.A02) {
            boolean shouldIntercept = false;
            Iterator<AnonymousClass50> it = this.A0P.iterator();
            while (it.hasNext()) {
                if (it.next().A8E()) {
                    shouldIntercept = true;
                }
            }
            if (!shouldIntercept) {
                this.A0N.onBackPressed();
            }
        }
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onConfigurationChanged(Configuration configuration) {
        if (this.A00 != configuration.orientation) {
            HashMap map = new HashMap();
            int i = configuration.orientation;
            String strA04 = A04(498, 14, 17);
            if (i == 1) {
                map.put(strA04, A04(430, 8, 26));
            } else {
                map.put(strA04, A04(397, 9, 86));
            }
            this.A07.A02(EnumC0677Ja.A0K, map);
            this.A00 = configuration.orientation;
        }
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onCreate(@Nullable Bundle bundle) {
        M7.A02();
        if (JD.A1Q(this.A0M)) {
            Window window = this.A0M.getWindow();
            String[] strArr = A0R;
            if (strArr[0].charAt(26) != strArr[4].charAt(26)) {
                throw new RuntimeException();
            }
            A0R[6] = "7njofUp2AYjKONZ";
            window.setFlags(16777216, 16777216);
        }
        this.A05 = L9.A01(this.A0M.getIntent(), DynamicLoaderImpl.class.getClassLoader());
        XT xtA03 = L9.A03(this.A05);
        if (xtA03 != null) {
            this.A0O.A0E(xtA03.A0D());
            this.A0O.A0B(xtA03.A0A());
        }
        this.A0O.A0D().A2R(String.valueOf(A0H().hashCode()));
        this.A0M.requestWindowFeature(1);
        this.A0M.getWindow().setFlags(1024, 1024);
        this.A06 = new RelativeLayout(this.A0M);
        M5.A0M(this.A06, 0);
        this.A0M.setContentView(this.A06, new RelativeLayout.LayoutParams(-1, -1));
        A09(this.A05, bundle);
        this.A09 = A01(this.A05);
        MV mv = this.A09;
        if (mv == null) {
            this.A0O.A06().A8q(A04(64, 11, 24), C04218m.A02, new C04228n(A04(6, 58, 115)));
            A0J();
            finish(7);
            return;
        }
        mv.A8e(this.A05, bundle, this);
        A0D(A04(226, 39, 61));
        this.A04 = System.currentTimeMillis();
        this.A0F = this.A05.getStringExtra(A04(406, 13, 105));
        A05();
        A08(this.A05);
        this.A00 = this.A0M.getResources().getConfiguration().orientation;
        String strA04 = A04(75, 11, 36);
        if (bundle != null) {
            this.A0E = bundle.getString(strA04);
        } else {
            this.A0E = this.A05.getStringExtra(strA04);
        }
        this.A07 = new C0678Jb(this.A0E, this.A0O.A08());
        if (this.A0J && !this.A0M.isFinishing()) {
            this.A0O.A0D().ADu();
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0062  */
    /* JADX WARN: Code duplicated, block: B:17:0x006a  */
    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onDestroy() {
        this.A0O.A0D().A2S(String.valueOf(A0H().hashCode()));
        A06();
        RelativeLayout relativeLayout = this.A06;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        MV mv = this.A09;
        if (mv != null) {
            mv.onDestroy();
            String[] strArr = A0R;
            if (strArr[0].charAt(26) != strArr[4].charAt(26)) {
                throw new RuntimeException();
            }
            A0R[1] = "BK5JyIukG";
            this.A09 = null;
        }
        C0794Ns c0794Ns = this.A0B;
        String[] strArr2 = A0R;
        if (strArr2[0].charAt(26) == strArr2[4].charAt(26)) {
            A0R[2] = "VoJV9dI9dal5KZ60JkB8i5Bpps";
            if (c0794Ns != null) {
                if (JD.A0u(this.A0M)) {
                    this.A0B.A07();
                }
            }
        } else if (c0794Ns != null) {
            if (JD.A0u(this.A0M)) {
                this.A0B.A07();
            }
        }
        N1 n1 = this.A0A;
        if (A0R[2].length() != 25) {
            String[] strArr3 = A0R;
            strArr3[5] = "rHb3ILEFnyWtMYiOwcguj0";
            strArr3[3] = "XKBHK5KZoSEcfbvzOM5yLt";
            if (n1 == null) {
                return;
            }
        } else if (n1 == null) {
            return;
        }
        n1.A0I();
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onPause() {
        this.A0O.A0D().A2T(String.valueOf(A0H().hashCode()));
        this.A03 += System.currentTimeMillis() - this.A04;
        MV mv = this.A09;
        if (mv != null) {
            mv.ABU(false);
            if (!this.A0M.isFinishing()) {
                this.A07.A02(EnumC0677Ja.A0E, null);
                this.A0L = true;
            }
        }
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onResume() {
        this.A0O.A0D().A2U(String.valueOf(A0H().hashCode()));
        this.A04 = System.currentTimeMillis();
        MV mv = this.A09;
        if (mv != null) {
            mv.ABt(false);
            if (this.A0L) {
                this.A07.A02(EnumC0677Ja.A0F, null);
            }
        }
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onSaveInstanceState(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        MV mv = this.A09;
        if (mv != null) {
            mv.AE6(bundle2);
        }
        bundle2.putInt(A04(438, 24, 120), this.A01);
        bundle2.putString(A04(512, 8, 85), this.A0D);
        bundle2.putString(A04(75, 11, 36), this.A0E);
        bundle2.putSerializable(A04(IronSourceError.ERROR_NO_INTERNET_CONNECTION, 8, 117), this.A08);
        L9.A08(bundle, bundle2);
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onStart() {
        this.A0O.A0D().A2V(String.valueOf(A0H().hashCode()));
        int i = this.A01;
        if (i != -1) {
            MP.A02(this.A0M, i, this.A0O);
        }
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onStop() {
        this.A0O.A0D().A2W(String.valueOf(A0H().hashCode()));
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C03635x.A02(null, motionEvent);
        return this.A0N.onTouchEvent(motionEvent);
    }

    @Override // com.facebook.ads.internal.context.Repairable
    public final void repair(Throwable th) {
        A0J();
        finish(5);
    }
}
