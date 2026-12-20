package com.yodo1.nohttp.rest;

import com.yodo1.nohttp.RequestMethod;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
@Deprecated
public abstract class RestRequest<Result> extends Request<Result> {
    public RestRequest(String str) {
        this(str, RequestMethod.GET);
    }

    public RestRequest(String str, RequestMethod requestMethod) {
        super(str, requestMethod);
    }
}
