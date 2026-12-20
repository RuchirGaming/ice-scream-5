package com.bytedance.sdk.openadsdk.preload.b;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: Interceptor.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class d<IN, OUT> {
    private static AtomicLong d = new AtomicLong();
    d a;
    IN b;
    OUT c;
    private com.bytedance.sdk.openadsdk.preload.b.b.a e;
    private b f;
    private long g;

    protected void a(Object... objArr) {
    }

    public abstract Object a_(b<OUT> bVar, IN in) throws Throwable;

    final void a(b bVar, d dVar, IN in, com.bytedance.sdk.openadsdk.preload.b.b.a aVar, Object[] objArr) {
        this.f = new m(bVar);
        this.a = dVar;
        this.b = in;
        this.e = aVar;
        a();
        a(objArr);
    }

    private void a() {
        d dVar = this.a;
        if (dVar != null) {
            this.g = dVar.g;
            return;
        }
        long andIncrement = d.getAndIncrement();
        this.g = andIncrement;
        if (andIncrement < 0) {
            throw new RuntimeException("Pipeline ID use up!");
        }
    }

    public long c() {
        return this.g;
    }

    final void d() {
        com.bytedance.sdk.openadsdk.preload.b.b.a aVar = this.e;
        if (aVar == null) {
            return;
        }
        aVar.d(this.f, this);
    }

    final void e() {
        com.bytedance.sdk.openadsdk.preload.b.b.a aVar = this.e;
        if (aVar == null) {
            return;
        }
        aVar.f(this.f, this);
    }

    final void f() {
        com.bytedance.sdk.openadsdk.preload.b.b.a aVar = this.e;
        if (aVar == null) {
            return;
        }
        aVar.e(this.f, this);
    }

    final void b(Throwable th) {
        com.bytedance.sdk.openadsdk.preload.b.b.a aVar = this.e;
        if (aVar == null) {
            return;
        }
        aVar.c(this.f, this, th);
    }

    final void c(Throwable th) {
        com.bytedance.sdk.openadsdk.preload.b.b.a aVar = this.e;
        if (aVar == null) {
            return;
        }
        aVar.e(this.f, this, th);
    }

    protected final void d(Throwable th) {
        com.bytedance.sdk.openadsdk.preload.b.b.a aVar = this.e;
        if (aVar == null) {
            return;
        }
        aVar.d(this.f, this, th);
    }
}
