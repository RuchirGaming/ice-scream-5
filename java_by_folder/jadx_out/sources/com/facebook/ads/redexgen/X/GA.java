package com.facebook.ads.redexgen.X;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class GA implements InterfaceC0858Qg {
    public final /* synthetic */ C02913c A00;
    public final /* synthetic */ CountDownLatch A01;
    public final /* synthetic */ AtomicReference A02;
    public final /* synthetic */ AtomicReference A03;

    public GA(C02913c c02913c, AtomicReference atomicReference, AtomicReference atomicReference2, CountDownLatch countDownLatch) {
        this.A00 = c02913c;
        this.A03 = atomicReference;
        this.A02 = atomicReference2;
        this.A01 = countDownLatch;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0858Qg
    public final void AAA(InterfaceC0856Qe interfaceC0856Qe) {
        C02913c.A06(interfaceC0856Qe.A5m(), this.A03, this.A02);
        this.A01.countDown();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0858Qg
    public final void AAX(Exception exc) {
        this.A02.set(exc);
        this.A01.countDown();
    }
}
