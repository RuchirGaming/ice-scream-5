package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.view.ToolbarActionView$ToolbarActionMode;
import com.facebook.proguard.annotations.DoNotStrip;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.85, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
@SuppressLint({"ViewConstructor"})
public final class AnonymousClass85 extends T4 implements PJ {
    public static byte[] A0N;
    public static String[] A0O = {"jpfQHsJU1lQWxp7CXlwdVdxcmzkEjD3g", "zEjz0M8mBGIlVid6uM60nN2wm9TWrUGD", "N1PpSZkKdQQSk7AxXPBdtL04F7CB9SRH", "NsCDsqdLjA318x1fHEY8u0Kcg9miAoAi", "WmIcjMDFfLwNDk", "", "Zb94j8IQkKLdVAKFmXIR3eGQpuAhW41l", "pxOHyfKHQ8aixQeNEjeruqZzDXsiYM9P"};
    public static final int A0P;
    public static final int A0Q;
    public static final int A0R;
    public static final int A0S;
    public int A00;
    public int A01;
    public int A02;

    @Nullable
    public RelativeLayout A03;
    public C1269cj A04;
    public C7J A05;

    @Nullable
    public C2F A06;

    @Nullable
    public AbstractC0799Nx A07;

    @Nullable
    public O9 A08;

    @Nullable
    public C0885Rh A09;

    @Nullable
    @DoNotStrip
    public QY A0A;
    public QZ A0B;

    @Nullable
    public String A0C;
    public List<PE> A0D;
    public final int A0E;
    public final C1I A0F;
    public final XT A0G;
    public final C0750Lz A0H;
    public final MU A0I;
    public final ON A0J;
    public final PK A0K;
    public final PK A0L;
    public final IS A0M;

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0N, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            int i5 = (bArrCopyOfRange[i4] - i3) - 14;
            if (A0O[0].charAt(17) == 'P') {
                throw new RuntimeException();
            }
            A0O[5] = "";
            bArrCopyOfRange[i4] = (byte) i5;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0B() {
        byte[] bArr = {94, -117, -117, -120, -117, 57, 124, -117, 126, 122, -115, -126, -121, -128, 57, 124, 122, -117, -120, -114, -116, 126, -123, 57, -113, -126, 126, -112, 89, -122, -122, -125, -122, 52, -117, 124, 125, -128, 121, 52, 119, 117, -122, -125, -119, -121, 121, -128, 52, 119, 117, -122, 120, 52, 119, 124, 117, -126, 123, 121, 66, 91, 87, 86, -118, 121, 126, 122, -125, 120, 122, 99, 122, -119, -116, -124, -121, -128, -97, -94, -99, -94, -97, -78, -97, -99, -96, -77, -84, -94, -86, -93, -33, -21, -23, -86, -30, -35, -33, -31, -34, -21, -21, -25, -86, -35, -32, -17, -86, -27, -22, -16, -31, -18, -17, -16, -27, -16, -27, -35, -24, -86, -33, -24, -27, -33, -25, -31, -32};
        if (A0O[0].charAt(17) == 'P') {
            throw new RuntimeException();
        }
        A0O[0] = "0pXVmbGKHAzIVbBBK7Eyv6Mrdc2f0VIY";
        A0N = bArr;
    }

    static {
        A0B();
        A0Q = (int) (LY.A00 * 8.0f);
        A0R = (int) (LY.A00 * 8.0f);
        A0S = (int) (LY.A00 * 12.0f);
        A0P = (int) (LY.A00 * 42.0f);
    }

    public AnonymousClass85(XT xt, JT jt, C7J c7j, MU mu, C1269cj c1269cj) {
        super(xt, jt, mu, c1269cj);
        this.A0H = new C0750Lz();
        this.A00 = -1;
        this.A05 = c7j;
        this.A0G = xt;
        this.A0I = mu;
        this.A0E = super.A08.A0X().size();
        this.A0M = new IS(this.A0G);
        this.A0L = new PK(this.A0G, PI.A04, this);
        this.A0K = new PK(this.A0G, PI.A03, this);
        this.A0J = new OM(this.A0G, jt, getAudienceNetworkListener(), this.A04, null, this.A0B, this.A0H).A0J();
        this.A0F = c1269cj.A0J().A01();
        if (JD.A1R(this.A0G)) {
            super.A0C.setProgressSpinnerInvisible(true);
        }
    }

    private void A08() {
        if (this.A00 > 0) {
            this.A0K.setVisibility(0);
        } else {
            this.A0K.setVisibility(8);
        }
        if (this.A00 != this.A0E - 1) {
            PK pk = this.A0L;
            String[] strArr = A0O;
            if (strArr[7].charAt(14) == strArr[1].charAt(14)) {
                throw new RuntimeException();
            }
            A0O[0] = "6a52QfyEa3IWfhbHGHqjZ8J10HxaoQoC";
            pk.setVisibility(0);
            return;
        }
        this.A0L.setVisibility(8);
    }

    private void A09() {
        if (this.A08 != null && this.A06 != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            if (getResources().getConfiguration().orientation == 1) {
                layoutParams.addRule(3, this.A06.getId());
                layoutParams.setMargins(0, A0Q, 0, 0);
            } else {
                layoutParams.addRule(12);
                layoutParams.setMargins(0, 0, 0, A0Q);
            }
            layoutParams.addRule(14);
            this.A08.setLayoutParams(layoutParams);
        }
    }

    private void A0A() {
        int iMin;
        int i;
        int childWidth;
        int i2 = getResources().getConfiguration().orientation;
        int i3 = LY.A01.widthPixels;
        int i4 = LY.A01.heightPixels;
        if (i2 == 1) {
            int height = A0Q;
            int i5 = i3 - (height * 4);
            int height2 = i4 / 2;
            iMin = Math.min(i5, height2);
            i = (i3 - iMin) / 8;
            childWidth = i * 4;
            this.A0K.setVisibility(8);
            this.A0L.setVisibility(8);
        } else {
            iMin = Math.min(i4, i3);
            i = (i3 - iMin) / 2;
            childWidth = i;
            A08();
        }
        C2F c2f = this.A06;
        if (c2f != null) {
            C0884Rg fullscreenCarouselRecyclerViewAdapter = c2f.getFullscreenCarouselRecyclerViewAdapter();
            if (fullscreenCarouselRecyclerViewAdapter != null) {
                fullscreenCarouselRecyclerViewAdapter.A0F(iMin, i, childWidth);
                fullscreenCarouselRecyclerViewAdapter.A06();
                return;
            }
            return;
        }
        Log.e(A06(61, 17, 7), A06(0, 28, 11));
        onDestroy();
    }

    private final void A0C() {
        C2F c2f = this.A06;
        if (c2f != null) {
            c2f.removeAllViews();
            this.A06 = null;
        }
        O9 o9 = this.A08;
        if (o9 != null) {
            o9.removeAllViews();
            this.A08 = null;
        }
        RelativeLayout relativeLayout = this.A03;
        if (A0O[5].length() != 0) {
            throw new RuntimeException();
        }
        A0O[5] = "";
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
    }

    private final void A0D(int i, @Nullable Bundle bundle) {
        boolean z = i == 1;
        this.A03 = new RelativeLayout(getContext());
        this.A07 = new SV(this.A0G, 0, this.A0D.get(0).A03().A0E().A00() == C1E.A05, this.A0F, super.A08.A0K().A0F().A06(), A06(92, 37, 110), getAdEventManager(), this.A0I, this.A0B, this.A0H);
        this.A07.A0A(z ? 1 : 0);
        this.A03.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.A0A = new C0883Rf(this);
        this.A0B = new QZ(this, 1, new WeakReference(this.A0A), this.A0G);
        this.A0B.A0W(this.A01);
        this.A0B.A0X(this.A02);
        this.A06 = new C2F(this.A0G);
        M5.A0K(this.A06);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        this.A09 = new C0885Rh(this.A06, i, this.A0D, this.A0B, bundle);
        if (this.A0C != null) {
            this.A06.setAdapter(new C0884Rg(this.A0G, this.A0D, this.A04, super.A0A, this.A05, this.A0B, this.A0H, getAudienceNetworkListener(), this.A0C, this.A09, this.A0M));
            A0A();
        } else {
            if (A0O[0].charAt(17) == 'P') {
                throw new RuntimeException();
            }
            A0O[5] = "";
            Log.e(A06(61, 17, 7), A06(0, 28, 11));
            onDestroy();
        }
        A0F(this.A09);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        if (JD.A1E(this.A0G)) {
            InterfaceC0682Jf interfaceC0682JfA09 = this.A0G.A09();
            C2F c2f = this.A06;
            String strA0Q = super.A08.A0Q();
            if (A0O[4].length() == 17) {
                throw new RuntimeException();
            }
            A0O[5] = "";
            interfaceC0682JfA09.AFC(c2f, strA0Q, false);
        }
        this.A03.addView(this.A06, layoutParams);
        A09();
        this.A03.addView(this.A08);
        this.A07.setTitleMaxLines(3);
        this.A07.A09();
        this.A07.A08();
        this.A03.addView(this.A07, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        int i2 = A0P;
        layoutParams3.width = i2;
        layoutParams3.height = i2;
        layoutParams3.setMargins(A0Q, 0, 0, 0);
        layoutParams4.addRule(11);
        layoutParams4.addRule(15);
        int i3 = A0P;
        layoutParams4.width = i3;
        layoutParams4.height = i3;
        layoutParams4.setMargins(0, 0, A0Q, 0);
        this.A03.addView(this.A0K, layoutParams3);
        this.A03.addView(this.A0L, layoutParams4);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(12);
        this.A03.addView(this.A0M, layoutParams5);
        A0U(this.A03, true, i);
        removeView(findViewById(OH.A00));
        boolean isPortrait = JD.A1t(this.A0G);
        if (isPortrait) {
            M5.A0M(this, -1);
        } else {
            OH.A00(this.A0J.A05(), this, this.A04.A0K().A0D().A07());
        }
        if (this.A0C != null) {
            this.A07.setInfo(this.A04.A0K().A0E(), this.A04.A0K().A0F(), this.A0C, super.A08.A0N().A01(), null);
        }
    }

    private void A0E(C1269cj c1269cj) {
        this.A04 = c1269cj;
        this.A0C = this.A04.A0Q();
        this.A01 = this.A04.A0E();
        this.A02 = this.A04.A0F();
        List<AnonymousClass19> listA0X = this.A04.A0X();
        this.A0D = new ArrayList(listA0X.size());
        for (int i = 0; i < listA0X.size(); i++) {
            this.A0D.add(new PE(i, listA0X.size(), listA0X.get(i)));
        }
    }

    private void A0F(C0885Rh c0885Rh) {
        new C0572Et().A0G(this.A06);
        c0885Rh.A0Z(new C0882Re(this));
        this.A08 = new O9(this.A0G, super.A05.A01(), this.A0D.size());
        M5.A0K(this.A08);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, A0R);
        layoutParams.setMargins(0, A0S, 0, 0);
        this.A08.setLayoutParams(layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.T4
    public final boolean A0a() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.MV
    public final void A8e(Intent intent, @Nullable Bundle bundle, AnonymousClass52 anonymousClass52) {
        C1269cj c1269cj = (C1269cj) intent.getSerializableExtra(A06(78, 14, 48));
        A0V(anonymousClass52);
        if (c1269cj != null) {
            A0E(c1269cj);
        }
        A0D(anonymousClass52.A0H().getResources().getConfiguration().orientation, bundle);
        anonymousClass52.A0K(new C0881Rd(this, anonymousClass52));
        int iA03 = super.A08.A0K().A0D().A03();
        if (iA03 > 0) {
            A0T(iA03);
        }
    }

    @Override // com.facebook.ads.redexgen.X.T4, com.facebook.ads.redexgen.X.MV
    public final void ABU(boolean z) {
        super.ABU(z);
        C0885Rh c0885Rh = this.A09;
        if (c0885Rh != null) {
            c0885Rh.A0Q();
        }
    }

    @Override // com.facebook.ads.redexgen.X.T4, com.facebook.ads.redexgen.X.MV
    public final void ABt(boolean z) {
        super.ABt(z);
        C0885Rh c0885Rh = this.A09;
        if (c0885Rh != null) {
            c0885Rh.A0R();
        }
    }

    @Override // com.facebook.ads.redexgen.X.PJ
    public final void ACD(PI pi) {
        int i;
        C2F c2f = this.A06;
        if (c2f != null) {
            C1210be layoutManager = c2f.getLayoutManager();
            if (pi == PI.A03) {
                int i2 = this.A00;
                i = i2 <= 0 ? 0 : i2 - 1;
                layoutManager.A21(this.A06, new C03164b(), i);
            } else {
                int i3 = this.A00;
                int i4 = this.A0E;
                i = i3 >= i4 + (-1) ? i4 - 1 : i3 + 1;
                layoutManager.A21(this.A06, new C03164b(), i);
            }
            setUpLayoutForCardAtIndex(i);
        }
    }

    @Override // com.facebook.ads.redexgen.X.MV
    public final void AE6(Bundle bundle) {
        C0885Rh c0885Rh = this.A09;
        if (c0885Rh != null) {
            c0885Rh.A0X(bundle);
        }
    }

    @Override // com.facebook.ads.redexgen.X.T4
    @ToolbarActionView$ToolbarActionMode
    public int getCloseButtonStyle() {
        return 0;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        AE6(new Bundle());
        super.onConfigurationChanged(configuration);
        A0A();
        C2F c2f = this.A06;
        if (c2f != null && this.A09 != null) {
            c2f.getLayoutManager().A1t(Math.max(this.A00, 0));
            this.A09.A0U(Math.max(this.A00, 0));
        }
        A09();
        AbstractC0799Nx abstractC0799Nx = this.A07;
        if (abstractC0799Nx != null) {
            abstractC0799Nx.A0A(configuration.orientation);
        }
    }

    @Override // com.facebook.ads.redexgen.X.T4, com.facebook.ads.redexgen.X.MV
    public final void onDestroy() {
        super.onDestroy();
        if (JD.A1E(this.A0G)) {
            InterfaceC0682Jf interfaceC0682JfA09 = this.A0G.A09();
            if (A0O[0].charAt(17) == 'P') {
                throw new RuntimeException();
            }
            A0O[4] = "nCvA44nJ0TVVJ";
            interfaceC0682JfA09.AF3(this.A06);
        }
        if (!TextUtils.isEmpty(this.A0C)) {
            super.A0A.A8n(this.A0C, new C0796Nu().A03(this.A0B).A02(this.A0H).A05());
        }
        A0C();
        this.A0B.A0V();
        this.A0B = null;
        this.A0A = null;
        this.A0D = null;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.A0H.A06(motionEvent, this, this);
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    public void setUpLayoutForCardAtIndex(int i) {
        O9 o9 = this.A08;
        if (o9 != null) {
            o9.A00(i);
        }
        AnonymousClass19 anonymousClass19A0L = this.A04.A0L(i);
        if (anonymousClass19A0L != null && this.A00 != i) {
            this.A00 = i;
            if (getResources().getConfiguration().orientation == 2) {
                A08();
            }
            removeView(findViewById(OH.A00));
            if (JD.A1t(this.A0G)) {
                M5.A0M(this, -1);
            } else {
                OH.A00(this.A0J.A05(), this, anonymousClass19A0L.A0D().A07());
            }
            if (this.A0C != null) {
                AbstractC0799Nx abstractC0799Nx = this.A07;
                if (A0O[0].charAt(17) == 'P') {
                    throw new RuntimeException();
                }
                A0O[6] = "kFih28rpO37RepskuaJrvvoNb65qRIkh";
                if (abstractC0799Nx == null) {
                    Log.e(A06(61, 17, 7), A06(28, 33, 6));
                } else {
                    abstractC0799Nx.setInfo(anonymousClass19A0L.A0E(), anonymousClass19A0L.A0F(), this.A0C, super.A08.A0N().A01(), null);
                }
            } else {
                Log.e(A06(61, 17, 7), A06(28, 33, 6));
            }
            if (!TextUtils.isEmpty(anonymousClass19A0L.A0D().A08())) {
                this.A0M.setVisibility(0);
            } else {
                this.A0M.setVisibility(8);
            }
        }
    }
}
