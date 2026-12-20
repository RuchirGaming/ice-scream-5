package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.google.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4z, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C03404z {
    public static byte[] A04;
    public final Intent A00;
    public final AnonymousClass52 A01;
    public final XT A02;
    public final JT A03;

    static {
        A0P();
    }

    public static String A0O(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0P() {
        A04 = new byte[]{51, 54, Ascii.CR, 54, 51, 38, 51, Ascii.CR, 48, 39, 60, 54, 62, 55, Ascii.SO, Ascii.EM, Ascii.VT, Ascii.GS, Ascii.SO, Ascii.CAN, Ascii.EM, Ascii.CAN, 42, Ascii.NAK, Ascii.CAN, Ascii.EM, 19, 61, Ascii.CAN, 56, Ascii.GS, 8, Ascii.GS, 62, 9, Ascii.DC2, Ascii.CAN, Ascii.DLE, Ascii.EM, 77, 82, 95, 94, 84, 100, 79, 82, 86, 94, 100, 75, 84, 87, 87, 82, 85, 92, 100, 82, 85, 79, 94, 73, 77, 90, 87};
    }

    public C03404z(AnonymousClass52 anonymousClass52, Intent intent, JT jt, XT xt) {
        this.A01 = anonymousClass52;
        this.A00 = intent;
        this.A03 = jt;
        this.A02 = xt;
    }

    public /* synthetic */ C03404z(AnonymousClass52 anonymousClass52, Intent intent, JT jt, XT xt, C03394y c03394y) {
        this(anonymousClass52, intent, jt, xt);
    }

    private C1269cj A00() {
        return (C1269cj) this.A00.getSerializableExtra(A0O(0, 14, 29));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MV A02() {
        return new S2(this.A02, this.A03, new C1192bL(this.A01), (C1265cf) this.A00.getSerializableExtra(A0O(14, 25, 51)), new C0922Ss(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MV A03() {
        AnonymousClass52 anonymousClass52 = this.A01;
        return new TB(anonymousClass52, this.A02, this.A03, new C1192bL(anonymousClass52));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MV A04() {
        return new C04409f(this.A02, this.A03, new C1192bL(this.A01), A00(), new C0923St(), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MV A05() {
        return new C04409f(this.A02, this.A03, new C1192bL(this.A01), (C1265cf) this.A00.getSerializableExtra(A0O(14, 25, 51)), new C0922Ss(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MV A06() {
        C03394y c03394y = null;
        if (JD.A1t(this.A02)) {
            XT xt = this.A02;
            return new AnonymousClass85(xt, this.A03, new C7J(xt), new C1192bL(this.A01), A00());
        }
        XT xt2 = this.A02;
        return new AnonymousClass84(xt2, this.A03, new C7J(xt2), new C1192bL(this.A01), A00());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MV A07() {
        return new C04248p(this.A02, new C0923St(), this.A03, A00(), new C7J(this.A02), new C1192bL(this.A01));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MV A08() {
        return new C0926Sw(this.A02, this.A03, new C1192bL(this.A01), A00(), null, new C0923St());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MV A09() {
        return new AnonymousClass87(this.A02, new C0923St(), this.A03, A00(), new C7J(this.A02), new C1192bL(this.A01));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MV A0A() {
        return new AnonymousClass87(this.A02, new C0922Ss(), this.A03, (C1265cf) this.A00.getSerializableExtra(A0O(14, 25, 51)), new C7J(this.A02), new C0567Eo(this.A01));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MV A0B() {
        C1265cf c1265cf = (C1265cf) this.A00.getSerializableExtra(A0O(14, 25, 51));
        return new C0926Sw(this.A02, this.A03, new C0567Eo(this.A01), c1265cf, c1265cf.A0W(), new C0922Ss());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MV A0C(RelativeLayout relativeLayout) {
        C0924Su c0924Su = new C0924Su(this.A02, new C1191bK(this), this.A03, new C1192bL(this.A01));
        c0924Su.A05(relativeLayout);
        c0924Su.A04(this.A00.getIntExtra(A0O(39, 27, 116), 200));
        M5.A0M(relativeLayout, ViewCompat.MEASURED_STATE_MASK);
        return c0924Su;
    }
}
