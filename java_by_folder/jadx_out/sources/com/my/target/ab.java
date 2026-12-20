package com.my.target;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ab extends com.my.target.b<cu> {
    private final cu section;

    public interface a extends com.my.target.b.InterfaceC0165b {
    }

    static class b implements com.my.target.b.a<cu> {
        private b() {
        }

        @Override // com.my.target.b.a
        public boolean a() {
            return false;
        }

        @Override // com.my.target.b.a
        public c<cu> b() {
            return ac.f();
        }

        @Override // com.my.target.b.a
        public d<cu> c() {
            return ad.m();
        }

        @Override // com.my.target.b.a
        public e d() {
            return e.e();
        }
    }

    private ab(com.my.target.a aVar, cu cuVar) {
        super(new b(), aVar);
        this.section = cuVar;
    }

    public static com.my.target.b<cu> a(com.my.target.a aVar) {
        return new ab(aVar, null);
    }

    public static com.my.target.b<cu> a(cu cuVar, com.my.target.a aVar) {
        return new ab(aVar, cuVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.my.target.b
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public cu b(Context context) {
        cu cuVar = this.section;
        return (cu) (cuVar != null ? a(cuVar, context) : super.b(context));
    }
}
