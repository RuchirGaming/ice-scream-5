package com.yandex.metrica;

import android.content.Context;
import android.location.Location;
import com.yandex.metrica.impl.interact.DeviceInfo;
import com.yandex.metrica.impl.ob.Fd;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class p {
    private static final List<String> a = Arrays.asList("yandex_mobile_metrica_uuid", "yandex_mobile_metrica_device_id", "appmetrica_device_id_hash", "yandex_mobile_metrica_get_ad_url", "yandex_mobile_metrica_report_ad_url");

    public interface Ucc {
        void onError(String str);

        void onResult(JSONObject jSONObject);
    }

    @Deprecated
    public static void a(IIdentifierCallback iIdentifierCallback) {
        a(iIdentifierCallback, a);
    }

    @Deprecated
    public static YandexMetricaConfig cpcwh(YandexMetricaConfig yandexMetricaConfig, String str) {
        return Fd.a(yandexMetricaConfig, str);
    }

    @Deprecated
    public static Integer gbc(Context context) {
        return Fd.a(context.getApplicationContext());
    }

    public static String gcni(Context context) {
        return Fd.b(context);
    }

    public static DeviceInfo gdi(Context context) {
        return Fd.d(context);
    }

    public static String gdid(Context context) {
        return Fd.c(context);
    }

    @Deprecated
    public static Location glkl(Context context) {
        return Fd.e(context);
    }

    public static String gmsvn(int i) {
        return Fd.a(i);
    }

    public static void guc(Ucc ucc, boolean z) {
        Fd.a(ucc, z);
    }

    @Deprecated
    public static String guid() {
        return Fd.a();
    }

    public static boolean iifa() {
        return Fd.b();
    }

    public static String mpn(Context context) {
        return Fd.f(context);
    }

    public static String pgai() {
        try {
            return Fd.c().get();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Boolean plat() {
        try {
            return Fd.d().get();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void rce(int i, String str, String str2, Map<String, String> map) {
        Fd.a(i, str, str2, map);
    }

    @Deprecated
    public static void rolu(Context context, Object obj) {
        Fd.a(context, obj);
    }

    public static void seb() {
        Fd.e();
    }

    public static void slte(Context context, boolean z) {
        Fd.a(context, z);
    }

    public static String u(String str) {
        return Fd.a(str);
    }

    @Deprecated
    public static void urolu(Context context, Object obj) {
        Fd.b(context, obj);
    }

    @Deprecated
    public static void a(IIdentifierCallback iIdentifierCallback, List<String> list) {
        Fd.a(iIdentifierCallback, new ArrayList(list));
    }

    public static String guid(Context context) {
        return Fd.g(context);
    }

    public static void a(Context context, IIdentifierCallback iIdentifierCallback, List<String> list) {
        Fd.a(context, iIdentifierCallback, new ArrayList(list));
    }

    public static void a(Context context, IIdentifierCallback iIdentifierCallback, String... strArr) {
        a(context, iIdentifierCallback, (List<String>) Arrays.asList(strArr));
    }

    public static void a(Context context, IIdentifierCallback iIdentifierCallback) {
        a(context, iIdentifierCallback, a);
    }
}
