package com.tapjoy.internal;

import com.tapjoy.TapjoyConstants;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public enum cu {
    NATIVE(TapjoyConstants.TJC_PLUGIN_NATIVE),
    JAVASCRIPT("javascript"),
    NONE("none");

    private final String d;

    cu(String str) {
        this.d = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.d;
    }
}
