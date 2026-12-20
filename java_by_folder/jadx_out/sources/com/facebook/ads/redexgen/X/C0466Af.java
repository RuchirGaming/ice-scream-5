package com.facebook.ads.redexgen.X;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Af, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0466Af {
    public int A00;
    public int A01;
    public Handler A03;
    public Object A04;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final InterfaceC0464Ad A0A;
    public final InterfaceC0465Ae A0B;
    public final AbstractC0474Ao A0C;
    public long A02 = C.TIME_UNSET;
    public boolean A05 = true;

    public C0466Af(InterfaceC0464Ad interfaceC0464Ad, InterfaceC0465Ae interfaceC0465Ae, AbstractC0474Ao abstractC0474Ao, int i, Handler handler) {
        this.A0A = interfaceC0464Ad;
        this.A0B = interfaceC0465Ae;
        this.A0C = abstractC0474Ao;
        this.A03 = handler;
        this.A01 = i;
    }

    public final int A00() {
        return this.A00;
    }

    public final int A01() {
        return this.A01;
    }

    public final long A02() {
        return this.A02;
    }

    public final Handler A03() {
        return this.A03;
    }

    public final InterfaceC0465Ae A04() {
        return this.A0B;
    }

    public final C0466Af A05() {
        I6.A04(!this.A09);
        if (this.A02 == C.TIME_UNSET) {
            I6.A03(this.A05);
        }
        this.A09 = true;
        this.A0A.AEH(this);
        return this;
    }

    public final C0466Af A06(int i) {
        I6.A04(!this.A09);
        this.A00 = i;
        return this;
    }

    public final C0466Af A07(@Nullable Object obj) {
        I6.A04(!this.A09);
        this.A04 = obj;
        return this;
    }

    public final AbstractC0474Ao A08() {
        return this.A0C;
    }

    public final Object A09() {
        return this.A04;
    }

    public final synchronized void A0A(boolean z) {
        this.A07 |= z;
        this.A08 = true;
        notifyAll();
    }

    public final boolean A0B() {
        return this.A05;
    }

    public final synchronized boolean A0C() throws InterruptedException {
        I6.A04(this.A09);
        I6.A04(this.A03.getLooper().getThread() != Thread.currentThread());
        while (!this.A08) {
            wait();
        }
        return this.A07;
    }

    public final synchronized boolean A0D() {
        return this.A06;
    }
}
