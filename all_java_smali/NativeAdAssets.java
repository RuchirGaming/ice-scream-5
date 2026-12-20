package com.yandex.mobile.ads.nativeads;

import com.yandex.mobile.ads.impl.ala;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class NativeAdAssets {
    private NativeAdMedia a;
    private String b;
    private String c;
    private String d;
    private String e;
    private NativeAdImage f;
    private NativeAdImage g;
    private NativeAdImage h;
    private String i;
    private Float j;
    private String k;
    private String l;
    private String m;
    private String n;
    private boolean o;

    NativeAdAssets() {
    }

    final void a(String str) {
        this.b = str;
    }

    final void b(String str) {
        this.c = str;
    }

    final void c(String str) {
        this.d = str;
    }

    final void d(String str) {
        this.e = str;
    }

    final void a(ala alaVar, j jVar) {
        this.f = d(alaVar, jVar);
    }

    final void a(boolean z) {
        this.o = z;
    }

    final void b(ala alaVar, j jVar) {
        this.g = d(alaVar, jVar);
    }

    final void c(ala alaVar, j jVar) {
        this.h = d(alaVar, jVar);
    }

    final void a(NativeAdMedia nativeAdMedia) {
        this.a = nativeAdMedia;
    }

    final void e(String str) {
        this.i = str;
    }

    final void f(String str) {
        if (str != null) {
            try {
                this.j = Float.valueOf(Float.parseFloat(str));
            } catch (NumberFormatException unused) {
                String.format("Could not parse rating value. Rating value is %s", str);
            }
        }
    }

    final void g(String str) {
        this.k = str;
    }

    final void h(String str) {
        this.l = str;
    }

    final void i(String str) {
        this.m = str;
    }

    final void j(String str) {
        this.n = str;
    }

    public String getAge() {
        return this.b;
    }

    public String getBody() {
        return this.c;
    }

    public String getCallToAction() {
        return this.d;
    }

    public String getDomain() {
        return this.e;
    }

    public NativeAdImage getFavicon() {
        return this.f;
    }

    public boolean isFeedbackAvailable() {
        return this.o;
    }

    public NativeAdImage getIcon() {
        return this.g;
    }

    public NativeAdImage getImage() {
        return this.h;
    }

    public NativeAdMedia getMedia() {
        return this.a;
    }

    public String getPrice() {
        return this.i;
    }

    public Float getRating() {
        return this.j;
    }

    public String getReviewCount() {
        return this.k;
    }

    public String getSponsored() {
        return this.l;
    }

    public String getTitle() {
        return this.m;
    }

    public String getWarning() {
        return this.n;
    }

    private static NativeAdImage d(ala alaVar, j jVar) {
        if (alaVar == null) {
            return null;
        }
        NativeAdImage nativeAdImage = new NativeAdImage();
        nativeAdImage.a(alaVar.b());
        nativeAdImage.b(alaVar.a());
        nativeAdImage.a(alaVar.d());
        nativeAdImage.a(jVar.a(alaVar));
        return nativeAdImage;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            NativeAdAssets nativeAdAssets = (NativeAdAssets) obj;
            NativeAdMedia nativeAdMedia = this.a;
            if (nativeAdMedia == null ? nativeAdAssets.a != null : !nativeAdMedia.equals(nativeAdAssets.a)) {
                return false;
            }
            String str = this.b;
            if (str == null ? nativeAdAssets.b != null : !str.equals(nativeAdAssets.b)) {
                return false;
            }
            String str2 = this.c;
            if (str2 == null ? nativeAdAssets.c != null : !str2.equals(nativeAdAssets.c)) {
                return false;
            }
            String str3 = this.d;
            if (str3 == null ? nativeAdAssets.d != null : !str3.equals(nativeAdAssets.d)) {
                return false;
            }
            String str4 = this.e;
            if (str4 == null ? nativeAdAssets.e != null : !str4.equals(nativeAdAssets.e)) {
                return false;
            }
            NativeAdImage nativeAdImage = this.f;
            if (nativeAdImage == null ? nativeAdAssets.f != null : !nativeAdImage.equals(nativeAdAssets.f)) {
                return false;
            }
            NativeAdImage nativeAdImage2 = this.g;
            if (nativeAdImage2 == null ? nativeAdAssets.g != null : !nativeAdImage2.equals(nativeAdAssets.g)) {
                return false;
            }
            NativeAdImage nativeAdImage3 = this.h;
            if (nativeAdImage3 == null ? nativeAdAssets.h != null : !nativeAdImage3.equals(nativeAdAssets.h)) {
                return false;
            }
            String str5 = this.i;
            if (str5 == null ? nativeAdAssets.i != null : !str5.equals(nativeAdAssets.i)) {
                return false;
            }
            Float f = this.j;
            if (f == null ? nativeAdAssets.j != null : !f.equals(nativeAdAssets.j)) {
                return false;
            }
            String str6 = this.k;
            if (str6 == null ? nativeAdAssets.k != null : !str6.equals(nativeAdAssets.k)) {
                return false;
            }
            String str7 = this.l;
            if (str7 == null ? nativeAdAssets.l != null : !str7.equals(nativeAdAssets.l)) {
                return false;
            }
            String str8 = this.m;
            if (str8 == null ? nativeAdAssets.m != null : !str8.equals(nativeAdAssets.m)) {
                return false;
            }
            String str9 = this.n;
            String str10 = nativeAdAssets.n;
            if (str9 != null) {
                return str9.equals(str10);
            }
            if (str10 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        NativeAdMedia nativeAdMedia = this.a;
        int iHashCode = (nativeAdMedia != null ? nativeAdMedia.hashCode() : 0) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        NativeAdImage nativeAdImage = this.f;
        int iHashCode6 = (iHashCode5 + (nativeAdImage != null ? nativeAdImage.hashCode() : 0)) * 31;
        NativeAdImage nativeAdImage2 = this.g;
        int iHashCode7 = (iHashCode6 + (nativeAdImage2 != null ? nativeAdImage2.hashCode() : 0)) * 31;
        NativeAdImage nativeAdImage3 = this.h;
        int iHashCode8 = (iHashCode7 + (nativeAdImage3 != null ? nativeAdImage3.hashCode() : 0)) * 31;
        String str5 = this.i;
        int iHashCode9 = (iHashCode8 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Float f = this.j;
        int iHashCode10 = (iHashCode9 + (f != null ? f.hashCode() : 0)) * 31;
        String str6 = this.k;
        int iHashCode11 = (iHashCode10 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.l;
        int iHashCode12 = (iHashCode11 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.m;
        int iHashCode13 = (iHashCode12 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.n;
        return iHashCode13 + (str9 != null ? str9.hashCode() : 0);
    }
}
