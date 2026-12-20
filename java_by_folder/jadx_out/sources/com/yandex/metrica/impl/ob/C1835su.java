package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.su, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1835su {
    private static final Map<String, Integer> a = Collections.unmodifiableMap(new C1809ru());

    private int[] b(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("charge_types");
        int i = 0;
        if (jSONArrayOptJSONArray != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                String strOptString = jSONArrayOptJSONArray.optString(i2);
                if ("USB".equals(strOptString)) {
                    arrayList.add(1);
                } else if ("AC".equals(strOptString)) {
                    arrayList.add(3);
                } else if ("NONE".equals(strOptString)) {
                    arrayList.add(0);
                } else if ("WIRELESS".equals(strOptString)) {
                    arrayList.add(2);
                }
            }
        }
        int[] iArr = new int[arrayList.size()];
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            iArr[i] = ((Integer) it.next()).intValue();
            i++;
        }
        return iArr;
    }

    private static C1702nq.g.a.C0194a.C0195a c(JSONObject jSONObject) {
        C1702nq.g.a.C0194a.C0195a c0195a = new C1702nq.g.a.C0194a.C0195a();
        c0195a.b = ((Long) C1549hy.a(Lx.e(jSONObject, "duration_seconds"), Long.valueOf(c0195a.b))).longValue();
        c0195a.c = ((Long) C1549hy.a(Lx.e(jSONObject, "interval_seconds"), Long.valueOf(c0195a.c))).longValue();
        return c0195a;
    }

    private static C1702nq.g.a.C0194a d(JSONObject jSONObject) {
        return a(jSONObject, false);
    }

    private static C1702nq.g.a.b e(JSONObject jSONObject) {
        C1702nq.g.a.b bVar = new C1702nq.g.a.b();
        bVar.c = ((Boolean) C1549hy.a(Lx.a(jSONObject, "scanning_enabled"), Boolean.valueOf(bVar.c))).booleanValue();
        bVar.b = ((Boolean) C1549hy.a(Lx.a(jSONObject, "last_known_enabled"), Boolean.valueOf(bVar.b))).booleanValue();
        if (bVar.c) {
            Integer num = null;
            String strF = Lx.f(jSONObject, "priority");
            Long lE = Lx.e(jSONObject, "duration_seconds");
            Long lE2 = Lx.e(jSONObject, "interval_seconds");
            if (strF != null) {
                if (strF.equals("PRIORITY_NO_POWER")) {
                    num = 0;
                } else if (strF.equals("PRIORITY_LOW_POWER")) {
                    num = 1;
                } else if (strF.equals("PRIORITY_BALANCED_POWER_ACCURACY")) {
                    num = 2;
                } else if (strF.equals("PRIORITY_HIGH_ACCURACY")) {
                    num = 3;
                }
            }
            if (num != null && lE != null && lE2 != null) {
                C1702nq.g.a.b.C0196a c0196a = new C1702nq.g.a.b.C0196a();
                c0196a.b = lE.longValue();
                c0196a.c = lE2.longValue();
                c0196a.d = num.intValue();
                bVar.d = c0196a;
            }
        }
        return bVar;
    }

    public void a(Du du, JSONObject jSONObject) {
        C1702nq.g gVarA;
        C1851tk c1851tk = new C1851tk();
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("location_collecting");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (gVarA = a(jSONObjectOptJSONObject, du.c())) != null) {
                    arrayList.add(c1851tk.b(gVarA));
                }
            }
        }
        du.b(arrayList);
    }

    private C1702nq.g a(JSONObject jSONObject, Gt gt) {
        C1702nq.g gVar = new C1702nq.g();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("config");
        gVar.c = new C1702nq.g.a();
        if (jSONObjectOptJSONObject != null) {
            gVar.c.b = C1549hy.a(Lx.e(jSONObjectOptJSONObject, "min_update_interval_seconds"), TimeUnit.SECONDS, gVar.c.b);
            gVar.c.c = ((Float) C1549hy.a(Lx.b(jSONObjectOptJSONObject, "min_update_distance_meters"), Float.valueOf(gVar.c.c))).floatValue();
            gVar.c.d = ((Integer) C1549hy.a(Lx.c(jSONObjectOptJSONObject, "records_count_to_force_flush"), Integer.valueOf(gVar.c.d))).intValue();
            gVar.c.e = ((Integer) C1549hy.a(Lx.c(jSONObjectOptJSONObject, "max_records_count_in_batch"), Integer.valueOf(gVar.c.e))).intValue();
            gVar.c.f = C1549hy.a(Lx.e(jSONObjectOptJSONObject, "max_age_seconds_to_force_flush"), TimeUnit.SECONDS, gVar.c.f);
            gVar.c.g = ((Integer) C1549hy.a(Lx.c(jSONObjectOptJSONObject, "max_records_to_store_locally"), Integer.valueOf(gVar.c.g))).intValue();
            gVar.c.k = C1549hy.a(Lx.e(jSONObjectOptJSONObject, "lbs_min_update_interval_seconds"), TimeUnit.SECONDS, gVar.c.k);
            boolean z = false;
            gVar.c.h = ((Boolean) C1549hy.a(Lx.a(jSONObjectOptJSONObject, "location_collecting_enabled"), Boolean.valueOf(gVar.c.h))).booleanValue() && gt.h;
            gVar.c.i = ((Boolean) C1549hy.a(Lx.a(jSONObjectOptJSONObject, "lbs_collecting_enabled"), Boolean.valueOf(gVar.c.i))).booleanValue() && gt.i;
            gVar.c.j = ((Boolean) C1549hy.a(Lx.a(jSONObjectOptJSONObject, "passive_collecting_enabled"), Boolean.valueOf(gVar.c.j))).booleanValue() && gt.h;
            gVar.c.q = ((Boolean) C1549hy.a(Lx.a(jSONObjectOptJSONObject, "all_cells_collecting_enabled"), Boolean.valueOf(gVar.c.q))).booleanValue() && gt.w;
            C1702nq.g.a aVar = gVar.c;
            if (((Boolean) C1549hy.a(Lx.a(jSONObjectOptJSONObject, "connected_cell_collecting_enabled"), Boolean.valueOf(gVar.c.r))).booleanValue() && gt.w) {
                z = true;
            }
            aVar.r = z;
            if (gt.s) {
                gVar.c.l = d(jSONObjectOptJSONObject.optJSONObject("wifi_access_config"));
            }
            C1702nq.g.a aVar2 = gVar.c;
            if (aVar2.i) {
                aVar2.m = d(jSONObjectOptJSONObject.optJSONObject("lbs_access_config"));
            }
            C1702nq.g.a aVar3 = gVar.c;
            if (aVar3.h) {
                aVar3.n = d(jSONObjectOptJSONObject.optJSONObject("gps_access_config"));
            }
            C1702nq.g.a aVar4 = gVar.c;
            if (aVar4.j) {
                aVar4.o = a(jSONObjectOptJSONObject.optJSONObject("passive_access_config"), true);
            }
            if (gt.k) {
                gVar.c.p = e(jSONObjectOptJSONObject.optJSONObject("gpl_access_config"));
            }
        }
        gVar.d = new C1702nq.g.b();
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("preconditions");
        if (jSONObjectOptJSONObject2 != null) {
            gVar.d.b = b(jSONObjectOptJSONObject2);
            gVar.d.c = a(jSONObjectOptJSONObject2);
        }
        return gVar;
    }

    private static C1702nq.g.a.C0194a a(JSONObject jSONObject, boolean z) {
        C1702nq.g.a.C0194a c0194a = new C1702nq.g.a.C0194a();
        c0194a.b = ((Boolean) C1549hy.a(Lx.a(jSONObject, "last_known_enabled"), Boolean.valueOf(c0194a.b))).booleanValue();
        c0194a.c = ((Boolean) C1549hy.a(Lx.a(jSONObject, "scanning_enabled"), Boolean.valueOf(z))).booleanValue();
        if (jSONObject != null && c0194a.c) {
            c0194a.d = c(jSONObject);
        }
        return c0194a;
    }

    private static int[] a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("app_statuses");
        int i = 0;
        if (jSONArrayOptJSONArray != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                Integer num = a.get(jSONArrayOptJSONArray.optString(i2, ""));
                if (num != null) {
                    arrayList.add(num);
                }
            }
        }
        int[] iArr = new int[arrayList.size()];
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            iArr[i] = ((Integer) it.next()).intValue();
            i++;
        }
        return iArr;
    }
}
