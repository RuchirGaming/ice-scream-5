package com.facebook.ads.redexgen.X;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0507Bw {
    public final CopyOnWriteArrayList<C0506Bv> A00 = new CopyOnWriteArrayList<>();

    public final void A00() {
        for (C0506Bv handlerAndListener : this.A00) {
            handlerAndListener.A00.post(new RunnableC0502Br(this, handlerAndListener.A01));
        }
    }

    public final void A01() {
        for (C0506Bv handlerAndListener : this.A00) {
            handlerAndListener.A00.post(new RunnableC0505Bu(this, handlerAndListener.A01));
        }
    }

    public final void A02() {
        for (C0506Bv handlerAndListener : this.A00) {
            handlerAndListener.A00.post(new RunnableC0504Bt(this, handlerAndListener.A01));
        }
    }

    public final void A03(Handler handler, InterfaceC0508Bx interfaceC0508Bx) {
        I6.A03((handler == null || interfaceC0508Bx == null) ? false : true);
        this.A00.add(new C0506Bv(handler, interfaceC0508Bx));
    }

    public final void A04(Exception exc) {
        for (C0506Bv c0506Bv : this.A00) {
            c0506Bv.A00.post(new RunnableC0503Bs(this, c0506Bv.A01, exc));
        }
    }
}
