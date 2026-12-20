package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.py, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1762py {
    public byte[] a() {
        try {
            return Zx.a(new StringBuilder(Ba.g().e().getPackageName()).reverse().toString());
        } catch (Throwable unused) {
            return new byte[16];
        }
    }

    public byte[] b() {
        try {
            return Zx.a(Ba.g().e().getPackageName());
        } catch (Throwable unused) {
            return new byte[16];
        }
    }
}
