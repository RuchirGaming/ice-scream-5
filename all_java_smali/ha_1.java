package com.tapjoy.internal;

import android.os.SystemClock;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class ha {
    final he a;
    final gz b;
    long c;
    private int d = 1;
    private final ey.a e = new ey.a();

    ha(he heVar, gz gzVar) {
        this.a = heVar;
        this.b = gzVar;
    }

    final void a() {
        fd fdVarD = this.a.d();
        he heVar = this.a;
        synchronized (heVar) {
            int iB = heVar.c.h.b() + 1;
            heVar.c.h.a(iB);
            heVar.b.h = Integer.valueOf(iB);
        }
        ew.a aVarA = a(ez.APP, "bootup");
        this.c = SystemClock.elapsedRealtime();
        if (fdVarD != null) {
            aVarA.s = fdVarD;
        }
        a(aVarA);
    }

    public final void a(String str, String str2, double d, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.a.a(str2, d);
        ew.a aVarA = a(ez.APP, "purchase");
        fe.a aVar = new fe.a();
        aVar.c = str;
        if (str2 != null) {
            aVar.f = str2;
        }
        aVar.e = Double.valueOf(d);
        if (str5 != null) {
            aVar.m = str5;
        }
        if (str3 != null) {
            aVar.o = str3;
        }
        if (str4 != null) {
            aVar.p = str4;
        }
        aVarA.p = aVar.b();
        a(aVarA);
        this.a.a(aVarA.e.longValue(), d);
    }

    public final void a(String str) {
        ew.a aVarA = a(ez.APP, "push_ignore");
        aVarA.s = new fd(null, null, str);
        a(aVarA);
    }

    public final void b(String str) {
        ew.a aVarA = a(ez.APP, "push_show");
        aVarA.s = new fd(null, null, str);
        a(aVarA);
    }

    public final void a(String str, String str2, String str3, String str4, Map<String, Long> map) {
        ew.a aVarA = a(ez.CUSTOM, str2);
        aVarA.t = str;
        aVarA.u = str3;
        aVarA.v = str4;
        if (map != null) {
            for (Map.Entry<String, Long> entry : map.entrySet()) {
                aVarA.w.add(new fa(entry.getKey(), entry.getValue()));
            }
        }
        a(aVarA);
    }

    public final void a(Map<String, Object> map) {
        ew.a aVarA = a(ez.CAMPAIGN, "impression");
        if (map != null) {
            aVarA.r = bc.a((Object) map);
        }
        a(aVarA);
    }

    public final void a(Map<String, Object> map, long j) {
        ew.a aVarA = a(ez.CAMPAIGN, "view");
        aVarA.i = Long.valueOf(j);
        if (map != null) {
            aVarA.r = bc.a((Object) map);
        }
        a(aVarA);
    }

    public final void a(Map<String, Object> map, String str) {
        ew.a aVarA = a(ez.CAMPAIGN, TJAdUnitConstants.String.CLICK);
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(TtmlNode.TAG_REGION, str);
        aVarA.r = bc.a((Object) linkedHashMap);
        a(aVarA);
    }

    public final void a(String str, String str2, int i, long j, long j2, Map<String, Long> map) {
        ew.a aVarA = a(ez.USAGES, str);
        aVarA.x = str2;
        aVarA.y = Integer.valueOf(i);
        aVarA.z = Long.valueOf(j);
        aVarA.A = Long.valueOf(j2);
        if (map != null) {
            for (Map.Entry<String, Long> entry : map.entrySet()) {
                aVarA.w.add(new fa(entry.getKey(), entry.getValue()));
            }
        }
        a(aVarA);
    }

    public final ew.a a(ez ezVar, String str) {
        fc fcVarB = this.a.b();
        ew.a aVar = new ew.a();
        aVar.g = he.a;
        aVar.c = ezVar;
        aVar.d = str;
        if (u.c()) {
            aVar.e = Long.valueOf(u.b());
            aVar.f = Long.valueOf(System.currentTimeMillis());
        } else {
            aVar.e = Long.valueOf(System.currentTimeMillis());
            aVar.h = Long.valueOf(SystemClock.elapsedRealtime());
        }
        aVar.j = fcVarB.d;
        aVar.k = fcVarB.e;
        aVar.l = fcVarB.f;
        return aVar;
    }

    public final synchronized void a(ew.a aVar) {
        if (aVar.c != ez.USAGES) {
            int i = this.d;
            this.d = i + 1;
            aVar.n = Integer.valueOf(i);
            if (this.e.c != null) {
                aVar.o = this.e.b();
            }
            this.e.c = aVar.c;
            this.e.d = aVar.d;
            this.e.e = aVar.t;
        }
        gz gzVar = this.b;
        ew ewVarB = aVar.b();
        try {
            gzVar.a.a(ewVarB);
            if (gzVar.b == null) {
                gzVar.a.flush();
                return;
            }
            if (!gy.a && ewVarB.n == ez.CUSTOM) {
                gzVar.a(false);
                return;
            }
            gzVar.a(true);
        } catch (Exception unused) {
        }
    }
}
