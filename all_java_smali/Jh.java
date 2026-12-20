package com.yandex.metrica.impl.ob;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.yandex.metrica.ConfigurationService;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Jh implements Lh, Gh {
    private final Context a;
    private final AlarmManager b;
    private InterfaceC1468ey c;

    public Jh(Context context) {
        this(context, (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM), new C1441dy());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PendingIntent b(Context context) {
        return PendingIntent.getService(context, 7695435, a(context), 134217728);
    }

    Jh(Context context, AlarmManager alarmManager, InterfaceC1468ey interfaceC1468ey) {
        this.a = context;
        this.b = alarmManager;
        this.c = interfaceC1468ey;
    }

    @Override // com.yandex.metrica.impl.ob.Lh
    public void a(long j, boolean z) {
        C1818sd.a(new Hh(this, j), this.b, "scheduling wakeup in [ConfigurationServiceController]", "AlarmManager");
    }

    @Override // com.yandex.metrica.impl.ob.Lh
    public void a() {
        C1818sd.a(new Ih(this), this.b, "cancelling scheduled wakeup in [ConfigurationServiceController]", "AlarmManager");
    }

    @Override // com.yandex.metrica.impl.ob.Gh
    public void a(Bundle bundle) {
        try {
            this.a.startService(new Intent().setComponent(new ComponentName(this.a.getPackageName(), ConfigurationService.class.getName())).setAction("com.yandex.metrica.configuration.ACTION_INIT").putExtras(bundle));
        } catch (Throwable unused) {
        }
    }

    private Intent a(Context context) {
        return new Intent(context, (Class<?>) ConfigurationService.class).setAction("com.yandex.metrica.configuration.ACTION_SCHEDULED_START");
    }
}
