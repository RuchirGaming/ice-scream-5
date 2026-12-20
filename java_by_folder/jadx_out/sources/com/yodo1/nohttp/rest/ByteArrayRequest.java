package com.yodo1.nohttp.rest;

import com.yodo1.nohttp.Headers;
import com.yodo1.nohttp.RequestMethod;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class ByteArrayRequest extends Request<byte[]> {
    public ByteArrayRequest(String str) {
        this(str, RequestMethod.GET);
    }

    public ByteArrayRequest(String str, RequestMethod requestMethod) {
        super(str, requestMethod);
    }

    @Override // com.yodo1.nohttp.rest.Request
    public byte[] parseResponse(Headers headers, byte[] bArr) {
        return bArr == null ? new byte[0] : bArr;
    }
}
