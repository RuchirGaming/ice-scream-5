package com.yandex.metrica.impl.ob;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.yandex.metrica.ConfigurationJobService;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Fh implements Lh, Gh {
    private final Context a;
    private final JobScheduler b;

    public Fh(Context context) {
        this(context, (JobScheduler) context.getSystemService("jobscheduler"));
    }

    @Override // com.yandex.metrica.impl.ob.Lh
    public void a(long j, boolean z) {
        JobInfo.Builder minimumLatency = new JobInfo.Builder(1512302345, new ComponentName(this.a.getPackageName(), ConfigurationJobService.class.getName())).setMinimumLatency(j);
        if (z) {
            minimumLatency.setOverrideDeadline(j);
        }
        C1818sd.a(new Bh(this, minimumLatency), this.b, "scheduling wakeup in [ConfigurationJobServiceController]", "JobScheduler");
    }

    public void b(Bundle bundle) {
        Intent intent = new Intent("com.yandex.metrica.configuration.service.PLC");
        if (bundle == null) {
            bundle = new Bundle();
        }
        C1818sd.a(new Eh(this, new JobInfo.Builder(1512302347, new ComponentName(this.a.getPackageName(), ConfigurationJobService.class.getName())).setOverrideDeadline(10L).build(), new JobWorkItem(intent.putExtras(bundle))), this.b, "ble callback", "JobScheduler");
    }

    Fh(Context context, JobScheduler jobScheduler) {
        this.a = context;
        this.b = jobScheduler;
    }

    @Override // com.yandex.metrica.impl.ob.Lh
    public void a() {
        C1818sd.a(new Ch(this), this.b, "cancelling scheduled wakeup in [ConfigurationJobServiceController]", "JobScheduler");
    }

    @Override // com.yandex.metrica.impl.ob.Gh
    public void a(Bundle bundle) {
        C1818sd.a(new Dh(this, new JobInfo.Builder(1512302346, new ComponentName(this.a.getPackageName(), ConfigurationJobService.class.getName())).setTransientExtras(bundle).setOverrideDeadline(10L).build()), this.b, "launching [ConfigurationJobServiceController] command", "JobScheduler");
    }
}
