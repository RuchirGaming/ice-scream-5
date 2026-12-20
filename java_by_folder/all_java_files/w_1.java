package com.my.target;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class w extends com.my.target.b<ct> {

    static class a implements com.my.target.b.a<ct> {
        private a() {
        }

        @Override // com.my.target.b.a
        public boolean a() {
            return false;
        }

        @Override // com.my.target.b.a
        public c<ct> b() {
            return x.f();
        }

        @Override // com.my.target.b.a
        public d<ct> c() {
            return y.l();
        }

        @Override // com.my.target.b.a
        public e d() {
            return e.e();
        }
    }

    public interface b extends com.my.target.b.InterfaceC0165b {
    }

    private w(com.my.target.a aVar) {
        super(new a(), aVar);
    }

    public static com.my.target.b<ct> a(com.my.target.a aVar) {
        return new w(aVar);
    }

    @Override // com.my.target.b
    protected String a(bp bpVar, db dbVar, Context context) {
        if (this.adConfig.getCachePeriod() > 0) {
            ae.a("NativeAppwallAdFactory: check cached data");
            hy hyVarY = hy.Y(context);
            String strA = hyVarY != null ? hyVarY.a(this.adConfig.getSlotId(), this.adConfig.getCachePeriod()) : null;
            if (strA != null) {
                ae.a("NativeAppwallAdFactory: cached data loaded successfully");
                bpVar.s(true);
                return strA;
            }
            ae.a("NativeAppwallAdFactory: no cached data");
        }
        return super.a(bpVar, dbVar, context);
    }
}
