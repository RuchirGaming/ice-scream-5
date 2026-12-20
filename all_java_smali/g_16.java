package com.bytedance.sdk.a.b.a.c;

import com.bytedance.sdk.a.b.aa;
import com.bytedance.sdk.a.b.p;
import com.bytedance.sdk.a.b.t;
import com.bytedance.sdk.a.b.y;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: RealInterceptorChain.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class g implements t.a {
    private final List<t> a;
    private final com.bytedance.sdk.a.b.a.b.g b;
    private final c c;
    private final com.bytedance.sdk.a.b.a.b.c d;
    private final int e;
    private final y f;
    private final com.bytedance.sdk.a.b.e g;
    private final p h;
    private final int i;
    private final int j;
    private final int k;
    private int l;

    public g(List<t> list, com.bytedance.sdk.a.b.a.b.g gVar, c cVar, com.bytedance.sdk.a.b.a.b.c cVar2, int i, y yVar, com.bytedance.sdk.a.b.e eVar, p pVar, int i2, int i3, int i4) {
        this.a = list;
        this.d = cVar2;
        this.b = gVar;
        this.c = cVar;
        this.e = i;
        this.f = yVar;
        this.g = eVar;
        this.h = pVar;
        this.i = i2;
        this.j = i3;
        this.k = i4;
    }

    public com.bytedance.sdk.a.b.i e() {
        return this.d;
    }

    @Override // com.bytedance.sdk.a.b.t.a
    public int b() {
        return this.i;
    }

    @Override // com.bytedance.sdk.a.b.t.a
    public int c() {
        return this.j;
    }

    @Override // com.bytedance.sdk.a.b.t.a
    public int d() {
        return this.k;
    }

    public com.bytedance.sdk.a.b.a.b.g f() {
        return this.b;
    }

    public c g() {
        return this.c;
    }

    public com.bytedance.sdk.a.b.e h() {
        return this.g;
    }

    public p i() {
        return this.h;
    }

    @Override // com.bytedance.sdk.a.b.t.a
    public y a() {
        return this.f;
    }

    @Override // com.bytedance.sdk.a.b.t.a
    public aa a(y yVar) throws IOException {
        return a(yVar, this.b, this.c, this.d);
    }

    public aa a(y yVar, com.bytedance.sdk.a.b.a.b.g gVar, c cVar, com.bytedance.sdk.a.b.a.b.c cVar2) throws IOException {
        if (this.e >= this.a.size()) {
            throw new AssertionError();
        }
        this.l++;
        if (this.c != null && !this.d.a(yVar.a())) {
            throw new IllegalStateException("network interceptor " + this.a.get(this.e - 1) + " must retain the same host and port");
        }
        if (this.c != null && this.l > 1) {
            throw new IllegalStateException("network interceptor " + this.a.get(this.e - 1) + " must call proceed() exactly once");
        }
        g gVar2 = new g(this.a, gVar, cVar, cVar2, this.e + 1, yVar, this.g, this.h, this.i, this.j, this.k);
        t tVar = this.a.get(this.e);
        aa aaVarA = tVar.a(gVar2);
        if (cVar != null && this.e + 1 < this.a.size() && gVar2.l != 1) {
            throw new IllegalStateException("network interceptor " + tVar + " must call proceed() exactly once");
        }
        if (aaVarA == null) {
            throw new NullPointerException("interceptor " + tVar + " returned null");
        }
        if (aaVarA.h() != null) {
            return aaVarA;
        }
        throw new IllegalStateException("interceptor " + tVar + " returned a response with no body");
    }
}
