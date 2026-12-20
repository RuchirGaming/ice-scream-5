package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0814Oo {
    public static final Map<String, WeakReference<C0813On>> A00 = new HashMap();

    public static int A00() {
        return A00.size();
    }

    public static C0813On A01(XT xt, AnonymousClass16 anonymousClass16, int i, InterfaceC0811Ol interfaceC0811Ol) {
        C0813On c0813On = new C0813On(xt, anonymousClass16, xt.A00().A08(), i);
        c0813On.A0W(interfaceC0811Ol);
        c0813On.A0e(true);
        A00.put(anonymousClass16.A0V(), new WeakReference<>(c0813On));
        return c0813On;
    }

    @Nullable
    public static C0813On A02(String str) {
        WeakReference<C0813On> weakReference = A00.get(str);
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static void A03(String str) {
        A00.remove(str);
    }
}
