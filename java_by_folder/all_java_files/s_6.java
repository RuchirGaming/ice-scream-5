package com.yandex.metrica;

import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class s {
    private String a;
    private String b;
    private Map<String, String> c;

    public void a(String str) {
        this.b = str;
    }

    public void b(String str) {
        this.a = str;
    }

    public String c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s.class != obj.getClass()) {
            return false;
        }
        s sVar = (s) obj;
        String str = this.a;
        if (str == null ? sVar.a != null : !str.equals(sVar.a)) {
            return false;
        }
        String str2 = this.b;
        if (str2 == null ? sVar.b != null : !str2.equals(sVar.b)) {
            return false;
        }
        Map<String, String> map = this.c;
        Map<String, String> map2 = sVar.c;
        if (map != null) {
            return map.equals(map2);
        }
        return map2 == null;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Map<String, String> map = this.c;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public Map<String, String> a() {
        return this.c;
    }

    public String b() {
        return this.b;
    }

    public void a(Map<String, String> map) {
        this.c = map;
    }
}
