package com.bytedance.sdk.a.b.a.c;

import com.bytedance.sdk.a.b.ab;
import com.bytedance.sdk.a.b.u;

/* JADX INFO: compiled from: RealResponseBody.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class h extends ab {
    private final String a;
    private final long b;
    private final com.bytedance.sdk.a.a.e c;

    public h(String str, long j, com.bytedance.sdk.a.a.e eVar) {
        this.a = str;
        this.b = j;
        this.c = eVar;
    }

    @Override // com.bytedance.sdk.a.b.ab
    public u a() {
        String str = this.a;
        if (str != null) {
            return u.a(str);
        }
        return null;
    }

    @Override // com.bytedance.sdk.a.b.ab
    public long b() {
        return this.b;
    }

    @Override // com.bytedance.sdk.a.b.ab
    public com.bytedance.sdk.a.a.e d() {
        return this.c;
    }
}
