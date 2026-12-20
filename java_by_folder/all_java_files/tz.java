package com.yandex.mobile.ads.impl;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class tz extends ng<uf, ug, ud> implements uc {
    private final String a;

    protected abstract ub a(byte[] bArr, int i, boolean z) throws ud;

    @Override // com.yandex.mobile.ads.impl.uc
    public final void a(long j) {
    }

    @Override // com.yandex.mobile.ads.impl.ng
    protected final /* bridge */ /* synthetic */ void a(nf nfVar) {
        super.a((ug) nfVar);
    }

    protected tz(String str) {
        super(new uf[2], new ug[2]);
        this.a = str;
        e();
    }

    protected final void a(ug ugVar) {
        super.a(ugVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.yandex.mobile.ads.impl.ng
    public ud a(uf ufVar, ug ugVar, boolean z) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) xu.b(ufVar.b);
            ugVar.a(ufVar.d, a(byteBuffer.array(), byteBuffer.limit(), z), ufVar.f);
            ugVar.f();
            return null;
        } catch (ud e) {
            return e;
        }
    }

    @Override // com.yandex.mobile.ads.impl.ng
    protected final /* synthetic */ Exception a(Throwable th) {
        return new ud("Unexpected decode error", th);
    }

    @Override // com.yandex.mobile.ads.impl.ng
    protected final /* synthetic */ nf g() {
        return new ua(this);
    }

    @Override // com.yandex.mobile.ads.impl.ng
    protected final /* synthetic */ ne f() {
        return new uf();
    }
}
