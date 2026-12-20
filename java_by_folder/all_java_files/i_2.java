package com.my.target;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class i extends com.my.target.b<cp> {
    private final List<bp> i;
    private final ik j;
    private Runnable k;

    static class a implements com.my.target.b.a<cp> {
        private a() {
        }

        @Override // com.my.target.b.a
        public boolean a() {
            return true;
        }

        @Override // com.my.target.b.a
        public c<cp> b() {
            return j.f();
        }

        @Override // com.my.target.b.a
        public d<cp> c() {
            return k.h();
        }

        @Override // com.my.target.b.a
        public e d() {
            return e.e();
        }
    }

    public interface b extends com.my.target.b.InterfaceC0165b {
    }

    private i(com.my.target.a aVar, int i) {
        this(null, aVar, i);
    }

    private i(List<bp> list, com.my.target.a aVar, int i) {
        super(new a(), aVar);
        this.i = list;
        this.j = ik.J(i * 1000);
    }

    public static com.my.target.b<cp> a(com.my.target.a aVar, int i) {
        return new i(aVar, i);
    }

    public static com.my.target.b<cp> a(bp bpVar, com.my.target.a aVar, int i) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(bpVar);
        return new i(arrayList, aVar, i);
    }

    public static com.my.target.b<cp> a(List<bp> list, com.my.target.a aVar, int i) {
        return new i(list, aVar, i);
    }

    @Override // com.my.target.b
    public com.my.target.b<cp> a(Context context) {
        if (this.k == null) {
            this.k = new Runnable() { // from class: com.my.target.i.1
                @Override // java.lang.Runnable
                public void run() {
                    i.this.j.e(i.this.k);
                    i.this.a((cn) null, "ad loading timeout");
                }
            };
        }
        this.j.d(this.k);
        return super.a(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.my.target.b
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public cp b(Context context) {
        Object objB;
        if (this.i != null) {
            objB = a(a(this.i, (cn) null, (c<cn>) this.b.b(), db.cE(), context), context);
        } else {
            objB = super.b(context);
        }
        return (cp) objB;
    }
}
