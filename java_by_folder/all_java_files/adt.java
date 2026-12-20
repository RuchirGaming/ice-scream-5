package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.instream.InstreamAdBreakPosition;
import com.yandex.mobile.ads.video.models.vmap.TimeOffset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class adt {
    private static final Set<aea> a = new HashSet(Arrays.asList(aea.START, aea.END, aea.PERCENTAGE, aea.TIME, aea.POSITION));
    private static final Map<adx.a, InstreamAdBreakPosition.Type> b = new HashMap<adx.a, InstreamAdBreakPosition.Type>() { // from class: com.yandex.mobile.ads.impl.adt.1
        {
            put(adx.a.MILLISECONDS, InstreamAdBreakPosition.Type.MILLISECONDS);
            put(adx.a.PERCENTS, InstreamAdBreakPosition.Type.PERCENTS);
            put(adx.a.POSITION, InstreamAdBreakPosition.Type.POSITION);
        }
    };
    private final aeb c = new aeb(a);

    public final InstreamAdBreakPosition a(TimeOffset timeOffset) {
        InstreamAdBreakPosition.Type type;
        adx adxVarA = this.c.a(timeOffset.getRawValue());
        if (adxVarA == null || (type = b.get(adxVarA.a())) == null) {
            return null;
        }
        return new InstreamAdBreakPosition(type, (long) adxVarA.b());
    }
}
