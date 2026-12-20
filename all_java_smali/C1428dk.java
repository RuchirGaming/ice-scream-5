package com.yandex.metrica.impl.ob;

import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1428dk {
    private final a a;
    private final Gx b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dk$a */
    public static class a {
        C1788qy a(byte[] bArr, byte[] bArr2) {
            return new C1788qy("AES/CBC/PKCS5Padding", bArr, bArr2);
        }
    }

    public C1428dk() {
        this(new a(), new Gx());
    }

    public byte[] a(byte[] bArr, String str) {
        try {
            C1788qy c1788qyA = this.a.a(str.getBytes(), Arrays.copyOfRange(bArr, 0, 16));
            if (C1818sd.a(bArr)) {
                return null;
            }
            return this.b.b(c1788qyA.a(bArr, 16, bArr.length - 16));
        } catch (Throwable unused) {
            return null;
        }
    }

    public C1428dk(a aVar, Gx gx) {
        this.a = aVar;
        this.b = gx;
    }
}
