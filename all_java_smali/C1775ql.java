package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ql, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
@Deprecated
public class C1775ql {
    private final String a;
    private final String b;
    private final String c;
    private final Point d;

    public C1775ql(Context context, String str, C1726oo c1726oo) {
        this.a = Build.MANUFACTURER;
        this.b = Build.MODEL;
        this.c = a(context, str, c1726oo);
        S.b bVar = S.a(context).i;
        this.d = new Point(bVar.a, bVar.b);
    }

    private String a(Context context, String str, C1726oo c1726oo) {
        String str2 = (String) C1549hy.a(str, "");
        if (C1818sd.a(29)) {
            return str2;
        }
        if (!C1818sd.a(28)) {
            return C1818sd.a(8) ? Build.SERIAL : str2;
        }
        if (!c1726oo.h(context)) {
            return str2;
        }
        try {
            return Build.getSerial();
        } catch (Throwable unused) {
            return str2;
        }
    }

    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("manufacturer", this.a);
        jSONObject.put("model", this.b);
        jSONObject.put("serial", this.c);
        jSONObject.put("width", this.d.x);
        jSONObject.put("height", this.d.y);
        return jSONObject;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1775ql.class != obj.getClass()) {
            return false;
        }
        C1775ql c1775ql = (C1775ql) obj;
        String str = this.a;
        if (str == null ? c1775ql.a != null : !str.equals(c1775ql.a)) {
            return false;
        }
        String str2 = this.b;
        if (str2 == null ? c1775ql.b != null : !str2.equals(c1775ql.b)) {
            return false;
        }
        Point point = this.d;
        Point point2 = c1775ql.d;
        if (point != null) {
            return point.equals(point2);
        }
        return point2 == null;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Point point = this.d;
        return iHashCode2 + (point != null ? point.hashCode() : 0);
    }

    public String toString() {
        return "DeviceSnapshot{mManufacturer='" + this.a + "', mModel='" + this.b + "', mSerial='" + this.c + "', mScreenSize=" + this.d + '}';
    }

    public C1775ql(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        this.a = jSONObject.getString("manufacturer");
        this.b = jSONObject.getString("model");
        this.c = jSONObject.getString("serial");
        this.d = new Point(jSONObject.getInt("width"), jSONObject.getInt("height"));
    }

    public String a() {
        return this.c;
    }
}
