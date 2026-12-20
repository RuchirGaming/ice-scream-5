package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class apg {
    private final aim a;
    private final aph b;
    private final apl c;
    private final arb d;
    private final a e = new a(this, 0);

    public apg(aim aimVar, aph aphVar, arb arbVar, arc arcVar) {
        this.a = aimVar;
        this.b = aphVar;
        this.d = arbVar;
        this.c = new apl(arbVar, arcVar);
    }

    public final void a() {
        this.b.a(this.e);
        this.b.a();
    }

    public final void a(aqo aqoVar) {
        this.b.b();
        arb.b(aqoVar.c().a());
    }

    public final void a(api apiVar) {
        this.e.a(apiVar);
    }

    private class a implements api {
        private api b;

        private a() {
        }

        /* synthetic */ a(apg apgVar, byte b) {
            this();
        }

        final void a(api apiVar) {
            this.b = apiVar;
        }

        @Override // com.yandex.mobile.ads.impl.api
        public final void a() {
            aqo aqoVarA = apg.this.a.a();
            if (aqoVarA != null) {
                apg.this.c.a(aqoVarA);
            }
            api apiVar = this.b;
            if (apiVar != null) {
                apiVar.a();
            }
        }

        @Override // com.yandex.mobile.ads.impl.api
        public final void b() {
            aqo aqoVarA = apg.this.a.a();
            if (aqoVarA != null) {
                arb.b(aqoVarA.c().a());
            }
            api apiVar = this.b;
            if (apiVar != null) {
                apiVar.b();
            }
        }
    }
}
