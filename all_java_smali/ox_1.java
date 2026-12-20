package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ox extends oy {
    private long b;

    @Override // com.yandex.mobile.ads.impl.oy
    protected final boolean a(yk ykVar) {
        return true;
    }

    public ox() {
        super(new oa());
        this.b = C.TIME_UNSET;
    }

    public final long a() {
        return this.b;
    }

    private static Boolean b(yk ykVar) {
        return Boolean.valueOf(ykVar.g() == 1);
    }

    private static Double c(yk ykVar) {
        return Double.valueOf(Double.longBitsToDouble(ykVar.q()));
    }

    private static String d(yk ykVar) {
        int iH = ykVar.h();
        int iD = ykVar.d();
        ykVar.d(iH);
        return new String(ykVar.a, iD, iH);
    }

    private static ArrayList<Object> e(yk ykVar) {
        int iU = ykVar.u();
        ArrayList<Object> arrayList = new ArrayList<>(iU);
        for (int i = 0; i < iU; i++) {
            Object objA = a(ykVar, ykVar.g());
            if (objA != null) {
                arrayList.add(objA);
            }
        }
        return arrayList;
    }

    private static HashMap<String, Object> f(yk ykVar) {
        HashMap<String, Object> map = new HashMap<>();
        while (true) {
            String strD = d(ykVar);
            int iG = ykVar.g();
            if (iG == 9) {
                return map;
            }
            Object objA = a(ykVar, iG);
            if (objA != null) {
                map.put(strD, objA);
            }
        }
    }

    private static HashMap<String, Object> g(yk ykVar) {
        int iU = ykVar.u();
        HashMap<String, Object> map = new HashMap<>(iU);
        for (int i = 0; i < iU; i++) {
            String strD = d(ykVar);
            Object objA = a(ykVar, ykVar.g());
            if (objA != null) {
                map.put(strD, objA);
            }
        }
        return map;
    }

    private static Date h(yk ykVar) {
        Date date = new Date((long) c(ykVar).doubleValue());
        ykVar.d(2);
        return date;
    }

    private static Object a(yk ykVar, int i) {
        if (i == 0) {
            return c(ykVar);
        }
        if (i == 1) {
            return b(ykVar);
        }
        if (i == 2) {
            return d(ykVar);
        }
        if (i == 3) {
            return f(ykVar);
        }
        if (i == 8) {
            return g(ykVar);
        }
        if (i == 10) {
            return e(ykVar);
        }
        if (i != 11) {
            return null;
        }
        return h(ykVar);
    }

    @Override // com.yandex.mobile.ads.impl.oy
    protected final boolean a(yk ykVar, long j) throws lk {
        if (ykVar.g() != 2) {
            throw new lk();
        }
        if (!"onMetaData".equals(d(ykVar)) || ykVar.g() != 8) {
            return false;
        }
        HashMap<String, Object> mapG = g(ykVar);
        if (mapG.containsKey(IronSourceConstants.EVENTS_DURATION)) {
            double dDoubleValue = ((Double) mapG.get(IronSourceConstants.EVENTS_DURATION)).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.b = (long) (dDoubleValue * 1000000.0d);
            }
        }
        return false;
    }
}
