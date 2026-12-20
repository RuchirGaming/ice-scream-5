package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.nativeads.NativeGenericAd;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class agq {
    private final Context a;
    private final hg b;
    private final ei c;
    private final ago d;

    public interface b {
        void a(u uVar);

        void a(NativeGenericAd nativeGenericAd);
    }

    public agq(Context context, hg hgVar, ei eiVar) {
        this.a = context.getApplicationContext();
        this.b = hgVar;
        this.c = eiVar;
        hgVar.a(ak.AD);
        this.d = new ago(context);
    }

    public final void a(aa<String> aaVar, b bVar, agr agrVar) {
        this.d.a(aaVar, new a(aaVar, bVar, agrVar));
    }

    private class a implements agr {
        private final aa<String> b;
        private final b c;
        private final agr d;
        private final ahi e = new ahi();

        a(aa<String> aaVar, b bVar, agr agrVar) {
            this.b = aaVar;
            this.c = bVar;
            this.d = agrVar;
        }

        @Override // com.yandex.mobile.ads.impl.agr
        public final void a(alf alfVar) {
            this.d.a(alfVar);
            aa<String> aaVar = this.b;
            b bVar = this.c;
            com.yandex.mobile.ads.nativeads.u uVarA = ahi.a(aaVar);
            new ajp(agq.this.a, agq.this.b, agq.this.c, true).a(agq.this.a, aaVar, alfVar, uVarA, new agn(bVar));
        }

        @Override // com.yandex.mobile.ads.impl.agr
        public final void a(u uVar) {
            this.d.a(uVar);
            this.c.a(uVar);
        }
    }
}
