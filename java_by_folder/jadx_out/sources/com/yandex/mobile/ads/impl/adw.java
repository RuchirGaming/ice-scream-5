package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.video.models.ad.Creative;
import com.yandex.mobile.ads.video.models.ad.SkipOffset;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class adw {
    private static final Set<aea> a = new HashSet(Arrays.asList(aea.PERCENTAGE, aea.TIME));
    private final aeb b = new aeb(a);

    adw() {
    }

    final com.yandex.mobile.ads.instream.model.c a(Creative creative) {
        int durationMillis = creative.getDurationMillis();
        SkipOffset skipOffset = creative.getSkipOffset();
        if (skipOffset == null) {
            return new com.yandex.mobile.ads.instream.model.c(false, durationMillis);
        }
        adx adxVarA = this.b.a(skipOffset.getRawValue());
        if (adxVarA == null) {
            return new com.yandex.mobile.ads.instream.model.c(false, durationMillis);
        }
        float fB = adxVarA.b();
        if (adx.a.PERCENTS.equals(adxVarA.a())) {
            fB = aed.a(fB, durationMillis);
        }
        return new com.yandex.mobile.ads.instream.model.c(true, (long) fB);
    }
}
