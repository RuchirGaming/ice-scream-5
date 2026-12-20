package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class apd {
    private final apk a;
    private final apr b;
    private final arc c;
    private final aqp d;
    private final aqb e;
    private final apg f;
    private final apg g;
    private final a h;
    private apg i;

    static /* synthetic */ apg a(apd apdVar) {
        apdVar.i = null;
        return null;
    }

    public apd(Context context, apq apqVar, avo<apm> avoVar, apk apkVar, aim aimVar, aqh aqhVar) {
        this.a = apkVar;
        this.b = new apr(apqVar);
        this.d = new aqp(apqVar);
        apo apoVar = new apo(aimVar, apqVar);
        apb apbVar = new apb(context, apqVar, avoVar, aimVar, apoVar, aqhVar);
        aqe aqeVar = new aqe(context, aimVar, apqVar, avoVar, apoVar);
        arb arbVar = new arb(apqVar, apkVar);
        arc arcVar = new arc();
        this.c = arcVar;
        this.g = new apg(aimVar, apbVar, arbVar, arcVar);
        this.f = new apg(aimVar, aqeVar, arbVar, this.c);
        byte b2 = 0;
        this.h = new a(this, b2);
        this.e = new aqb(aimVar, new b(this, b2));
    }

    public final void a(aqo aqoVar) {
        this.b.a(this.a);
        this.d.a(aqoVar);
        aqoVar.a().a().setVisibility(0);
        a(this.g);
    }

    public final void b(aqo aqoVar) {
        apg apgVar = this.i;
        if (apgVar != null) {
            apgVar.a(aqoVar);
        }
        this.d.b(aqoVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(apg apgVar) {
        this.i = apgVar;
        apgVar.a(this.h);
        this.i.a();
    }

    private class a implements api {
        @Override // com.yandex.mobile.ads.impl.api
        public final void a() {
        }

        private a() {
        }

        /* synthetic */ a(apd apdVar, byte b) {
            this();
        }

        @Override // com.yandex.mobile.ads.impl.api
        public final void b() {
            apd.a(apd.this);
            apd.this.e.a();
        }
    }

    private class b implements aqd {
        private b() {
        }

        /* synthetic */ b(apd apdVar, byte b) {
            this();
        }

        @Override // com.yandex.mobile.ads.impl.aqd
        public final void a() {
            apd apdVar = apd.this;
            apdVar.a(apdVar.f);
        }
    }
}
