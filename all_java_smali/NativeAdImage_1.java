package com.yandex.mobile.ads.nativeads;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class NativeAdImage {
    private Bitmap a;
    private String b;
    private int c;
    private int d;

    NativeAdImage() {
    }

    final void a(Bitmap bitmap) {
        this.a = bitmap;
    }

    final void a(int i) {
        this.c = i;
    }

    final void b(int i) {
        this.d = i;
    }

    final void a(String str) {
        this.b = str;
    }

    public final String a() {
        return this.b;
    }

    public final Bitmap getBitmap() {
        return this.a;
    }

    public final int getHeight() {
        return this.c;
    }

    public final int getWidth() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NativeAdImage nativeAdImage = (NativeAdImage) obj;
        if (this.c != nativeAdImage.c || this.d != nativeAdImage.d) {
            return false;
        }
        Bitmap bitmap = this.a;
        if (bitmap == null ? nativeAdImage.a != null : !bitmap.equals(nativeAdImage.a)) {
            return false;
        }
        String str = this.b;
        String str2 = nativeAdImage.b;
        return str == null ? str2 == null : str.equals(str2);
    }

    public final int hashCode() {
        Bitmap bitmap = this.a;
        int iHashCode = (bitmap != null ? bitmap.hashCode() : 0) * 31;
        String str = this.b;
        return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.c) * 31) + this.d;
    }
}
