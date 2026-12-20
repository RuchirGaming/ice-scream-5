package com.bytedance.sdk.openadsdk.g.a;

/* JADX INFO: compiled from: BaseStatefulMethod.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class d<P, R> extends com.bytedance.sdk.openadsdk.g.a.b<P, R> {
    private boolean a = true;
    private a b;
    private f c;

    /* JADX INFO: compiled from: BaseStatefulMethod.java */
    interface a {
        void a(Object obj);

        void a(Throwable th);
    }

    /* JADX INFO: compiled from: BaseStatefulMethod.java */
    public interface b {
        d a();
    }

    protected abstract void a(P p, f fVar) throws Exception;

    @Override // com.bytedance.sdk.openadsdk.g.a.b
    public /* bridge */ /* synthetic */ String a() {
        return super.a();
    }

    protected final void a(R r) {
        if (e()) {
            this.b.a(r);
            d();
        }
    }

    protected final void a(Throwable th) {
        if (e()) {
            this.b.a(th);
            d();
        }
    }

    protected final void c() {
        a((Throwable) null);
    }

    protected void d() {
        this.a = false;
        this.c = null;
    }

    void a(P p, f fVar, a aVar) throws Exception {
        this.c = fVar;
        this.b = aVar;
        a(p, fVar);
    }

    private boolean e() {
        if (this.a) {
            return true;
        }
        i.a(new IllegalStateException("Jsb async call already finished: " + a() + ", hashcode: " + hashCode()));
        return false;
    }
}
