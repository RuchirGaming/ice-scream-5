package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.ResultReceiver;
import com.yandex.metrica.CounterConfiguration;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1367bd {
    private final String a;
    private final Context b;
    private final CounterConfiguration.a c;
    private final C1421dd d;

    public C1367bd(String str, Context context, CounterConfiguration.a aVar, C1421dd c1421dd) {
        this.a = str;
        this.b = context;
        int i = C1340ad.a[aVar.ordinal()];
        if (i == 1) {
            this.c = CounterConfiguration.a.SELF_DIAGNOSTIC_MAIN;
        } else if (i != 2) {
            this.c = null;
        } else {
            this.c = CounterConfiguration.a.SELF_DIAGNOSTIC_MANUAL;
        }
        this.d = c1421dd;
    }

    public void a(W w) {
        if (this.c != null) {
            try {
                CounterConfiguration counterConfiguration = new CounterConfiguration(this.a);
                counterConfiguration.a(this.c);
                this.d.a(w.c(new Ic(new Ee(this.b, (ResultReceiver) null), counterConfiguration).c()));
            } catch (Throwable unused) {
            }
        }
    }
}
