package com.facebook.ads.redexgen.X;

import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class O2 {
    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.ads.redexgen.X.2E] */
    public static C2E A00(final ON on, final C0939Tj c0939Tj, final String str, final A1 a1) {
        final boolean z = true;
        return new C04569v(on, c0939Tj, z, str, a1) { // from class: com.facebook.ads.redexgen.X.2E

            @Nullable
            public SZ A00;

            @Nullable
            public PE A01;
            public final JT A02 = this.A0I.A05().A00().A08();
            public final C0939Tj A03;
            public final A1 A04;
            public final String A05;
            public static final int A07 = (int) (LY.A00 * (-4.0f));
            public static final int A06 = (int) (LY.A00 * 6.0f);

            {
                this.A03 = c0939Tj;
                this.A05 = str;
                this.A04 = a1;
                this.A03.A1J(this);
            }

            @Override // com.facebook.ads.redexgen.X.SJ
            public void setupNativeCtaExtension(PE pe) {
                this.A01 = pe;
                int iA0K = JD.A0K(this.A0I.A05());
                C1I c1iA01 = this.A03.A0y().A0J().A01();
                this.A00 = new SZ(this.A0I.A05(), this.A03.A0y().A0P(), c1iA01, this.A02, C0784Ni.getDummyListener(), this.A04.A0c(), this.A03.A17());
                this.A00.setCta(pe.A03().A0F(), this.A05, new HashMap());
                this.A03.A1J(this.A00);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                if (iA0K == 1) {
                    layoutParams.addRule(12);
                    M5.A0P(this.A00, A06, 5, c1iA01.A09(false));
                    ((C04569v) this).A06.addView(this.A00, layoutParams);
                } else {
                    if (iA0K != 2) {
                        return;
                    }
                    layoutParams.addRule(3, ((C04569v) this).A06.getId());
                    layoutParams.setMargins(0, A07, 0, 0);
                    addView(this.A00, 0, layoutParams);
                    ((C04569v) this).A06.bringToFront();
                }
            }
        };
    }

    public static C04569v A01(ON on, String str, C0885Rh c0885Rh) {
        return new C04569v(on, true, str, c0885Rh);
    }
}
