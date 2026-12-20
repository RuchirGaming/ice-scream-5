package com.fyber.inneractive.sdk.player.c.a;

import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class g {
    private static final int[] a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    private static final int[] b = {-1, 8000, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, OpusUtil.SAMPLE_RATE, -1, -1};
    private static final int[] c = {64, 112, 128, PsExtractor.AUDIO_STREAM, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    public static com.fyber.inneractive.sdk.player.c.h a(byte[] bArr, String str, String str2) {
        com.fyber.inneractive.sdk.player.c.k.j jVar = new com.fyber.inneractive.sdk.player.c.k.j(bArr);
        jVar.b(60);
        int i = a[jVar.c(6)];
        int i2 = b[jVar.c(4)];
        int iC = jVar.c(5);
        int[] iArr = c;
        int i3 = iC >= iArr.length ? -1 : (iArr[iC] * 1000) / 2;
        jVar.b(10);
        return com.fyber.inneractive.sdk.player.c.h.a(str, MimeTypes.AUDIO_DTS, i3, -1, i + (jVar.c(2) > 0 ? 1 : 0), i2, null, null, str2);
    }

    public static int a(byte[] bArr) {
        return ((((bArr[5] & 252) >> 2) | ((bArr[4] & 1) << 6)) + 1) * 32;
    }

    public static int a(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        return ((((byteBuffer.get(iPosition + 5) & 252) >> 2) | ((byteBuffer.get(iPosition + 4) & 1) << 6)) + 1) * 32;
    }

    public static int b(byte[] bArr) {
        return (((bArr[7] & 240) >> 4) | ((bArr[5] & 2) << 12) | ((bArr[6] & 255) << 4)) + 1;
    }
}
