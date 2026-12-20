package com.my.target;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class s extends com.my.target.b<cs> {
    private final String n;
    private final cs section;

    static class a implements com.my.target.b.a<cs> {
        a() {
        }

        @Override // com.my.target.b.a
        public boolean a() {
            return false;
        }

        @Override // com.my.target.b.a
        public c<cs> b() {
            return t.f();
        }

        @Override // com.my.target.b.a
        public d<cs> c() {
            return u.j();
        }

        @Override // com.my.target.b.a
        public e d() {
            return v.k();
        }
    }

    public interface b extends com.my.target.b.InterfaceC0165b {
    }

    private s(com.my.target.a aVar, cs csVar, String str) {
        super(new a(), aVar);
        this.section = csVar;
        this.n = str;
    }

    public static com.my.target.b<cs> a(com.my.target.a aVar) {
        return new s(aVar, null, null);
    }

    public static com.my.target.b<cs> a(cs csVar, com.my.target.a aVar) {
        return new s(aVar, csVar, null);
    }

    public static com.my.target.b<cs> a(String str, com.my.target.a aVar) {
        return new s(aVar, null, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.my.target.b
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public cs b(Context context) {
        cn cnVarA;
        Object objB;
        if (this.n == null) {
            cnVarA = this.section;
            if (cnVarA == null) {
                objB = super.b(context);
            }
            return (cs) objB;
        }
        cnVarA = this.b.b().a(this.n, bp.p(""), this.section, this.adConfig, context);
        objB = a(cnVarA, context);
        return (cs) objB;
    }
}
