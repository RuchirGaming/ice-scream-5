package com.yandex.metrica.impl.ob;

import com.yandex.metrica.AppMetricaDeviceIDListener;
import com.yandex.metrica.IIdentifierCallback;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Od implements IIdentifierCallback {
    final /* synthetic */ AppMetricaDeviceIDListener a;
    final /* synthetic */ Pd b;

    Od(Pd pd, AppMetricaDeviceIDListener appMetricaDeviceIDListener) {
        this.b = pd;
        this.a = appMetricaDeviceIDListener;
    }

    @Override // com.yandex.metrica.IIdentifierCallback
    public void onReceive(Map<String, String> map) {
        this.b.k = null;
        this.a.onLoaded(map.get("appmetrica_device_id_hash"));
    }

    @Override // com.yandex.metrica.IIdentifierCallback
    public void onRequestError(IIdentifierCallback.Reason reason) {
        this.b.k = null;
        this.a.onError((AppMetricaDeviceIDListener.Reason) Pd.a.get(reason));
    }
}
