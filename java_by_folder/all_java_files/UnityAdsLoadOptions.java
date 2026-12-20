package com.unity3d.ads;

import com.ironsource.mediationsdk.AuctionDataUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class UnityAdsLoadOptions extends UnityAdsBaseOptions {
    private String AD_MARKUP = AuctionDataUtils.AUCTION_RESPONSE_KEY_AD_MARKUP;

    public void setAdMarkup(String str) {
        set(this.AD_MARKUP, str);
    }
}
