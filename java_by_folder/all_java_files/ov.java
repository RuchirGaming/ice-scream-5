package com.yandex.mobile.ads.impl;

import android.util.Pair;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ov extends oy {
    private static final int[] b = {5512, 11025, 22050, 44100};
    private boolean c;
    private boolean d;
    private int e;

    public ov(op opVar) {
        super(opVar);
    }

    @Override // com.yandex.mobile.ads.impl.oy
    protected final boolean a(yk ykVar) throws oy.a {
        if (!this.c) {
            int iG = ykVar.g();
            int i = (iG >> 4) & 15;
            this.e = i;
            if (i == 2) {
                this.a.a(le.a(null, MimeTypes.AUDIO_MPEG, -1, -1, 1, b[(iG >> 2) & 3], null, null, null));
                this.d = true;
            } else if (i == 7 || i == 8) {
                this.a.a(le.a(null, this.e == 7 ? MimeTypes.AUDIO_ALAW : MimeTypes.AUDIO_MLAW, -1, -1, 1, 8000, -1, null, null, 0, null));
                this.d = true;
            } else if (i != 10) {
                throw new oy.a("Audio format not supported: " + this.e);
            }
            this.c = true;
        } else {
            ykVar.d(1);
        }
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.oy
    protected final boolean a(yk ykVar, long j) throws lk {
        if (this.e == 2) {
            int iB = ykVar.b();
            this.a.a(ykVar, iB);
            this.a.a(j, 1, iB, 0, null);
            return true;
        }
        int iG = ykVar.g();
        if (iG == 0 && !this.d) {
            int iB2 = ykVar.b();
            byte[] bArr = new byte[iB2];
            ykVar.a(bArr, 0, iB2);
            Pair<Integer, Integer> pairA = xx.a(bArr);
            this.a.a(le.a(null, MimeTypes.AUDIO_AAC, -1, -1, ((Integer) pairA.second).intValue(), ((Integer) pairA.first).intValue(), Collections.singletonList(bArr), null, null));
            this.d = true;
            return false;
        }
        if (this.e == 10 && iG != 1) {
            return false;
        }
        int iB3 = ykVar.b();
        this.a.a(ykVar, iB3);
        this.a.a(j, 1, iB3, 0, null);
        return true;
    }
}
