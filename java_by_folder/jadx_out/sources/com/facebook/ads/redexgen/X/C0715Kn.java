package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0715Kn {
    public static final Set<Object> A00 = Collections.newSetFromMap(new WeakHashMap());
    public static final AtomicBoolean A01 = new AtomicBoolean(true);
    public static final AtomicReference<InterfaceC0713Kl> A02 = new AtomicReference<>();

    @SuppressLint({"RethrownThrowableArgument"})
    public static void A00(Throwable th, Object obj) throws Throwable {
        if (A01.get()) {
            A00.add(obj);
            L2.A00().A8g(IronSourceConstants.BN_INSTANCE_LOAD_NO_FILL, th);
            InterfaceC0713Kl interfaceC0713Kl = A02.get();
            if (interfaceC0713Kl != null) {
                interfaceC0713Kl.ADg(th, obj);
                return;
            }
            return;
        }
        throw th;
    }

    public static void A01(boolean z, InterfaceC0713Kl interfaceC0713Kl) {
        A01.set(z);
        A02.set(interfaceC0713Kl);
    }

    public static boolean A02(Object obj) {
        return A00.contains(obj);
    }
}
