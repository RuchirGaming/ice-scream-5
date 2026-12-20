package com.yandex.metrica.impl.ob;

import android.location.Location;
import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class On {
    public static String a(C1958xn c1958xn) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("collection_mode", c1958xn.a.a());
            jSONObject.put("lat", c1958xn.c().getLatitude());
            jSONObject.put("lon", c1958xn.c().getLongitude());
            jSONObject.putOpt("timestamp", Long.valueOf(c1958xn.c().getTime()));
            jSONObject.putOpt("receive_timestamp", Long.valueOf(c1958xn.e()));
            jSONObject.put("receive_elapsed_realtime_seconds", c1958xn.d());
            jSONObject.putOpt("precision", c1958xn.c().hasAccuracy() ? Float.valueOf(c1958xn.c().getAccuracy()) : null);
            jSONObject.putOpt("direction", c1958xn.c().hasBearing() ? Float.valueOf(c1958xn.c().getBearing()) : null);
            jSONObject.putOpt("speed", c1958xn.c().hasSpeed() ? Float.valueOf(c1958xn.c().getSpeed()) : null);
            jSONObject.putOpt("altitude", c1958xn.c().hasAltitude() ? Double.valueOf(c1958xn.c().getAltitude()) : null);
            jSONObject.putOpt(IronSourceConstants.EVENTS_PROVIDER, C1662md.c(c1958xn.c().getProvider(), null));
            jSONObject.put("charge_type", c1958xn.a().getId());
            return jSONObject.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static C1958xn b(long j, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            long jOptLong = jSONObject.optLong("receive_timestamp", 0L);
            long jOptLong2 = jSONObject.optLong("receive_elapsed_realtime_seconds", 0L);
            C1377bn.a aVarA = C1377bn.a.a(jSONObject.optString("collection_mode"));
            Location location = new Location(jSONObject.optString(IronSourceConstants.EVENTS_PROVIDER, null));
            location.setLongitude(jSONObject.optDouble("lon", 0.0d));
            location.setLatitude(jSONObject.optDouble("lat", 0.0d));
            location.setTime(jSONObject.optLong("timestamp", 0L));
            location.setAccuracy((float) jSONObject.optDouble("precision", 0.0d));
            location.setBearing((float) jSONObject.optDouble("direction", 0.0d));
            location.setSpeed((float) jSONObject.optDouble("speed", 0.0d));
            location.setAltitude(jSONObject.optDouble("altitude", 0.0d));
            return new C1958xn(aVarA, jOptLong, jOptLong2, location, C1996z.a.EnumC0200a.a(Integer.valueOf(jSONObject.optInt("charge_type", Integer.MIN_VALUE))), Long.valueOf(j));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Zm a(long j, String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                Zm zm = new Zm();
                try {
                    zm.a(Long.valueOf(j));
                    JSONObject jSONObject = new JSONObject(str);
                    zm.b(jSONObject.optLong("timestamp", 0L));
                    zm.a(jSONObject.optLong("elapsed_realtime_seconds", 0L));
                    zm.a(jSONObject.optJSONArray("cell_info"));
                    zm.b(jSONObject.optJSONArray("wifi_info"));
                    zm.a(C1996z.a.EnumC0200a.a(Integer.valueOf(jSONObject.optInt("charge_type", Integer.MIN_VALUE))));
                    zm.a(C1377bn.a.a(jSONObject.optString("collection_mode")));
                    return zm;
                } catch (Throwable unused) {
                    return zm;
                }
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static String a(Zm zm) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("timestamp", zm.d());
            jSONObject.put("elapsed_realtime_seconds", zm.c());
            jSONObject.putOpt("wifi_info", zm.g());
            jSONObject.putOpt("cell_info", zm.a());
            if (zm.b() != null) {
                jSONObject.put("charge_type", zm.b().getId());
            }
            if (zm.e() != null) {
                jSONObject.put("collection_mode", zm.e().a());
            }
            return jSONObject.toString();
        } catch (Throwable unused) {
            return null;
        }
    }
}
