package com.yandex.mobile.ads.impl;

import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aln {
    private final String a;
    private final String b;
    private final Map<String, Object> c;

    public aln(String str, String str2, Map<String, Object> map) {
        this.a = str;
        this.b = str2;
        this.c = map;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final Map<String, Object> c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            aln alnVar = (aln) obj;
            if (!this.a.equals(alnVar.a) || !this.b.equals(alnVar.b)) {
                return false;
            }
            Map<String, Object> map = this.c;
            Map<String, Object> map2 = alnVar.c;
            if (map != null) {
                return map.equals(map2);
            }
            if (map2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        Map<String, Object> map = this.c;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }
}
