package com.fyber.inneractive.sdk.config;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class aa {
    public static int a(com.fyber.inneractive.sdk.config.a.s sVar) {
        return sVar != null ? ((com.fyber.inneractive.sdk.config.a.a.f) sVar.a(com.fyber.inneractive.sdk.config.a.a.f.class)).a("load_timeout_wifi", 10) : IAConfigManager.c().a.a("VASTLoadTimeoutWiFi", 10, 1);
    }

    public static int b(com.fyber.inneractive.sdk.config.a.s sVar) {
        return sVar != null ? ((com.fyber.inneractive.sdk.config.a.a.f) sVar.a(com.fyber.inneractive.sdk.config.a.a.f.class)).a("load_timeout_3g", 30) : IAConfigManager.c().a.a("VASTLoadTimeout3G", 30, 1);
    }
}
