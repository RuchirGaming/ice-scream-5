package com.vungle.warren.analytics;

import com.google.gson.JsonObject;
import com.vungle.warren.tasks.AnalyticsJob;
import com.vungle.warren.tasks.JobRunner;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class JobDelegateAnalytics implements AdAnalytics {
    private final JobRunner jobRunner;

    public JobDelegateAnalytics(JobRunner jobRunner) {
        this.jobRunner = jobRunner;
    }

    @Override // com.vungle.warren.analytics.AdAnalytics
    public String[] ping(String[] strArr) {
        this.jobRunner.execute(AnalyticsJob.makeJob(1, null, strArr));
        return new String[0];
    }

    @Override // com.vungle.warren.analytics.AdAnalytics
    public void ri(JsonObject jsonObject) {
        this.jobRunner.execute(AnalyticsJob.makeJob(0, jsonObject.toString(), null));
    }
}
