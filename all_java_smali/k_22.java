package com.bytedance.sdk.openadsdk.preload.a.b;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: Primitives.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class k {
    public static boolean a(Type type) {
        return (type instanceof Class) && ((Class) type).isPrimitive();
    }
}
