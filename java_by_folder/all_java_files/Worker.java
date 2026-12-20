package com.yodo1.nohttp.download;

import com.yodo1.nohttp.download.DownloadRequest;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class Worker<T extends DownloadRequest> implements Callable<Void> {
    private DownloadListener mListener;
    private final T mRequest;
    private int mWhat;

    public Worker(int i, T t, DownloadListener downloadListener) {
        this.mWhat = i;
        this.mRequest = t;
        this.mListener = downloadListener;
    }

    @Override // java.util.concurrent.Callable
    public Void call() {
        SyncDownloadExecutor.INSTANCE.execute(this.mWhat, this.mRequest, this.mListener);
        return null;
    }

    public T getRequest() {
        return this.mRequest;
    }
}
