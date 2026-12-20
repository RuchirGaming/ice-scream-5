package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ao {
    private final Context a;
    private final hq b;
    private final je c;
    private final ec d;
    private final ap e = ap.a();
    private final an f = an.a();

    public interface a {
        void a();

        void a(arz arzVar);
    }

    public ao(Context context, hq hqVar, je jeVar) {
        this.a = context.getApplicationContext();
        this.b = hqVar;
        this.c = jeVar;
        this.d = new ec(context);
    }

    public final void a(a aVar) {
        String string;
        if (this.d.a()) {
            aq aqVar = new aq(this.a, this.e, aVar);
            Context context = this.a;
            String strD = this.c.a().d();
            if (TextUtils.isEmpty(strD)) {
                string = null;
            } else {
                hr hrVarA = this.c.a();
                String strD2 = ah.a(hi.a(context)).b(hrVarA.b()).c(hrVarA.c()).a(this.b.a()).b(this.b.b()).a().b(context).a(context, hrVarA.a()).f(context).b().c().d();
                StringBuilder sb = new StringBuilder(strD);
                sb.append(strD.endsWith("/") ? "" : "/");
                sb.append("v1/startup");
                sb.append("?");
                sb.append(strD2);
                string = sb.toString();
            }
            if (!TextUtils.isEmpty(string)) {
                ch chVar = new ch(string, this.d, aqVar);
                chVar.a(this);
                this.f.a(this.a, (arm) chVar);
                return;
            }
            aqVar.a((arz) new r());
            return;
        }
        aVar.a();
    }

    public final void a() {
        this.f.a(this.a, this);
    }
}
