package com.yandex.mobile.ads.impl;

import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class up extends tz {
    private final uq a;

    public up(List<byte[]> list) {
        super("DvbDecoder");
        yk ykVar = new yk(list.get(0));
        this.a = new uq(ykVar.h(), ykVar.h());
    }

    @Override // com.yandex.mobile.ads.impl.tz
    protected final ub a(byte[] bArr, int i, boolean z) {
        if (z) {
            this.a.a();
        }
        return new ur(this.a.a(bArr, i));
    }
}
