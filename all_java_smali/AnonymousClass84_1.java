package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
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

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.84, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class AnonymousClass84 extends T4 {
    public static byte[] A0E;
    public static String[] A0F = {"hEO5MspmmQwWZDjfO9hYkGtE8t8ljCUN", "895GOd6GqHS2SDNwtQvAqIE", "zBXblOu1CdgXx49mdyV8flA", "GxqIbNjcrUQMSJiuMkyJv1mwkudVYaGP", "be3ZgXhlaup3yXbKLr41yKjcTusIQNjx", "HLi8FTj59ZkYUe8FmXrpO0CEflvtIm0o", "7bereGXxKpIS6kk2UNHV0kt11i4QSfeP", "LRvrjmvhZNKPrr4qRukG9JYrfPQqD7wd"};
    public static final int A0G;
    public static final int A0H;
    public static final int A0I;
    public static final int A0J;
    public static final int A0K;
    public int A00;
    public int A01;

    @Nullable
    public LinearLayout A02;
    public C1269cj A03;
    public C7J A04;

    @Nullable
    public C2F A05;

    @Nullable
    public O9 A06;
    public C0885Rh A07;

    @DoNotStrip
    public QY A08;
    public QZ A09;
    public String A0A;
    public List<PE> A0B;
    public final XT A0C;
    public final C0750Lz A0D;

    public static String A07(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0F;
            if (strArr[0].charAt(22) != strArr[6].charAt(22)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0F;
            strArr2[5] = "I427OJiZERIl1pgFYs7VIJxgJMuHqTWY";
            strArr2[4] = "m1VK8a3APoHjuOOKlTc7gi9yCeUy6Tbh";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 74);
            i4++;
        }
    }

    public static void A09() {
        A0E = new byte[]{118, 115, 72, 115, 118, 99, 118, 72, 117, 98, 121, 115, 123, 114};
    }

    static {
        A09();
        A0G = (int) (LY.A00 * 48.0f);
        A0H = (int) (LY.A00 * 8.0f);
        A0I = (int) (LY.A00 * 8.0f);
        A0K = (int) (LY.A00 * 56.0f);
        A0J = (int) (LY.A00 * 12.0f);
    }

    public AnonymousClass84(XT xt, JT jt, C7J c7j, MU mu, C1269cj c1269cj) {
        super(xt, jt, mu, c1269cj);
        this.A0D = new C0750Lz();
        this.A04 = c7j;
        this.A0C = xt;
    }

    private final void A0A() {
        LinearLayout linearLayout = this.A02;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            this.A02 = null;
        }
        C2F c2f = this.A05;
        if (c2f != null) {
            c2f.removeAllViews();
            this.A05 = null;
        }
        O9 o9 = this.A06;
        if (o9 != null) {
            o9.removeAllViews();
            this.A06 = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0121  */
    private final void A0B(int i, @Nullable Bundle bundle) {
        int childSpacing;
        int i2;
        int i3;
        AnonymousClass84 anonymousClass84;
        this.A02 = new LinearLayout(getContext());
        if (i == 1) {
            this.A02.setGravity(17);
        } else {
            LinearLayout linearLayout = this.A02;
            String[] strArr = A0F;
            String str = strArr[5];
            String str2 = strArr[4];
            int height = str.charAt(16);
            int width = str2.charAt(16);
            if (height != width) {
                A0F[3] = "ZjfK78AcBdGmJYtKFzysYxy2ZjwGAIzu";
                linearLayout.setGravity(48);
            }
            throw new RuntimeException();
        }
        this.A02.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.A02.setOrientation(1);
        int i4 = LY.A01.widthPixels;
        int childSpacing2 = LY.A01.heightPixels;
        if (i == 1) {
            int height2 = A0H;
            int i5 = i4 - (height2 * 4);
            int height3 = childSpacing2 / 2;
            childSpacing = Math.min(i5, height3);
            i2 = (i4 - childSpacing) / 8;
            i3 = i2 * 4;
        } else {
            int height4 = A0K;
            int width2 = A0G;
            int height5 = height4 + width2;
            int width3 = A0H;
            childSpacing = childSpacing2 - (height5 + (width3 * 4));
            i2 = A0H;
            i3 = i2 * 2;
        }
        this.A08 = new RY(this);
        this.A09 = new QZ(this, 1, new WeakReference(this.A08), this.A0C);
        QZ qz = this.A09;
        int extraSpacing = this.A00;
        qz.A0W(extraSpacing);
        QZ qz2 = this.A09;
        int extraSpacing2 = this.A01;
        qz2.A0X(extraSpacing2);
        this.A05 = new C2F(this.A0C);
        this.A05.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        this.A07 = new C0885Rh(this.A05, i, this.A0B, this.A09, bundle);
        this.A05.setAdapter(new RZ(this.A0C, this.A0B, this.A03, super.A0A, this.A04, this.A09, this.A0D, getAudienceNetworkListener(), this.A0A, childSpacing, i2, i3, i, this.A07));
        if (i == 1) {
            anonymousClass84 = this;
            anonymousClass84.A0D(anonymousClass84.A07);
        } else {
            anonymousClass84 = this;
        }
        LinearLayout linearLayout2 = anonymousClass84.A02;
        C2F c2f = anonymousClass84.A05;
        if (A0F[7].charAt(26) != 'a') {
            String[] strArr2 = A0F;
            strArr2[0] = "pS0yYjaDPNGuTrfnUmeGhxtdEtLadoEJ";
            strArr2[6] = "mwC7eMAbLdHre0yQkkMBVztsNAF33a9m";
            linearLayout2.addView(c2f);
            O9 o9 = anonymousClass84.A06;
            if (o9 != null) {
                LinearLayout linearLayout3 = anonymousClass84.A02;
                String[] strArr3 = A0F;
                String str3 = strArr3[5];
                String str4 = strArr3[4];
                int iCharAt = str3.charAt(16);
                int width4 = str4.charAt(16);
                if (iCharAt == width4) {
                    throw new RuntimeException();
                }
                A0F[3] = "7ZjVpxQcOo2BFfYt51qxyVC8jdlns0bj";
                linearLayout3.addView(o9);
            }
            boolean zA1E = JD.A1E(anonymousClass84.A0C);
            String[] strArr4 = A0F;
            String str5 = strArr4[0];
            String str6 = strArr4[6];
            int iCharAt2 = str5.charAt(22);
            int width5 = str6.charAt(22);
            if (iCharAt2 == width5) {
                A0F[3] = "nKvQ299cRrmi8SltfoUYXILZ1CbfqCSq";
                if (zA1E) {
                    anonymousClass84.A0C.A09().AFC(anonymousClass84.A05, ((T4) anonymousClass84).A08.A0Q(), false);
                }
            } else if (zA1E) {
                anonymousClass84.A0C.A09().AFC(anonymousClass84.A05, ((T4) anonymousClass84).A08.A0Q(), false);
            }
            anonymousClass84.A0U(anonymousClass84.A02, false, i);
            return;
        }
        throw new RuntimeException();
    }

    private void A0C(C1269cj c1269cj) {
        this.A03 = c1269cj;
        this.A0A = this.A03.A0Q();
        this.A00 = this.A03.A0E();
        this.A01 = this.A03.A0F();
        List<AnonymousClass19> listA0X = this.A03.A0X();
        this.A0B = new ArrayList(listA0X.size());
        for (int i = 0; i < listA0X.size(); i++) {
            this.A0B.add(new PE(i, listA0X.size(), listA0X.get(i)));
        }
    }

    private void A0D(C0885Rh c0885Rh) {
        new C0572Et().A0G(this.A05);
        c0885Rh.A0Z(new RX(this));
        this.A06 = new O9(this.A0C, super.A05.A01(), this.A0B.size());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, A0I);
        layoutParams.setMargins(0, A0J, 0, 0);
        this.A06.setLayoutParams(layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.T4
    public final boolean A0a() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.MV
    public final void A8e(Intent intent, Bundle bundle, AnonymousClass52 anonymousClass52) {
        C1269cj c1269cj = (C1269cj) intent.getSerializableExtra(A07(0, 14, 93));
        A0V(anonymousClass52);
        A0C(c1269cj);
        A0B(anonymousClass52.A0H().getResources().getConfiguration().orientation, bundle);
        anonymousClass52.A0K(new RW(this, anonymousClass52));
        int iA03 = super.A08.A0K().A0D().A03();
        if (iA03 > 0) {
            A0T(iA03);
        }
    }

    @Override // com.facebook.ads.redexgen.X.T4, com.facebook.ads.redexgen.X.MV
    public final void ABU(boolean z) {
        super.ABU(z);
        C0885Rh c0885Rh = this.A07;
        if (c0885Rh != null) {
            c0885Rh.A0Q();
        }
    }

    @Override // com.facebook.ads.redexgen.X.T4, com.facebook.ads.redexgen.X.MV
    public final void ABt(boolean z) {
        super.ABt(z);
        this.A07.A0R();
    }

    @Override // com.facebook.ads.redexgen.X.MV
    public final void AE6(Bundle bundle) {
        C0885Rh c0885Rh = this.A07;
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
        Bundle bundle = new Bundle();
        AE6(bundle);
        A0A();
        A0B(configuration.orientation, bundle);
        super.onConfigurationChanged(configuration);
    }

    @Override // com.facebook.ads.redexgen.X.T4, com.facebook.ads.redexgen.X.MV
    public final void onDestroy() {
        super.onDestroy();
        if (JD.A1E(this.A0C)) {
            this.A0C.A09().AF3(this.A05);
        }
        if (!TextUtils.isEmpty(this.A0A)) {
            super.A0A.A8n(this.A0A, new C0796Nu().A03(this.A09).A02(this.A0D).A05());
        }
        A0A();
        this.A09.A0V();
        this.A09 = null;
        this.A08 = null;
        this.A0B = null;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.A0D.A06(motionEvent, this, this);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
