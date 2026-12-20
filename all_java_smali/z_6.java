package com.bytedance.sdk.a.b;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: RequestBody.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class z {
    public abstract u a();

    public abstract void a(com.bytedance.sdk.a.a.d dVar) throws IOException;

    public long b() throws IOException {
        return -1L;
    }

    public static z a(u uVar, String str) {
        Charset charsetA = com.bytedance.sdk.a.b.a.c.e;
        if (uVar != null && (charsetA = uVar.a()) == null) {
            charsetA = com.bytedance.sdk.a.b.a.c.e;
            uVar = u.a(uVar + "; charset=utf-8");
        }
        return a(uVar, str.getBytes(charsetA));
    }

    public static z a(u uVar, byte[] bArr) {
        return a(uVar, bArr, 0, bArr.length);
    }

    public static z a(final u uVar, final byte[] bArr, final int i, final int i2) {
        if (bArr == null) {
            throw new NullPointerException("content == null");
        }
        com.bytedance.sdk.a.b.a.c.a(bArr.length, i, i2);
        return new z() { // from class: com.bytedance.sdk.a.b.z.1
            @Override // com.bytedance.sdk.a.b.z
            public u a() {
                return uVar;
            }

            @Override // com.bytedance.sdk.a.b.z
            public long b() {
                return i2;
            }

            @Override // com.bytedance.sdk.a.b.z
            public void a(com.bytedance.sdk.a.a.d dVar) throws IOException {
                dVar.c(bArr, i, i2);
            }
        };
    }
}
