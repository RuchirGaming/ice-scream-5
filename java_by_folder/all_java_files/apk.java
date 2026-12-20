package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class apk {
    private final boolean a;

    /* synthetic */ apk(a aVar, byte b) {
        this(aVar);
    }

    private apk(a aVar) {
        this.a = aVar.a;
    }

    public final boolean a() {
        return this.a;
    }

    public static class a {
        private boolean a;

        public final a a() {
            this.a = true;
            return this;
        }

        public final apk b() {
            return new apk(this, (byte) 0);
        }
    }
}
