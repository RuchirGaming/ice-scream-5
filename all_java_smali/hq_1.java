package com.tapjoy.internal;

import java.util.Arrays;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
abstract class hq implements gn {
    private static final String[] a;

    hq() {
    }

    static {
        String[] strArr = {"reward", "purchase", "custom_action"};
        a = strArr;
        Arrays.sort(strArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tapjoy.internal.gn
    public final void a(go goVar) {
        if (this instanceof gr) {
            gr grVar = (gr) this;
            goVar.a(grVar.a(), grVar.b());
        } else if (this instanceof gs) {
            gs gsVar = (gs) this;
            goVar.a(gsVar.a(), gsVar.b(), gsVar.c(), gsVar.d());
        }
    }

    public static boolean a(String str) {
        return Arrays.binarySearch(a, str) >= 0;
    }

    @Nullable
    public static hq a(String str, bi biVar) {
        if ("reward".equals(str)) {
            return (hq) biVar.a(ia.a);
        }
        if ("purchase".equals(str)) {
            return (hq) biVar.a(hy.a);
        }
        return null;
    }
}
