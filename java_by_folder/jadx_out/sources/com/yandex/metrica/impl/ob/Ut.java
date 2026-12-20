package com.yandex.metrica.impl.ob;

import com.yandex.metrica.IParamsCallback;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Ut extends HashMap<Tt, IParamsCallback.Reason> {
    Ut() {
        put(Tt.UNKNOWN, IParamsCallback.Reason.UNKNOWN);
        put(Tt.NETWORK, IParamsCallback.Reason.NETWORK);
        put(Tt.PARSE, IParamsCallback.Reason.INVALID_RESPONSE);
    }
}
