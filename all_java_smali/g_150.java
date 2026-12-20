package com.fyber.inneractive.sdk.player.c.d.e;

import com.fyber.inneractive.sdk.player.c.k.t;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class g extends h {
    private static final int a = t.e("Opus");
    private static final byte[] d = {79, 112, 117, 115, 72, 101, 97, 100};
    private boolean e;

    g() {
    }

    public static boolean b(com.fyber.inneractive.sdk.player.c.k.k kVar) {
        int iB = kVar.b();
        byte[] bArr = d;
        if (iB < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        kVar.a(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, d);
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.e.h
    protected final void a(boolean z) {
        super.a(z);
        if (z) {
            this.e = false;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.e.h
    protected final long a(com.fyber.inneractive.sdk.player.c.k.k kVar) {
        int i;
        byte[] bArr = kVar.a;
        int i2 = bArr[0] & 255;
        int i3 = i2 & 3;
        int i4 = 2;
        if (i3 == 0) {
            i4 = 1;
        } else if (i3 != 1 && i3 != 2) {
            i4 = bArr[1] & 63;
        }
        int i5 = i2 >> 3;
        int i6 = i5 & 3;
        if (i5 >= 16) {
            i = 2500 << i6;
        } else if (i5 >= 12) {
            i = 10000 << (i6 & 1);
        } else {
            i = i6 == 3 ? 60000 : 10000 << i6;
        }
        return b(i4 * i);
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.e.h
    protected final boolean a(com.fyber.inneractive.sdk.player.c.k.k kVar, long j, h.a aVar) throws InterruptedException, IOException {
        if (!this.e) {
            byte[] bArrCopyOf = Arrays.copyOf(kVar.a, kVar.c);
            int i = bArrCopyOf[9] & 255;
            int i2 = ((bArrCopyOf[11] & 255) << 8) | (bArrCopyOf[10] & 255);
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(bArrCopyOf);
            a(arrayList, i2);
            a(arrayList, 3840);
            aVar.a = com.fyber.inneractive.sdk.player.c.h.a(null, MimeTypes.AUDIO_OPUS, -1, -1, i, OpusUtil.SAMPLE_RATE, arrayList, null, null);
            this.e = true;
            return true;
        }
        boolean z = kVar.j() == a;
        kVar.c(0);
        return z;
    }

    private static void a(List<byte[]> list, int i) {
        list.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong((((long) i) * C.NANOS_PER_SECOND) / 48000).array());
    }
}
