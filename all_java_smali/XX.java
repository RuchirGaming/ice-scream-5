package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class XX extends AbstractRunnableC0722Kv {
    public final /* synthetic */ C7B A00;
    public final /* synthetic */ C7C A01;
    public final /* synthetic */ C7J A02;
    public final /* synthetic */ ArrayList A03;
    public final /* synthetic */ ArrayList A04;

    public XX(C7J c7j, ArrayList arrayList, C7B c7b, C7C c7c, ArrayList arrayList2) {
        this.A02 = c7j;
        this.A03 = arrayList;
        this.A00 = c7b;
        this.A01 = c7c;
        this.A04 = arrayList2;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        AtomicBoolean atomicBooleanA0C = C7J.A0C(this.A03);
        if (this.A02.A04 instanceof XT) {
            XT xt = (XT) this.A02.A04;
            if (atomicBooleanA0C.get()) {
                xt.A0D().A3u(C0749Ly.A01(this.A02.A00));
            } else {
                xt.A0D().A3t(C0749Ly.A01(this.A02.A00));
            }
        }
        this.A02.A02.post(new XY(this, atomicBooleanA0C));
        C7J.A0C(this.A04);
    }
}
