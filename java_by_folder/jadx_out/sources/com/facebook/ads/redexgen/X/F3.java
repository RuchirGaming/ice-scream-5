package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.InterstitialAd;
import java.util.EnumSet;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class F3 extends AbstractC1241cG {
    public static String[] A02 = {"Wdifh5HSN4RyvogFUrIVqQJQULlKdEei", "S34yOHPbjBOZXrhEKXqsFwPvtnd1qciy", "vu9eRI", "x0OqZ", "VYF0eZRg0jpnLcLhIoRoBnoO3djZf6SI", "33GTCt01Ki3rQT8tpwoWMPFpMqFvVQrj", "pa13jV0ykdfTm6Oo414mEZE7qu5xzGka", "tj8XsVszyFe6dIsjKXzcwTwgC3z6jHVp"};

    @VisibleForTesting
    public static final InterfaceC02621y A03 = new C1233c6();

    @Nullable
    public C1237cB A00;
    public final C02611x A01;

    public F3(C02611x c02611x) {
        super(c02611x.A05(), A03.A4L(c02611x));
        this.A01 = c02611x;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1241cG
    public final void A05() {
        C1237cB c1237cB = this.A00;
        if (c1237cB != null) {
            c1237cB.A0C();
        }
        InterfaceC02581u interfaceC02581u = super.A00;
        EnumC02571t enumC02571t = EnumC02571t.A04;
        if (A02[1].charAt(8) == 'f') {
            throw new RuntimeException();
        }
        A02[4] = "bjBCaQy28rNQq0pISHtZZouKJ3cbndZJ";
        interfaceC02581u.AEJ(enumC02571t);
    }

    public final C1237cB A07() {
        return this.A00;
    }

    public final void A08() {
        this.A00 = new C1237cB(this.A01, this, this.A02);
        this.A00.A0F(this.A01.A0A(), this.A01.A06());
    }

    public final void A09(InterstitialAd interstitialAd, EnumSet<CacheFlag> enumSet, @Nullable String str) {
        if (super.A00.A5H()) {
            return;
        }
        this.A01.A0C(interstitialAd);
        C1237cB c1237cB = this.A00;
        if (c1237cB != null) {
            c1237cB.A0F(enumSet, str);
            return;
        }
        this.A01.A0J(enumSet);
        this.A01.A0G(str);
        A08();
    }

    public final boolean A0A() {
        C1237cB c1237cB = this.A00;
        if (c1237cB != null) {
            return c1237cB.A0G();
        }
        if (this.A01.A00() > 0) {
            long jA00 = C0749Ly.A00();
            long jA01 = this.A01.A00();
            if (A02[0].charAt(6) == 'y') {
                throw new RuntimeException();
            }
            A02[4] = "spPOKGUnJm6foAMMjUQWH3rPbfiGZlB3";
            if (jA00 > jA01) {
                return true;
            }
        }
        return false;
    }

    public final boolean A0B() {
        C1237cB c1237cB = this.A00;
        if (c1237cB != null) {
            return c1237cB.A0H();
        }
        return super.A00.A5a() == EnumC02571t.A06;
    }

    public final boolean A0C(InterstitialAd interstitialAd, InterstitialAd.InterstitialShowAdConfig interstitialShowAdConfig) {
        if (super.A00.A5I()) {
            return false;
        }
        this.A01.A0C(interstitialAd);
        C1237cB c1237cB = this.A00;
        if (c1237cB != null) {
            return c1237cB.A0I();
        }
        this.A00 = new C1237cB(this.A01, this, this.A02);
        this.A00.A0I();
        return false;
    }
}
