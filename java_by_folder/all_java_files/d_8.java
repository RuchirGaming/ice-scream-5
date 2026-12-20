package com.yandex.mobile.ads;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class d {
    private final String a;
    private final String b;
    private final String c;
    private final String d;

    /* synthetic */ d(a aVar, byte b) {
        this(aVar);
    }

    private d(a aVar) {
        this.a = aVar.a;
        this.b = aVar.c;
        this.c = aVar.d;
        this.d = aVar.b;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.d;
    }

    public static final class a {
        private String a;
        private String b;
        private String c;
        private String d;

        public final a a(String str) {
            this.a = str;
            return this;
        }

        public final a b(String str) {
            this.c = str;
            return this;
        }

        public final a c(String str) {
            this.d = str;
            return this;
        }

        public final a d(String str) {
            this.b = str;
            return this;
        }

        public final d a() {
            return new d(this, (byte) 0);
        }
    }
}
