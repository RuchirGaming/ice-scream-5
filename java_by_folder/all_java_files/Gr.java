package com.yandex.metrica.impl.ob;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.location.Location;
import com.yandex.metrica.AppMetricaDeviceIDListener;
import com.yandex.metrica.C2022r;
import com.yandex.metrica.DeferredDeeplinkListener;
import com.yandex.metrica.DeferredDeeplinkParametersListener;
import com.yandex.metrica.IReporter;
import com.yandex.metrica.ReporterConfig;
import com.yandex.metrica.Revenue;
import com.yandex.metrica.YandexMetricaConfig;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import com.yandex.metrica.profile.UserProfile;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Gr extends C1909vq implements InterfaceC1935wq<IReporter, ReporterConfig> {
    private final Ir g;
    private final Hr h;

    public Gr(Gy gy) {
        this(new C1461er(), gy, new Ir(), new Hr());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C1419db h() {
        return d().d().d();
    }

    public void b(String str) {
        a().a();
        this.g.reportEvent(str);
        f().b(str);
        c().execute(new Cr(this, str));
    }

    public void c(Activity activity) {
        a().a();
        this.g.resumeSession();
        f().c(activity);
        c().execute(new RunnableC2014zr(this, activity));
    }

    public void d(String str) {
        a().a();
        this.g.c(str);
        c().execute(new RunnableC1622kr(this, str));
    }

    public void e(String str) {
        a().a();
        this.g.setUserProfileID(str);
        f().d(str);
        c().execute(new RunnableC1781qr(this, str));
    }

    public void g() {
        a().a();
        this.g.sendEventsBuffer();
        f().d();
        c().execute(new RunnableC1988yr(this));
    }

    private Gr(C1461er c1461er, Gy gy, Ir ir, Hr hr) {
        this(c1461er, gy, ir, hr, new C1883uq(c1461er), new C2022r(c1461er), Uq.a(), L.d().c());
    }

    public void a(Context context, YandexMetricaConfig yandexMetricaConfig) {
        this.g.a(context, yandexMetricaConfig);
        com.yandex.metrica.u uVarA = this.h.a(com.yandex.metrica.u.b(yandexMetricaConfig));
        f().a(context, uVarA);
        c().execute(new RunnableC1755pr(this, context, uVarA));
        d().c();
    }

    public void b(String str, String str2) {
        a().a();
        this.g.reportEvent(str, str2);
        f().c(str, str2);
        c().execute(new Dr(this, str, str2));
    }

    public void c(String str) {
        a().a();
        this.g.b(str);
        f().c(str);
        c().execute(new RunnableC1542hr(this, str));
    }

    Gr(C1461er c1461er, Gy gy, Ir ir, Hr hr, C1883uq c1883uq, C2022r c2022r, Uq uq, C1498ga c1498ga) {
        super(c1461er, gy, c1883uq, c2022r, uq, c1498ga);
        this.h = hr;
        this.g = ir;
    }

    public void a(Activity activity) {
        a().a();
        this.g.pauseSession();
        f().a(activity);
        c().execute(new Ar(this, activity));
    }

    public void b(Activity activity) {
        a().a();
        this.g.a(activity);
        f().b(activity);
        c().execute(new RunnableC1568ir(this, activity));
    }

    public void a(Application application) {
        a().a();
        this.g.a(application);
        f().a(application);
        c().execute(new Br(this, application));
    }

    public void b(Context context, boolean z) {
        this.g.b(context, z);
        f().b(context, z);
        c().execute(new RunnableC1729or(this, z));
    }

    public void a(String str, Map<String, Object> map) {
        a().a();
        this.g.reportEvent(str, map);
        f().a(str, map);
        c().execute(new Er(this, str, C1818sd.b(map)));
    }

    public void a(String str, Throwable th) {
        a().a();
        this.g.reportError(str, th);
        c().execute(new Fr(this, str, f().a(str, th)));
    }

    public void a(String str, String str2, Throwable th) {
        a().a();
        this.g.reportError(str, str2, th);
        c().execute(new RunnableC1488fr(this, str, str2, th));
    }

    public void a(Throwable th) {
        a().a();
        this.g.reportUnhandledException(th);
        f().a(th);
        c().execute(new RunnableC1515gr(this, th));
    }

    public void a(String str) {
        a().a();
        this.g.a(str);
        f().a(str);
        c().execute(new RunnableC1595jr(this, str));
    }

    public void a(Location location) {
        this.g.a(location);
        f().a(location);
        c().execute(new RunnableC1649lr(this, location));
    }

    public void a(boolean z) {
        this.g.a(z);
        f().a(z);
        c().execute(new RunnableC1676mr(this, z));
    }

    public void a(Context context, boolean z) {
        this.g.a(context, z);
        f().a(context, z);
        c().execute(new RunnableC1703nr(this, z));
    }

    public void a(UserProfile userProfile) {
        a().a();
        this.g.reportUserProfile(userProfile);
        f().a(userProfile);
        c().execute(new RunnableC1806rr(this, userProfile));
    }

    public void a(Revenue revenue) {
        a().a();
        this.g.reportRevenue(revenue);
        f().a(revenue);
        c().execute(new RunnableC1832sr(this, revenue));
    }

    public void a(ECommerceEvent eCommerceEvent) {
        a().a();
        this.g.reportECommerce(eCommerceEvent);
        f().a(eCommerceEvent);
        c().execute(new RunnableC1858tr(this, eCommerceEvent));
    }

    public void a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        a().a();
        this.g.a(deferredDeeplinkParametersListener);
        f().a(deferredDeeplinkParametersListener);
        c().execute(new RunnableC1884ur(this, deferredDeeplinkParametersListener));
    }

    public void a(DeferredDeeplinkListener deferredDeeplinkListener) {
        a().a();
        this.g.a(deferredDeeplinkListener);
        f().a(deferredDeeplinkListener);
        c().execute(new RunnableC1910vr(this, deferredDeeplinkListener));
    }

    public void a(AppMetricaDeviceIDListener appMetricaDeviceIDListener) {
        a().a();
        this.g.a(appMetricaDeviceIDListener);
        f().a(appMetricaDeviceIDListener);
        c().execute(new RunnableC1936wr(this, appMetricaDeviceIDListener));
    }

    public IReporter a(Context context, String str) {
        this.g.a(context, str);
        return e().a(context, str);
    }

    public void a(Context context, ReporterConfig reporterConfig) {
        this.g.a(context, reporterConfig);
        com.yandex.metrica.o oVarA = com.yandex.metrica.o.a(reporterConfig);
        f().a(context, oVarA);
        e().a(context, oVarA);
    }

    public void a(String str, String str2) {
        this.g.c(str, str2);
        f().a(str, str2);
        c().execute(new RunnableC1962xr(this, str, str2));
    }
}
