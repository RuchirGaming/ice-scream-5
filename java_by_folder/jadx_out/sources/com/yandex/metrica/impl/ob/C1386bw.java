package com.yandex.metrica.impl.ob;

import android.util.SparseIntArray;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1386bw implements Dw {
    private final SparseIntArray a = new SparseIntArray();
    private final int b;

    public C1386bw(int i) {
        this.b = i;
    }

    @Override // com.yandex.metrica.impl.ob.Dw
    public void a(C1628kx c1628kx) {
        SparseIntArray sparseIntArray = this.a;
        int i = c1628kx.d;
        sparseIntArray.put(i, sparseIntArray.get(i) + 1);
    }

    public int a(int i) {
        return this.b - ((Integer) C1549hy.a((int) Integer.valueOf(this.a.get(i)), 0)).intValue();
    }
}
