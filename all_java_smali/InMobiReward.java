package com.google.ads.mediation.inmobi;

import com.google.android.gms.ads.rewarded.RewardItem;

/* JADX INFO: compiled from: InMobiRewardedAd.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
class InMobiReward implements RewardItem {
    private int amount;
    private String type;

    InMobiReward(String str, int i) {
        this.type = str;
        this.amount = i;
    }

    @Override // com.google.android.gms.ads.rewarded.RewardItem
    public String getType() {
        return this.type;
    }

    @Override // com.google.android.gms.ads.rewarded.RewardItem
    public int getAmount() {
        return this.amount;
    }
}
