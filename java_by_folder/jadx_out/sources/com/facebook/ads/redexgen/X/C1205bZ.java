package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import com.google.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1205bZ implements InterfaceC02983j {
    public static byte[] A01;
    public static String[] A02 = {"m0v39bkLL0n2S0xNgN89hz2dGOcTpwho", "Je1TSnUfgjz87J45b10M9zAxXIUpZahJ", "5NPz60Ycb2xlrnlJbjQuqitLPDDjbzHA", "GN4TkK3T6zCNiBjoupvxTPY", "uEyRXI1LEgEguUOEBvXDLSZ", "uM6injuc1j2LJ4wHPsuMaMxVec9yzmkB", "WB5Y9xOLXhFok7BjZ8qu5ygjzkxXvdjS", "QTx8NC78KyDJtqbkFzNokRxLjqTFyIiz"};
    public final /* synthetic */ C0569Eq A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 37);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-39, -9, 2, 2, -5, -6, -74, -9, 10, 10, -9, -7, -2, -74, 5, 4, -74, -9, -74, -7, -2, -1, 2, -6, -74, Ascii.CR, -2, -1, -7, -2, -74, -1, 9, -74, 4, 5, 10, -74, -6, -5, 10, -9, -7, -2, -5, -6, -48, -74, -75, -77, -66, -66, -73, -74, 114, -74, -73, -58, -77, -75, -70, 114, -63, -64, 114, -77, -64, 114, -77, -66, -60, -73, -77, -74, -53, 114, -74, -73, -58, -77, -75, -70, -73, -74, 114, -75, -70, -69, -66, -74, 114};
    }

    static {
        A01();
    }

    public C1205bZ(C0569Eq c0569Eq) {
        this.A00 = c0569Eq;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02983j
    public final void A3R(View view, int i, ViewGroup.LayoutParams layoutParams) {
        AbstractC03194e abstractC03194eA0G = C0569Eq.A0G(view);
        if (abstractC03194eA0G != null) {
            if (abstractC03194eA0G.A0e() || abstractC03194eA0G.A0h()) {
                abstractC03194eA0G.A0P();
            } else {
                throw new IllegalArgumentException(A00(0, 48, 113) + abstractC03194eA0G + this.A00.A1I());
            }
        }
        this.A00.attachViewToParent(view, i, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02983j
    public final void A4k(int i) {
        AbstractC03194e abstractC03194eA0G;
        View viewA5v = A5v(i);
        if (viewA5v != null && (abstractC03194eA0G = C0569Eq.A0G(viewA5v)) != null) {
            if (!abstractC03194eA0G.A0e() || abstractC03194eA0G.A0h()) {
                abstractC03194eA0G.A0T(256);
            } else {
                throw new IllegalArgumentException(A00(48, 43, 45) + abstractC03194eA0G + this.A00.A1I());
            }
        }
        this.A00.detachViewFromParent(i);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02983j
    public final View A5v(int i) {
        return this.A00.getChildAt(i);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02983j
    public final int A5w() {
        return this.A00.getChildCount();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02983j
    public final AbstractC03194e A5z(View view) {
        return C0569Eq.A0G(view);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02983j
    public final int A89(View view) {
        return this.A00.indexOfChild(view);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02983j
    public final void AAU(View view) {
        AbstractC03194e abstractC03194eA0G = C0569Eq.A0G(view);
        if (abstractC03194eA0G != null) {
            abstractC03194eA0G.A07(this.A00);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02983j
    public final void AAy(View view) {
        AbstractC03194e abstractC03194eA0G = C0569Eq.A0G(view);
        if (abstractC03194eA0G != null) {
            abstractC03194eA0G.A08(this.A00);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02983j
    public final void ADa() {
        int i = A5w();
        for (int i2 = 0; i2 < i; i2++) {
            View viewA5v = A5v(i2);
            this.A00.A1i(viewA5v);
            viewA5v.clearAnimation();
        }
        this.A00.removeAllViews();
        String[] strArr = A02;
        if (strArr[3].length() != strArr[4].length()) {
            throw new RuntimeException();
        }
        A02[2] = "YVtNrV2twtC96zFGqk3M5li58NeZhLji";
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02983j
    public final void ADe(int i) {
        View childAt = this.A00.getChildAt(i);
        if (childAt != null) {
            this.A00.A1i(childAt);
            childAt.clearAnimation();
        }
        C0569Eq c0569Eq = this.A00;
        if (A02[2].charAt(25) == 'R') {
            throw new RuntimeException();
        }
        A02[2] = "BurwQQkBxJzMJJK1acCycPqXpvrCcXzS";
        c0569Eq.removeViewAt(i);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02983j
    public final void addView(View view, int i) {
        this.A00.addView(view, i);
        this.A00.A1h(view);
    }
}
