package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import com.yandex.metrica.IIdentifierCallback;
import com.yandex.metrica.YandexMetricaConfig;
import com.yandex.metrica.impl.interact.CellularNetworkInfo;
import com.yandex.metrica.impl.interact.DeviceInfo;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1434dr {
    private final C1461er a;
    private final Gy b;
    private final C1883uq c;
    private final Iz<Context> d;
    private final Iz<String> e;
    private final a f;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dr$a */
    @Deprecated
    static class a {
        a() {
        }

        public Rm a(Context context, LocationManager locationManager) {
            return new Rm(context, locationManager, new C1726oo(new C1592jo()));
        }
    }

    public C1434dr(Gy gy) {
        this(gy, new C1461er());
    }

    public void a(Context context, Object obj) {
    }

    public void b(Context context, Object obj) {
    }

    public boolean b() {
        return this.a.a();
    }

    public Future<String> c() {
        return this.b.submit(new Xq(this));
    }

    public Future<Boolean> d() {
        return this.b.submit(new Yq(this));
    }

    public void e() {
        this.c.a();
        this.b.execute(new _q(this));
    }

    public String f(Context context) {
        this.d.a(context);
        return context.getPackageName();
    }

    public String g(Context context) {
        this.d.a(context);
        return this.a.a(context).e();
    }

    public C1434dr(Gy gy, C1461er c1461er) {
        this(gy, c1461er, new C1883uq(c1461er), new Ez(new Dz("Context")), new Ez(new Dz("Event name")), new a());
    }

    @Deprecated
    public void a(IIdentifierCallback iIdentifierCallback, List<String> list) {
        this.b.execute(new Vq(this, iIdentifierCallback, list));
    }

    public String b(Context context) {
        this.d.a(context);
        return new CellularNetworkInfo(context).getCelluralInfo();
    }

    public String c(Context context) {
        this.d.a(context);
        return this.a.a(context).c();
    }

    public DeviceInfo d(Context context) {
        this.d.a(context);
        return DeviceInfo.getInstance(context);
    }

    public C1434dr(Gy gy, C1461er c1461er, C1883uq c1883uq, Iz<Context> iz, Iz<String> iz2, a aVar) {
        this.a = c1461er;
        this.b = gy;
        this.c = c1883uq;
        this.d = iz;
        this.e = iz2;
        this.f = aVar;
    }

    public void a(Context context, IIdentifierCallback iIdentifierCallback, List<String> list) {
        this.d.a(context);
        this.b.execute(new Wq(this, context, iIdentifierCallback, list));
    }

    @Deprecated
    public Location e(Context context) {
        LocationManager locationManager;
        this.d.a(context);
        try {
            locationManager = (LocationManager) context.getSystemService("location");
        } catch (Throwable unused) {
            locationManager = null;
        }
        return this.f.a(context, locationManager).a();
    }

    public Integer a(Context context) {
        this.d.a(context);
        return C1843tc.a(context);
    }

    @Deprecated
    public String a() {
        if (this.a.d() != null) {
            return this.a.d().e();
        }
        return null;
    }

    public void a(int i, String str, String str2, Map<String, String> map) {
        this.c.a();
        this.e.a(str);
        this.b.execute(new Zq(this, i, str, str2, map));
    }

    public String a(String str) {
        return _c.c(str);
    }

    public String a(int i) {
        return C1973yc.a(i);
    }

    public YandexMetricaConfig a(YandexMetricaConfig yandexMetricaConfig, String str) {
        return com.yandex.metrica.u.a(yandexMetricaConfig).a(Collections.singletonList(str)).a();
    }

    public YandexMetricaConfig a(YandexMetricaConfig yandexMetricaConfig, List<String> list) {
        return com.yandex.metrica.u.a(yandexMetricaConfig).a(list).a();
    }

    public void a(Context context, boolean z) {
        this.d.a(context);
        this.b.execute(new C1354ar(this, z));
    }

    public void a(com.yandex.metrica.p.Ucc ucc, boolean z) {
        if (!this.a.b()) {
            ucc.onError("Main API key is not activated");
        } else {
            this.b.execute(new C1408cr(this, ucc, z));
        }
    }
}
