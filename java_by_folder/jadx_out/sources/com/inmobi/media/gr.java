package com.inmobi.media;

import android.content.ContentValues;
import com.my.target.ads.Reward;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: TelemetryComponent.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class gr implements ga {
    public fx c;
    private fp e;
    private gs f;
    private String g;
    private static final String d = gr.class.getSimpleName();
    public static AtomicBoolean a = new AtomicBoolean(false);
    public static double b = Math.random();
    private static final ArrayList<String> h = new ArrayList<>(Arrays.asList("AdLoadCalled", "AdLoadDroppedAtSDK", "AdLoadSuccessful", "AdLoadFailed", "ServerFill", "ServerNoFill", "ServerError", "AssetDownloaded", "AdShowCalled", "AdShowSuccessful", "AdShowFailed", "AdGetSignalsCalled", "AdGetSignalsSucceeded", "AdGetSignalsFailed", "UnifiedIdNetworkCallRequested", "UnifiedIdNetworkResponseFailure", "FetchApiInvoked", "FetchCallbackFailure "));

    /* JADX INFO: compiled from: TelemetryComponent.java */
    static class a {
        static final gr a = new gr(0);
    }

    /* synthetic */ gr(byte b2) {
        this();
    }

    public static gr a() {
        return a.a;
    }

    public final void b() {
        a.set(false);
        fp fpVar = (fp) fb.a("telemetry", gu.f(), null);
        this.e = fpVar;
        this.g = fpVar.telemetryUrl;
        if (this.f.a() > 0) {
            e();
        }
    }

    private gr() {
        this.f = new gs();
        fp fpVar = (fp) fa.a("telemetry", null);
        this.e = fpVar;
        this.g = fpVar.telemetryUrl;
    }

    public final void a(final String str, final Map<String, Object> map) {
        gu.a(new Runnable() { // from class: com.inmobi.media.gr.1
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                String unused = gr.d;
                try {
                    gt gtVar = new gt(str);
                    if (!map.isEmpty() && str.equals("AssetDownloaded")) {
                        for (Map.Entry entry : map.entrySet()) {
                            if ("assetType".equals(entry.getKey())) {
                                if ("image".equals(entry.getKey()) && !gr.this.e.assetReporting.image) {
                                    String unused2 = gr.d;
                                    return;
                                }
                                if ("gif".equals(entry.getKey()) && !gr.this.e.assetReporting.gif) {
                                    String unused3 = gr.d;
                                    return;
                                } else if ("video".equals(entry.getKey()) && !gr.this.e.assetReporting.video) {
                                    String unused4 = gr.d;
                                    return;
                                }
                            }
                        }
                    }
                    map.put("eventType", gtVar.b);
                    map.put("eventId", UUID.randomUUID().toString());
                    gtVar.d = map.toString();
                    gr.a(gr.this, gtVar);
                } catch (Exception unused5) {
                    String unused6 = gr.d;
                }
            }
        });
    }

    private void a(gt gtVar) throws Throwable {
        if (this.e.base.enabled) {
            int iA = (this.f.a() + 1) - this.e.maxEventsToPersist;
            if (iA > 0) {
                gs gsVar = this.f;
                go goVarA = go.a();
                List<ContentValues> listA = goVarA.a("telemetry", null, null, null, null, null, "ts ASC", String.valueOf(iA));
                ArrayList arrayList = new ArrayList();
                for (ContentValues contentValues : listA) {
                    contentValues.getAsString("id");
                    arrayList.add(Integer.valueOf(Integer.parseInt(contentValues.getAsString("id"))));
                }
                gsVar.a(arrayList);
                goVarA.b();
            }
            gs.a(gtVar);
        }
    }

    private void e() {
        if (a.get()) {
            return;
        }
        fu fuVarE = this.e.e();
        fuVarE.e = this.g;
        fuVarE.b = Reward.DEFAULT;
        fx fxVar = this.c;
        if (fxVar == null) {
            this.c = new fx(this.f, this, fuVarE);
        } else {
            fxVar.a(fuVarE);
        }
        this.c.a(Reward.DEFAULT, true);
    }

    @Override // com.inmobi.media.ga
    public final fw c() throws Throwable {
        List<gt> listA;
        if (hi.a() == 1) {
            listA = gs.a(this.e.networkType.wifi.maxBatchSize);
        } else {
            listA = gs.a(this.e.networkType.others.maxBatchSize);
        }
        if (!listA.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator<gt> it = listA.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(it.next().a));
            }
            String strA = a(listA);
            if (strA != null) {
                return new fw(arrayList, strA);
            }
        }
        return null;
    }

    private static String a(List<gt> list) {
        try {
            HashMap map = new HashMap();
            map.put("im-accid", gu.g() != null ? gu.g() : "");
            map.put("as-accid", gu.h() != null ? gu.h() : "");
            map.put(MediationMetaData.KEY_VERSION, "4.0.0");
            map.put("mk-version", gv.a());
            map.put("u-appbid", hh.a().a);
            map.put("tp", gv.g());
            if (gv.f() != null) {
                map.put("tp-ver", gv.f());
            }
            JSONObject jSONObject = new JSONObject(map);
            JSONArray jSONArray = new JSONArray();
            for (gt gtVar : list) {
                if (!gtVar.a().trim().isEmpty()) {
                    jSONArray.put(new JSONObject(gtVar.a()));
                }
            }
            jSONObject.put("payload", jSONArray);
            return jSONObject.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    static /* synthetic */ void a(gr grVar, gt gtVar) throws Throwable {
        if (grVar.e.base.enabled) {
            if (!grVar.e.disableAllGeneralEvents || grVar.e.priorityEvents.contains(gtVar.b)) {
                if (!h.contains(gtVar.b) || b >= grVar.e.samplingFactor) {
                    if ("CrashEventOccurred".equals(gtVar.b)) {
                        grVar.a(gtVar);
                    } else {
                        grVar.a(gtVar);
                        grVar.e();
                    }
                }
            }
        }
    }
}
