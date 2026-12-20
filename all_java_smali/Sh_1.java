package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Sh {
    private Context a;
    private ServiceConnection b;
    private final C1657lz c;

    public Sh(Context context) {
        this(context, new Rh(), new C1657lz());
    }

    private void b(Intent intent) {
        intent.addFlags(32);
    }

    public void a(String str) {
        Intent intentA;
        if (TextUtils.isEmpty(str) || (intentA = a(this.a, str)) == null) {
            return;
        }
        this.a.bindService(intentA, this.b, 1);
    }

    Sh(Context context, ServiceConnection serviceConnection, C1657lz c1657lz) {
        this.a = context;
        this.b = serviceConnection;
        this.c = c1657lz;
    }

    public void a() {
        this.a.unbindService(this.b);
    }

    private Intent a(Context context, String str) {
        try {
            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(a(context).setPackage(str), 0);
            if (resolveInfoResolveService != null) {
                return new Intent().setClassName(resolveInfoResolveService.serviceInfo.packageName, resolveInfoResolveService.serviceInfo.name).setAction("com.yandex.metrica.ACTION_C_BG_L");
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private Intent a(Context context) {
        Intent intent = new Intent("com.yandex.metrica.IMetricaService", Uri.parse("metrica://" + context.getPackageName()));
        a(intent);
        return intent;
    }

    private void a(Intent intent) {
        if (Build.VERSION.SDK_INT >= 12) {
            b(intent);
        }
    }
}
