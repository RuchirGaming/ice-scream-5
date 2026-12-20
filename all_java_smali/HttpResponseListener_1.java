package com.yodo1.android.ops.net;

import android.content.Context;
import com.yodo1.nohttp.Logger;
import com.yodo1.nohttp.rest.OnResponseListener;
import com.yodo1.nohttp.rest.Request;
import com.yodo1.nohttp.rest.Response;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class HttpResponseListener<T> implements OnResponseListener<T> {
    private HttpListener<T> a;

    public HttpResponseListener(Context context, Request<?> request, HttpListener<T> httpListener) {
        this.a = httpListener;
    }

    @Override // com.yodo1.nohttp.rest.OnResponseListener
    public void onFailed(int i, Response<T> response) {
        if (response != null && response.getException() != null) {
            Logger.i("HttpResponse: " + response.getException());
        }
        HttpListener<T> httpListener = this.a;
        if (httpListener != null) {
            httpListener.onFailed(i, response);
        }
    }

    @Override // com.yodo1.nohttp.rest.OnResponseListener
    public void onFinish(int i) {
    }

    @Override // com.yodo1.nohttp.rest.OnResponseListener
    public void onStart(int i) {
    }

    @Override // com.yodo1.nohttp.rest.OnResponseListener
    public void onSucceed(int i, Response<T> response) {
        HttpListener<T> httpListener = this.a;
        if (httpListener != null) {
            httpListener.onSucceed(i, response);
        }
    }
}
