package com.yandex.metrica.impl.ob;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import com.yandex.metrica.MetricaService;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Rx {
    private static final C1657lz a = new C1657lz();

    public static final class a implements Runnable {
        final Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            Rx.a(this.a);
        }
    }

    public static void a(Context context, ComponentName componentName) {
        a.a(context, componentName, 1, 1);
    }

    public static void b(Context context) {
        try {
            PackageInfo packageInfoB = a.b(context, context.getPackageName(), 516);
            if (packageInfoB.services != null) {
                for (ServiceInfo serviceInfo : packageInfoB.services) {
                    if (MetricaService.class.getName().equals(serviceInfo.name) && !serviceInfo.enabled) {
                        a(context, new ComponentName(context, (Class<?>) MetricaService.class));
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context) {
        b(context);
    }
}
