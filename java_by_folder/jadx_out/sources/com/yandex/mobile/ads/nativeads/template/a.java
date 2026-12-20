package com.yandex.mobile.ads.nativeads.template;

import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.ironsource.sdk.constants.Constants;
import com.yandex.mobile.ads.nativeads.NativeAdAssets;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class a {
    public static Set<String> a(NativeAdAssets nativeAdAssets) {
        HashSet hashSet = new HashSet();
        a(hashSet, "age", nativeAdAssets.getAge());
        a(hashSet, TtmlNode.TAG_BODY, nativeAdAssets.getBody());
        a(hashSet, "call_to_action", nativeAdAssets.getCallToAction());
        a(hashSet, Constants.RequestParameters.DOMAIN, nativeAdAssets.getDomain());
        a(hashSet, "favicon", nativeAdAssets.getFavicon());
        a(hashSet, InMobiNetworkValues.ICON, nativeAdAssets.getIcon());
        a(hashSet, "media", nativeAdAssets.getImage());
        a(hashSet, "media", nativeAdAssets.getMedia());
        a(hashSet, "price", nativeAdAssets.getPrice());
        a(hashSet, InMobiNetworkValues.RATING, nativeAdAssets.getRating());
        a(hashSet, "review_count", nativeAdAssets.getReviewCount());
        a(hashSet, "sponsored", nativeAdAssets.getSponsored());
        a(hashSet, "title", nativeAdAssets.getTitle());
        a(hashSet, "warning", nativeAdAssets.getWarning());
        if (nativeAdAssets.isFeedbackAvailable()) {
            hashSet.add("feedback");
        }
        return hashSet;
    }

    private static void a(Set<String> set, String str, Object obj) {
        if (obj != null) {
            set.add(str);
        }
    }
}
