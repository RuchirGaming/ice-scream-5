package com.yandex.mobile.ads.impl;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bv {
    private final String a;
    private final Map<String, String> b;
    private final List<String> c;
    private final List<String> d;
    private final List<String> e;

    /* synthetic */ bv(a aVar, byte b) {
        this(aVar);
    }

    private bv(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
    }

    public final String a() {
        return this.a;
    }

    public final Map<String, String> b() {
        return this.b;
    }

    public final List<String> c() {
        return this.c;
    }

    public final List<String> d() {
        return this.d;
    }

    public final List<String> e() {
        return this.e;
    }

    public static class a {
        private final String a;
        private final Map<String, String> b;
        private List<String> c;
        private List<String> d;
        private List<String> e;

        public a(String str, Map<String, String> map) {
            this.a = str;
            this.b = map;
        }

        public final bv a() {
            return new bv(this, (byte) 0);
        }

        public final a a(List<String> list) {
            this.c = list;
            return this;
        }

        public final a b(List<String> list) {
            this.d = list;
            return this;
        }

        public final a c(List<String> list) {
            this.e = list;
            return this;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            bv bvVar = (bv) obj;
            if (!this.a.equals(bvVar.a) || !this.b.equals(bvVar.b)) {
                return false;
            }
            List<String> list = this.c;
            if (list == null ? bvVar.c != null : !list.equals(bvVar.c)) {
                return false;
            }
            List<String> list2 = this.d;
            if (list2 == null ? bvVar.d != null : !list2.equals(bvVar.d)) {
                return false;
            }
            List<String> list3 = this.e;
            if (list3 != null) {
                return list3.equals(bvVar.e);
            }
            if (bvVar.e == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        List<String> list = this.c;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List<String> list2 = this.d;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<String> list3 = this.e;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }
}
