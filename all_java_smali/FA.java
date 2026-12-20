package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class FA extends AbstractC1271cl {
    public static byte[] A02;
    public final XT A00;
    public final C0696Jt A01;

    static {
        A03();
    }

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 57);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A02 = new byte[]{-33, -35, -24, -24, -37, -16, -21, -37, -35, -33, -16, -27, -21, -22, 3, 0, -4, -1, 7, 4, 9, 0, -61, -64, -59, -62, -74, -69, -68, -54, -70, -55, -64, -57, -53, -64, -58, -59};
    }

    public FA(XT xt, AnonymousClass18 anonymousClass18, List<C0939Tj> list, @Nullable C0696Jt c0696Jt) {
        super(anonymousClass18, list, xt);
        this.A00 = xt;
        this.A01 = c0696Jt == null ? new C0696Jt() : c0696Jt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4A
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final TA A0C(ViewGroup viewGroup, int i) {
        return new TA(new MW(this.A00, this.A01));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1271cl, com.facebook.ads.redexgen.X.C4A
    /* JADX INFO: renamed from: A0H */
    public final void A0E(TA ta, int i) {
        super.A0E(ta, i);
        MW mw = (MW) ta.A0l();
        A0F(mw.getImageCardView(), i);
        mw.setTitle(((AbstractC1271cl) this).A01.get(i).A1F(A02(14, 8, 98)));
        mw.setSubtitle(((AbstractC1271cl) this).A01.get(i).A1F(A02(22, 16, 30)));
        mw.setButtonText(((AbstractC1271cl) this).A01.get(i).A1F(A02(0, 14, 67)));
        C0939Tj c0939Tj = ((AbstractC1271cl) this).A01.get(i);
        ArrayList arrayList = new ArrayList();
        arrayList.add(mw);
        c0939Tj.A1N(mw, mw, arrayList);
    }
}
