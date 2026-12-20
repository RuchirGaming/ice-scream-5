package com.yodo1.nohttp.rest;

import android.text.TextUtils;
import com.yodo1.nohttp.BasicRequest;
import com.yodo1.nohttp.Headers;
import com.yodo1.nohttp.RequestMethod;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public abstract class Request<Result> extends BasicRequest<Request> {
    private String mCacheKey;
    private CacheMode mCacheMode;

    public Request(String str) {
        this(str, RequestMethod.GET);
    }

    public Request(String str, RequestMethod requestMethod) {
        super(str, requestMethod);
        this.mCacheMode = CacheMode.DEFAULT;
    }

    public String getCacheKey() {
        return TextUtils.isEmpty(this.mCacheKey) ? url() : this.mCacheKey;
    }

    public CacheMode getCacheMode() {
        return this.mCacheMode;
    }

    public abstract Result parseResponse(Headers headers, byte[] bArr);

    public Request setCacheKey(String str) {
        this.mCacheKey = str;
        return this;
    }

    public Request setCacheMode(CacheMode cacheMode) {
        this.mCacheMode = cacheMode;
        return this;
    }
}
