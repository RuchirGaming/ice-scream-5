package com.tapjoy.internal;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class jq {
    public static boolean a(@Nullable Object obj, @Nullable Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static <T> T b(@Nullable T t, @Nullable T t2) {
        return t != null ? t : (T) jr.a(t2);
    }
}
