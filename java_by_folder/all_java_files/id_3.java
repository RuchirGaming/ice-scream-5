package com.inmobi.media;

import android.os.SystemClock;
import java.util.UUID;

/* JADX INFO: compiled from: SignalsComponent.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class id {
    private static final String a = id.class.getSimpleName();
    private ia b;
    private boolean c;

    /* JADX INFO: compiled from: SignalsComponent.java */
    static class a {
        static final id a = new id(0);
    }

    /* synthetic */ id(byte b) {
        this();
    }

    private id() {
    }

    public static id a() {
        return a.a;
    }

    public final synchronized void b() {
        fb.a("signals", gu.f(), null);
        ho hoVarA = ho.a();
        hoVarA.d = e().sessionEnabled;
        if (!hoVarA.d) {
            hoVarA.a = null;
            hoVarA.b = 0L;
            hoVarA.c = 0L;
        }
        ic icVarA = ic.a();
        id idVar = a.a;
        if (e().sessionEnabled) {
            ho.a().a = UUID.randomUUID().toString();
            ho.a().b = System.currentTimeMillis();
            ho.a().c = 0L;
            icVarA.f = SystemClock.elapsedRealtime();
            icVarA.a = 0L;
            icVarA.b = 0L;
            icVarA.c = 0L;
            icVarA.d = 0L;
            icVarA.e = 0L;
            icVarA.f = 0L;
        }
        if (h()) {
            i();
        }
        if (g()) {
            ib.a().b();
        }
    }

    public final synchronized void c() {
        ic.a();
        ic.b();
        if (this.c) {
            this.c = false;
            if (this.b != null) {
                ia iaVar = this.b;
                iaVar.a.a = true;
                ia.a aVar = iaVar.a;
                id idVar = a.a;
                aVar.sendEmptyMessageDelayed(2, e().stopRequestTimeout * 1000);
            }
        }
        ib ibVarA = ib.a();
        if (ib.c()) {
            if (ibVarA.a != null) {
                ibVarA.a.removeUpdates(ibVarA);
            }
            if (ibVarA.b != null) {
                ibVarA.b.disconnect();
            }
        }
        ibVarA.b = null;
    }

    public static hy d() {
        return new hy(((fo) fb.a("signals", gu.f(), null)).f());
    }

    public static fo.b a(String str) {
        return ((fo) fb.a("signals", str, null)).ice;
    }

    public static fo.b e() {
        return ((fo) fb.a("signals", gu.f(), null)).ice;
    }

    public static fo.c f() {
        return ((fo) fb.a("signals", gu.f(), null)).unifiedIdServiceConfig;
    }

    private synchronized void i() {
        if (this.c) {
            return;
        }
        this.c = true;
        if (this.b == null) {
            this.b = new ia();
        }
        this.b.a();
    }

    static boolean g() {
        String strM = gu.m();
        ik ikVarB = im.b();
        String strE = ikVarB != null ? ikVarB.e() : null;
        return (strM == null || a(strM).locationEnabled) && (strE == null || ikVarB.a()) && (!(ikVarB != null && ikVarB.d()) || a(strE).locationEnabled);
    }

    public static boolean h() {
        String strM = gu.m();
        ik ikVarB = im.b();
        String strE = ikVarB != null ? ikVarB.e() : null;
        return (strM == null || a(strM).w.vwe) && (strE == null || ikVarB.b()) && (!(ikVarB != null && ikVarB.d()) || a(strE).w.vwe);
    }
}
