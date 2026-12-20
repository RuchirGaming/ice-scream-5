package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class wr implements wu {
    private final int a;

    public wr() {
        this((byte) 0);
    }

    private wr(byte b) {
        this.a = -1;
    }

    @Override // com.yandex.mobile.ads.impl.wu
    public final long a(IOException iOException, int i) {
        return ((iOException instanceof lk) || (iOException instanceof FileNotFoundException) || (iOException instanceof wv.g)) ? C.TIME_UNSET : Math.min((i - 1) * 1000, 5000);
    }

    @Override // com.yandex.mobile.ads.impl.wu
    public final int a(int i) {
        int i2 = this.a;
        if (i2 == -1) {
            return i == 7 ? 6 : 3;
        }
        return i2;
    }
}
