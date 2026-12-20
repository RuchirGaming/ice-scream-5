package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1908vp implements InterfaceC1882up {
    private final C1432dp a;

    public C1908vp() {
        this(new C1432dp());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1882up
    public byte[] a(C1459ep c1459ep, C1650ls c1650ls) {
        if (!c1650ls.ba() && !TextUtils.isEmpty(c1459ep.b)) {
            try {
                JSONObject jSONObject = new JSONObject(c1459ep.b);
                jSONObject.remove("preloadInfo");
                c1459ep.a(jSONObject.toString());
            } catch (Throwable unused) {
            }
        }
        return this.a.a(c1459ep, c1650ls);
    }

    C1908vp(C1432dp c1432dp) {
        this.a = c1432dp;
    }
}
