package com.yodo1.nohttp;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public interface RedirectHandler {
    boolean isDisallowedRedirect(Headers headers);

    BasicRequest<?> onRedirect(BasicRequest<?> basicRequest, Headers headers);
}
