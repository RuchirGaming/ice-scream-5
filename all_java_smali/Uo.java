package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Uo implements InterfaceC1481fk<To, C1594jq.a> {
    private final So a = new So();

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1594jq.a a(To to) {
        C1594jq.a aVar = new C1594jq.a();
        if (!TextUtils.isEmpty(to.a)) {
            aVar.b = to.a;
        }
        aVar.c = to.b.toString();
        aVar.d = to.c;
        aVar.e = to.d;
        aVar.f = this.a.a(to.e).intValue();
        return aVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public To b(C1594jq.a aVar) {
        return new To(aVar.b, a(aVar.c), aVar.d, aVar.e, this.a.b(Integer.valueOf(aVar.f)));
    }

    private JSONObject a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return new JSONObject(str);
            } catch (Throwable unused) {
            }
        }
        return new JSONObject();
    }
}
