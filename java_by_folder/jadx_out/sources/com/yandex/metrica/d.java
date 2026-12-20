package com.yandex.metrica;

import android.app.job.JobParameters;
import com.yandex.metrica.impl.ob.Vh;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class d implements Vh {
    final /* synthetic */ JobParameters a;
    final /* synthetic */ ConfigurationJobService b;

    d(ConfigurationJobService configurationJobService, JobParameters jobParameters) {
        this.b = configurationJobService;
        this.a = jobParameters;
    }

    @Override // com.yandex.metrica.impl.ob.Vh
    public void a() {
        try {
            this.b.jobFinished(this.a, false);
        } catch (Throwable unused) {
        }
    }
}
