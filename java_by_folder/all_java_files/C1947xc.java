package com.yandex.metrica.impl.ob;

import android.content.ContentValues;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.tapjoy.TapjoyConstants;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class C1947xc {
    private static Map<EnumC1952xh, Integer> a;
    private static SparseArray<EnumC1952xh> b;
    private static final Map<C1789ra.a, Integer> c;
    private static final Map<C1789ra.a, C1513gp> d;

    static {
        HashMap map = new HashMap();
        map.put(EnumC1952xh.FOREGROUND, 0);
        map.put(EnumC1952xh.BACKGROUND, 1);
        a = Collections.unmodifiableMap(map);
        SparseArray<EnumC1952xh> sparseArray = new SparseArray<>();
        sparseArray.put(0, EnumC1952xh.FOREGROUND);
        sparseArray.put(1, EnumC1952xh.BACKGROUND);
        b = sparseArray;
        HashMap map2 = new HashMap();
        map2.put(C1789ra.a.EVENT_TYPE_INIT, 1);
        map2.put(C1789ra.a.EVENT_TYPE_REGULAR, 4);
        map2.put(C1789ra.a.EVENT_TYPE_SEND_REFERRER, 5);
        map2.put(C1789ra.a.EVENT_TYPE_ALIVE, 7);
        map2.put(C1789ra.a.EVENT_TYPE_EXCEPTION_UNHANDLED, 3);
        map2.put(C1789ra.a.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF, 26);
        map2.put(C1789ra.a.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_INTENT, 26);
        map2.put(C1789ra.a.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE, 26);
        map2.put(C1789ra.a.EVENT_TYPE_ANR, 25);
        map2.put(C1789ra.a.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH, 3);
        map2.put(C1789ra.a.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF, 26);
        map2.put(C1789ra.a.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH, 3);
        map2.put(C1789ra.a.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF, 26);
        map2.put(C1789ra.a.EVENT_TYPE_API_NATIVE_CRASH_PROTOBUF, 26);
        map2.put(C1789ra.a.EVENT_TYPE_EXCEPTION_USER, 6);
        map2.put(C1789ra.a.EVENT_TYPE_EXCEPTION_USER_PROTOBUF, 27);
        map2.put(C1789ra.a.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF, 27);
        map2.put(C1789ra.a.EVENT_TYPE_IDENTITY, 8);
        map2.put(C1789ra.a.EVENT_TYPE_IDENTITY_LIGHT, 28);
        map2.put(C1789ra.a.EVENT_TYPE_STATBOX, 11);
        map2.put(C1789ra.a.EVENT_TYPE_SET_USER_INFO, 12);
        map2.put(C1789ra.a.EVENT_TYPE_REPORT_USER_INFO, 12);
        map2.put(C1789ra.a.EVENT_TYPE_FIRST_ACTIVATION, 13);
        map2.put(C1789ra.a.EVENT_TYPE_START, 2);
        map2.put(C1789ra.a.EVENT_TYPE_APP_OPEN, 16);
        map2.put(C1789ra.a.EVENT_TYPE_APP_UPDATE, 17);
        map2.put(C1789ra.a.EVENT_TYPE_PERMISSIONS, 18);
        map2.put(C1789ra.a.EVENT_TYPE_APP_FEATURES, 19);
        map2.put(C1789ra.a.EVENT_TYPE_SEND_USER_PROFILE, 20);
        map2.put(C1789ra.a.EVENT_TYPE_SEND_REVENUE_EVENT, 21);
        map2.put(C1789ra.a.EVENT_TYPE_SEND_ECOMMERCE_EVENT, 35);
        map2.put(C1789ra.a.EVENT_TYPE_CLEANUP, 29);
        map2.put(C1789ra.a.EVENT_TYPE_VIEW_TREE, 30);
        map2.put(C1789ra.a.EVENT_TYPE_RAW_VIEW_TREE, 34);
        c = Collections.unmodifiableMap(map2);
        HashMap map3 = new HashMap();
        C1352ap c1352ap = new C1352ap();
        C1432dp c1432dp = new C1432dp();
        C1379bp c1379bp = new C1379bp();
        Yo yo = new Yo();
        C1856tp c1856tp = new C1856tp();
        C1753pp c1753pp = new C1753pp();
        C1513gp c1513gpA = C1513gp.a().a((InterfaceC1882up) c1753pp).a((InterfaceC1406cp) c1753pp).a();
        C1513gp c1513gpA2 = C1513gp.a().a(c1432dp).a();
        C1513gp c1513gpA3 = C1513gp.a().a(yo).a();
        C1513gp c1513gpA4 = C1513gp.a().a(c1856tp).a();
        C1513gp c1513gpA5 = C1513gp.a().a(c1352ap).a();
        C1513gp c1513gpA6 = C1513gp.a().a(new C1908vp()).a();
        map3.put(C1789ra.a.EVENT_TYPE_REGULAR, c1513gpA2);
        map3.put(C1789ra.a.EVENT_TYPE_SEND_REFERRER, C1513gp.a().a(new C1869uc()).a());
        map3.put(C1789ra.a.EVENT_TYPE_ALIVE, C1513gp.a().a(c1352ap).a(c1379bp).a(new Zo()).a(new _o()).a());
        map3.put(C1789ra.a.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH, c1513gpA);
        map3.put(C1789ra.a.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH, c1513gpA);
        map3.put(C1789ra.a.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF, c1513gpA);
        map3.put(C1789ra.a.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF, c1513gpA);
        map3.put(C1789ra.a.EVENT_TYPE_API_NATIVE_CRASH_PROTOBUF, c1513gpA);
        map3.put(C1789ra.a.EVENT_TYPE_EXCEPTION_USER, c1513gpA2);
        map3.put(C1789ra.a.EVENT_TYPE_EXCEPTION_USER_PROTOBUF, c1513gpA3);
        map3.put(C1789ra.a.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF, c1513gpA3);
        map3.put(C1789ra.a.EVENT_TYPE_IDENTITY, C1513gp.a().a(c1432dp).a(new C1620kp()).a());
        map3.put(C1789ra.a.EVENT_TYPE_STATBOX, c1513gpA2);
        map3.put(C1789ra.a.EVENT_TYPE_SET_USER_INFO, c1513gpA2);
        map3.put(C1789ra.a.EVENT_TYPE_REPORT_USER_INFO, c1513gpA2);
        map3.put(C1789ra.a.EVENT_TYPE_EXCEPTION_UNHANDLED, c1513gpA2);
        map3.put(C1789ra.a.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF, c1513gpA3);
        map3.put(C1789ra.a.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_INTENT, c1513gpA3);
        map3.put(C1789ra.a.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE, c1513gpA3);
        map3.put(C1789ra.a.EVENT_TYPE_ANR, c1513gpA3);
        map3.put(C1789ra.a.EVENT_TYPE_START, C1513gp.a().a(new C1352ap()).a(yo).a());
        map3.put(C1789ra.a.EVENT_TYPE_CUSTOM_EVENT, C1513gp.a().a(new C1895vc()).a());
        map3.put(C1789ra.a.EVENT_TYPE_APP_OPEN, c1513gpA2);
        map3.put(C1789ra.a.EVENT_TYPE_PERMISSIONS, c1513gpA5);
        map3.put(C1789ra.a.EVENT_TYPE_APP_FEATURES, c1513gpA5);
        map3.put(C1789ra.a.EVENT_TYPE_SEND_USER_PROFILE, c1513gpA3);
        map3.put(C1789ra.a.EVENT_TYPE_SEND_REVENUE_EVENT, c1513gpA3);
        map3.put(C1789ra.a.EVENT_TYPE_SEND_ECOMMERCE_EVENT, c1513gpA4);
        map3.put(C1789ra.a.EVENT_TYPE_VIEW_TREE, c1513gpA2);
        map3.put(C1789ra.a.EVENT_TYPE_RAW_VIEW_TREE, c1513gpA2);
        map3.put(C1789ra.a.EVENT_TYPE_INIT, c1513gpA6);
        map3.put(C1789ra.a.EVENT_TYPE_APP_UPDATE, c1513gpA6);
        map3.put(C1789ra.a.EVENT_TYPE_FIRST_ACTIVATION, c1513gpA2);
        d = Collections.unmodifiableMap(map3);
    }

    public static C1353aq.g a(ContentValues contentValues) {
        return a(contentValues.getAsLong("start_time"), contentValues.getAsLong("server_time_offset"), contentValues.getAsBoolean("obtained_before_first_sync"));
    }

    public static void a(C1353aq.e eVar) {
    }

    private static C1380bq b(JSONObject jSONObject) {
        try {
            C1380bq c1380bq = new C1380bq();
            c1380bq.c = jSONObject.getString("mac");
            c1380bq.d = jSONObject.getInt("signal_strength");
            c1380bq.e = jSONObject.getString("ssid");
            c1380bq.f = jSONObject.optBoolean("is_connected");
            c1380bq.g = jSONObject.optLong("last_visible_offset_seconds", 0L);
            return c1380bq;
        } catch (Throwable unused) {
            C1380bq c1380bq2 = new C1380bq();
            c1380bq2.c = jSONObject.optString("mac");
            return c1380bq2;
        }
    }

    public static C1353aq.f a(Bv bv) {
        C1353aq.f fVar = new C1353aq.f();
        if (bv.c() != null) {
            fVar.c = bv.c().intValue();
        }
        if (bv.d() != null) {
            fVar.d = bv.d().intValue();
        }
        if (!TextUtils.isEmpty(bv.b())) {
            fVar.e = bv.b();
        }
        fVar.f = bv.e();
        if (!TextUtils.isEmpty(bv.a())) {
            fVar.g = bv.a();
        }
        return fVar;
    }

    public static Zp[] b(JSONArray jSONArray) {
        try {
            Zp[] zpArr = new Zp[jSONArray.length()];
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        zpArr[i] = a(jSONObjectOptJSONObject);
                    }
                } catch (Throwable unused) {
                    return zpArr;
                }
            }
            return zpArr;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static Integer b(C1789ra.a aVar) {
        if (aVar == null) {
            return null;
        }
        return c.get(aVar);
    }

    static EnumC1952xh a(int i) {
        EnumC1952xh enumC1952xh = b.get(i);
        return enumC1952xh == null ? EnumC1952xh.FOREGROUND : enumC1952xh;
    }

    public static C1380bq[] a(JSONArray jSONArray) {
        try {
            C1380bq[] c1380bqArr = new C1380bq[jSONArray.length()];
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    c1380bqArr[i] = b(jSONArray.getJSONObject(i));
                } catch (Throwable unused) {
                    return c1380bqArr;
                }
            }
            return c1380bqArr;
        } catch (Throwable unused2) {
            return null;
        }
    }

    private static C1353aq.g a(Long l) {
        C1353aq.g gVar = new C1353aq.g();
        if (l != null) {
            gVar.b = l.longValue();
            gVar.c = C1495fy.a(l.longValue());
        }
        return gVar;
    }

    private static C1353aq.g a(Long l, Long l2, Boolean bool) {
        C1353aq.g gVarA = a(l);
        if (l2 != null) {
            gVarA.d = l2.longValue();
        }
        if (bool != null) {
            gVarA.e = bool.booleanValue();
        }
        return gVarA;
    }

    public static C1353aq.e.b a(String str, int i, C1353aq.g gVar) {
        C1353aq.e.b bVar = new C1353aq.e.b();
        bVar.b = gVar;
        bVar.c = str;
        bVar.d = i;
        return bVar;
    }

    static int a(EnumC1952xh enumC1952xh) {
        Integer num = a.get(enumC1952xh);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static C1353aq.c[] a(Context context) {
        List<Ub> listB = Cd.a(context).b();
        if (C1818sd.b(listB)) {
            return null;
        }
        C1353aq.c[] cVarArr = new C1353aq.c[listB.size()];
        for (int i = 0; i < listB.size(); i++) {
            C1353aq.c cVar = new C1353aq.c();
            Ub ub = listB.get(i);
            cVar.c = ub.a;
            cVar.d = ub.b;
            cVarArr[i] = cVar;
        }
        return cVarArr;
    }

    public static C1513gp a(C1789ra.a aVar) {
        C1513gp c1513gp = aVar != null ? d.get(aVar) : null;
        return c1513gp == null ? C1513gp.b() : c1513gp;
    }

    public static Zp a(JSONObject jSONObject) {
        Zp zp = new Zp();
        int iOptInt = jSONObject.optInt("signal_strength", zp.d);
        if (iOptInt != -1) {
            zp.d = iOptInt;
        }
        zp.c = jSONObject.optInt("cell_id", zp.c);
        zp.e = jSONObject.optInt("lac", zp.e);
        zp.f = jSONObject.optInt(TapjoyConstants.TJC_DEVICE_COUNTRY_CODE, zp.f);
        zp.g = jSONObject.optInt("operator_id", zp.g);
        zp.h = jSONObject.optString("operator_name", zp.h);
        zp.i = jSONObject.optBoolean("is_connected", zp.i);
        zp.j = jSONObject.optInt("cell_type", 0);
        zp.k = jSONObject.optInt("pci", zp.k);
        zp.l = jSONObject.optLong("last_visible_time_offset", zp.l);
        zp.m = jSONObject.optInt("lte_rsrq", zp.m);
        zp.n = jSONObject.optInt("lte_rssnr", zp.n);
        zp.p = jSONObject.optInt("arfcn", zp.p);
        zp.o = jSONObject.optInt("lte_rssi", zp.o);
        zp.q = jSONObject.optInt("lte_bandwidth", zp.q);
        zp.r = jSONObject.optInt("lte_cqi", zp.r);
        return zp;
    }

    public static int a(C1996z.a.EnumC0200a enumC0200a) {
        int i = C1921wc.a[enumC0200a.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 4;
                if (i != 3) {
                    return i != 4 ? 0 : 3;
                }
            }
        }
        return i2;
    }

    public static int a(C1377bn.a aVar) {
        int i = C1921wc.b[aVar.ordinal()];
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 3 : 1;
        }
        return 0;
    }
}
