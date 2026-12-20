package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.DtsUtil;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.ironsource.sdk.constants.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class yc {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;
    public final a k;
    private final rx l;

    private static int a(int i) {
        switch (i) {
            case 8000:
                return 4;
            case AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND /* 16000 */:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case OpusUtil.SAMPLE_RATE /* 48000 */:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND /* 192000 */:
                return 3;
            default:
                return -1;
        }
    }

    private static int b(int i) {
        if (i == 8) {
            return 1;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i != 20) {
            return i != 24 ? -1 : 6;
        }
        return 5;
    }

    public static class a {
        public final long[] a;
        public final long[] b;

        public a(long[] jArr, long[] jArr2) {
            this.a = jArr;
            this.b = jArr2;
        }
    }

    public yc(byte[] bArr, int i) {
        yj yjVar = new yj(bArr);
        yjVar.a(i * 8);
        this.a = yjVar.c(16);
        this.b = yjVar.c(16);
        this.c = yjVar.c(24);
        this.d = yjVar.c(24);
        int iC = yjVar.c(20);
        this.e = iC;
        this.f = a(iC);
        this.g = yjVar.c(3) + 1;
        int iC2 = yjVar.c(5) + 1;
        this.h = iC2;
        this.i = b(iC2);
        this.j = yw.b(yjVar.c(4), yjVar.c(32));
        this.k = null;
        this.l = null;
    }

    private yc(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, a aVar, rx rxVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = a(i5);
        this.g = i6;
        this.h = i7;
        this.i = b(i7);
        this.j = j;
        this.k = aVar;
        this.l = rxVar;
    }

    public final long a() {
        long j = this.j;
        return j == 0 ? C.TIME_UNSET : (j * 1000000) / ((long) this.e);
    }

    public final long a(long j) {
        return yw.a((j * ((long) this.e)) / 1000000, 0L, this.j - 1);
    }

    public final le a(byte[] bArr, rx rxVar) {
        bArr[4] = -128;
        int i = this.d;
        int i2 = i > 0 ? i : -1;
        rx rxVarA = a(rxVar);
        int i3 = this.h;
        int i4 = this.e;
        int i5 = this.g;
        return le.a(null, MimeTypes.AUDIO_FLAC, i3 * i4 * i5, i2, i5, i4, -1, 0, 0, Collections.singletonList(bArr), null, 0, null, rxVarA);
    }

    private rx a(rx rxVar) {
        rx rxVar2 = this.l;
        return rxVar2 == null ? rxVar : rxVar2.a(rxVar);
    }

    public final yc a(a aVar) {
        return new yc(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, aVar, this.l);
    }

    public final yc a(List<String> list) {
        return new yc(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, this.k, a(a(list, (List<sg>) Collections.emptyList())));
    }

    public final yc b(List<sg> list) {
        return new yc(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, this.k, a(a((List<String>) Collections.emptyList(), list)));
    }

    private static rx a(List<String> list, List<sg> list2) {
        if (list.isEmpty() && list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            String[] strArrB = yw.b(str, Constants.RequestParameters.EQUAL);
            if (strArrB.length != 2) {
                ye.c("FlacStreamMetadata", "Failed to parse Vorbis comment: ".concat(String.valueOf(str)));
            } else {
                arrayList.add(new sh(strArrB[0], strArrB[1]));
            }
        }
        arrayList.addAll(list2);
        if (arrayList.isEmpty()) {
            return null;
        }
        return new rx(arrayList);
    }
}
