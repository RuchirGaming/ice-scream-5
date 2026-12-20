package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class afe {
    private final boolean a;
    private final boolean b;
    private final int c;

    /* synthetic */ afe(a aVar, byte b) {
        this(aVar);
    }

    private afe(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
    }

    public final boolean a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public final int c() {
        return this.c;
    }

    public static class a {
        private boolean a;
        private boolean b;
        private int c;

        public final a a(boolean z) {
            this.a = z;
            return this;
        }

        public final a b(boolean z) {
            this.b = z;
            return this;
        }

        public final a a(int i) {
            this.c = i;
            return this;
        }

        public final afe a() {
            return new afe(this, (byte) 0);
        }
    }
}
