package com.yandex.mobile.ads.impl;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class se implements ry {
    @Override // com.yandex.mobile.ads.impl.ry
    public final rx a(sa saVar) {
        ByteBuffer byteBuffer = (ByteBuffer) xu.b(saVar.b);
        yk ykVar = new yk(byteBuffer.array(), byteBuffer.limit());
        return new rx(new sd((String) xu.b(ykVar.x()), (String) xu.b(ykVar.x()), ykVar.m(), ykVar.m(), Arrays.copyOfRange(ykVar.a, ykVar.d(), ykVar.c())));
    }
}
