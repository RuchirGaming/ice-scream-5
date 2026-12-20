package com.yandex.mobile.ads.mediation.rewarded;

import com.yandex.mobile.ads.rewarded.Reward;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class MediatedReward implements Reward {
    private final int a;
    private final String b;

    public MediatedReward(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override // com.yandex.mobile.ads.rewarded.Reward
    public final int getAmount() {
        return this.a;
    }

    @Override // com.yandex.mobile.ads.rewarded.Reward
    public final String getType() {
        return this.b;
    }
}
