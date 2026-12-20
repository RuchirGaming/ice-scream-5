package com.yodo1.nohttp.download;

import com.yodo1.nohttp.Priority;
import com.yodo1.nohttp.able.Cancelable;
import com.yodo1.nohttp.download.DownloadRequest;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
final class Work<T extends DownloadRequest> extends FutureTask<Void> implements Cancelable, Comparable<Work<? extends DownloadRequest>> {
    private final DownloadListener mCallback;
    private Object mLock;
    private int mSequence;
    private final int mWhat;
    private Worker<T> mWorker;

    public Work(Worker<T> worker, int i, DownloadListener downloadListener) {
        super(worker);
        this.mWorker = worker;
        this.mWhat = i;
        this.mCallback = downloadListener;
    }

    @Override // com.yodo1.nohttp.able.Cancelable
    public void cancel() {
        cancel(true);
    }

    @Override // java.lang.Comparable
    public int compareTo(Work<? extends DownloadRequest> work) {
        DownloadRequest request = this.mWorker.getRequest();
        DownloadRequest request2 = work.mWorker.getRequest();
        Priority priority = request.getPriority();
        Priority priority2 = request2.getPriority();
        return priority == priority2 ? this.mSequence - work.mSequence : priority2.ordinal() - priority.ordinal();
    }

    @Override // java.util.concurrent.FutureTask
    protected void done() {
        DownloadListener downloadListener;
        int i;
        try {
            get();
        } catch (CancellationException unused) {
            this.mCallback.onCancel(this.mWhat);
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (!isCancelled()) {
                if (cause == null || !(cause instanceof Exception)) {
                    this.mCallback.onDownloadError(this.mWhat, new Exception(cause));
                    return;
                }
                downloadListener = this.mCallback;
                i = this.mWhat;
                e = (Exception) cause;
                downloadListener.onDownloadError(i, e);
                return;
            }
            this.mCallback.onCancel(this.mWhat);
        } catch (Exception e2) {
            e = e2;
            if (!isCancelled()) {
                downloadListener = this.mCallback;
                i = this.mWhat;
                downloadListener.onDownloadError(i, e);
                return;
            }
            this.mCallback.onCancel(this.mWhat);
        }
    }

    @Override // com.yodo1.nohttp.able.Cancelable
    public boolean isCanceled() {
        return isCancelled();
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        Object obj = this.mLock;
        if (obj == null) {
            throw new IllegalStateException("The lock is null.");
        }
        synchronized (obj) {
            super.run();
            this.mLock.notify();
        }
    }

    public void setLock(Object obj) {
        if (this.mLock != null) {
            throw new IllegalStateException("The lock has been set.");
        }
        this.mLock = obj;
    }

    public void setSequence(int i) {
        this.mSequence = i;
    }
}
