package com.yandex.metrica;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.location.Location;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import com.yandex.metrica.impl.ob.Gr;
import com.yandex.metrica.impl.ob.L;
import com.yandex.metrica.profile.UserProfile;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class YandexMetrica {
    private static final Gr a = new Gr(L.d().a());

    private YandexMetrica() {
    }

    public static void activate(Context context, YandexMetricaConfig yandexMetricaConfig) {
        a.a(context, yandexMetricaConfig);
    }

    public static void activateReporter(Context context, ReporterConfig reporterConfig) {
        a.a(context, reporterConfig);
    }

    public static void enableActivityAutoTracking(Application application) {
        a.a(application);
    }

    public static int getLibraryApiLevel() {
        return 94;
    }

    public static String getLibraryVersion() {
        return "3.18.0";
    }

    public static IReporter getReporter(Context context, String str) {
        return a.a(context, str);
    }

    public static void pauseSession(Activity activity) {
        a.a(activity);
    }

    public static void putErrorEnvironmentValue(String str, String str2) {
        a.a(str, str2);
    }

    @Deprecated
    public static void registerReferrerBroadcastReceivers(BroadcastReceiver... broadcastReceiverArr) {
        MetricaEventHandler.a(broadcastReceiverArr);
    }

    public static void reportAppOpen(Activity activity) {
        a.b(activity);
    }

    public static void reportECommerce(ECommerceEvent eCommerceEvent) {
        a.a(eCommerceEvent);
    }

    public static void reportError(String str, Throwable th) {
        a.a(str, th);
    }

    public static void reportEvent(String str) {
        a.b(str);
    }

    public static void reportNativeCrash(String str) {
        a.c(str);
    }

    public static void reportReferralUrl(String str) {
        a.d(str);
    }

    public static void reportRevenue(Revenue revenue) {
        a.a(revenue);
    }

    public static void reportUnhandledException(Throwable th) {
        a.a(th);
    }

    public static void reportUserProfile(UserProfile userProfile) {
        a.a(userProfile);
    }

    public static void requestAppMetricaDeviceID(AppMetricaDeviceIDListener appMetricaDeviceIDListener) {
        a.a(appMetricaDeviceIDListener);
    }

    public static void requestDeferredDeeplink(DeferredDeeplinkListener deferredDeeplinkListener) {
        a.a(deferredDeeplinkListener);
    }

    public static void requestDeferredDeeplinkParameters(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        a.a(deferredDeeplinkParametersListener);
    }

    public static void resumeSession(Activity activity) {
        a.c(activity);
    }

    public static void sendEventsBuffer() {
        a.g();
    }

    public static void setLocation(Location location) {
        a.a(location);
    }

    public static void setLocationTracking(boolean z) {
        a.a(z);
    }

    public static void setStatisticsSending(Context context, boolean z) {
        a.b(context, z);
    }

    public static void setUserProfileID(String str) {
        a.e(str);
    }

    public static void reportAppOpen(String str) {
        a.a(str);
    }

    public static void reportError(String str, String str2) {
        a.a(str, str2, null);
    }

    public static void reportEvent(String str, String str2) {
        a.b(str, str2);
    }

    public static void setLocationTracking(Context context, boolean z) {
        a.a(context, z);
    }

    public static void reportError(String str, String str2, Throwable th) {
        a.a(str, str2, th);
    }

    public static void reportEvent(String str, Map<String, Object> map) {
        a.a(str, map);
    }
}
