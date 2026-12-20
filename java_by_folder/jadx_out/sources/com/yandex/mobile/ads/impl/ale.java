package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.nativeads.NativeAdType;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ale {
    private alb a;
    private NativeAdType b;
    private List<akx> c;
    private bw d;
    private String e;
    private String f;
    private String g;
    private alr h;
    private alr i;

    public final alb a() {
        return this.a;
    }

    public final NativeAdType b() {
        return this.b;
    }

    public final List<akx> c() {
        return this.c;
    }

    public final void a(List<akx> list) {
        this.c = list;
    }

    public final void a(alb albVar) {
        if (albVar != null) {
            this.a = albVar;
        }
    }

    public final akx b(String str) {
        List<akx> list = this.c;
        if (list == null) {
            return null;
        }
        for (akx akxVar : list) {
            if (akxVar.a().equals(str)) {
                return akxVar;
            }
        }
        return null;
    }

    public final void a(bw bwVar) {
        this.d = bwVar;
    }

    public final bw d() {
        return this.d;
    }

    public final void c(String str) {
        this.e = str;
    }

    public final void d(String str) {
        this.f = str;
    }

    public final String e() {
        return this.f;
    }

    public final String f() {
        return this.e;
    }

    public final void e(String str) {
        this.g = str;
    }

    public final void a(alr alrVar) {
        this.h = alrVar;
    }

    public final void b(alr alrVar) {
        this.i = alrVar;
    }

    public final String g() {
        return this.g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ale aleVar = (ale) obj;
            alb albVar = this.a;
            if (albVar == null ? aleVar.a != null : !albVar.equals(aleVar.a)) {
                return false;
            }
            if (this.b != aleVar.b) {
                return false;
            }
            List<akx> list = this.c;
            if (list == null ? aleVar.c != null : !list.equals(aleVar.c)) {
                return false;
            }
            bw bwVar = this.d;
            if (bwVar == null ? aleVar.d != null : !bwVar.equals(aleVar.d)) {
                return false;
            }
            String str = this.e;
            if (str == null ? aleVar.e != null : !str.equals(aleVar.e)) {
                return false;
            }
            String str2 = this.f;
            if (str2 == null ? aleVar.f != null : !str2.equals(aleVar.f)) {
                return false;
            }
            String str3 = this.g;
            if (str3 == null ? aleVar.g != null : !str3.equals(aleVar.g)) {
                return false;
            }
            alr alrVar = this.h;
            if (alrVar == null ? aleVar.h != null : !alrVar.equals(aleVar.h)) {
                return false;
            }
            alr alrVar2 = this.i;
            if (alrVar2 != null) {
                return alrVar2.equals(aleVar.i);
            }
            if (aleVar.i == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        alb albVar = this.a;
        int iHashCode = (albVar != null ? albVar.hashCode() : 0) * 31;
        NativeAdType nativeAdType = this.b;
        int iHashCode2 = (iHashCode + (nativeAdType != null ? nativeAdType.hashCode() : 0)) * 31;
        List<akx> list = this.c;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        bw bwVar = this.d;
        int iHashCode4 = (iHashCode3 + (bwVar != null ? bwVar.hashCode() : 0)) * 31;
        String str = this.e;
        int iHashCode5 = (iHashCode4 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f;
        int iHashCode6 = (iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.g;
        int iHashCode7 = (iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31;
        alr alrVar = this.h;
        int iHashCode8 = (iHashCode7 + (alrVar != null ? alrVar.hashCode() : 0)) * 31;
        alr alrVar2 = this.i;
        return iHashCode8 + (alrVar2 != null ? alrVar2.hashCode() : 0);
    }

    public final void a(String str) {
        for (NativeAdType nativeAdType : NativeAdType.values()) {
            if (nativeAdType.getValue().equals(str)) {
                this.b = nativeAdType;
            }
        }
        nativeAdType = null;
        this.b = nativeAdType;
    }
}
