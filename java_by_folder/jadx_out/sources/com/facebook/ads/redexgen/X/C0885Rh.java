package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0885Rh extends C4R {
    public static byte[] A0H;
    public static String[] A0I = {"vVts3290hN8iYOphvTtUHsw8p", "g", "QXZRYfiopoOIgyOb", "uRY3EBcOhcPzIFCW", "1yhQGC5wOot73mjsntHrCCOy6H7", "ngPHprqJPXgJBcmGEhNrmzVf2B4dA5Oh", "DCeBbFrEMIUsiq6", "addqTveDrmk"};

    @Nullable
    public OV A02;
    public QZ A04;

    @Nullable
    public List<PE> A05;
    public boolean A09;
    public final int A0A;
    public final Context A0B;
    public final C1210be A0C;
    public final C4Z A0D;
    public final Set<Integer> A0G = new HashSet();
    public boolean A08 = true;
    public boolean A06 = true;
    public boolean A07 = true;
    public int A01 = -1;
    public float A00 = 0.0f;
    public final OZ A0F = new C0888Rk(this);
    public OX A03 = new C0887Rj(this);
    public final OY A0E = new C0886Ri(this);

    public static String A05(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0H, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 126);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A0H = new byte[]{-26, -6, -7, -12, 4, -11, -15, -26, -2, 4, -22, -13, -26, -25, -15, -22, -23, 4, -11, -26, -9, -26, -14, 7, 17, Ascii.GS, 4, 7, Ascii.DLE, 17, Ascii.DC2, Ascii.GS, Ascii.DC4, 7, 2, 3, Ascii.CR, Ascii.GS, Ascii.SO, -1, Ascii.DLE, -1, Ascii.VT, -5, -12, -15, -6, -14, -22, 4, -15, -22, -5, -22, -15, 4, -11, -26, -9, -26, -14};
    }

    static {
        A08();
    }

    public C0885Rh(C2F c2f, int i, @Nullable List<PE> list, @Nullable QZ qz, @Nullable Bundle bundle) {
        this.A0C = c2f.getLayoutManager();
        this.A0A = i;
        this.A05 = list;
        this.A04 = qz;
        this.A0D = new C1209bd(c2f.getContext());
        this.A0B = c2f.getContext();
        c2f.A1j(this);
        A0D(bundle);
    }

    @Nullable
    private SJ A03(int i, int i2) {
        return A04(i, i2, true);
    }

    @Nullable
    private SJ A04(int i, int i2, boolean isCompletelyVisible) {
        SJ sj = null;
        while (i <= i2) {
            SJ sj2 = (SJ) this.A0C.A1q(i);
            if (sj2 == null || sj2.A0h()) {
                return null;
            }
            boolean zA0b = A0b(sj2);
            if (A0I[2].length() != 16) {
                throw new RuntimeException();
            }
            A0I[0] = "";
            if (sj == null && sj2.A0i() && zA0b && !this.A0G.contains(Integer.valueOf(i)) && (!isCompletelyVisible || A0I(sj2))) {
                sj = sj2;
            }
            if (sj2.A0i() && !zA0b) {
                A0C(i, false);
            }
            i++;
        }
        return sj;
    }

    private void A06() {
        if (!this.A07) {
            return;
        }
        int iA28 = this.A0C.A28();
        int lastVisibleItem = this.A0C.A29();
        SJ firstAutoplayableVideo = A03(iA28, lastVisibleItem);
        if (firstAutoplayableVideo != null) {
            firstAutoplayableVideo.A0f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07() {
        int iA27 = this.A0C.A27();
        if (iA27 != -1 && iA27 < this.A05.size() - 1) {
            A0V(iA27 + 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09(int i) {
        SJ sjA04 = A04(i + 1, this.A0C.A29(), false);
        if (sjA04 != null) {
            sjA04.A0f();
            A0V(((Integer) sjA04.getTag(-1593835536)).intValue());
        }
    }

    private void A0A(int i, int i2) {
        while (i <= i2) {
            A0T(i);
            i++;
        }
    }

    private final void A0B(int i, int i2) {
        A0S(i);
        A0S(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0C(int i, boolean z) {
        if (z) {
            this.A0G.add(Integer.valueOf(i));
        } else {
            this.A0G.remove(Integer.valueOf(i));
        }
    }

    private void A0D(@Nullable Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.A00 = bundle.getFloat(A05(43, 18, 39), 0.0f);
        this.A07 = bundle.getBoolean(A05(0, 23, 39), true);
        this.A08 = bundle.getBoolean(A05(23, 20, 64), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0H() {
        return JD.A1t(this.A0B) || this.A0A == 1;
    }

    public static boolean A0I(OJ oj) {
        int width = (int) (((oj.getWidth() + LY.A01.widthPixels) * 1.3f) / 2.0f);
        int width2 = (int) (((LY.A01.widthPixels - oj.getWidth()) * 0.7f) / 2.0f);
        int furthestX = (int) (oj.getX() + oj.getWidth());
        return furthestX <= width && oj.getX() >= ((float) width2);
    }

    private boolean A0J(SJ sj) {
        if (!this.A08 || !sj.A0i()) {
            return false;
        }
        this.A08 = false;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.C4R
    public void A0L(C0569Eq c0569Eq, int i) {
        super.A0L(c0569Eq, i);
        if (i == 0) {
            this.A09 = true;
            A06();
        }
    }

    @Override // com.facebook.ads.redexgen.X.C4R
    public void A0M(C0569Eq c0569Eq, int i, int i2) {
        super.A0M(c0569Eq, i, i2);
        this.A09 = false;
        if (this.A06) {
            this.A09 = true;
            A06();
            this.A06 = false;
        }
        int iA28 = this.A0C.A28();
        int iA29 = this.A0C.A29();
        A0B(iA28, iA29);
        A0A(iA28, iA29);
        A0W(iA28, iA29, i);
    }

    public final OX A0N() {
        return this.A03;
    }

    public final OY A0O() {
        return this.A0E;
    }

    public final OZ A0P() {
        return this.A0F;
    }

    public final void A0Q() {
        this.A01 = -1;
        int iA29 = this.A0C.A29();
        for (int iA28 = this.A0C.A28(); iA28 <= iA29 && iA28 >= 0; iA28++) {
            SJ sj = (SJ) this.A0C.A1q(iA28);
            if (sj != null && sj.A0h()) {
                this.A01 = iA28;
                sj.A0e();
                return;
            }
        }
    }

    public final void A0R() {
        SJ sj = (SJ) this.A0C.A1q(this.A01);
        if (sj != null && this.A01 >= 0) {
            sj.A0f();
        }
    }

    public final void A0S(int i) {
        SJ sj = (SJ) this.A0C.A1q(i);
        if (sj == null || A0b(sj)) {
            return;
        }
        String[] strArr = A0I;
        if (strArr[6].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        A0I[0] = "Vxamqv9qm4zlsVVB8";
        A0a(sj, false);
    }

    public final void A0T(int i) {
        List<PE> list;
        SJ sj = (SJ) this.A0C.A1q(i);
        if (sj == null) {
            return;
        }
        if (A0b(sj)) {
            A0a(sj, true);
        }
        if (A0J(sj) && (list = this.A05) != null) {
            this.A0F.setVolume(list.get(((Integer) sj.getTag(-1593835536)).intValue()).A03().A0D().A09() ? 0.0f : 1.0f);
        }
    }

    public final void A0U(int i) {
        A0A(i, i);
    }

    public final void A0V(int i) {
        this.A0D.A0A(i);
        this.A0C.A1L(this.A0D);
    }

    public final void A0W(int recomputeFrom, int i, int i2) {
        if (!A0H() || this.A02 == null) {
            return;
        }
        int iA27 = this.A0C.A27();
        if (iA27 == -1) {
            iA27 = i2 < 0 ? recomputeFrom : i;
        }
        this.A02.AF8(iA27);
    }

    public final void A0X(Bundle bundle) {
        bundle.putFloat(A05(43, 18, 39), this.A00);
        bundle.putBoolean(A05(0, 23, 39), this.A07);
        bundle.putBoolean(A05(23, 20, 64), this.A08);
    }

    public void A0Y(View view, boolean z) {
        view.setAlpha(z ? 1.0f : 0.5f);
    }

    public final void A0Z(OV ov) {
        this.A02 = ov;
    }

    public void A0a(SJ sj, boolean z) {
        if (A0H()) {
            A0Y(sj, z);
        }
        if (z) {
            return;
        }
        boolean zA0h = sj.A0h();
        String[] strArr = A0I;
        if (strArr[6].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        A0I[2] = "slnyAJQBNPORwedJ";
        if (zA0h) {
            sj.A0e();
        }
    }

    public boolean A0b(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return ((float) rect.width()) / ((float) view.getWidth()) >= 0.15f;
    }
}
