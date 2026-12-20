package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ago {
    private final Context a;
    private final Executor b = aj.a().b();

    ago(Context context) {
        this.a = context.getApplicationContext();
    }

    final void a(aa<String> aaVar, agr agrVar) {
        this.b.execute(new a(this.a, aaVar, agrVar));
    }

    private static class a implements Runnable {
        private final aa<String> a;
        private final agr b;
        private final agp c;

        a(Context context, aa<String> aaVar, agr agrVar) {
            this.a = aaVar;
            this.b = agrVar;
            this.c = new agp(context);
        }

        @Override // java.lang.Runnable
        public final void run() {
            alf alfVarA = this.c.a(this.a);
            if (alfVarA != null) {
                this.b.a(alfVarA);
            } else {
                this.b.a(y.e);
            }
        }
    }
}
