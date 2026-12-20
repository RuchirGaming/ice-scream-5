package com.facebook.ads.redexgen.X;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0947Tr extends AbstractC02260o {
    public static byte[] A01;
    public final /* synthetic */ C0939Tj A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 109);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Ascii.ETB, 42, 61, 50, 63, 46, -23, 42, 45, 60, -23, 54, 42, 55, 42, 48, 46, 59, -23, 61, 49, 46, 50, 59, -23, 56, SignedBytes.MAX_POWER_OF_TWO, 55, -23, 50, 54, 57, 59, 46, 60, 60, 50, 56, 55, 60, -9};
    }

    public C0947Tr(C0939Tj c0939Tj) {
        this.A00 = c0939Tj;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A0B(C1284cy c1284cy) {
        this.A00.A0e(c1284cy, true);
        if (this.A00.A0H != null && c1284cy.A0W() != null) {
            C0948Ts c0948Ts = new C0948Ts(this);
            Iterator<C0939Tj> it = c1284cy.A0W().iterator();
            while (it.hasNext()) {
                it.next().A0f(c0948Ts);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A0C() {
        if (this.A00.A0H != null) {
            this.A00.A0H.A9h();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A0D() {
        throw new IllegalStateException(A00(0, 41, 92));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A0F(InterfaceC02250n interfaceC02250n) {
        if (this.A00.A0A != null) {
            this.A00.A0A.A0G();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A0G(K3 k3) {
        this.A00.A10().A0D().A2a(C0749Ly.A01(this.A00.A00), k3.A03().getErrorCode(), k3.A04());
        if (this.A00.A0H != null) {
            this.A00.A0H.AAW(k3);
        }
    }
}
