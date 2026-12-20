package com.applovin.impl.sdk.network;

import com.applovin.impl.sdk.k;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class h<T> extends c {
    private String a;
    private boolean b;

    public static class a<T> extends c.a<T> {
        private String p;
        private boolean q;

        public a(k kVar) {
            super(kVar);
            this.h = ((Integer) kVar.a(com.applovin.impl.sdk.c.b.cL)).intValue();
            this.i = ((Integer) kVar.a(com.applovin.impl.sdk.c.b.cK)).intValue();
            this.j = ((Integer) kVar.a(com.applovin.impl.sdk.c.b.cP)).intValue();
        }

        @Override // com.applovin.impl.sdk.network.c.a
        public /* synthetic */ c.a a(Map map) {
            return c((Map<String, String>) map);
        }

        @Override // com.applovin.impl.sdk.network.c.a
        public /* synthetic */ c.a b(Map map) {
            return d((Map<String, String>) map);
        }

        @Override // com.applovin.impl.sdk.network.c.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a a(T t) {
            this.g = t;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.c.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a a(JSONObject jSONObject) {
            this.f = jSONObject;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.c.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public h<T> a() {
            return new h<>(this);
        }

        public a c(Map<String, String> map) {
            this.d = map;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.c.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a(int i) {
            this.h = i;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.c.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a(String str) {
            this.b = str;
            return this;
        }

        public a d(Map<String, String> map) {
            this.e = map;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.c.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a b(int i) {
            this.i = i;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.c.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a c(String str) {
            this.c = str;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.c.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a c(int i) {
            this.j = i;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.c.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a b(String str) {
            this.a = str;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.c.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a c(boolean z) {
            this.m = z;
            return this;
        }

        public a g(String str) {
            this.p = str;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.c.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public a d(boolean z) {
            this.n = z;
            return this;
        }

        public a h(boolean z) {
            this.q = z;
            return this;
        }
    }

    protected h(a aVar) {
        super(aVar);
        this.a = aVar.p;
        this.b = aVar.q;
    }

    public static a b(k kVar) {
        return new a(kVar);
    }

    public boolean q() {
        return this.a != null;
    }

    public String r() {
        return this.a;
    }

    public boolean s() {
        return this.b;
    }
}
