package com.yandex.mobile.ads.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class alf {
    private String a;
    private List<akx> b;
    private List<ale> c;
    private alg d;
    private List<bw> e;
    private List<String> f;
    private Map<String, Object> g = new HashMap();

    public final void a(List<akx> list) {
        this.b = list;
    }

    public final void b(List<ale> list) {
        this.c = list;
    }

    public final void a(alg algVar) {
        this.d = algVar;
    }

    public final void c(List<bw> list) {
        this.e = list;
    }

    public final void d(List<String> list) {
        this.f = list;
    }

    public final void a(String str) {
        this.a = str;
    }

    public final void a(String str, Object obj) {
        this.g.put(str, obj);
    }

    public final Map<String, Object> a() {
        return this.g;
    }

    public final List<akx> b() {
        return this.b;
    }

    public final List<ale> c() {
        return this.c;
    }

    public final alg d() {
        return this.d;
    }

    public final List<bw> e() {
        return this.e;
    }

    public final List<String> f() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            alf alfVar = (alf) obj;
            String str = this.a;
            if (str == null ? alfVar.a != null : !str.equals(alfVar.a)) {
                return false;
            }
            List<akx> list = this.b;
            if (list == null ? alfVar.b != null : !list.equals(alfVar.b)) {
                return false;
            }
            List<ale> list2 = this.c;
            if (list2 == null ? alfVar.c != null : !list2.equals(alfVar.c)) {
                return false;
            }
            alg algVar = this.d;
            if (algVar == null ? alfVar.d != null : !algVar.equals(alfVar.d)) {
                return false;
            }
            List<bw> list3 = this.e;
            if (list3 == null ? alfVar.e != null : !list3.equals(alfVar.e)) {
                return false;
            }
            List<String> list4 = this.f;
            if (list4 == null ? alfVar.f != null : !list4.equals(alfVar.f)) {
                return false;
            }
            Map<String, Object> map = this.g;
            Map<String, Object> map2 = alfVar.g;
            if (map != null) {
                return map.equals(map2);
            }
            if (map2 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        List<akx> list = this.b;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List<ale> list2 = this.c;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        alg algVar = this.d;
        int iHashCode4 = (iHashCode3 + (algVar != null ? algVar.hashCode() : 0)) * 31;
        List<bw> list3 = this.e;
        int iHashCode5 = (iHashCode4 + (list3 != null ? list3.hashCode() : 0)) * 31;
        List<String> list4 = this.f;
        int iHashCode6 = (iHashCode5 + (list4 != null ? list4.hashCode() : 0)) * 31;
        Map<String, Object> map = this.g;
        return iHashCode6 + (map != null ? map.hashCode() : 0);
    }
}
