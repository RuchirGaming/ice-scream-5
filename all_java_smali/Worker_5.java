package com.yodo1.nohttp.rest;

import com.yodo1.nohttp.rest.Request;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class Worker<T extends Request<S>, S> implements Callable<Response<S>> {
    private final T mRequest;

    public Worker(T t) {
        this.mRequest = t;
    }

    @Override // java.util.concurrent.Callable
    public Response<S> call() {
        return SyncRequestExecutor.INSTANCE.execute(this.mRequest);
    }

    public T getRequest() {
        return this.mRequest;
    }
}
