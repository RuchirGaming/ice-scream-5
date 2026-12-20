package com.vungle.warren.tasks;

import android.os.Bundle;
import com.vungle.warren.log.LogManager;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class SendLogsJob implements Job {
    static final String TAG = SendLogsJob.class.getSimpleName();
    private LogManager logManager;

    public SendLogsJob(LogManager logManager) {
        this.logManager = logManager;
    }

    public static JobInfo makeJobInfo() {
        return new JobInfo(TAG).setPriority(2);
    }

    @Override // com.vungle.warren.tasks.Job
    public int onRunJob(Bundle bundle, JobRunner jobRunner) throws Throwable {
        this.logManager.sendSdkLogs();
        return 0;
    }
}
