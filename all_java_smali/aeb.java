package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aeb {
    private final Set<aea> a;
    private final ady b = new ady();
    private final adz c = new adz();
    private final aec d = new aec();

    public aeb(Set<aea> set) {
        this.a = set;
    }

    public final adx a(String str) {
        Long lA;
        adx adxVar;
        if (a(aea.START) && "start".equals(str)) {
            return new adx(adx.a.MILLISECONDS, 0.0f);
        }
        if (a(aea.END) && TtmlNode.END.equals(str)) {
            return new adx(adx.a.PERCENTS, 100.0f);
        }
        if (!a(aea.PERCENTAGE) || !str.endsWith("%")) {
            if (!a(aea.POSITION) || !str.startsWith("#")) {
                if (!a(aea.TIME) || (lA = aec.a(str)) == null) {
                    return null;
                }
                adxVar = new adx(adx.a.MILLISECONDS, lA.longValue());
            } else {
                Integer numA = adz.a(str);
                if (numA == null) {
                    return null;
                }
                adxVar = new adx(adx.a.POSITION, numA.intValue());
            }
        } else {
            Float fA = ady.a(str);
            if (fA == null) {
                return null;
            }
            adxVar = new adx(adx.a.PERCENTS, fA.floatValue());
        }
        return adxVar;
    }

    private boolean a(aea aeaVar) {
        return this.a.contains(aeaVar);
    }
}
