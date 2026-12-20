package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.util.Collection;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class kk {
    public static <T> T[] a(T[] tArr) {
        return tArr == null ? (T[]) new Object[0] : tArr;
    }

    public static boolean a(Collection... collectionArr) {
        for (Collection collection : (Collection[]) a((Object[]) collectionArr)) {
            if (collection == null || collection.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public static boolean a(int i) {
        return Build.VERSION.SDK_INT >= i;
    }

    public static boolean a(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    public static synchronized void a(Context context, ht htVar) {
        SharedPreferences.Editor editorPutInt = context.getSharedPreferences("YadPreferenceFile", 0).edit().putString("SdkConfigurationLibraryVersion", htVar.m()).putBoolean("SdkConfigurationSensitiveModeDisabled", htVar.d()).putLong("SdkConfigurationExpiredDate", htVar.b()).putString("SdkConfigurationMraidUrl", htVar.f()).putBoolean("CustomClickHandlingEnabled", htVar.c()).putInt("AdIdsStorageSize", htVar.a());
        Boolean boolN = htVar.n();
        Boolean boolG = htVar.g();
        Boolean boolValueOf = Boolean.valueOf(htVar.h());
        Boolean boolValueOf2 = Boolean.valueOf(htVar.i());
        Boolean boolValueOf3 = Boolean.valueOf(htVar.j());
        Boolean boolValueOf4 = Boolean.valueOf(htVar.k());
        Boolean boolValueOf5 = Boolean.valueOf(htVar.l());
        Boolean boolE = htVar.e();
        Boolean boolValueOf6 = Boolean.valueOf(htVar.o());
        Boolean boolValueOf7 = Boolean.valueOf(htVar.p());
        Boolean boolValueOf8 = Boolean.valueOf(htVar.q());
        a(editorPutInt, "SdkConfigurationVisibilityErrorIndicatorEnabled", boolN);
        a(editorPutInt, "SdkConfigurationMediationSensitiveModeDisabled", boolG);
        a(editorPutInt, "SdkConfigurationMrcVisibilityTrackingEnabled", boolValueOf);
        a(editorPutInt, "SdkConfigurationCustomUserAgentEnabled", boolValueOf2);
        a(editorPutInt, "SdkConfigurationFusedLocationProviderDisabled", boolValueOf3);
        a(editorPutInt, "SdkConfigurationLockScreenEnabled", boolValueOf4);
        a(editorPutInt, "SdkConfigurationAutograbEnabled", boolValueOf5);
        a(editorPutInt, "SdkConfigurationUserConsent", boolE);
        a(editorPutInt, "SdkConfigurationLegacyVisibilityLogicEnabled", boolValueOf6);
        a(editorPutInt, "SdkConfigurationOverlappingVisibilityTrackingEnabled", boolValueOf7);
        a(editorPutInt, "SdkConfigurationOverlappingWindowTrackingEnabled", boolValueOf8);
        editorPutInt.apply();
    }

    public static synchronized ht b(Context context) {
        ht htVarA;
        SharedPreferences sharedPreferences = context.getSharedPreferences("YadPreferenceFile", 0);
        long j = sharedPreferences.getLong("SdkConfigurationExpiredDate", 0L);
        Boolean boolA = a(sharedPreferences, "SdkConfigurationVisibilityErrorIndicatorEnabled");
        htVarA = null;
        if (j != 0) {
            int i = sharedPreferences.getInt("AdIdsStorageSize", 0);
            Boolean boolA2 = a(sharedPreferences, "SdkConfigurationMediationSensitiveModeDisabled");
            boolean z = sharedPreferences.getBoolean("SdkConfigurationMrcVisibilityTrackingEnabled", false);
            boolean z2 = sharedPreferences.getBoolean("SdkConfigurationCustomUserAgentEnabled", false);
            boolean z3 = sharedPreferences.getBoolean("SdkConfigurationFusedLocationProviderDisabled", false);
            boolean z4 = sharedPreferences.getBoolean("SdkConfigurationLockScreenEnabled", false);
            boolean z5 = sharedPreferences.getBoolean("SdkConfigurationAutograbEnabled", false);
            Boolean boolA3 = a(sharedPreferences, "SdkConfigurationUserConsent");
            String string = sharedPreferences.getString("SdkConfigurationLibraryVersion", null);
            String string2 = sharedPreferences.getString("SdkConfigurationMraidUrl", null);
            boolean z6 = sharedPreferences.getBoolean("CustomClickHandlingEnabled", false);
            boolean z7 = sharedPreferences.getBoolean("SdkConfigurationSensitiveModeDisabled", false);
            boolean z8 = sharedPreferences.getBoolean("SdkConfigurationLegacyVisibilityLogicEnabled", false);
            boolean z9 = sharedPreferences.getBoolean("SdkConfigurationOverlappingVisibilityTrackingEnabled", false);
            htVarA = new ht.a().b(string).c(boolA3).a(j).a(i).b(boolA2).c(z).d(z2).e(z3).f(z4).g(z5).b(z7).a(string2).a(z6).a(boolA).h(z8).i(z9).j(sharedPreferences.getBoolean("SdkConfigurationOverlappingWindowTrackingEnabled", false)).a();
        }
        return htVarA;
    }

    private static void a(SharedPreferences.Editor editor, String str, Boolean bool) {
        if (bool != null) {
            editor.putBoolean(str, bool.booleanValue());
        } else {
            editor.remove(str);
        }
    }

    private static Boolean a(SharedPreferences sharedPreferences, String str) {
        if (sharedPreferences.contains(str)) {
            return Boolean.valueOf(sharedPreferences.getBoolean(str, false));
        }
        return null;
    }
}
