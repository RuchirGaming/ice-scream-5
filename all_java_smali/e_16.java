package com.yandex.metrica;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import com.yandex.metrica.impl.ob.Vh;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class e implements Vh {
    final /* synthetic */ JobParameters a;
    final /* synthetic */ JobWorkItem b;
    final /* synthetic */ ConfigurationJobService c;

    e(ConfigurationJobService configurationJobService, JobParameters jobParameters, JobWorkItem jobWorkItem) {
        this.c = configurationJobService;
        this.a = jobParameters;
        this.b = jobWorkItem;
    }

    @Override // com.yandex.metrica.impl.ob.Vh
    public void a() {
        try {
            this.a.completeWork(this.b);
            this.c.b(this.a);
        } catch (Throwable unused) {
        }
    }
}
