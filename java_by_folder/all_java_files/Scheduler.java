package com.google.android.exoplayer2.scheduler;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public interface Scheduler {
    boolean cancel();

    Requirements getSupportedRequirements(Requirements requirements);

    boolean schedule(Requirements requirements, String str, String str2);
}
