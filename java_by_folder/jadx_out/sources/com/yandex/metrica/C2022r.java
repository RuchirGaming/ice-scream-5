package com.yandex.metrica;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.location.Location;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import com.yandex.metrica.impl.ob.C1345ai;
import com.yandex.metrica.impl.ob.C1461er;
import com.yandex.metrica.impl.ob.C1559ii;
import com.yandex.metrica.impl.ob.C1746pi;
import com.yandex.metrica.profile.UserProfile;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C2022r {
    private final C1461er a;

    public C2022r(C1461er c1461er) {
        this.a = c1461er;
    }

    public Throwable a(String str, Throwable th) {
        if (th != null) {
            return th;
        }
        C1345ai c1345ai = new C1345ai();
        c1345ai.fillInStackTrace();
        return c1345ai;
    }

    public void a() {
    }

    public void a(Activity activity) {
    }

    public void a(Application application) {
    }

    public void a(Context context, o oVar) {
    }

    public void a(Context context, boolean z) {
    }

    public void a(Location location) {
    }

    public void a(AppMetricaDeviceIDListener appMetricaDeviceIDListener) {
    }

    public void a(DeferredDeeplinkListener deferredDeeplinkListener) {
    }

    public void a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
    }

    public void a(ReporterConfig reporterConfig) {
    }

    public void a(Revenue revenue) {
    }

    public void a(ECommerceEvent eCommerceEvent) {
    }

    public void a(C1559ii c1559ii) {
    }

    public void a(C1746pi c1746pi) {
    }

    public void a(UserProfile userProfile) {
    }

    public void a(String str) {
    }

    public void a(String str, String str2) {
    }

    public void a(String str, Map<String, Object> map) {
    }

    public void a(Throwable th) {
    }

    public void a(boolean z) {
    }

    public void b() {
    }

    public void b(Activity activity) {
    }

    public void b(Context context, boolean z) {
    }

    public void b(String str) {
    }

    public void b(String str, String str2) {
    }

    public void b(boolean z) {
    }

    public void c() {
    }

    public void c(Activity activity) {
    }

    public void c(String str) {
    }

    public void c(String str, String str2) {
    }

    public void d() {
    }

    public void d(String str) {
    }

    public void d(String str, String str2) {
    }

    public void a(Context context, YandexMetricaConfig yandexMetricaConfig) {
        this.a.a(context).a(u.b(yandexMetricaConfig));
    }
}
