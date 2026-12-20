package com.yodo1.nohttp.rest;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public interface Interceptor {
    <T> Response<T> intercept(RequestHandler requestHandler, Request<T> request);
}
