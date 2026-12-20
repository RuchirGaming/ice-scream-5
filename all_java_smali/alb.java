package com.yandex.mobile.ads.impl;

import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class alb {
    private final List<ali> a;
    private final ev b;
    private final String c;
    private final String d;

    public alb(List<ali> list, ev evVar, String str, String str2) {
        this.a = list;
        this.b = evVar;
        this.c = str;
        this.d = str2;
    }

    public final List<ali> a() {
        return this.a;
    }

    public final ev b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            alb albVar = (alb) obj;
            List<ali> list = this.a;
            if (list == null ? albVar.a != null : !list.equals(albVar.a)) {
                return false;
            }
            ev evVar = this.b;
            if (evVar == null ? albVar.b != null : !evVar.equals(albVar.b)) {
                return false;
            }
            String str = this.c;
            if (str == null ? albVar.c != null : !str.equals(albVar.c)) {
                return false;
            }
            String str2 = this.d;
            String str3 = albVar.d;
            if (str2 != null) {
                return str2.equals(str3);
            }
            if (str3 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        List<ali> list = this.a;
        int iHashCode = (list != null ? list.hashCode() : 0) * 31;
        ev evVar = this.b;
        int iHashCode2 = (iHashCode + (evVar != null ? evVar.hashCode() : 0)) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }
}
