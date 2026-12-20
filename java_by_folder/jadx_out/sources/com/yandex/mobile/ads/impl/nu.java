package com.yandex.mobile.ads.impl;

import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.drm.WidevineUtil;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class nu {
    public static Pair<Long, Long> a(nl<?> nlVar) {
        Map<String, String> mapG = nlVar.g();
        if (mapG == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(a(mapG, WidevineUtil.PROPERTY_LICENSE_DURATION_REMAINING)), Long.valueOf(a(mapG, WidevineUtil.PROPERTY_PLAYBACK_DURATION_REMAINING)));
    }

    private static long a(Map<String, String> map, String str) {
        if (map == null) {
            return C.TIME_UNSET;
        }
        try {
            String str2 = map.get(str);
            return str2 != null ? Long.parseLong(str2) : C.TIME_UNSET;
        } catch (NumberFormatException unused) {
            return C.TIME_UNSET;
        }
    }
}
