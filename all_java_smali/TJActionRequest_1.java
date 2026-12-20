package com.tapjoy;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface TJActionRequest {
    void cancelled();

    void completed();

    String getRequestId();

    String getToken();
}
