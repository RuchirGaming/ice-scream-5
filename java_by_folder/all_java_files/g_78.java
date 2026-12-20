package com.applovin.impl.sdk.d;

import com.applovin.impl.sdk.k;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class g {
    private final k a;
    private final Map<String, Long> b = new HashMap();

    public g(k kVar) {
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.a = kVar;
    }

    private void e() {
        try {
            this.a.a(com.applovin.impl.sdk.c.d.o, c().toString());
        } catch (Throwable th) {
            this.a.z().b("GlobalStatsManager", "Unable to save stats", th);
        }
    }

    public long a(f fVar) {
        return a(fVar, 1L);
    }

    long a(f fVar, long j) {
        long jLongValue;
        synchronized (this.b) {
            Long l = this.b.get(fVar.a());
            if (l == null) {
                l = 0L;
            }
            jLongValue = l.longValue() + j;
            this.b.put(fVar.a(), Long.valueOf(jLongValue));
        }
        e();
        return jLongValue;
    }

    public void a() {
        synchronized (this.b) {
            this.b.clear();
        }
        e();
    }

    public long b(f fVar) {
        long jLongValue;
        synchronized (this.b) {
            Long l = this.b.get(fVar.a());
            if (l == null) {
                l = 0L;
            }
            jLongValue = l.longValue();
        }
        return jLongValue;
    }

    public void b() {
        synchronized (this.b) {
            Iterator<f> it = f.b().iterator();
            while (it.hasNext()) {
                this.b.remove(it.next().a());
            }
            e();
        }
    }

    public void b(f fVar, long j) {
        synchronized (this.b) {
            this.b.put(fVar.a(), Long.valueOf(j));
        }
        e();
    }

    public JSONObject c() throws JSONException {
        JSONObject jSONObject;
        synchronized (this.b) {
            jSONObject = new JSONObject();
            for (Map.Entry<String, Long> entry : this.b.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        return jSONObject;
    }

    public void c(f fVar) {
        synchronized (this.b) {
            this.b.remove(fVar.a());
        }
        e();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0037 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0045, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d() {
        /*
            r7 = this;
            com.applovin.impl.sdk.k r0 = r7.a
            com.applovin.impl.sdk.c.d<java.lang.String> r1 = com.applovin.impl.sdk.c.d.o
            java.lang.String r2 = "{}"
            java.lang.Object r0 = r0.b(r1, r2)
            java.lang.String r0 = (java.lang.String) r0
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L37
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L37
            java.util.Map<java.lang.String, java.lang.Long> r0 = r7.b     // Catch: java.lang.Throwable -> L37
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L37
            java.util.Iterator r2 = r1.keys()     // Catch: java.lang.Throwable -> L34
        L18:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L34
            if (r3 == 0) goto L32
            java.lang.Object r3 = r2.next()     // Catch: org.json.JSONException -> L18 java.lang.Throwable -> L34
            java.lang.String r3 = (java.lang.String) r3     // Catch: org.json.JSONException -> L18 java.lang.Throwable -> L34
            long r4 = r1.getLong(r3)     // Catch: org.json.JSONException -> L18 java.lang.Throwable -> L34
            java.util.Map<java.lang.String, java.lang.Long> r6 = r7.b     // Catch: org.json.JSONException -> L18 java.lang.Throwable -> L34
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: org.json.JSONException -> L18 java.lang.Throwable -> L34
            r6.put(r3, r4)     // Catch: org.json.JSONException -> L18 java.lang.Throwable -> L34
            goto L18
        L32:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L34
            goto L45
        L34:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L34
            throw r1     // Catch: java.lang.Throwable -> L37
        L37:
            r0 = move-exception
            com.applovin.impl.sdk.k r1 = r7.a
            com.applovin.impl.sdk.r r1 = r1.z()
            java.lang.String r2 = "GlobalStatsManager"
            java.lang.String r3 = "Unable to load stats"
            r1.b(r2, r3, r0)
        L45:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.d.g.d():void");
    }
}
