package com.yandex.metrica.impl.ob;

import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Xc {
    public final Map<String, String> a;
    public final boolean b;

    public Xc(Map<String, String> map, boolean z) {
        this.a = map;
        this.b = z;
    }

    public String toString() {
        return "SatelliteClidsInfo{clids=" + this.a + ", checked=" + this.b + '}';
    }
}
