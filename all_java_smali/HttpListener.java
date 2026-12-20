package com.yodo1.android.ops.net;

import com.yodo1.nohttp.rest.Response;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface HttpListener<T> {
    void onFailed(int i, Response<T> response);

    void onSucceed(int i, Response<T> response);
}
