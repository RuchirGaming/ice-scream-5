package com.fyber.inneractive.sdk.player.c.k;

import android.util.Pair;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.OpusUtil;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class c {
    private static final byte[] a = {0, 0, 0, 1};
    private static final int[] b = {96000, 88200, 64000, OpusUtil.SAMPLE_RATE, 44100, 32000, 24000, 22050, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 12000, 11025, 8000, 7350};
    private static final int[] c = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static byte[] a(int i, int i2, int i3) {
        return new byte[]{(byte) (((i << 3) & 248) | ((i2 >> 1) & 7)), (byte) (((i2 << 7) & 128) | ((i3 << 3) & 120))};
    }

    public static Pair<Integer, Integer> a(byte[] bArr) {
        j jVar = new j(bArr);
        int iA = a(jVar);
        int iB = b(jVar);
        int iC = jVar.c(4);
        if (iA == 5 || iA == 29) {
            iB = b(jVar);
            if (a(jVar) == 22) {
                iC = jVar.c(4);
            }
        }
        int i = c[iC];
        a.a(i != -1);
        return Pair.create(Integer.valueOf(iB), Integer.valueOf(i));
    }

    public static byte[] a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = a;
        byte[] bArr3 = new byte[bArr2.length + i2];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i, bArr3, a.length, i2);
        return bArr3;
    }

    private static int a(j jVar) {
        int iC = jVar.c(5);
        return iC == 31 ? jVar.c(6) + 32 : iC;
    }

    private static int b(j jVar) {
        int iC = jVar.c(4);
        if (iC == 15) {
            return jVar.c(24);
        }
        a.a(iC < 13);
        return b[iC];
    }
}
