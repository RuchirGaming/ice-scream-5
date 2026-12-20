package com.yandex.mobile.ads.impl;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ta implements ry {
    private final yk a = new yk();
    private final yj b = new yj();
    private yu c;

    @Override // com.yandex.mobile.ads.impl.ry
    public final rx a(sa saVar) {
        ByteBuffer byteBuffer = (ByteBuffer) xu.b(saVar.b);
        if (this.c == null || saVar.f != this.c.c()) {
            yu yuVar = new yu(saVar.d);
            this.c = yuVar;
            yuVar.c(saVar.d - saVar.f);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.a.a(bArrArray, iLimit);
        this.b.a(bArrArray, iLimit);
        this.b.b(39);
        long jC = (((long) this.b.c(1)) << 32) | ((long) this.b.c(32));
        this.b.b(20);
        int iC = this.b.c(12);
        int iC2 = this.b.c(8);
        rx.a tcVar = null;
        this.a.d(14);
        if (iC2 == 0) {
            tcVar = new tc();
        } else if (iC2 == 255) {
            tcVar = sy.a(this.a, iC, jC);
        } else if (iC2 == 4) {
            tcVar = td.a(this.a);
        } else if (iC2 == 5) {
            tcVar = tb.a(this.a, jC, this.c);
        } else if (iC2 == 6) {
            tcVar = te.a(this.a, jC, this.c);
        }
        return tcVar == null ? new rx(new rx.a[0]) : new rx(tcVar);
    }
}
