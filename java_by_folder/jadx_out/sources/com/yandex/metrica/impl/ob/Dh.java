package com.yandex.metrica.impl.ob;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Dh implements InterfaceC1629ky<JobScheduler> {
    final /* synthetic */ JobInfo a;
    final /* synthetic */ Fh b;

    Dh(Fh fh, JobInfo jobInfo) {
        this.b = fh;
        this.a = jobInfo;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1629ky
    public void a(JobScheduler jobScheduler) throws Throwable {
        jobScheduler.schedule(this.a);
    }
}
