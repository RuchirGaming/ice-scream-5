package com.google.android.play.core.assetpacks;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class bz {
    private final Map<String, Double> a = new HashMap();

    bz() {
    }

    final synchronized void a(String str) {
        this.a.put(str, Double.valueOf(0.0d));
    }

    final synchronized double b(String str) {
        Double d = this.a.get(str);
        if (d == null) {
            return 0.0d;
        }
        return d.doubleValue();
    }

    final synchronized double c(String str, cr crVar) {
        double d;
        double d2 = ((bs) crVar).e;
        Double.isNaN(d2);
        double d3 = d2 + 1.0d;
        double d4 = ((bs) crVar).f;
        Double.isNaN(d4);
        d = d3 / d4;
        this.a.put(str, Double.valueOf(d));
        return d;
    }
}
