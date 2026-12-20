package com.facebook.ads.redexgen.X;

import android.os.Handler;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public abstract class VA implements FN {
    public InterfaceC1019Wo A00;
    public AbstractC0474Ao A01;
    public Object A02;
    public final ArrayList<FM> A04 = new ArrayList<>(1);
    public final FY A03 = new FY();

    public abstract void A02();

    public abstract void A03(InterfaceC1019Wo interfaceC1019Wo, boolean z);

    public final FY A00(@Nullable FL fl) {
        return this.A03.A02(0, fl, 0L);
    }

    public final void A01(AbstractC0474Ao abstractC0474Ao, @Nullable Object obj) {
        this.A01 = abstractC0474Ao;
        this.A02 = obj;
        Iterator<FM> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().AC6(this, abstractC0474Ao, obj);
        }
    }

    @Override // com.facebook.ads.redexgen.X.FN
    public final void A3B(Handler handler, InterfaceC0578Fb interfaceC0578Fb) {
        this.A03.A07(handler, interfaceC0578Fb);
    }

    @Override // com.facebook.ads.redexgen.X.FN
    public final void AD1(InterfaceC1019Wo interfaceC1019Wo, boolean z, FM fm) {
        InterfaceC1019Wo interfaceC1019Wo2 = this.A00;
        I6.A03(interfaceC1019Wo2 == null || interfaceC1019Wo2 == interfaceC1019Wo);
        this.A04.add(fm);
        if (this.A00 == null) {
            this.A00 = interfaceC1019Wo;
            A03(interfaceC1019Wo, z);
        } else {
            AbstractC0474Ao abstractC0474Ao = this.A01;
            if (abstractC0474Ao == null) {
                return;
            }
            fm.AC6(this, abstractC0474Ao, this.A02);
        }
    }

    @Override // com.facebook.ads.redexgen.X.FN
    public final void ADZ(FM fm) {
        this.A04.remove(fm);
        if (this.A04.isEmpty()) {
            this.A00 = null;
            this.A01 = null;
            this.A02 = null;
            A02();
        }
    }

    @Override // com.facebook.ads.redexgen.X.FN
    public final void ADb(InterfaceC0578Fb interfaceC0578Fb) {
        this.A03.A0D(interfaceC0578Fb);
    }
}
