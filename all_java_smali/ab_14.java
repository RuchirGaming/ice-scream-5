package com.bytedance.sdk.a.b;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: ResponseBody.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class ab implements Closeable {
    public abstract u a();

    public abstract long b();

    public abstract com.bytedance.sdk.a.a.e d();

    public final InputStream c() {
        return d().f();
    }

    public final String e() throws IOException {
        com.bytedance.sdk.a.a.e eVarD = d();
        try {
            return eVarD.a(com.bytedance.sdk.a.b.a.c.a(eVarD, f()));
        } finally {
            com.bytedance.sdk.a.b.a.c.a(eVarD);
        }
    }

    private Charset f() {
        u uVarA = a();
        return uVarA != null ? uVarA.a(com.bytedance.sdk.a.b.a.c.e) : com.bytedance.sdk.a.b.a.c.e;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        com.bytedance.sdk.a.b.a.c.a(d());
    }

    public static ab a(u uVar, byte[] bArr) {
        return a(uVar, bArr.length, new com.bytedance.sdk.a.a.c().c(bArr));
    }

    public static ab a(final u uVar, final long j, final com.bytedance.sdk.a.a.e eVar) {
        if (eVar == null) {
            throw new NullPointerException("source == null");
        }
        return new ab() { // from class: com.bytedance.sdk.a.b.ab.1
            @Override // com.bytedance.sdk.a.b.ab
            public u a() {
                return uVar;
            }

            @Override // com.bytedance.sdk.a.b.ab
            public long b() {
                return j;
            }

            @Override // com.bytedance.sdk.a.b.ab
            public com.bytedance.sdk.a.a.e d() {
                return eVar;
            }
        };
    }
}
