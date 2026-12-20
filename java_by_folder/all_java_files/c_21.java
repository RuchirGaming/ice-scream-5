package com.yandex.mobile.ads.rewarded;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class c implements Reward {
    private final int a;
    private final String b;

    public c(int i, String str) {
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
