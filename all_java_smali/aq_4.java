package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.ironsource.environment.TokenConstants;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AdStore.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class aq {
    private static final String e = aq.class.getSimpleName();
    public final a a;
    public final ao b;
    private final bc f;
    public long c = 0;
    public final av d = new av() { // from class: com.inmobi.media.aq.1
        @Override // com.inmobi.media.av
        public final void a(ak akVar, final byte b) {
            aq.this.g.a(akVar, b);
            String unused = aq.e;
            ao unused2 = aq.this.b;
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.media.aq.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    aq.this.a.a(aq.this.b, false, aq.a(b));
                }
            });
        }

        @Override // com.inmobi.media.av
        public final void a(ak akVar) {
            aq.this.g.a(akVar);
            String unused = aq.e;
            ao unused2 = aq.this.b;
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.media.aq.1.2
                @Override // java.lang.Runnable
                public final void run() {
                    aq.this.a.a(aq.this.b, true, (byte) 0);
                }
            });
        }
    };
    private final av g = new av() { // from class: com.inmobi.media.aq.2
        @Override // com.inmobi.media.av
        public final void a(ak akVar, byte b) {
            String unused = aq.e;
            if (akVar == null) {
            }
        }

        @Override // com.inmobi.media.av
        public final void a(ak akVar) {
            String unused = aq.e;
            if (akVar != null) {
                Set<bb> set = akVar.b;
                for (aj ajVar : akVar.a) {
                    if (!ajVar.j) {
                        String strA = aq.a(set, ajVar);
                        HashMap map = new HashMap();
                        map.put("latency", Long.valueOf(ajVar.a));
                        map.put("size", Float.valueOf((hz.a(ajVar.e) * 1.0f) / 1024.0f));
                        map.put("assetType", strA);
                        map.put("networkType", hi.b());
                        map.put("adType", aq.this.b.k());
                        aq.this.f.b("AssetDownloaded", map);
                    }
                }
            }
            String unused2 = aq.e;
            ao unused3 = aq.this.b;
        }
    };

    /* JADX INFO: compiled from: AdStore.java */
    public interface a {
        void a(ao aoVar, boolean z, byte b);
    }

    static /* synthetic */ byte a(byte b) {
        switch (b) {
            case 1:
                return (byte) 78;
            case 2:
                return (byte) 79;
            case 3:
                return (byte) 80;
            case 4:
                return (byte) 81;
            case 5:
                return (byte) 5;
            case 6:
                return (byte) 77;
            case 7:
                return Ascii.US;
            case 8:
                return Ascii.ESC;
            default:
                return (byte) 82;
        }
    }

    public aq(a aVar, bc bcVar, ao aoVar) {
        this.a = aVar;
        this.f = bcVar;
        this.b = aoVar;
    }

    public final ap a(ca caVar, co coVar) throws bd {
        try {
            return a(new JSONObject(caVar.a.b()), coVar);
        } catch (JSONException unused) {
            HashMap map = new HashMap();
            map.put(IronSourceConstants.EVENTS_ERROR_CODE, (byte) 3);
            a(map);
            throw new bd(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (byte) 0);
        }
    }

    public final ap a(JSONObject jSONObject, co coVar) throws bd {
        ap apVarB = b(jSONObject, coVar);
        if (apVarB == null) {
            HashMap map = new HashMap();
            map.put(IronSourceConstants.EVENTS_ERROR_CODE, (byte) 3);
            a(map);
            throw new bd(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (byte) 0);
        }
        b();
        if (!apVarB.c() || apVarB.l() != null) {
            return apVarB;
        }
        HashMap map2 = new HashMap();
        map2.put(IronSourceConstants.EVENTS_ERROR_CODE, (byte) 3);
        a(map2);
        throw new bd(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (byte) 0);
    }

    private void b() {
        HashMap map = new HashMap();
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.c));
        map.put("adType", this.b.k());
        map.put("networkType", hi.b());
        map.put("plId", Long.valueOf(this.b.e()));
        map.put(TokenConstants.MINIMIZED_SDK_PLUGIN_TYPE, "NonAB");
        this.f.b("ServerFill", map);
    }

    private ap b(JSONObject jSONObject, co coVar) {
        try {
            String strTrim = jSONObject.optString("winningAdSetId").trim();
            JSONArray jSONArray = jSONObject.getJSONArray("adSets");
            String string = jSONObject.getString(ap.KEY_REQUEST_ID);
            if (jSONArray.length() != 0) {
                ap apVarA = ap.a(jSONArray.getJSONObject(0), this.b.e(), this.b.k(), string, coVar);
                if (apVarA != null) {
                    return apVarA;
                }
                HashMap map = new HashMap();
                map.put(IronSourceConstants.EVENTS_ERROR_CODE, (byte) 3);
                a(map);
                return null;
            }
            if (!TextUtils.isEmpty(strTrim)) {
                return null;
            }
            HashMap map2 = new HashMap();
            map2.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.c));
            map2.put("adType", this.b.k());
            map2.put("networkType", hi.b());
            map2.put("plId", Long.valueOf(this.b.e()));
            map2.put(TokenConstants.MINIMIZED_SDK_PLUGIN_TYPE, "NonAB");
            this.f.b("ServerNoFill", map2);
            throw new bd(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NO_FILL), (byte) 0);
        } catch (JSONException unused) {
        }
    }

    public final void a(Map<String, Object> map) {
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.c));
        map.put("adType", this.b.k());
        map.put("networkType", hi.b());
        map.put("plId", Long.valueOf(this.b.e()));
        map.put(TokenConstants.MINIMIZED_SDK_PLUGIN_TYPE, "NonAB");
        this.f.b("ServerError", map);
    }

    public static void a(bz bzVar) {
        if (bzVar != null) {
            Map<String, String> map = bzVar.d;
            if (map == null) {
                map = new HashMap<>();
            }
            bzVar.d = map;
        }
    }

    static /* synthetic */ String a(Set set, aj ajVar) {
        String str;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            bb bbVar = (bb) it.next();
            if (bbVar.b.equals(ajVar.d)) {
                byte b = bbVar.a;
                if (b == 0) {
                    str = "video";
                } else if (b == 1) {
                    str = "gif";
                } else {
                    if (b != 2) {
                        return "";
                    }
                    str = "image";
                }
                return str;
            }
        }
        return "";
    }
}
