package com.bytedance.sdk.openadsdk.preload.a.b.b;

import com.bytedance.sdk.openadsdk.preload.a.b.e;
import java.lang.reflect.AccessibleObject;

/* JADX INFO: compiled from: ReflectionAccessor.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class b {
    private static final b a;

    public abstract void a(AccessibleObject accessibleObject);

    static {
        a = e.a() < 9 ? new a() : new c();
    }

    public static b a() {
        return a;
    }
}
