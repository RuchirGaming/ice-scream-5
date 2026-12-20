package com.vungle.warren.network;

import java.util.List;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class APIFactory {
    private static final String TAG = APIFactory.class.getSimpleName();
    private HttpUrl baseUrl;
    private okhttp3.Call.Factory okHttpClient;

    public APIFactory(okhttp3.Call.Factory factory, String str) {
        HttpUrl httpUrl = HttpUrl.get(str);
        this.baseUrl = httpUrl;
        this.okHttpClient = factory;
        List<String> listPathSegments = httpUrl.pathSegments();
        if ("".equals(listPathSegments.get(listPathSegments.size() - 1))) {
            return;
        }
        throw new IllegalArgumentException("baseUrl must end in /: " + str);
    }

    public VungleApi createAPI() {
        return new VungleApiImpl(this.baseUrl, this.okHttpClient);
    }
}
