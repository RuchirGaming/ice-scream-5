package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class qi extends qh {
    private a a;
    private int b;
    private boolean c;
    private or.d d;
    private or.b e;

    qi() {
    }

    public static boolean a(yk ykVar) {
        try {
            return or.a(1, ykVar, true);
        } catch (lk unused) {
            return false;
        }
    }

    @Override // com.yandex.mobile.ads.impl.qh
    protected final void a(boolean z) {
        super.a(z);
        if (z) {
            this.a = null;
            this.d = null;
            this.e = null;
        }
        this.b = 0;
        this.c = false;
    }

    @Override // com.yandex.mobile.ads.impl.qh
    protected final void c(long j) {
        super.c(j);
        this.c = j != 0;
        or.d dVar = this.d;
        this.b = dVar != null ? dVar.g : 0;
    }

    @Override // com.yandex.mobile.ads.impl.qh
    protected final long b(yk ykVar) {
        int i;
        if ((ykVar.a[0] & 1) == 1) {
            return -1L;
        }
        byte b = ykVar.a[0];
        a aVar = this.a;
        if (!aVar.d[(b >> 1) & (255 >>> (8 - aVar.e))].a) {
            i = aVar.a.g;
        } else {
            i = aVar.a.h;
        }
        long j = this.c ? (this.b + i) / 4 : 0;
        ykVar.b(ykVar.c() + 4);
        ykVar.a[ykVar.c() - 4] = (byte) (j & 255);
        ykVar.a[ykVar.c() - 3] = (byte) ((j >>> 8) & 255);
        ykVar.a[ykVar.c() - 2] = (byte) ((j >>> 16) & 255);
        ykVar.a[ykVar.c() - 1] = (byte) ((j >>> 24) & 255);
        this.c = true;
        this.b = i;
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x009f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x00a1  */
    @Override // com.yandex.mobile.ads.impl.qh
    protected final boolean a(yk ykVar, long j, qh.a aVar) throws InterruptedException, IOException {
        a aVar2;
        if (this.a != null) {
            return false;
        }
        if (this.d != null) {
            if (this.e == null) {
                this.e = or.a(ykVar, true, true);
            } else {
                byte[] bArr = new byte[ykVar.c()];
                System.arraycopy(ykVar.a, 0, bArr, 0, ykVar.c());
                or.c[] cVarArrA = or.a(ykVar, this.d.b);
                aVar2 = new a(this.d, this.e, bArr, cVarArrA, or.a(cVarArrA.length - 1));
            }
            this.a = aVar2;
            if (aVar2 == null) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.a.a.j);
            arrayList.add(this.a.c);
            aVar.a = le.a(null, MimeTypes.AUDIO_VORBIS, this.a.a.e, -1, this.a.a.b, (int) this.a.a.c, arrayList, null, null);
            return true;
        }
        or.a(1, ykVar, false);
        long jN = ykVar.n();
        int iG = ykVar.g();
        long jN2 = ykVar.n();
        int iP = ykVar.p();
        int iP2 = ykVar.p();
        int iP3 = ykVar.p();
        int iG2 = ykVar.g();
        this.d = new or.d(jN, iG, jN2, iP, iP2, iP3, (int) Math.pow(2.0d, iG2 & 15), (int) Math.pow(2.0d, (iG2 & PsExtractor.VIDEO_STREAM_MASK) >> 4), (ykVar.g() & 1) > 0, Arrays.copyOf(ykVar.a, ykVar.c()));
        aVar2 = null;
        this.a = aVar2;
        if (aVar2 == null) {
            return true;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(this.a.a.j);
        arrayList2.add(this.a.c);
        aVar.a = le.a(null, MimeTypes.AUDIO_VORBIS, this.a.a.e, -1, this.a.a.b, (int) this.a.a.c, arrayList2, null, null);
        return true;
    }

    static final class a {
        public final or.d a;
        public final or.b b;
        public final byte[] c;
        public final or.c[] d;
        public final int e;

        public a(or.d dVar, or.b bVar, byte[] bArr, or.c[] cVarArr, int i) {
            this.a = dVar;
            this.b = bVar;
            this.c = bArr;
            this.d = cVarArr;
            this.e = i;
        }
    }
}
