package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.metrica.IReporter;
import com.yandex.metrica.ReporterConfig;
import com.yandex.metrica.YandexMetrica;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ka {
    private static final Object a = new Object();
    private static volatile ka b;
    private final IReporter c;
    private final kb d;
    private final jz e;

    private ka(IReporter iReporter, kb kbVar, jz jzVar) {
        this.c = iReporter;
        this.d = kbVar;
        this.e = jzVar;
        kbVar.a(iReporter);
    }

    public static ka a(Context context) {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    Context applicationContext = context.getApplicationContext();
                    String str = kk.a(applicationContext) ? "322a737a-a0ca-44e0-bc85-649b1c7c1db6" : "478cb909-6ad1-4e12-84cc-b3629a789f93";
                    kb kbVar = new kb(ap.a());
                    b = new ka(a(applicationContext, str, kbVar), kbVar, new jz());
                }
            }
        }
        return b;
    }

    private static IReporter a(Context context, String str, kb kbVar) {
        try {
            YandexMetrica.activateReporter(context, ReporterConfig.newConfigBuilder(str).withStatisticsSending(kbVar.a(context)).build());
            return YandexMetrica.getReporter(context, str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void a(kc kcVar) {
        if (!hs.a().b() || this.c == null) {
            return;
        }
        String strB = kcVar.b();
        Map<String, Object> mapA = kcVar.a();
        try {
            HashMap map = new HashMap();
            for (Map.Entry<String, Object> entry : mapA.entrySet()) {
                map.put(entry.getKey(), Arrays.deepToString(new Object[]{entry.getValue()}));
            }
            this.c.reportEvent(strB, mapA);
        } catch (Throwable unused) {
        }
    }
}
