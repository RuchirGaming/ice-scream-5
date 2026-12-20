package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ko implements InterfaceC1481fk<Mo.a, C1594jq.b> {
    private final So a;

    public Ko() {
        this(new So());
    }

    Ko(So so) {
        this.a = so;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1594jq.b a(Mo.a aVar) {
        C1594jq.b bVar = new C1594jq.b();
        if (!TextUtils.isEmpty(aVar.a)) {
            bVar.c = aVar.a;
        }
        bVar.d = aVar.b.toString();
        bVar.e = this.a.a(aVar.c).intValue();
        return bVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Mo.a b(C1594jq.b bVar) {
        return new Mo.a(bVar.c, a(bVar.d), this.a.b(Integer.valueOf(bVar.e)));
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
