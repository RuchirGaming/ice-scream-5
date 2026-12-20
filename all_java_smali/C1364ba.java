package com.yandex.metrica.impl.ob;

import android.content.ContentValues;
import android.content.Context;
import android.location.Location;
import android.text.TextUtils;
import com.ironsource.environment.TokenConstants;
import com.tapjoy.TapjoyConstants;
import java.util.Collection;
import java.util.EnumMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ba, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class C1364ba {
    private final Context a;
    private final C1996z b;
    private final C1737p c;
    private final C1618kn d;
    private final Dd e;
    private final Cd f;
    private ContentValues g;
    private C1650ls h;

    public C1364ba(Context context) {
        this(context, Ba.g().c(), Ba.g().b(), C1618kn.a(context), Cd.a(context));
    }

    private void b(xz.a aVar, Collection<C1870ud> collection) {
        if ((aVar == xz.a.REFRESH || aVar == xz.a.NEW) && collection != null) {
            this.g.put("wifi_network_info", C1870ud.a(collection).toString());
        }
    }

    private void d() {
        this.g.put("battery_charge_type", Integer.valueOf(this.b.b().getId()));
    }

    private void e() {
        this.g.put("collection_mode", C1377bn.a.a(this.c.b()).a());
    }

    private void f() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("enabled", this.h.Y());
            Ed edC = c();
            if (edC != null) {
                a(jSONObject, edC);
            }
            this.g.put("location_info", jSONObject.toString());
        } catch (Throwable unused) {
        }
    }

    private void g() {
        JSONObject jSONObject = new JSONObject();
        try {
            a(jSONObject);
        } catch (Throwable unused) {
            jSONObject = new JSONObject();
        }
        this.g.put("report_request_parameters", jSONObject.toString());
    }

    Ed c() {
        Location locationN;
        Ed edA = null;
        if (this.h.Y()) {
            locationN = this.h.N();
            if (locationN == null) {
                locationN = this.d.a();
            } else {
                edA = Ed.a(locationN);
            }
        } else {
            locationN = null;
        }
        return (edA != null || locationN == null) ? edA : Ed.b(locationN);
    }

    public C1364ba a(ContentValues contentValues) {
        this.g = contentValues;
        return this;
    }

    public C1364ba a(C1650ls c1650ls) {
        this.h = c1650ls;
        return this;
    }

    public void a() {
        g();
    }

    private void a(JSONObject jSONObject) throws JSONException {
        jSONObject.putOpt("dId", this.h.h()).putOpt("uId", this.h.B()).putOpt("appVer", this.h.f()).putOpt("appBuild", this.h.c()).putOpt("analyticsSdkVersionName", this.h.b()).putOpt("kitBuildNumber", this.h.l()).putOpt("kitBuildType", this.h.m()).putOpt("osVer", this.h.r()).putOpt("osApiLev", Integer.valueOf(this.h.q())).putOpt("lang", this.h.n()).putOpt(TokenConstants.MINIMIZED_IS_ROOT_DEVICE, this.h.j()).putOpt("app_debuggable", this.h.D()).putOpt("app_framework", this.h.d()).putOpt("attribution_id", Integer.valueOf(this.h.G())).putOpt("commit_hash", this.h.g());
    }

    C1364ba(Context context, C1996z c1996z, C1737p c1737p, C1618kn c1618kn, Cd cd) {
        this.a = context;
        this.b = c1996z;
        this.c = c1737p;
        this.d = c1618kn;
        this.f = cd;
        this.e = cd.c();
    }

    void b() {
        String strB = this.f.b(this.a);
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        int iC = this.f.c(this.a);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ssid", strB);
            jSONObject.put("state", iC);
            this.g.put("wifi_access_point", jSONObject.toString());
        } catch (Throwable unused) {
        }
    }

    private void a(JSONObject jSONObject, Ed ed) throws JSONException {
        Lx.a(jSONObject, ed);
    }

    private void a(xz.a aVar, Collection<Vu> collection) {
        if ((aVar == xz.a.NEW || aVar == xz.a.REFRESH) && collection != null) {
            this.g.put("cell_info", Lx.a(collection).toString());
        }
    }

    private void a(C1658m.a aVar) {
        this.g.put("app_environment", aVar.a);
        this.g.put("app_environment_revision", Long.valueOf(aVar.b));
    }

    private void a(Ru ru, xz.a aVar, Collection<Vu> collection) {
        ru.a((Kv) new Z(this));
        a(aVar, collection);
    }

    public void a(C1917vy c1917vy, C1658m.a aVar, tz<C1491fu.b, Object> tzVar) {
        W w = c1917vy.a;
        this.g.put("name", w.g());
        this.g.put("value", w.n());
        this.g.put("type", Integer.valueOf(w.l()));
        this.g.put("custom_type", Integer.valueOf(w.f()));
        this.g.put("error_environment", w.h());
        this.g.put("user_info", w.m());
        this.g.put("truncated", Integer.valueOf(w.c()));
        this.g.put(TapjoyConstants.TJC_CONNECTION_TYPE, Integer.valueOf(C1843tc.c(this.a)));
        this.g.put("profile_id", w.k());
        this.g.put("encrypting_mode", Integer.valueOf(c1917vy.b.a()));
        this.g.put("first_occurrence_status", Integer.valueOf(c1917vy.a.i().e));
        a(aVar);
        f();
        a(tzVar);
        d();
        e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(tz<C1491fu.b, Object> tzVar) {
        EnumMap enumMap = new EnumMap(C1491fu.b.class);
        Hv hvT = Ba.g().t();
        LinkedList linkedList = new LinkedList();
        hvT.a((Wu) new C1337aa(this, linkedList));
        enumMap.put(C1491fu.b.WIFI, this.e.b());
        enumMap.put(C1491fu.b.CELL, linkedList.isEmpty() ? null : (Collection) linkedList.getFirst());
        xz<Map<C1491fu.b, Object>> xzVar = tzVar.get(enumMap);
        this.g.put("has_omitted_data", Integer.valueOf(xzVar.a == xz.a.NOT_CHANGED ? 1 : 0));
        xz.a aVar = xzVar.a;
        D d = xzVar.b;
        a(hvT, aVar, d == 0 ? null : (Collection) ((Map) d).get(C1491fu.b.CELL));
        xz.a aVar2 = xzVar.a;
        D d2 = xzVar.b;
        b(aVar2, d2 != 0 ? (Collection) ((Map) d2).get(C1491fu.b.WIFI) : null);
        b();
    }
}
