package com.yandex.metrica.impl.ob;

import com.yandex.metrica.IIdentifierCallback;
import com.yandex.metrica.IParamsCallback;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Et implements It {
    private static final IIdentifierCallback a = new Ct();
    private final AtomicReference<IIdentifierCallback> b;

    public Et(IIdentifierCallback iIdentifierCallback) {
        this.b = new AtomicReference<>(iIdentifierCallback);
    }

    @Override // com.yandex.metrica.impl.ob.It
    public void a(IParamsCallback.Reason reason, Map<String, Ra> map) {
        this.b.getAndSet(a).onRequestError(a(reason));
    }

    @Override // com.yandex.metrica.impl.ob.It
    public void onReceive(Map<String, Ra> map) {
        this.b.getAndSet(a).onReceive(a(map));
    }

    private IIdentifierCallback.Reason a(IParamsCallback.Reason reason) {
        int i = Dt.a[reason.ordinal()];
        if (i != 1) {
            return i != 2 ? IIdentifierCallback.Reason.UNKNOWN : IIdentifierCallback.Reason.INVALID_RESPONSE;
        }
        return IIdentifierCallback.Reason.NETWORK;
    }

    private Map<String, String> a(Map<String, Ra> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<String, Ra> entry : map.entrySet()) {
            map2.put(entry.getKey(), entry.getValue().a);
        }
        return map2;
    }
}
