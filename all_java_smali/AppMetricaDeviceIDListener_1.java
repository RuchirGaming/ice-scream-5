package com.yandex.metrica;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface AppMetricaDeviceIDListener {

    public enum Reason {
        UNKNOWN,
        NETWORK,
        INVALID_RESPONSE
    }

    void onError(Reason reason);

    void onLoaded(String str);
}
