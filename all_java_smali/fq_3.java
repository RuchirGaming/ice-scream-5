package com.inmobi.media;

import com.my.target.ads.Reward;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CrashComponent.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fq implements fb.c, ga {
    public fj b;
    public fr c;
    public String d;
    private fx f;
    private static final String e = fq.class.getSimpleName();
    public static AtomicBoolean a = new AtomicBoolean(false);

    /* JADX INFO: compiled from: CrashComponent.java */
    static class a {
        static final fq a = new fq(0);
    }

    /* synthetic */ fq(byte b) {
        this();
    }

    public static fq a() {
        return a.a;
    }

    private fq() {
        Thread.setDefaultUncaughtExceptionHandler(new ft(Thread.getDefaultUncaughtExceptionHandler()));
        this.c = new fr();
        this.b = (fj) fa.a("crashReporting", null);
    }

    @Override // com.inmobi.media.fb.c
    public void a(fa faVar) {
        fj fjVar = (fj) faVar;
        this.b = fjVar;
        this.d = fjVar.url;
    }

    public final void a(final gq gqVar) {
        if (this.b.catchEnabled) {
            gu.a(new Runnable() { // from class: com.inmobi.media.fq.1
                @Override // java.lang.Runnable
                public final void run() {
                    fq.this.a((fs) gqVar);
                    fq.this.b();
                }
            });
        }
    }

    public final void a(fs fsVar) {
        if (!(fsVar instanceof gq)) {
            if (!this.b.crashEnabled) {
                return;
            } else {
                gr.a().a("CrashEventOccurred", new HashMap());
            }
        }
        this.c.b(this.b.eventTTL);
        if ((this.c.a() + 1) - this.b.maxEventsToPersist >= 0) {
            fr.b();
        }
        fr.a(fsVar);
    }

    public final void b() {
        if (a.get()) {
            return;
        }
        fj fjVar = this.b;
        fu fuVar = new fu(fjVar.maxRetryCount, fjVar.eventTTL, fjVar.processingInterval, fjVar.txLatency, fjVar.networkType.wifi.minBatchSize, fjVar.networkType.wifi.maxBatchSize, fjVar.networkType.others.minBatchSize, fjVar.networkType.others.maxBatchSize, fjVar.networkType.wifi.retryInterval, fjVar.networkType.others.retryInterval);
        fuVar.e = this.d;
        fuVar.b = Reward.DEFAULT;
        fx fxVar = this.f;
        if (fxVar == null) {
            this.f = new fx(this.c, this, fuVar);
        } else {
            fxVar.a(fuVar);
        }
        this.f.a(Reward.DEFAULT, false);
    }

    @Override // com.inmobi.media.ga
    public final fw c() {
        int i;
        if (hi.a() == 1) {
            i = this.b.networkType.wifi.maxBatchSize;
        } else {
            i = this.b.networkType.others.maxBatchSize;
        }
        List<fs> listA = fr.a(i);
        if (!listA.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator<fs> it = listA.iterator();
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

    private static String a(List<fs> list) {
        try {
            HashMap map = new HashMap(hi.a(false));
            map.put("im-accid", gu.f());
            map.put(MediationMetaData.KEY_VERSION, "2.0.0");
            map.put("component", "crash");
            map.put("mk-version", gv.a());
            map.putAll(hh.a().c);
            JSONObject jSONObject = new JSONObject(map);
            JSONArray jSONArray = new JSONArray();
            for (fs fsVar : list) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("eventId", fsVar.b);
                jSONObject2.put("eventType", fsVar.c);
                if (!fsVar.a().trim().isEmpty()) {
                    jSONObject2.put("crash_report", fsVar.a());
                }
                jSONObject2.put("ts", fsVar.e);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("crash", jSONArray);
            return jSONObject.toString();
        } catch (JSONException unused) {
            return null;
        }
    }
}
