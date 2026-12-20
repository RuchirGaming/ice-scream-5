package com.yandex.mobile.ads.impl;

import java.io.EOFException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ok {
    private final yk a = new yk(10);

    public final rx a(oc ocVar, sr.a aVar) throws Throwable {
        rx rxVarA = null;
        int i = 0;
        while (true) {
            try {
                ocVar.d(this.a.a, 0, 10);
                this.a.c(0);
                if (this.a.k() != 4801587) {
                    break;
                }
                this.a.d(3);
                int iT = this.a.t();
                int i2 = iT + 10;
                if (rxVarA == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.a.a, 0, bArr, 0, 10);
                    ocVar.d(bArr, 10, iT);
                    rxVarA = new sr(aVar).a(bArr, i2);
                } else {
                    ocVar.c(iT);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        ocVar.a();
        ocVar.c(i);
        return rxVarA;
    }
}
