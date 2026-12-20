package com.yandex.metrica.impl.ob;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Bh implements InterfaceC1629ky<JobScheduler> {
    final /* synthetic */ JobInfo.Builder a;
    final /* synthetic */ Fh b;

    Bh(Fh fh, JobInfo.Builder builder) {
        this.b = fh;
        this.a = builder;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1629ky
    public void a(JobScheduler jobScheduler) throws Throwable {
        jobScheduler.schedule(this.a.build());
    }
}
