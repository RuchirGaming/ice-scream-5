package com.yandex.metrica.impl.ob;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Li {
    private final HashMap<String, List<String>> a;

    public Li() {
        HashMap<String, List<String>> map = new HashMap<>();
        this.a = map;
        map.put("reports", _i.e.a);
        this.a.put("sessions", _i.f.a);
        this.a.put("preferences", _i.c.a);
        this.a.put("binary_data", _i.b.a);
    }

    public HashMap<String, List<String>> a() {
        return this.a;
    }
}
