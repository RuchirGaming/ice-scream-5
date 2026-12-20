package com.yandex.metrica.impl.ob;

import com.google.common.net.HttpHeaders;
import com.yodo1.nohttp.db.BasicSQLHelper;
import java.util.HashMap;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1517gt extends HashMap<String, String> {
    final /* synthetic */ byte[] a;
    final /* synthetic */ C1544ht b;

    C1517gt(C1544ht c1544ht, byte[] bArr) {
        this.b = c1544ht;
        this.a = bArr;
        put("Content-Type", "text/plain; charset=utf-8");
        put(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, BasicSQLHelper.ALL);
        put(HttpHeaders.ACCESS_CONTROL_ALLOW_METHODS, "GET");
        put("Content-Length", String.valueOf(this.a.length));
    }
}
