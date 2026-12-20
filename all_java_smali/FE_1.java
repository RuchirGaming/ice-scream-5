package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.util.Log;
import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class FE extends AbstractC0910Sg {
    public static byte[] A02;
    public final /* synthetic */ C1287d1 A00;
    public final /* synthetic */ C1278cs A01;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 123);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{Ascii.NAK, 34, 34, 63, 34, 112, 53, 40, 53, 51, 37, 36, 57, 62, 55, 112, 49, 51, 36, 57, 63, 62, 17, Ascii.NAK, Ascii.SYN, 19};
    }

    public FE(C1287d1 c1287d1, C1278cs c1278cs) {
        this.A00 = c1287d1;
        this.A01 = c1278cs;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0789Nn
    public final void A9r() {
        this.A00.A08 = true;
        if (!this.A00.A09) {
            return;
        }
        this.A00.A06();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0910Sg, com.facebook.ads.redexgen.X.InterfaceC0789Nn
    public final void AA7(String str, Map<String, String> map) {
        this.A00.A02.A0D().A3W();
        Uri uri = Uri.parse(str);
        if (A00(22, 4, 12).equals(uri.getScheme()) && C02190g.A04(uri.getAuthority()) && this.A00.A00 != null) {
            this.A00.A00.AA0(this.A00);
        }
        AbstractC02180f abstractC02180fA00 = C02190g.A00(this.A00.A02, this.A00.A03, this.A01.A61(), uri, map);
        if (abstractC02180fA00 == null) {
            return;
        }
        try {
            this.A00.A02.A0D().A3T();
            abstractC02180fA00.A0B();
        } catch (Exception e) {
            Log.e(C1287d1.A0C, A00(0, 22, 43), e);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0910Sg, com.facebook.ads.redexgen.X.InterfaceC0789Nn
    public final void AAk() {
        this.A00.A02.A0D().A3X(this.A00.A01 != null);
        if (this.A00.A01 == null) {
            return;
        }
        this.A00.A01.A02();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0910Sg, com.facebook.ads.redexgen.X.InterfaceC0789Nn
    public final void ABS() {
        this.A00.A02.A0D().A3Z();
        this.A00.A01.A07();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0789Nn
    public final void ACd() {
    }
}
