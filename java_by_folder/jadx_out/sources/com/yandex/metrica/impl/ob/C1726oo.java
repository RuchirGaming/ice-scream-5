package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1726oo {
    private InterfaceC1673mo a;

    public C1726oo(InterfaceC1673mo interfaceC1673mo) {
        this.a = interfaceC1673mo;
    }

    public boolean a(Context context, String str) {
        if (!a().a(str)) {
            return false;
        }
        try {
            return context.checkCallingOrSelfPermission(str) == 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean b(Context context) {
        return f(context) || g(context);
    }

    public boolean c(Context context) {
        return a(context, "android.permission.BLUETOOTH_ADMIN");
    }

    public boolean d(Context context) {
        return a(context, "android.permission.BLUETOOTH");
    }

    public boolean e(Context context) {
        return a(context, "android.permission.CHANGE_WIFI_STATE");
    }

    public boolean f(Context context) {
        return a(context, "android.permission.ACCESS_COARSE_LOCATION");
    }

    public boolean g(Context context) {
        return a(context, "android.permission.ACCESS_FINE_LOCATION");
    }

    public boolean h(Context context) {
        return a(context, "android.permission.READ_PHONE_STATE");
    }

    public boolean i(Context context) {
        return a(context, "android.permission.ACCESS_WIFI_STATE");
    }

    public boolean a(Context context) {
        return d(context) && c(context);
    }

    public void a(InterfaceC1673mo interfaceC1673mo) {
        this.a = interfaceC1673mo;
    }

    public InterfaceC1673mo a() {
        return this.a;
    }
}
