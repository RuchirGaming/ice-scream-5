package com.yodo1.nohttp.rest;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public interface OnResponseListener<T> {
    void onFailed(int i, Response<T> response);

    void onFinish(int i);

    void onStart(int i);

    void onSucceed(int i, Response<T> response);
}
