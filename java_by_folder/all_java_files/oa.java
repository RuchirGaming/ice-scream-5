package com.yandex.mobile.ads.impl;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class oa implements op {
    @Override // com.yandex.mobile.ads.impl.op
    public final void a(long j, int i, int i2, int i3, op.a aVar) {
    }

    @Override // com.yandex.mobile.ads.impl.op
    public final void a(le leVar) {
    }

    @Override // com.yandex.mobile.ads.impl.op
    public final int a(oc ocVar, int i, boolean z) throws InterruptedException, IOException {
        int iA = ocVar.a(i);
        if (iA != -1) {
            return iA;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.yandex.mobile.ads.impl.op
    public final void a(yk ykVar, int i) {
        ykVar.d(i);
    }
}
