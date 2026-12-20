package com.iab.omid.library.inmobi.adsession;

import com.tapjoy.TapjoyConstants;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public enum Owner {
    NATIVE(TapjoyConstants.TJC_PLUGIN_NATIVE),
    JAVASCRIPT("javascript"),
    NONE("none");

    private final String owner;

    Owner(String str) {
        this.owner = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.owner;
    }
}
