package com.yodo1.nohttp.rest;

import com.yodo1.nohttp.Headers;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public interface Response<T> {
    T get();

    Exception getException();

    Headers getHeaders();

    long getNetworkMillis();

    Object getTag();

    boolean isFromCache();

    boolean isSucceed();

    Request<T> request();

    int responseCode();
}
