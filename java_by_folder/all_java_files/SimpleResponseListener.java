package com.yodo1.nohttp.rest;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public abstract class SimpleResponseListener<T> implements OnResponseListener<T> {
    @Override // com.yodo1.nohttp.rest.OnResponseListener
    public void onFailed(int i, Response<T> response) {
    }

    @Override // com.yodo1.nohttp.rest.OnResponseListener
    public void onFinish(int i) {
    }

    @Override // com.yodo1.nohttp.rest.OnResponseListener
    public void onStart(int i) {
    }

    @Override // com.yodo1.nohttp.rest.OnResponseListener
    public void onSucceed(int i, Response<T> response) {
    }
}
