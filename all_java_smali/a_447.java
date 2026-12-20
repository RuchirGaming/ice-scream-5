package com.bytedance.sdk.openadsdk.preload.a.b;

/* JADX INFO: compiled from: $Gson$Preconditions.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class a {
    public static <T> T a(T t) {
        if (t != null) {
            return t;
        }
        throw null;
    }

    public static void a(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }
}
