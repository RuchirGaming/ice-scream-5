package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
enum gt {
    AD_VIDEO_COMPLETE("advideocomplete"),
    IMPRESSION_TRACKING_START("impressionTrackingStart"),
    IMPRESSION_TRACKING_SUCCESS("impressionTrackingSuccess"),
    CLOSE("close"),
    OPEN(TtmlNode.TEXT_EMPHASIS_MARK_OPEN),
    REWARDED_AD_COMPLETE("rewardedAdComplete"),
    USE_CUSTOM_CLOSE("usecustomclose"),
    UNSPECIFIED("");

    private final String i;

    gt(String str) {
        this.i = str;
    }

    static gt a(String str) {
        for (gt gtVar : values()) {
            if (gtVar.i.equals(str)) {
                return gtVar;
            }
        }
        return UNSPECIFIED;
    }

    final String a() {
        return this.i;
    }
}
