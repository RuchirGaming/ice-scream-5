package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.location.Location;
import com.yandex.metrica.IIdentifierCallback;
import com.yandex.metrica.YandexMetricaConfig;
import com.yandex.metrica.impl.interact.DeviceInfo;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Fd {
    static C1434dr a = new C1434dr(L.d().a());

    @Deprecated
    public static void a(IIdentifierCallback iIdentifierCallback, List<String> list) {
        a.a(iIdentifierCallback, list);
    }

    public static boolean b() {
        return a.b();
    }

    public static Future<String> c() {
        return a.c();
    }

    public static DeviceInfo d(Context context) {
        return a.d(context);
    }

    public static void e() {
        a.e();
    }

    public static String f(Context context) {
        return a.f(context);
    }

    public static String g(Context context) {
        return a.g(context);
    }

    public static void a(Context context, IIdentifierCallback iIdentifierCallback, List<String> list) {
        a.a(context, iIdentifierCallback, list);
    }

    public static String b(Context context) {
        return a.b(context);
    }

    public static String c(Context context) {
        return a.c(context);
    }

    public static Future<Boolean> d() {
        return a.d();
    }

    public static Location e(Context context) {
        return a.e(context);
    }

    public static Integer a(Context context) {
        return a.a(context);
    }

    public static void b(Context context, Object obj) {
        a.b(context, obj);
    }

    @Deprecated
    public static String a() {
        return a.a();
    }

    public static void a(int i, String str, String str2, Map<String, String> map) {
        a.a(i, str, str2, map);
    }

    public static String a(String str) {
        return a.a(str);
    }

    public static String a(int i) {
        return a.a(i);
    }

    public static YandexMetricaConfig a(YandexMetricaConfig yandexMetricaConfig, String str) {
        return a.a(yandexMetricaConfig, str);
    }

    public static YandexMetricaConfig a(YandexMetricaConfig yandexMetricaConfig, List<String> list) {
        return a.a(yandexMetricaConfig, list);
    }

    public static void a(Context context, Object obj) {
        a.a(context, obj);
    }

    public static void a(Context context, boolean z) {
        a.a(context, z);
    }

    public static void a(com.yandex.metrica.p.Ucc ucc, boolean z) {
        a.a(ucc, z);
    }
}
