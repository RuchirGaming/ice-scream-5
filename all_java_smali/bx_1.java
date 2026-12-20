package com.tapjoy.internal;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class bx<Result> implements Runnable {
    private final bv<Result> a;

    @Nullable
    private final ca<Result> b;

    protected bx(bv<Result> bvVar, @Nullable ca<Result> caVar) {
        this.a = bvVar;
        this.b = caVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Result resultF = this.a.f();
            ca<Result> caVar = this.b;
            if (caVar == null || (caVar instanceof cb)) {
                return;
            }
            caVar.a(this.a, resultF);
        } catch (Throwable unused) {
            ca<Result> caVar2 = this.b;
            if (caVar2 == null || (caVar2 instanceof cb)) {
                return;
            }
            caVar2.a(this.a);
        }
    }
}
