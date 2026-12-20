package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.impl.no;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public interface nl<T extends no> {
    int c();

    boolean d();

    a e();

    T f();

    Map<String, String> g();

    void h();

    void i();

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nl$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean $default$d(nl nlVar) {
            return false;
        }

        public static <T extends no> void a(nl<T> nlVar, nl<T> nlVar2) {
            if (nlVar == nlVar2) {
                return;
            }
            if (nlVar2 != null) {
                nlVar2.h();
            }
            if (nlVar != null) {
                nlVar.i();
            }
        }
    }

    /* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
    public static class a extends IOException {
        public a(Throwable th) {
            super(th);
        }
    }
}
