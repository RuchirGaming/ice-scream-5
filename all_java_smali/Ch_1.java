package com.yandex.metrica.impl.ob;

import android.app.job.JobScheduler;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Ch implements InterfaceC1629ky<JobScheduler> {
    final /* synthetic */ Fh a;

    Ch(Fh fh) {
        this.a = fh;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1629ky
    public void a(JobScheduler jobScheduler) {
        jobScheduler.cancel(1512302345);
    }
}
