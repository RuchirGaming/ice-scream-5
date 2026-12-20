package com.yodo1.nohttp.rest;

import com.yodo1.nohttp.Priority;
import com.yodo1.nohttp.able.Cancelable;
import com.yodo1.nohttp.rest.Request;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
final class Work<T extends Request<S>, S> extends FutureTask<Response<S>> implements Cancelable, Comparable<Work<? extends Request<?>, ?>> {
    private boolean isStart;
    private final OnResponseListener<S> mCallback;
    private Object mLock;
    private int mSequence;
    private final int mWhat;
    private Worker<T, S> mWorker;

    public Work(Worker<T, S> worker, int i, OnResponseListener<S> onResponseListener) {
        super(worker);
        this.mWorker = worker;
        this.mWhat = i;
        this.mCallback = onResponseListener;
    }

    @Override // com.yodo1.nohttp.able.Cancelable
    public void cancel() {
        cancel(true);
    }

    @Override // java.lang.Comparable
    public int compareTo(Work<? extends Request<?>, ?> work) {
        Request request = this.mWorker.getRequest();
        Request request2 = work.mWorker.getRequest();
        Priority priority = request.getPriority();
        Priority priority2 = request2.getPriority();
        return priority == priority2 ? this.mSequence - work.mSequence : priority2.ordinal() - priority.ordinal();
    }

    @Override // java.util.concurrent.FutureTask
    protected void done() {
        RestResponse restResponse;
        try {
            Response<S> response = get();
            if (response.isSucceed()) {
                this.mCallback.onSucceed(this.mWhat, response);
            } else {
                this.mCallback.onFailed(this.mWhat, response);
            }
        } catch (CancellationException unused) {
            if (!this.isStart) {
                this.isStart = true;
                this.mCallback.onStart(this.mWhat);
            }
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (!isCancelled()) {
                if (cause == null || !(cause instanceof Exception)) {
                    restResponse = new RestResponse(this.mWorker.getRequest(), false, null, null, 0L, new Exception(cause));
                } else {
                    restResponse = new RestResponse(this.mWorker.getRequest(), false, null, null, 0L, (Exception) cause);
                }
                this.mCallback.onFailed(this.mWhat, restResponse);
            }
        } catch (Exception e2) {
            if (!isCancelled()) {
                restResponse = new RestResponse(this.mWorker.getRequest(), false, null, null, 0L, e2);
                this.mCallback.onFailed(this.mWhat, restResponse);
            }
        }
        this.mWorker.getRequest().finish();
        this.mCallback.onFinish(this.mWhat);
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
            this.mWorker.getRequest().start();
            this.isStart = true;
            this.mCallback.onStart(this.mWhat);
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
