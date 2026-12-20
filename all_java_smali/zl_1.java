package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.nativeads.NativeGenericAd;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class zl {
    private final aa<String> a;
    private final aae b;
    private final NativeGenericAd c;

    public zl(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
    }

    public final aa<String> a() {
        return this.a;
    }

    final aae b() {
        return this.b;
    }

    public final NativeGenericAd c() {
        return this.c;
    }

    public static class a {
        private final aa<String> a;
        private aae b;
        private NativeGenericAd c;

        public a(aa<String> aaVar) {
            this.a = aaVar;
        }

        final a a(aae aaeVar) {
            this.b = aaeVar;
            return this;
        }

        public final a a(NativeGenericAd nativeGenericAd) {
            this.c = nativeGenericAd;
            return this;
        }

        public final zl a() {
            return new zl(this);
        }
    }
}
