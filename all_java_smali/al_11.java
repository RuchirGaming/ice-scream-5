package com.fyber.inneractive.sdk.util;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class al {
    public static boolean a(String str) {
        String strE = com.fyber.inneractive.sdk.config.f.e();
        return strE != null && strE.trim().length() > 0 && str != null && str.toLowerCase().startsWith("fyberInternalTesting".toLowerCase()) && str.contains("crash");
    }
}
