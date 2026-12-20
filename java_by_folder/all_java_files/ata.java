package com.yandex.mobile.ads.impl;

import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ata {
    private final String a;
    private final String b;
    private final String c;
    private final Map<String, String> d;

    /* synthetic */ ata(a aVar, byte b) {
        this(aVar);
    }

    private ata(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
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

    public final Map<String, String> d() {
        return this.d;
    }

    public static final class a {
        private final String a;
        private final String b;
        private final String c;
        private Map<String, String> d;

        public a(String str, String str2, String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        public final ata a() {
            return new ata(this, (byte) 0);
        }

        public final a a(Map<String, String> map) {
            this.d = map;
            return this;
        }
    }
}
