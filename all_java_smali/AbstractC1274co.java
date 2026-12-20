package com.facebook.ads.redexgen.X;

import com.facebook.ads.RewardData;
import com.facebook.ads.internal.protocol.AdPlacementType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.co, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public abstract class AbstractC1274co implements InterfaceC02250n {
    public int A00;
    public RewardData A01;

    public abstract int A0D();

    public abstract AnonymousClass16 A0E();

    public abstract boolean A0F();

    public final void A00(int i) {
        this.A00 = i;
    }

    public final void A01(RewardData rewardData) {
        this.A01 = rewardData;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02250n
    public final AdPlacementType A75() {
        return AdPlacementType.REWARDED_VIDEO;
    }
}
