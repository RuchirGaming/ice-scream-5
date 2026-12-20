package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class qg extends qh {
    private static final byte[] a = {79, 112, 117, 115, 72, 101, 97, 100};
    private boolean b;

    qg() {
    }

    public static boolean a(yk ykVar) {
        int iB = ykVar.b();
        byte[] bArr = a;
        if (iB < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        ykVar.a(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, a);
    }

    @Override // com.yandex.mobile.ads.impl.qh
    protected final void a(boolean z) {
        super.a(z);
        if (z) {
            this.b = false;
        }
    }

    @Override // com.yandex.mobile.ads.impl.qh
    protected final long b(yk ykVar) {
        int i;
        byte[] bArr = ykVar.a;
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
        return b(((long) i4) * ((long) i));
    }

    @Override // com.yandex.mobile.ads.impl.qh
    protected final boolean a(yk ykVar, long j, qh.a aVar) {
        if (!this.b) {
            byte[] bArrCopyOf = Arrays.copyOf(ykVar.a, ykVar.c());
            int i = bArrCopyOf[9] & 255;
            int i2 = ((bArrCopyOf[11] & 255) << 8) | (bArrCopyOf[10] & 255);
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(bArrCopyOf);
            a(arrayList, i2);
            a(arrayList, 3840);
            aVar.a = le.a(null, MimeTypes.AUDIO_OPUS, -1, -1, i, OpusUtil.SAMPLE_RATE, arrayList, null, null);
            this.b = true;
            return true;
        }
        boolean z = ykVar.o() == 1332770163;
        ykVar.c(0);
        return z;
    }

    private static void a(List<byte[]> list, int i) {
        list.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong((((long) i) * C.NANOS_PER_SECOND) / 48000).array());
    }
}
