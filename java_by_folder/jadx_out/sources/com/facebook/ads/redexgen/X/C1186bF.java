package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1186bF extends AbstractC02260o {
    public static byte[] A03;

    @Nullable
    public View A00;
    public final C03384x A01;
    public final C0544Dr A02;

    static {
        A03();
    }

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 53);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A03 = new byte[]{-23, 7, Ascii.DC4, Ascii.DC4, Ascii.NAK, Ascii.SUB, -58, Ascii.SYN, Ascii.CAN, Ascii.VT, Ascii.EM, Ascii.VT, Ascii.DC4, Ascii.SUB, -58, Ascii.DC4, Ascii.ESC, Ascii.DC2, Ascii.DC2, -58, 7, 10, -4, Ascii.SI, Ascii.VT, Ascii.GS};
    }

    public C1186bF(C03384x c03384x) {
        this.A02 = c03384x.A09();
        this.A01 = c03384x;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A0C() {
        this.A02.A0D().A3b();
        C0714Km.A00(new C1188bH(this));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A0D() {
        this.A02.A0D().A3e();
        C0714Km.A00(new C1187bG(this));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A0E(View view) {
        if (view != null) {
            this.A02.A0D().A3d();
            this.A00 = view;
            this.A01.A07().removeAllViews();
            this.A01.A07().addView(this.A00);
            if (this.A00 instanceof C0907Sd) {
                KB.A01(this.A01.A05(), this.A00, this.A01.A0A());
            }
            F8 f8A08 = this.A01.A08();
            if (f8A08 != null) {
                f8A08.A0F();
            }
            C0714Km.A00(new C1189bI(this));
            C03384x c03384x = this.A01;
            c03384x.A0B(c03384x.A07(), this.A00);
            if (Build.VERSION.SDK_INT >= 18 && JD.A0u(this.A01.A07().getContext())) {
                final C0794Ns c0794Ns = new C0794Ns();
                this.A01.A0D(c0794Ns);
                c0794Ns.A0C(this.A01.getPlacementId());
                c0794Ns.A0B(this.A01.A07().getContext().getPackageName());
                if (this.A01.A08() != null && this.A01.A08().A0D() != null) {
                    c0794Ns.A09(this.A01.A08().A0D().A0C());
                }
                View view2 = this.A00;
                if (view2 instanceof C0907Sd) {
                    c0794Ns.A0A(((C0907Sd) view2).getViewabilityChecker());
                }
                this.A00.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.facebook.ads.redexgen.X.56
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view3) {
                        if (this.A00.A00 != null) {
                            c0794Ns.setBounds(0, 0, this.A00.A00.getWidth(), this.A00.A00.getHeight());
                            C0794Ns c0794Ns2 = c0794Ns;
                            c0794Ns2.A0D(!c0794Ns2.A0E());
                        }
                        return true;
                    }
                });
                this.A00.getOverlay().add(c0794Ns);
                return;
            }
            return;
        }
        throw new IllegalStateException(A02(0, 26, 113));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A0F(InterfaceC02250n interfaceC02250n) {
        this.A02.A0D().A3c(this.A01.A08() != null);
        if (this.A01.A08() != null) {
            this.A01.A08().A0G();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A0G(K3 k3) {
        this.A02.A0D().A2a(C0749Ly.A01(this.A01.A04()), k3.A03().getErrorCode(), k3.A04());
        C0714Km.A00(new C1190bJ(this, k3));
    }
}
