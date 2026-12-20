package com.vungle.warren.utility;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface Executors {
    ExecutorService getApiExecutor();

    ExecutorService getBackgroundExecutor();

    ExecutorService getIOExecutor();

    ExecutorService getJobExecutor();

    ExecutorService getLoggerExecutor();

    ExecutorService getUIExecutor();
}
