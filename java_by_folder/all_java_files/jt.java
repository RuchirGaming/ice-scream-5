package com.tapjoy.internal;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class jt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X extends java.lang.Throwable */
    private static <X extends Throwable> void a(@Nullable Throwable th, Class<X> cls) throws X {
        if (th != null && cls.isInstance(th)) {
            throw cls.cast(th);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    private static void b(@Nullable Throwable th) throws X {
        a(th, Error.class);
        a(th, RuntimeException.class);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    public static RuntimeException a(Throwable th) throws X {
        b((Throwable) jr.a(th));
        throw new RuntimeException(th);
    }
}
