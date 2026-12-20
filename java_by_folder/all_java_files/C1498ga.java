package com.yandex.metrica.impl.ob;

import android.location.Location;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ga, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1498ga implements InterfaceC1499gb {
    private Location a;
    private Boolean b;
    private Boolean c;
    private Boolean d;
    private Map<String, String> e = new LinkedHashMap();
    private Map<String, String> f = new LinkedHashMap();
    private boolean g;
    private boolean h;
    private Rc i;

    private static boolean a(Object obj) {
        return obj == null;
    }

    private void e() {
        this.a = null;
        this.b = null;
        this.d = null;
        this.e.clear();
        this.f.clear();
        this.g = false;
    }

    private void f() {
        Rc rc = this.i;
        if (rc != null) {
            rc.a(this.b, this.d, this.c);
        }
    }

    public Location a() {
        return this.a;
    }

    public Boolean b() {
        return this.b;
    }

    public Boolean c() {
        return this.d;
    }

    public boolean d() {
        return this.g;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1499gb
    public void setStatisticsSending(boolean z) {
        this.d = Boolean.valueOf(z);
        f();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1499gb
    public void a(boolean z) {
        this.b = Boolean.valueOf(z);
        f();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1499gb
    public void b(boolean z) {
        this.c = Boolean.valueOf(z);
        f();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1499gb
    public void c(String str, String str2) {
        this.f.put(str, str2);
    }

    private com.yandex.metrica.u.a b(com.yandex.metrica.u uVar) {
        com.yandex.metrica.u.a aVarA = com.yandex.metrica.u.a(uVar.apiKey);
        aVarA.a(uVar.b, uVar.i);
        aVarA.b(uVar.a);
        aVarA.a(uVar.preloadInfo);
        aVarA.a(uVar.location);
        aVarA.a(uVar.l);
        a(aVarA, uVar);
        a(this.e, aVarA);
        a(uVar.h, aVarA);
        b(this.f, aVarA);
        b(uVar.errorEnvironment, aVarA);
        return aVarA;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1499gb
    public void a(Location location) {
        this.a = location;
    }

    public com.yandex.metrica.u a(com.yandex.metrica.u uVar) {
        if (this.h) {
            return uVar;
        }
        com.yandex.metrica.u.a aVarB = b(uVar);
        a(uVar, aVarB);
        this.h = true;
        e();
        return aVarB.a();
    }

    private void a(com.yandex.metrica.u.a aVar, com.yandex.metrica.u uVar) {
        if (C1818sd.a((Object) uVar.d)) {
            aVar.a(uVar.d);
        }
        if (C1818sd.a((Object) uVar.appVersion)) {
            aVar.a(uVar.appVersion);
        }
        if (C1818sd.a(uVar.f)) {
            aVar.b(uVar.f.intValue());
        }
        if (C1818sd.a(uVar.e)) {
            aVar.a(uVar.e.intValue());
        }
        if (C1818sd.a(uVar.g)) {
            aVar.c(uVar.g.intValue());
        }
        if (C1818sd.a(uVar.logs) && uVar.logs.booleanValue()) {
            aVar.b();
        }
        if (C1818sd.a(uVar.sessionTimeout)) {
            aVar.e(uVar.sessionTimeout.intValue());
        }
        if (C1818sd.a(uVar.crashReporting)) {
            aVar.c(uVar.crashReporting.booleanValue());
        }
        if (C1818sd.a(uVar.nativeCrashReporting)) {
            aVar.f(uVar.nativeCrashReporting.booleanValue());
        }
        if (C1818sd.a(uVar.locationTracking)) {
            aVar.e(uVar.locationTracking.booleanValue());
        }
        if (C1818sd.a(uVar.installedAppCollecting)) {
            aVar.d(uVar.installedAppCollecting.booleanValue());
        }
        if (C1818sd.a((Object) uVar.c)) {
            aVar.c(uVar.c);
        }
        if (C1818sd.a(uVar.firstActivationAsUpdate)) {
            aVar.a(uVar.firstActivationAsUpdate.booleanValue());
        }
        if (C1818sd.a(uVar.statisticsSending)) {
            aVar.h(uVar.statisticsSending.booleanValue());
        }
        if (C1818sd.a(uVar.k)) {
            aVar.b(uVar.k.booleanValue());
        }
        if (C1818sd.a(uVar.maxReportsInDatabaseCount)) {
            aVar.d(uVar.maxReportsInDatabaseCount.intValue());
        }
        if (C1818sd.a(uVar.m)) {
            aVar.a(uVar.m);
        }
    }

    private void b(Map<String, String> map, com.yandex.metrica.u.a aVar) {
        if (C1818sd.c(map)) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            aVar.b(entry.getKey(), entry.getValue());
        }
    }

    private void a(Map<String, String> map, com.yandex.metrica.u.a aVar) {
        if (C1818sd.c(map)) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            aVar.a(entry.getKey(), entry.getValue());
        }
    }

    private void a(com.yandex.metrica.u uVar, com.yandex.metrica.u.a aVar) {
        Boolean boolB = b();
        if (a(uVar.locationTracking) && C1818sd.a(boolB)) {
            aVar.e(boolB.booleanValue());
        }
        Location locationA = a();
        if (a((Object) uVar.location) && C1818sd.a(locationA)) {
            aVar.a(locationA);
        }
        Boolean boolC = c();
        if (a(uVar.statisticsSending) && C1818sd.a(boolC)) {
            aVar.h(boolC.booleanValue());
        }
    }

    public void a(Rc rc) {
        this.i = rc;
    }
}
