package com.yandex.mobile.ads.impl;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class wx implements wi {
    private final wi a;
    private long b;
    private Uri c = Uri.EMPTY;
    private Map<String, List<String>> d = Collections.emptyMap();

    public wx(wi wiVar) {
        this.a = (wi) xu.b(wiVar);
    }

    public final long d() {
        return this.b;
    }

    public final Uri e() {
        return this.c;
    }

    public final Map<String, List<String>> f() {
        return this.d;
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final void a(wz wzVar) {
        this.a.a(wzVar);
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final long a(wk wkVar) throws IOException {
        this.c = wkVar.a;
        this.d = Collections.emptyMap();
        long jA = this.a.a(wkVar);
        this.c = (Uri) xu.b(a());
        this.d = b();
        return jA;
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final int a(byte[] bArr, int i, int i2) throws IOException {
        int iA = this.a.a(bArr, i, i2);
        if (iA != -1) {
            this.b += (long) iA;
        }
        return iA;
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final Uri a() {
        return this.a.a();
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final Map<String, List<String>> b() {
        return this.a.b();
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final void c() throws IOException {
        this.a.c();
    }
}
