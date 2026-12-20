package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class F9 extends AbstractC1271cl {
    public final XT A00;

    public F9(AnonymousClass18 anonymousClass18, List<C0939Tj> list, XT xt) {
        super(anonymousClass18, list, xt);
        this.A00 = xt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4A
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final TA A0C(ViewGroup viewGroup, int i) {
        return new TA(new C0751Ma(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1271cl, com.facebook.ads.redexgen.X.C4A
    /* JADX INFO: renamed from: A0H */
    public final void A0E(TA ta, int i) {
        super.A0E(ta, i);
        C0751Ma c0751Ma = (C0751Ma) ta.A0l();
        C0763Mm c0763Mm = (C0763Mm) c0751Ma.getImageCardView();
        c0763Mm.setImageDrawable(null);
        A0F(c0763Mm, i);
        C0939Tj c0939Tj = ((AbstractC1271cl) this).A01.get(i);
        c0939Tj.A10().A0F(this.A00);
        c0939Tj.A1M(c0751Ma, c0751Ma);
    }
}
