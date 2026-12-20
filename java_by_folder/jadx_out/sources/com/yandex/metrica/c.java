package com.yandex.metrica;

import android.app.job.JobParameters;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class c implements Runnable {
    final /* synthetic */ JobParameters a;
    final /* synthetic */ ConfigurationJobService b;

    c(ConfigurationJobService configurationJobService, JobParameters jobParameters) {
        this.b = configurationJobService;
        this.a = jobParameters;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.a(this.a);
    }
}
