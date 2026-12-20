package com.yandex.metrica.impl.ob;

import android.bluetooth.le.ScanSettings;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1475fe {
    private static final Map<At.b.d, Integer> a;

    static {
        HashMap map = new HashMap();
        map.put(At.b.d.LOW_POWER, 0);
        map.put(At.b.d.BALANCED, 1);
        map.put(At.b.d.LOW_LATENCY, 2);
        a = Collections.unmodifiableMap(map);
    }

    public ScanSettings a(At.b bVar) {
        ScanSettings.Builder builder = new ScanSettings.Builder();
        builder.setScanMode(a(bVar.d));
        builder.setReportDelay(bVar.e);
        if (C1818sd.a(23)) {
            builder.setCallbackType(a(bVar.a));
            builder.setMatchMode(a(bVar.b));
            builder.setNumOfMatches(a(bVar.c));
        }
        return builder.build();
    }

    private int a(At.b.d dVar) {
        Integer num = a.get(dVar);
        if (num == null) {
            return 2;
        }
        return num.intValue();
    }

    private int a(At.b.a aVar) {
        int i = C1448ee.a[aVar.ordinal()];
        if (i != 1) {
            return i != 2 ? 1 : 2;
        }
        return 4;
    }

    private int a(At.b.EnumC0185b enumC0185b) {
        return At.b.EnumC0185b.AGGRESSIVE.equals(enumC0185b) ? 1 : 2;
    }

    private int a(At.b.c cVar) {
        int i = C1448ee.b[cVar.ordinal()];
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }
}
