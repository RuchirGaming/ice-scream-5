package com.yandex.metrica.impl.ob;

import com.yandex.metrica.IParamsCallback;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface It {
    void a(IParamsCallback.Reason reason, Map<String, Ra> map);

    void onReceive(Map<String, Ra> map);
}
