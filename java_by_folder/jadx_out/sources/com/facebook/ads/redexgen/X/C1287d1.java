package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.proguard.annotations.DoNotStrip;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1287d1 implements InterfaceC02250n {
    public static byte[] A0A;
    public static String[] A0B = {"1VlIdrj3fRAASVh0IRQbA", "AKXoeI10d8PJONEXEmQHjWIEkAB2E", "HfXt1ktTFXNYFvURT1ePpe", "VNbNAjzqH3UXN3t9RrTP5z6I5Qa6gPQJ", "DeawL9PzUIlDumNdtXISYTaSpfy6P3Cj", "KNbO6MhxkLbBAZAqlm1H7U8Ouut8mEhI", "i536pd2CEb7n0lc", "TelURl5RBqiFivFSJRRvco6RCKborqoX"};
    public static final String A0C;
    public InterfaceC02330v A00;
    public C1276cq A01;
    public C0544Dr A02;

    @Nullable
    public JT A03;

    @Nullable
    @DoNotStrip
    public InterfaceC0789Nn A04;

    @Nullable
    public C0907Sd A05;
    public String A06;
    public boolean A07 = false;
    public boolean A08 = false;
    public boolean A09 = false;

    public static String A05(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 19);
            if (A0B[2].length() == 29) {
                throw new RuntimeException();
            }
            String[] strArr = A0B;
            strArr[3] = "viF0h1063r6cbXDqGfnWrC6qPBVBGzAv";
            strArr[7] = "3ywSXssJKLxMazlfVUMLvW6ymO505mlb";
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0A = new byte[]{-11, -26, -7, -11, -80, -23, -11, -18, -19, -23, -24, -38, -95, -84};
    }

    static {
        A07();
        A0C = C1287d1.class.getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A06() {
        if (this.A00 != null && this.A07 && (this.A08 || !this.A09)) {
            this.A00.AA1(this, this.A05);
        }
        this.A02.A0D().A3V(this.A00 != null);
        if (A0B[2].length() == 29) {
            throw new RuntimeException();
        }
        A0B[2] = "DQYu3GBVfiN4Ml";
    }

    private void A09(AnonymousClass95 anonymousClass95, C02531p c02531p) {
        C1278cs c1278csA00 = C1278cs.A00(c02531p.A03());
        this.A06 = c1278csA00.A61();
        if (C02220j.A03(this.A02, c1278csA00, this.A03)) {
            this.A02.A0D().A3z();
            this.A00.AAx(this, K3.A00(AdErrorType.NO_FILL));
            return;
        }
        this.A04 = new FE(this, c1278csA00);
        this.A05 = new C0907Sd(this.A02, (WeakReference<InterfaceC0789Nn>) new WeakReference(this.A04), anonymousClass95.A04(), A61());
        this.A05.A0G(anonymousClass95.A07(), anonymousClass95.A08());
        C1288d2 c1288d2 = new C1288d2(this);
        C0544Dr c0544Dr = this.A02;
        JT jt = this.A03;
        C0907Sd c0907Sd = this.A05;
        this.A01 = new C1276cq(c0544Dr, jt, c0907Sd, c0907Sd.getViewabilityChecker(), c1288d2);
        this.A01.A08(c1278csA00);
        this.A05.loadDataWithBaseURL(C0792Nq.A01(AdInternalSettings.getUrlPrefix()), c1278csA00.A04(), A05(0, 9, 110), A05(9, 5, 97), null);
        this.A07 = true;
        A06();
    }

    public final void A0C(C0544Dr c0544Dr, JT jt, K8 k8, InterfaceC02330v interfaceC02330v, C02531p c02531p) {
        c0544Dr.A0D().A3U();
        this.A02 = c0544Dr;
        this.A03 = jt;
        this.A00 = interfaceC02330v;
        this.A09 = JD.A16(this.A02.getApplicationContext());
        A09(c02531p.A01(), c02531p);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02250n
    public final String A61() {
        return this.A06;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02250n
    public final AdPlacementType A75() {
        return AdPlacementType.BANNER;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02250n
    public final void onDestroy() {
        this.A02.A0D().A3S(this.A05 != null);
        C0907Sd c0907Sd = this.A05;
        if (c0907Sd != null) {
            c0907Sd.destroy();
            this.A05 = null;
            this.A04 = null;
        }
    }
}
