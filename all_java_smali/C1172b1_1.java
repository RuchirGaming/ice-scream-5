package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.facebook.ads.NativeAdBase;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1172b1 implements InterfaceC02551r {
    public static byte[] A03;
    public C5J A00;
    public XT A01;
    public final NativeAdBase.MediaCacheFlag A02;

    static {
        A03();
    }

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 87);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A03 = new byte[]{59, 52, 33, 60, 35, 48, 100, 127, 122, 127, 126, 102, 127};
    }

    public C1172b1(C5J c5j, XT xt, NativeAdBase.MediaCacheFlag mediaCacheFlag) {
        this.A00 = c5j;
        this.A01 = xt;
        this.A02 = mediaCacheFlag;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02551r
    public final void AAW(K3 k3) {
        C0714Km.A00(new C1175b4(this, k3));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02551r
    public final void ABO(List<C1284cy> list) {
        C7J c7j = new C7J(this.A01);
        String strA02 = A02(6, 7, 70);
        for (C1284cy c1284cy : list) {
            if (A02(6, 7, 70).equals(strA02)) {
                strA02 = c1284cy.A0S();
            }
            if (this.A02.equals(NativeAdBase.MediaCacheFlag.ALL)) {
                if (c1284cy.A0L() != null) {
                    c7j.A0V(new C7G(c1284cy.A0L().getUrl(), c1284cy.A0L().getHeight(), c1284cy.A0L().getWidth(), c1284cy.A0S(), A02(0, 6, 2)));
                }
                if (c1284cy.A0K() != null) {
                    c7j.A0V(new C7G(c1284cy.A0K().getUrl(), c1284cy.A0K().getHeight(), c1284cy.A0K().getWidth(), c1284cy.A0S(), A02(0, 6, 2)));
                }
                if (!TextUtils.isEmpty(c1284cy.A0U())) {
                    c7j.A0a(new C7I(c1284cy.A0U(), c1284cy.A0S(), A02(0, 6, 2), c1284cy.A0O().longValue()));
                }
            }
        }
        c7j.A0U(new C1173b2(this, list), new C7C(strA02, A02(0, 6, 2)));
    }
}
