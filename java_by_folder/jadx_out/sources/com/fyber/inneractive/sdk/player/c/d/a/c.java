package com.fyber.inneractive.sdk.player.c.d.a;

import com.fyber.inneractive.sdk.player.c.k.k;
import com.fyber.inneractive.sdk.player.c.l;
import com.google.android.exoplayer2.C;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class c extends d {
    long a;

    @Override // com.fyber.inneractive.sdk.player.c.d.a.d
    protected final boolean a(k kVar) {
        return true;
    }

    public c() {
        super(null);
        this.a = C.TIME_UNSET;
    }

    private static Double b(k kVar) {
        return Double.valueOf(Double.longBitsToDouble(kVar.l()));
    }

    private static String c(k kVar) {
        int iE = kVar.e();
        int i = kVar.b;
        kVar.d(iE);
        return new String(kVar.a, i, iE);
    }

    private static ArrayList<Object> d(k kVar) {
        int iN = kVar.n();
        ArrayList<Object> arrayList = new ArrayList<>(iN);
        for (int i = 0; i < iN; i++) {
            arrayList.add(a(kVar, kVar.d()));
        }
        return arrayList;
    }

    private static HashMap<String, Object> e(k kVar) {
        int iN = kVar.n();
        HashMap<String, Object> map = new HashMap<>(iN);
        for (int i = 0; i < iN; i++) {
            map.put(c(kVar), a(kVar, kVar.d()));
        }
        return map;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.a.d
    protected final void a(k kVar, long j) throws l {
        if (kVar.d() != 2) {
            throw new l();
        }
        if ("onMetaData".equals(c(kVar)) && kVar.d() == 8) {
            HashMap<String, Object> mapE = e(kVar);
            if (mapE.containsKey(IronSourceConstants.EVENTS_DURATION)) {
                double dDoubleValue = ((Double) mapE.get(IronSourceConstants.EVENTS_DURATION)).doubleValue();
                if (dDoubleValue > 0.0d) {
                    this.a = (long) (dDoubleValue * 1000000.0d);
                }
            }
        }
    }

    private static Object a(k kVar, int i) {
        if (i == 0) {
            return b(kVar);
        }
        if (i == 1) {
            return Boolean.valueOf(kVar.d() == 1);
        }
        if (i == 2) {
            return c(kVar);
        }
        if (i != 3) {
            if (i == 8) {
                return e(kVar);
            }
            if (i == 10) {
                return d(kVar);
            }
            if (i != 11) {
                return null;
            }
            Date date = new Date((long) b(kVar).doubleValue());
            kVar.d(2);
            return date;
        }
        HashMap map = new HashMap();
        while (true) {
            String strC = c(kVar);
            int iD = kVar.d();
            if (iD == 9) {
                return map;
            }
            map.put(strC, a(kVar, iD));
        }
    }
}
