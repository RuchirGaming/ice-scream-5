package com.yodo1.nohttp.rest;

import com.yodo1.nohttp.InitializationConfig;
import com.yodo1.nohttp.NoHttp;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public enum SyncRequestExecutor {
    INSTANCE;

    private RequestHandler mRequestHandler;

    SyncRequestExecutor() {
        InitializationConfig initializeConfig = NoHttp.getInitializeConfig();
        this.mRequestHandler = new RequestHandler(initializeConfig.getCacheStore(), initializeConfig.getNetworkExecutor(), initializeConfig.getInterceptor());
    }

    public <T> Response<T> execute(Request<T> request) {
        return this.mRequestHandler.handle(request);
    }
}
