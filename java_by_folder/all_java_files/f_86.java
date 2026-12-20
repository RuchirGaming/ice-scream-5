package com.fyber.inneractive.sdk.config.a;

import com.tapjoy.TapjoyConstants;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class f implements d {
    String a;
    boolean b;

    public f(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    @Override // com.fyber.inneractive.sdk.config.a.d
    public final boolean a(e eVar) {
        String str = this.a;
        if (str == null) {
            return false;
        }
        if (str.equalsIgnoreCase(TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE)) {
            return !this.b;
        }
        return this.b;
    }

    public final String toString() {
        return String.format("%s - %s include: %b", "os", this.a, Boolean.valueOf(this.b));
    }
}
