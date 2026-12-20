package com.bytedance.sdk.openadsdk.preload.b;

import java.util.List;

/* JADX INFO: compiled from: RealInterceptorChain.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class i implements b {
    protected e a;
    private int b;
    private List<h> c;
    private d d;

    i(List<h> list, int i, e eVar, d dVar) {
        this.c = list;
        this.b = i;
        this.a = eVar;
        this.d = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.openadsdk.preload.b.b
    public Object a(Object obj) throws Exception {
        d dVar = this.d;
        if (dVar != null) {
            dVar.c = obj;
            this.d.f();
        }
        if (this.b >= this.c.size()) {
            return obj;
        }
        h hVar = this.c.get(this.b);
        Class<? extends d> clsA = hVar.a();
        d dVar2 = (d) this.a.a(clsA);
        if (dVar2 == null) {
            throw new IllegalArgumentException("interceptor == null , index = " + obj + " , class: " + clsA);
        }
        com.bytedance.sdk.openadsdk.preload.b.b.a aVarB = hVar.b();
        i iVar = new i(this.c, this.b + 1, this.a, dVar2);
        dVar2.a(iVar, this.d, obj, aVarB, hVar.c());
        dVar2.d();
        try {
            Object objA_ = dVar2.a_(iVar, obj);
            dVar2.e();
            return objA_;
        } catch (a e) {
            dVar2.c(e.getCause());
            throw e;
        } catch (Throwable th) {
            dVar2.b(th);
            throw new a(th);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.preload.b.b
    public Object a(Class cls) {
        d dVarC = c(cls);
        if (dVarC == null) {
            throw new IllegalArgumentException("can not find pre Interceptor , class:" + cls);
        }
        return dVarC.b;
    }

    @Override // com.bytedance.sdk.openadsdk.preload.b.b
    public Object b(Class cls) {
        d dVarC = c(cls);
        if (dVarC == null) {
            throw new IllegalArgumentException("can not find pre Interceptor , class:" + cls);
        }
        return dVarC.c;
    }

    private d c(Class cls) {
        d dVar = this.d;
        while (dVar != null && dVar.getClass() != cls) {
            dVar = dVar.a;
        }
        return dVar;
    }

    /* JADX INFO: compiled from: RealInterceptorChain.java */
    static final class a extends Exception {
        a(Throwable th) {
            super(th);
        }
    }
}
