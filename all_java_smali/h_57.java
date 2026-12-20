package com.fyber.inneractive.sdk.player.c.a;

import android.media.AudioTrack;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.util.Log;
import android.view.Surface;
import com.fyber.inneractive.sdk.player.c.k.t;
import com.fyber.inneractive.sdk.player.c.m;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.google.android.exoplayer2.util.MimeTypes;
import com.ironsource.sdk.constants.Constants;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class h extends com.fyber.inneractive.sdk.player.c.e.b implements com.fyber.inneractive.sdk.player.c.k.g {
    private final d.a j;
    private final e k;
    private boolean l;
    private boolean m;
    private MediaFormat n;
    private int o;
    private int p;
    private long q;
    private boolean r;

    protected static void s() {
    }

    protected static void t() {
    }

    protected static void u() {
    }

    @Override // com.fyber.inneractive.sdk.player.c.a, com.fyber.inneractive.sdk.player.c.n
    public final com.fyber.inneractive.sdk.player.c.k.g c() {
        return this;
    }

    static /* synthetic */ boolean b(h hVar) {
        hVar.r = true;
        return true;
    }

    public h(com.fyber.inneractive.sdk.player.c.e.c cVar) {
        this(cVar, (byte) 0);
    }

    private h(com.fyber.inneractive.sdk.player.c.e.c cVar, byte b) {
        this(cVar, (char) 0);
    }

    private h(com.fyber.inneractive.sdk.player.c.e.c cVar, char c) {
        this(cVar, new c[0]);
    }

    private h(com.fyber.inneractive.sdk.player.c.e.c cVar, c... cVarArr) {
        super(1, cVar, true);
        this.k = new e(cVarArr, new a(this, (byte) 0));
        this.j = new d.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code duplicated, block: B:34:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:38:0x0078  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080  */
    /* JADX WARN: Code duplicated, block: B:42:0x0088  */
    /* JADX WARN: Code duplicated, block: B:43:0x008e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098  */
    /* JADX WARN: Code duplicated, block: B:74:0x0103  */
    /* JADX WARN: Code duplicated, block: B:75:0x0105  */
    /* JADX WARN: Code duplicated, block: B:78:0x010e  */
    /* JADX WARN: Code duplicated, block: B:81:0x013b  */
    /* JADX WARN: Code duplicated, block: B:82:0x014e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0151  */
    /* JADX WARN: Instruction removed from duplicated block: B:81:0x013b, please report this as an issue */
    @Override // com.fyber.inneractive.sdk.player.c.e.b
    public final int a(com.fyber.inneractive.sdk.player.c.e.c cVar, com.fyber.inneractive.sdk.player.c.h hVar) throws com.fyber.inneractive.sdk.player.c.e.d.b {
        int i;
        MediaCodecInfo.AudioCapabilities audioCapabilities;
        String str;
        String str2;
        int maxInputChannelCount;
        boolean z;
        boolean z2;
        String str3 = hVar.f;
        boolean z3 = false;
        if (!com.fyber.inneractive.sdk.player.c.k.h.a(str3)) {
            return 0;
        }
        int i2 = 16;
        int i3 = t.a >= 21 ? 16 : 0;
        if (a(str3) && cVar.a() != null) {
            return i3 | 4 | 3;
        }
        com.fyber.inneractive.sdk.player.c.e.a aVarA = cVar.a(str3, false);
        if (aVarA == null) {
            return 1;
        }
        if (t.a < 21) {
            z3 = true;
        } else if (hVar.s == -1) {
            if (hVar.r != -1) {
                i = hVar.r;
                if (aVarA.e == null) {
                    aVarA.a("channelCount.caps");
                } else {
                    audioCapabilities = aVarA.e.getAudioCapabilities();
                    if (audioCapabilities == null) {
                        aVarA.a("channelCount.aCaps");
                    } else {
                        str = aVarA.a;
                        str2 = aVarA.d;
                        maxInputChannelCount = audioCapabilities.getMaxInputChannelCount();
                        if (maxInputChannelCount <= 1) {
                            if (MimeTypes.AUDIO_AC3.equals(str2)) {
                                i2 = 6;
                            } else if (!MimeTypes.AUDIO_E_AC3.equals(str2)) {
                                i2 = 30;
                            }
                            Log.w(com.google.android.exoplayer2.mediacodec.MediaCodecInfo.TAG, "AssumedMaxChannelAdjustment: " + str + ", [" + maxInputChannelCount + " to " + i2 + Constants.RequestParameters.RIGHT_BRACKETS);
                            maxInputChannelCount = i2;
                        }
                        if (maxInputChannelCount < i) {
                            aVarA.a("channelCount.support, " + i);
                        } else {
                            z = true;
                        }
                        if (z) {
                            z3 = true;
                        }
                    }
                }
                z = false;
                if (z) {
                    z3 = true;
                }
            } else {
                z3 = true;
            }
        } else {
            int i4 = hVar.s;
            if (aVarA.e == null) {
                aVarA.a("sampleRate.caps");
            } else {
                MediaCodecInfo.AudioCapabilities audioCapabilities2 = aVarA.e.getAudioCapabilities();
                if (audioCapabilities2 == null) {
                    aVarA.a("sampleRate.aCaps");
                } else {
                    if (audioCapabilities2.isSampleRateSupported(i4)) {
                        z2 = true;
                    } else {
                        aVarA.a("sampleRate.support, " + i4);
                    }
                    if (z2) {
                        if (hVar.r != -1) {
                            i = hVar.r;
                            if (aVarA.e == null) {
                                aVarA.a("channelCount.caps");
                            } else {
                                audioCapabilities = aVarA.e.getAudioCapabilities();
                                if (audioCapabilities == null) {
                                    aVarA.a("channelCount.aCaps");
                                } else {
                                    str = aVarA.a;
                                    str2 = aVarA.d;
                                    maxInputChannelCount = audioCapabilities.getMaxInputChannelCount();
                                    if (maxInputChannelCount <= 1 && ((t.a < 26 || maxInputChannelCount <= 0) && !MimeTypes.AUDIO_MPEG.equals(str2) && !MimeTypes.AUDIO_AMR_NB.equals(str2) && !MimeTypes.AUDIO_AMR_WB.equals(str2) && !MimeTypes.AUDIO_AAC.equals(str2) && !MimeTypes.AUDIO_VORBIS.equals(str2) && !MimeTypes.AUDIO_OPUS.equals(str2) && !MimeTypes.AUDIO_RAW.equals(str2) && !MimeTypes.AUDIO_FLAC.equals(str2) && !MimeTypes.AUDIO_ALAW.equals(str2) && !MimeTypes.AUDIO_MLAW.equals(str2) && !MimeTypes.AUDIO_MSGSM.equals(str2))) {
                                        if (MimeTypes.AUDIO_AC3.equals(str2)) {
                                            i2 = 6;
                                        } else if (!MimeTypes.AUDIO_E_AC3.equals(str2)) {
                                            i2 = 30;
                                        }
                                        Log.w(com.google.android.exoplayer2.mediacodec.MediaCodecInfo.TAG, "AssumedMaxChannelAdjustment: " + str + ", [" + maxInputChannelCount + " to " + i2 + Constants.RequestParameters.RIGHT_BRACKETS);
                                        maxInputChannelCount = i2;
                                    }
                                    if (maxInputChannelCount < i) {
                                        aVarA.a("channelCount.support, " + i);
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        z3 = true;
                                    }
                                }
                            }
                            z = false;
                            if (z) {
                                z3 = true;
                            }
                        } else {
                            z3 = true;
                        }
                    }
                }
            }
            z2 = false;
            if (z2) {
                if (hVar.r != -1) {
                    i = hVar.r;
                    if (aVarA.e == null) {
                        aVarA.a("channelCount.caps");
                    } else {
                        audioCapabilities = aVarA.e.getAudioCapabilities();
                        if (audioCapabilities == null) {
                            aVarA.a("channelCount.aCaps");
                        } else {
                            str = aVarA.a;
                            str2 = aVarA.d;
                            maxInputChannelCount = audioCapabilities.getMaxInputChannelCount();
                            if (maxInputChannelCount <= 1) {
                                if (MimeTypes.AUDIO_AC3.equals(str2)) {
                                    i2 = 6;
                                } else if (!MimeTypes.AUDIO_E_AC3.equals(str2)) {
                                    i2 = 30;
                                }
                                Log.w(com.google.android.exoplayer2.mediacodec.MediaCodecInfo.TAG, "AssumedMaxChannelAdjustment: " + str + ", [" + maxInputChannelCount + " to " + i2 + Constants.RequestParameters.RIGHT_BRACKETS);
                                maxInputChannelCount = i2;
                            }
                            if (maxInputChannelCount < i) {
                                aVarA.a("channelCount.support, " + i);
                            } else {
                                z = true;
                            }
                            if (z) {
                                z3 = true;
                            }
                        }
                    }
                    z = false;
                    if (z) {
                        z3 = true;
                    }
                } else {
                    z3 = true;
                }
            }
        }
        return i3 | 4 | (z3 ? 3 : 2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b
    public final com.fyber.inneractive.sdk.player.c.e.a a(com.fyber.inneractive.sdk.player.c.e.c cVar, com.fyber.inneractive.sdk.player.c.h hVar, boolean z) throws com.fyber.inneractive.sdk.player.c.e.d.b {
        com.fyber.inneractive.sdk.player.c.e.a aVarA;
        if (a(hVar.f) && (aVarA = cVar.a()) != null) {
            this.l = true;
            return aVarA;
        }
        this.l = false;
        return super.a(cVar, hVar, z);
    }

    private boolean a(String str) {
        e eVar = this.k;
        if (eVar.c != null) {
            if (Arrays.binarySearch(eVar.c.b, e.a(str)) >= 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b
    public final void a(com.fyber.inneractive.sdk.player.c.e.a aVar, MediaCodec mediaCodec, com.fyber.inneractive.sdk.player.c.h hVar, MediaCrypto mediaCrypto) {
        this.m = t.a < 24 && "OMX.SEC.aac.dec".equals(aVar.a) && "samsung".equals(t.c) && (t.b.startsWith("zeroflte") || t.b.startsWith("herolte") || t.b.startsWith("heroqlte"));
        if (this.l) {
            MediaFormat mediaFormatB = hVar.b();
            this.n = mediaFormatB;
            mediaFormatB.setString("mime", MimeTypes.AUDIO_RAW);
            mediaCodec.configure(this.n, (Surface) null, mediaCrypto, 0);
            this.n.setString("mime", hVar.f);
            return;
        }
        mediaCodec.configure(hVar.b(), (Surface) null, mediaCrypto, 0);
        this.n = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b
    public final void a(String str, long j, long j2) {
        d.a aVar = this.j;
        if (aVar.b != null) {
            aVar.a.post(new Runnable() { // from class: com.fyber.inneractive.sdk.player.c.a.d.a.2
                final /* synthetic */ String a;
                final /* synthetic */ long b;
                final /* synthetic */ long c;

                @Override // java.lang.Runnable
                public final void run() {
                }

                AnonymousClass2() {
                    str = str;
                    j = j;
                    j = j2;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b
    public final void b(com.fyber.inneractive.sdk.player.c.h hVar) throws com.fyber.inneractive.sdk.player.c.d {
        super.b(hVar);
        d.a aVar = this.j;
        if (aVar.b != null) {
            aVar.a.post(new Runnable() { // from class: com.fyber.inneractive.sdk.player.c.a.d.a.3
                final /* synthetic */ com.fyber.inneractive.sdk.player.c.h a;

                @Override // java.lang.Runnable
                public final void run() {
                }

                AnonymousClass3() {
                    hVar = hVar;
                }
            });
        }
        this.o = MimeTypes.AUDIO_RAW.equals(hVar.f) ? hVar.t : 2;
        this.p = hVar.r;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b
    public final void a(MediaCodec mediaCodec, MediaFormat mediaFormat) throws com.fyber.inneractive.sdk.player.c.d {
        int[] iArr;
        boolean zA;
        int i;
        int iMax;
        int i2;
        boolean z = this.n != null;
        String string = z ? this.n.getString("mime") : MimeTypes.AUDIO_RAW;
        if (z) {
            mediaFormat = this.n;
        }
        int integer = mediaFormat.getInteger("channel-count");
        int integer2 = mediaFormat.getInteger("sample-rate");
        if (this.m && integer == 6 && (i2 = this.p) < 6) {
            iArr = new int[i2];
            for (int i3 = 0; i3 < this.p; i3++) {
                iArr[i3] = i3;
            }
        } else {
            iArr = null;
        }
        try {
            e eVar = this.k;
            int i4 = this.o;
            boolean z2 = !MimeTypes.AUDIO_RAW.equals(string);
            int iA = z2 ? e.a(string) : i4;
            if (z2) {
                zA = false;
            } else {
                eVar.q = t.b(i4, integer);
                eVar.d.b = iArr;
                zA = false;
                for (c cVar : eVar.e) {
                    try {
                        zA |= cVar.a(integer2, integer, iA);
                        if (cVar.a()) {
                            integer = cVar.b();
                            iA = cVar.c();
                        }
                    } catch (c.a e) {
                        throw new e.c(e);
                    }
                }
                if (zA) {
                    eVar.a();
                }
            }
            int i5 = 252;
            int i6 = 12;
            switch (integer) {
                case 1:
                    i = 4;
                    break;
                case 2:
                    i = 12;
                    break;
                case 3:
                    i = 28;
                    break;
                case 4:
                    i = 204;
                    break;
                case 5:
                    i = 220;
                    break;
                case 6:
                    i = 252;
                    break;
                case 7:
                    i = 1276;
                    break;
                case 8:
                    i = com.fyber.inneractive.sdk.player.c.b.a;
                    break;
                default:
                    throw new e.c("Unsupported channel count: " + integer);
            }
            if (t.a <= 23 && "foster".equals(t.b) && "NVIDIA".equals(t.c)) {
                if (integer != 3 && integer != 5) {
                    i5 = integer != 7 ? i : com.fyber.inneractive.sdk.player.c.b.a;
                }
            }
            if (t.a > 25 || !"fugu".equals(t.b) || !z2 || integer != 1) {
                i6 = i5;
            }
            if (!zA && eVar.h() && eVar.i == iA && eVar.g == integer2 && eVar.h == i6) {
                return;
            }
            eVar.f();
            eVar.i = iA;
            eVar.l = z2;
            eVar.g = integer2;
            eVar.h = i6;
            if (!z2) {
                iA = 2;
            }
            eVar.j = iA;
            eVar.r = t.b(2, integer);
            if (z2) {
                iMax = (eVar.j == 5 || eVar.j == 6) ? CacheDataSink.DEFAULT_BUFFER_SIZE : 49152;
            } else {
                int minBufferSize = AudioTrack.getMinBufferSize(integer2, i6, eVar.j);
                com.fyber.inneractive.sdk.player.c.k.a.b(minBufferSize != -2);
                int i7 = minBufferSize * 4;
                int iB = eVar.r * ((int) eVar.b(250000L));
                iMax = (int) Math.max(minBufferSize, eVar.b(750000L) * ((long) eVar.r));
                if (i7 < iB) {
                    iMax = iB;
                } else if (i7 <= iMax) {
                    iMax = i7;
                }
            }
            eVar.m = iMax;
            eVar.n = z2 ? C.TIME_UNSET : eVar.a(eVar.m / eVar.r);
            eVar.a(eVar.o);
        } catch (e.c e2) {
            throw com.fyber.inneractive.sdk.player.c.d.a(e2, this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b, com.fyber.inneractive.sdk.player.c.a
    public final void a(boolean z) throws com.fyber.inneractive.sdk.player.c.d {
        super.a(z);
        d.a aVar = this.j;
        com.fyber.inneractive.sdk.player.c.b.c cVar = this.i;
        if (aVar.b != null) {
            aVar.a.post(new Runnable() { // from class: com.fyber.inneractive.sdk.player.c.a.d.a.1
                final /* synthetic */ com.fyber.inneractive.sdk.player.c.b.c a;

                @Override // java.lang.Runnable
                public final void run() {
                }

                AnonymousClass1() {
                    cVar = cVar;
                }
            });
        }
        int i = this.a.b;
        if (i != 0) {
            e eVar = this.k;
            com.fyber.inneractive.sdk.player.c.k.a.b(t.a >= 21);
            if (eVar.x && eVar.w == i) {
                return;
            }
            eVar.x = true;
            eVar.w = i;
            eVar.f();
            return;
        }
        e eVar2 = this.k;
        if (eVar2.x) {
            eVar2.x = false;
            eVar2.w = 0;
            eVar2.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b, com.fyber.inneractive.sdk.player.c.a
    public final void a(long j, boolean z) throws com.fyber.inneractive.sdk.player.c.d {
        super.a(j, z);
        this.k.f();
        this.q = j;
        this.r = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b, com.fyber.inneractive.sdk.player.c.a
    public final void n() {
        super.n();
        this.k.b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b, com.fyber.inneractive.sdk.player.c.a
    public final void o() {
        e eVar = this.k;
        eVar.v = false;
        if (eVar.h()) {
            eVar.j();
            eVar.f.a();
        }
        super.o();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b, com.fyber.inneractive.sdk.player.c.a
    public final void p() {
        try {
            e eVar = this.k;
            eVar.f();
            eVar.g();
            for (c cVar : eVar.e) {
                cVar.h();
            }
            eVar.w = 0;
            eVar.v = false;
            try {
                super.p();
            } finally {
                this.i.a();
                this.j.a(this.i);
            }
        } catch (Throwable th) {
            try {
                super.p();
                throw th;
            } finally {
                this.i.a();
                this.j.a(this.i);
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.e.b, com.fyber.inneractive.sdk.player.c.n
    public final boolean r() {
        if (super.r()) {
            e eVar = this.k;
            if (!eVar.h() || (eVar.u && !eVar.d())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.fyber.inneractive.sdk.player.c.e.b, com.fyber.inneractive.sdk.player.c.n
    public final boolean q() {
        return this.k.d() || super.q();
    }

    @Override // com.fyber.inneractive.sdk.player.c.k.g
    public final long v() {
        long jA = this.k.a(r());
        if (jA != Long.MIN_VALUE) {
            if (!this.r) {
                jA = Math.max(this.q, jA);
            }
            this.q = jA;
            this.r = false;
        }
        return this.q;
    }

    @Override // com.fyber.inneractive.sdk.player.c.k.g
    public final m a(m mVar) {
        return this.k.a(mVar);
    }

    @Override // com.fyber.inneractive.sdk.player.c.k.g
    public final m w() {
        return this.k.o;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b
    public final boolean a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws com.fyber.inneractive.sdk.player.c.d {
        if (this.l && (i2 & 2) != 0) {
            mediaCodec.releaseOutputBuffer(i, false);
            return true;
        }
        if (z) {
            mediaCodec.releaseOutputBuffer(i, false);
            this.i.e++;
            e eVar = this.k;
            if (eVar.s == 1) {
                eVar.s = 2;
            }
            return true;
        }
        try {
            if (!this.k.a(byteBuffer, j3)) {
                return false;
            }
            mediaCodec.releaseOutputBuffer(i, false);
            this.i.d++;
            return true;
        } catch (e.d | e.h e) {
            throw com.fyber.inneractive.sdk.player.c.d.a(e, this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b
    public final void x() throws com.fyber.inneractive.sdk.player.c.d {
        try {
            e eVar = this.k;
            if (!eVar.u && eVar.h() && eVar.c()) {
                eVar.f.a(eVar.i());
                eVar.p = 0;
                eVar.u = true;
            }
        } catch (e.h e) {
            throw com.fyber.inneractive.sdk.player.c.d.a(e, this.b);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.a, com.fyber.inneractive.sdk.player.c.e.b
    public final void a(int i, Object obj) throws com.fyber.inneractive.sdk.player.c.d {
        if (i == 2) {
            e eVar = this.k;
            float fFloatValue = ((Float) obj).floatValue();
            if (eVar.t != fFloatValue) {
                eVar.t = fFloatValue;
                eVar.e();
                return;
            }
            return;
        }
        if (i == 3) {
            int iIntValue = ((Integer) obj).intValue();
            e eVar2 = this.k;
            if (eVar2.k != iIntValue) {
                eVar2.k = iIntValue;
                if (eVar2.x) {
                    return;
                }
                eVar2.f();
                eVar2.w = 0;
                return;
            }
            return;
        }
        super.a(i, obj);
    }

    private final class a implements e.f {
        private a() {
        }

        /* synthetic */ a(h hVar, byte b) {
            this();
        }

        @Override // com.fyber.inneractive.sdk.player.c.a.e.f
        public final void a(int i) {
            d.a aVar = h.this.j;
            if (aVar.b != null) {
                aVar.a.post(new Runnable() { // from class: com.fyber.inneractive.sdk.player.c.a.d.a.6
                    final /* synthetic */ int a;

                    @Override // java.lang.Runnable
                    public final void run() {
                    }

                    AnonymousClass6() {
                        i = i;
                    }
                });
            }
            h.s();
        }

        @Override // com.fyber.inneractive.sdk.player.c.a.e.f
        public final void a() {
            h.t();
            h.b(h.this);
        }

        @Override // com.fyber.inneractive.sdk.player.c.a.e.f
        public final void a(int i, long j, long j2) {
            d.a aVar = h.this.j;
            if (aVar.b != null) {
                aVar.a.post(new Runnable() { // from class: com.fyber.inneractive.sdk.player.c.a.d.a.4
                    final /* synthetic */ int a;
                    final /* synthetic */ long b;
                    final /* synthetic */ long c;

                    @Override // java.lang.Runnable
                    public final void run() {
                    }

                    AnonymousClass4() {
                        i = i;
                        j = j;
                        j = j2;
                    }
                });
            }
            h.u();
        }
    }
}
