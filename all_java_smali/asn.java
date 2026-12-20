package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.HttpResponse;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class asn implements ase {
    private final ase a;
    private final kj b = new kj();
    private final Context c;

    public asn(Context context, ase aseVar) {
        this.a = aseVar;
        this.c = context != null ? context.getApplicationContext() : null;
    }

    @Override // com.yandex.mobile.ads.impl.ase
    public final HttpResponse a(arm<?> armVar, Map<String, String> map) throws arz, IOException {
        HashMap map2 = new HashMap();
        map2.putAll(map);
        map2.put(are.USER_AGENT.a(), kj.a(this.c));
        return this.a.a(armVar, map2);
    }
}
