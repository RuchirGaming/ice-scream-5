package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C2018zv implements Iv<List<String>> {
    private final C1888uv a;
    private C1726oo b;

    C2018zv(C1888uv c1888uv, C1726oo c1726oo) {
        this.a = c1888uv;
        this.b = c1726oo;
    }

    private String c() {
        return (String) C1818sd.a(new C1966xv(this), this.a.i(), "getting imei", "TelephonyManager");
    }

    private List<String> b() {
        if (C1818sd.a(29)) {
            return new ArrayList();
        }
        return (List) C1818sd.a(new C1992yv(this), this.a.i(), "getting all imeis", "TelephonyManager", new ArrayList());
    }

    @Override // com.yandex.metrica.impl.ob.Iv
    public List<String> a() {
        ArrayList arrayList = new ArrayList();
        if (this.a.e()) {
            if (C1818sd.a(23)) {
                arrayList.addAll(b());
            } else {
                arrayList.add(c());
            }
        }
        return arrayList;
    }
}
