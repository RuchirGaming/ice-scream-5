package com.my.target;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class o extends com.my.target.b<cq> {
    private final cq section;

    static class a implements com.my.target.b.a<cq> {
        private a() {
        }

        @Override // com.my.target.b.a
        public boolean a() {
            return true;
        }

        @Override // com.my.target.b.a
        public c<cq> b() {
            return p.f();
        }

        @Override // com.my.target.b.a
        public d<cq> c() {
            return q.i();
        }

        @Override // com.my.target.b.a
        public e d() {
            return e.e();
        }
    }

    public interface b extends com.my.target.b.InterfaceC0165b {
    }

    private o(com.my.target.a aVar, cq cqVar) {
        super(new a(), aVar);
        this.section = cqVar;
    }

    public static com.my.target.b<cq> a(com.my.target.a aVar) {
        return new o(aVar, null);
    }

    public static com.my.target.b<cq> a(cq cqVar, com.my.target.a aVar) {
        return new o(aVar, cqVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.my.target.b
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public cq b(Context context) {
        cq cqVar = this.section;
        return (cq) (cqVar != null ? a(cqVar, context) : super.b(context));
    }
}
