package com.facebook.ads.redexgen.X;

import com.facebook.ads.NativeAd;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1173b2 implements C7B {
    public final List<C1284cy> A00;
    public final /* synthetic */ C1172b1 A01;

    public C1173b2(C1172b1 c1172b1, List<C1284cy> list) {
        this.A01 = c1172b1;
        this.A00 = list;
    }

    private void A00() {
        this.A01.A00.A07(true);
        this.A01.A00.A04();
        this.A01.A00.A05(0);
        Iterator<C1284cy> it = this.A00.iterator();
        while (it.hasNext()) {
            this.A01.A00.A06(new NativeAd(this.A01.A01, new C0939Tj(this.A01.A01, it.next(), null, C0939Tj.A0I(), this.A01.A00.A03())));
        }
        C0714Km.A00(new C1174b3(this));
    }

    @Override // com.facebook.ads.redexgen.X.C7B
    public final void AA5() {
        A00();
    }

    @Override // com.facebook.ads.redexgen.X.C7B
    public final void AAC() {
        A00();
    }
}
