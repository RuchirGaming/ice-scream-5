package com.yandex.metrica.impl.ob;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.app.job.JobWorkItem;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Eh implements InterfaceC1629ky<JobScheduler> {
    final /* synthetic */ JobInfo a;
    final /* synthetic */ JobWorkItem b;
    final /* synthetic */ Fh c;

    Eh(Fh fh, JobInfo jobInfo, JobWorkItem jobWorkItem) {
        this.c = fh;
        this.a = jobInfo;
        this.b = jobWorkItem;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1629ky
    public void a(JobScheduler jobScheduler) {
        jobScheduler.enqueue(this.a, this.b);
    }
}
