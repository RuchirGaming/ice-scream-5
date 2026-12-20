package com.applovin.impl.sdk.e;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class f extends com.applovin.impl.sdk.e.a {
    private final a a;

    public interface a {
        void a(com.applovin.impl.sdk.m.a aVar);
    }

    public f(com.applovin.impl.sdk.k kVar, a aVar) {
        super("TaskCollectAdvertisingId", kVar, true);
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.a(this.b.T().j());
    }
}
