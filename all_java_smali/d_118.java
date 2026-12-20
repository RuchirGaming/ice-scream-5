package com.fyber.inneractive.sdk.player.c.l;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import android.view.Surface;
import com.fyber.inneractive.sdk.player.c.h;
import com.fyber.inneractive.sdk.player.c.k.s;
import com.fyber.inneractive.sdk.player.c.k.t;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.util.MimeTypes;
import com.ironsource.sdk.constants.Constants;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class d extends com.fyber.inneractive.sdk.player.c.e.b {
    private static final int[] k = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private float A;
    private int B;
    private int C;
    private int D;
    private float E;
    private int F;
    private int G;
    private int H;
    private float I;
    private boolean J;
    private int K;
    b j;
    private final e l;
    private final f.a m;
    private final long n;
    private final int o;
    private final boolean p;
    private h[] q;
    private a r;
    private Surface s;
    private int t;
    private boolean u;
    private long v;
    private long w;
    private int x;
    private int y;
    private int z;

    public d(Context context, com.fyber.inneractive.sdk.player.c.e.c cVar, Handler handler, f fVar) {
        this(context, cVar, handler, fVar, (byte) 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private d(Context context, com.fyber.inneractive.sdk.player.c.e.c cVar, Handler handler, f fVar, byte b2) {
        super(2, cVar, false);
        boolean z = false;
        this.n = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        this.o = -1;
        this.l = new e(context);
        this.m = new f.a(handler, fVar);
        if (t.a <= 22 && "foster".equals(t.b) && "NVIDIA".equals(t.c)) {
            z = true;
        }
        this.p = z;
        this.v = C.TIME_UNSET;
        this.B = -1;
        this.C = -1;
        this.E = -1.0f;
        this.A = -1.0f;
        this.t = 1;
        v();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code duplicated, block: B:72:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:91:0x0157  */
    @Override // com.fyber.inneractive.sdk.player.c.e.b
    public final int a(com.fyber.inneractive.sdk.player.c.e.c cVar, h hVar) throws com.fyber.inneractive.sdk.player.c.e.d.b {
        boolean z;
        boolean zA;
        String str;
        String str2 = hVar.f;
        if (!com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
            return 0;
        }
        com.fyber.inneractive.sdk.player.c.c.a aVar = hVar.i;
        if (aVar != null) {
            z = false;
            for (int i = 0; i < aVar.b; i++) {
                z |= aVar.a[i].c;
            }
        } else {
            z = false;
        }
        com.fyber.inneractive.sdk.player.c.e.a aVarA = cVar.a(str2, z);
        if (aVarA == null) {
            return 1;
        }
        String str3 = hVar.c;
        if (str3 == null || aVarA.d == null) {
            zA = true;
        } else {
            if (str3 != null) {
                String strTrim = str3.trim();
                if (strTrim.startsWith("avc1") || strTrim.startsWith("avc3")) {
                    str = MimeTypes.VIDEO_H264;
                } else if (strTrim.startsWith("hev1") || strTrim.startsWith("hvc1")) {
                    str = MimeTypes.VIDEO_H265;
                } else if (strTrim.startsWith("vp9")) {
                    str = MimeTypes.VIDEO_VP9;
                } else if (strTrim.startsWith("vp8")) {
                    str = MimeTypes.VIDEO_VP8;
                } else if (strTrim.startsWith("mp4a")) {
                    str = MimeTypes.AUDIO_AAC;
                } else if (strTrim.startsWith("ac-3") || strTrim.startsWith("dac3")) {
                    str = MimeTypes.AUDIO_AC3;
                } else if (strTrim.startsWith("ec-3") || strTrim.startsWith("dec3")) {
                    str = MimeTypes.AUDIO_E_AC3;
                } else if (strTrim.startsWith("dtsc") || strTrim.startsWith("dtse")) {
                    str = MimeTypes.AUDIO_DTS;
                } else if (strTrim.startsWith("dtsh") || strTrim.startsWith("dtsl")) {
                    str = MimeTypes.AUDIO_DTS_HD;
                } else if (strTrim.startsWith("opus")) {
                    str = MimeTypes.AUDIO_OPUS;
                } else if (strTrim.startsWith("vorbis")) {
                    str = MimeTypes.AUDIO_VORBIS;
                } else {
                    str = null;
                }
            } else {
                str = null;
            }
            if (str != null) {
                if (aVarA.d.equals(str)) {
                    Pair<Integer, Integer> pairA = com.fyber.inneractive.sdk.player.c.e.d.a(str3);
                    if (pairA != null) {
                        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrA = aVarA.a();
                        int length = codecProfileLevelArrA.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 < length) {
                                MediaCodecInfo.CodecProfileLevel codecProfileLevel = codecProfileLevelArrA[i2];
                                if (codecProfileLevel.profile != ((Integer) pairA.first).intValue() || codecProfileLevel.level < ((Integer) pairA.second).intValue()) {
                                    i2++;
                                }
                            } else {
                                aVarA.a("codec.profileLevel, " + str3 + ", " + str);
                            }
                        }
                    }
                    zA = true;
                } else {
                    aVarA.a("codec.mime " + str3 + ", " + str);
                }
                zA = false;
            } else {
                zA = true;
            }
        }
        if (zA && hVar.j > 0 && hVar.k > 0) {
            if (t.a >= 21) {
                zA = aVarA.a(hVar.j, hVar.k, hVar.l);
            } else {
                boolean z2 = hVar.j * hVar.k <= com.fyber.inneractive.sdk.player.c.e.d.b();
                if (!z2) {
                    Log.d("MediaCodecVideoRenderer", "FalseCheck [legacyFrameSize, " + hVar.j + "x" + hVar.k + "] [" + t.e + Constants.RequestParameters.RIGHT_BRACKETS);
                }
                zA = z2;
            }
        }
        return (zA ? 3 : 2) | (aVarA.b ? 8 : 4) | (aVarA.c ? 16 : 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b, com.fyber.inneractive.sdk.player.c.a
    public final void a(boolean z) throws com.fyber.inneractive.sdk.player.c.d {
        super.a(z);
        int i = this.a.b;
        this.K = i;
        this.J = i != 0;
        f.a aVar = this.m;
        com.fyber.inneractive.sdk.player.c.b.c cVar = this.i;
        if (aVar.b != null) {
            aVar.a.post(new Runnable() { // from class: com.fyber.inneractive.sdk.player.c.l.f.a.1
                final /* synthetic */ com.fyber.inneractive.sdk.player.c.b.c a;

                @Override // java.lang.Runnable
                public final void run() {
                }

                AnonymousClass1() {
                    cVar = cVar;
                }
            });
        }
        e eVar = this.l;
        eVar.h = false;
        if (eVar.b) {
            eVar.a.b.sendEmptyMessage(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.a
    public final void a(h[] hVarArr) throws com.fyber.inneractive.sdk.player.c.d {
        this.q = hVarArr;
        super.a(hVarArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b, com.fyber.inneractive.sdk.player.c.a
    public final void a(long j, boolean z) throws com.fyber.inneractive.sdk.player.c.d {
        super.a(j, z);
        u();
        this.y = 0;
        if (z) {
            t();
        } else {
            this.v = C.TIME_UNSET;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.e.b, com.fyber.inneractive.sdk.player.c.n
    public final boolean q() {
        if ((this.u || super.z()) && super.q()) {
            this.v = C.TIME_UNSET;
            return true;
        }
        if (this.v == C.TIME_UNSET) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.v) {
            return true;
        }
        this.v = C.TIME_UNSET;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b, com.fyber.inneractive.sdk.player.c.a
    public final void n() {
        super.n();
        this.x = 0;
        this.w = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b, com.fyber.inneractive.sdk.player.c.a
    public final void o() {
        this.v = C.TIME_UNSET;
        D();
        super.o();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b, com.fyber.inneractive.sdk.player.c.a
    public final void p() {
        this.B = -1;
        this.C = -1;
        this.E = -1.0f;
        this.A = -1.0f;
        v();
        u();
        e eVar = this.l;
        if (eVar.b) {
            eVar.a.b.sendEmptyMessage(2);
        }
        this.j = null;
        try {
            super.p();
        } finally {
            this.i.a();
            this.m.a(this.i);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.a, com.fyber.inneractive.sdk.player.c.e.b
    public final void a(int i, Object obj) throws com.fyber.inneractive.sdk.player.c.d {
        if (i != 1) {
            if (i == 4) {
                this.t = ((Integer) obj).intValue();
                MediaCodec mediaCodec = ((com.fyber.inneractive.sdk.player.c.e.b) this).h;
                if (mediaCodec != null) {
                    mediaCodec.setVideoScalingMode(this.t);
                    return;
                }
                return;
            }
            super.a(i, obj);
            return;
        }
        Surface surface = (Surface) obj;
        if (this.s == surface) {
            if (surface != null) {
                C();
                if (this.u) {
                    this.m.a(this.s);
                    return;
                }
                return;
            }
            return;
        }
        this.s = surface;
        int i2 = this.c;
        if (i2 == 1 || i2 == 2) {
            MediaCodec mediaCodec2 = ((com.fyber.inneractive.sdk.player.c.e.b) this).h;
            if (t.a < 23 || mediaCodec2 == null || surface == null) {
                A();
                y();
            } else {
                mediaCodec2.setOutputSurface(surface);
            }
        }
        if (surface != null) {
            C();
            u();
            if (i2 == 2) {
                t();
                return;
            }
            return;
        }
        v();
        u();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b
    public final boolean z() {
        Surface surface;
        return super.z() && (surface = this.s) != null && surface.isValid();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b
    public final void a(com.fyber.inneractive.sdk.player.c.e.a aVar, MediaCodec mediaCodec, h hVar, MediaCrypto mediaCrypto) throws com.fyber.inneractive.sdk.player.c.e.d.b {
        a aVar2;
        h[] hVarArr = this.q;
        int iMax = hVar.j;
        int iMax2 = hVar.k;
        int iC = c(hVar);
        byte b2 = 0;
        if (hVarArr.length == 1) {
            aVar2 = new a(iMax, iMax2, iC);
        } else {
            boolean z = false;
            for (h hVar2 : hVarArr) {
                if (b(aVar.b, hVar, hVar2)) {
                    z |= hVar2.j == -1 || hVar2.k == -1;
                    iMax = Math.max(iMax, hVar2.j);
                    iMax2 = Math.max(iMax2, hVar2.k);
                    iC = Math.max(iC, c(hVar2));
                }
            }
            if (z) {
                Log.w("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
                Point pointA = a(aVar, hVar);
                if (pointA != null) {
                    iMax = Math.max(iMax, pointA.x);
                    iMax2 = Math.max(iMax2, pointA.y);
                    iC = Math.max(iC, a(hVar.f, iMax, iMax2));
                    Log.w("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
                }
            }
            aVar2 = new a(iMax, iMax2, iC);
        }
        this.r = aVar2;
        boolean z2 = this.p;
        int i = this.K;
        MediaFormat mediaFormatB = hVar.b();
        mediaFormatB.setInteger("max-width", aVar2.a);
        mediaFormatB.setInteger("max-height", aVar2.b);
        if (aVar2.c != -1) {
            mediaFormatB.setInteger("max-input-size", aVar2.c);
        }
        if (z2) {
            mediaFormatB.setInteger("auto-frc", 0);
        }
        if (i != 0) {
            mediaFormatB.setFeatureEnabled("tunneled-playback", true);
            mediaFormatB.setInteger("audio-session-id", i);
        }
        mediaCodec.configure(mediaFormatB, this.s, mediaCrypto, 0);
        if (t.a < 23 || !this.J) {
            return;
        }
        this.j = new b(this, mediaCodec, b2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b
    public final void a(String str, long j, long j2) {
        f.a aVar = this.m;
        if (aVar.b != null) {
            aVar.a.post(new Runnable() { // from class: com.fyber.inneractive.sdk.player.c.l.f.a.2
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
    public final void b(h hVar) throws com.fyber.inneractive.sdk.player.c.d {
        super.b(hVar);
        f.a aVar = this.m;
        if (aVar.b != null) {
            aVar.a.post(new Runnable() { // from class: com.fyber.inneractive.sdk.player.c.l.f.a.3
                final /* synthetic */ h a;

                @Override // java.lang.Runnable
                public final void run() {
                }

                AnonymousClass3() {
                    hVar = hVar;
                }
            });
        }
        this.A = hVar.n == -1.0f ? 1.0f : hVar.n;
        this.z = d(hVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b
    public final void B() {
        if (t.a >= 23 || !this.J) {
            return;
        }
        s();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b
    public final void a(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        int integer;
        int integer2;
        boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        if (z) {
            integer = (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1;
        } else {
            integer = mediaFormat.getInteger("width");
        }
        this.B = integer;
        if (z) {
            integer2 = (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1;
        } else {
            integer2 = mediaFormat.getInteger("height");
        }
        this.C = integer2;
        this.E = this.A;
        if (t.a >= 21) {
            int i = this.z;
            if (i == 90 || i == 270) {
                int i2 = this.B;
                this.B = this.C;
                this.C = i2;
                this.E = 1.0f / this.E;
            }
        } else {
            this.D = this.z;
        }
        mediaCodec.setVideoScalingMode(this.t);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b
    public final boolean a(boolean z, h hVar, h hVar2) {
        return b(z, hVar, hVar2) && hVar2.j <= this.r.a && hVar2.k <= this.r.b && hVar2.g <= this.r.c;
    }

    private void a(MediaCodec mediaCodec, int i) {
        w();
        s.a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, true);
        s.a();
        this.i.d++;
        this.y = 0;
        s();
    }

    private void a(MediaCodec mediaCodec, int i, long j) {
        w();
        s.a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, j);
        s.a();
        this.i.d++;
        this.y = 0;
        s();
    }

    private void t() {
        this.v = this.n > 0 ? SystemClock.elapsedRealtime() + this.n : C.TIME_UNSET;
    }

    private void u() {
        MediaCodec mediaCodec;
        byte b2 = 0;
        this.u = false;
        if (t.a < 23 || !this.J || (mediaCodec = ((com.fyber.inneractive.sdk.player.c.e.b) this).h) == null) {
            return;
        }
        this.j = new b(this, mediaCodec, b2);
    }

    final void s() {
        if (this.u) {
            return;
        }
        this.u = true;
        this.m.a(this.s);
    }

    private void v() {
        this.F = -1;
        this.G = -1;
        this.I = -1.0f;
        this.H = -1;
    }

    private void w() {
        if (this.B == -1 && this.C == -1) {
            return;
        }
        if (this.F == this.B && this.G == this.C && this.H == this.D && this.I == this.E) {
            return;
        }
        this.m.a(this.B, this.C, this.D, this.E);
        this.F = this.B;
        this.G = this.C;
        this.H = this.D;
        this.I = this.E;
    }

    private void C() {
        if (this.F == -1 && this.G == -1) {
            return;
        }
        this.m.a(this.F, this.G, this.H, this.I);
    }

    private void D() {
        if (this.x > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime - this.w;
            f.a aVar = this.m;
            int i = this.x;
            if (aVar.b != null) {
                aVar.a.post(new Runnable() { // from class: com.fyber.inneractive.sdk.player.c.l.f.a.4
                    final /* synthetic */ int a;
                    final /* synthetic */ long b;

                    @Override // java.lang.Runnable
                    public final void run() {
                    }

                    AnonymousClass4() {
                        i = i;
                        j = j;
                    }
                });
            }
            this.x = 0;
            this.w = jElapsedRealtime;
        }
    }

    private static Point a(com.fyber.inneractive.sdk.player.c.e.a aVar, h hVar) throws com.fyber.inneractive.sdk.player.c.e.d.b {
        int i = 0;
        boolean z = hVar.k > hVar.j;
        int i2 = z ? hVar.k : hVar.j;
        int i3 = z ? hVar.j : hVar.k;
        float f = i3 / i2;
        int[] iArr = k;
        int length = iArr.length;
        while (true) {
            Point point = null;
            if (i >= length) {
                break;
            }
            int i4 = iArr[i];
            int i5 = (int) (i4 * f);
            if (i4 <= i2 || i5 <= i3) {
                break;
            }
            if (t.a < 21) {
                int iA = t.a(i4, 16) * 16;
                int iA2 = t.a(i5, 16) * 16;
                if (iA * iA2 <= com.fyber.inneractive.sdk.player.c.e.d.b()) {
                    int i6 = z ? iA2 : iA;
                    if (!z) {
                        iA = iA2;
                    }
                    return new Point(i6, iA);
                }
            } else {
                int i7 = z ? i5 : i4;
                if (!z) {
                    i4 = i5;
                }
                if (aVar.e == null) {
                    aVar.a("align.caps");
                } else {
                    MediaCodecInfo.VideoCapabilities videoCapabilities = aVar.e.getVideoCapabilities();
                    if (videoCapabilities == null) {
                        aVar.a("align.vCaps");
                    } else {
                        int widthAlignment = videoCapabilities.getWidthAlignment();
                        int heightAlignment = videoCapabilities.getHeightAlignment();
                        point = new Point(t.a(i7, widthAlignment) * widthAlignment, t.a(i4, heightAlignment) * heightAlignment);
                    }
                }
                if (aVar.a(point.x, point.y, hVar.l)) {
                    return point;
                }
            }
            i++;
        }
        return null;
    }

    private static int c(h hVar) {
        if (hVar.g != -1) {
            return hVar.g;
        }
        return a(hVar.f, hVar.j, hVar.k);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d  */
    private static int a(String str, int i, int i2) {
        byte b2;
        int iA;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        int i3 = 4;
        switch (str) {
            case "video/3gpp":
                b2 = 0;
                break;
            case "video/hevc":
                b2 = 4;
                break;
            case "video/mp4v-es":
                b2 = 1;
                break;
            case "video/avc":
                b2 = 2;
                break;
            case "video/x-vnd.on2.vp8":
                b2 = 3;
                break;
            case "video/x-vnd.on2.vp9":
                b2 = 5;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0 || b2 == 1) {
            iA = i * i2;
            i3 = 2;
        } else if (b2 != 2) {
            if (b2 == 3) {
                iA = i * i2;
                i3 = 2;
            } else {
                if (b2 != 4 && b2 != 5) {
                    return -1;
                }
                iA = i * i2;
            }
        } else {
            if ("BRAVIA 4K 2015".equals(t.d)) {
                return -1;
            }
            iA = t.a(i, 16) * t.a(i2, 16) * 16 * 16;
            i3 = 2;
        }
        return (iA * 3) / (i3 * 2);
    }

    private static boolean b(boolean z, h hVar, h hVar2) {
        if (!hVar.f.equals(hVar2.f) || d(hVar) != d(hVar2)) {
            return false;
        }
        if (z) {
            return true;
        }
        return hVar.j == hVar2.j && hVar.k == hVar2.k;
    }

    private static int d(h hVar) {
        if (hVar.m == -1) {
            return 0;
        }
        return hVar.m;
    }

    protected static final class a {
        public final int a;
        public final int b;
        public final int c;

        public a(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    private final class b implements MediaCodec.OnFrameRenderedListener {
        /* synthetic */ b(d dVar, MediaCodec mediaCodec, byte b) {
            this(mediaCodec);
        }

        private b(MediaCodec mediaCodec) {
            mediaCodec.setOnFrameRenderedListener(this, new Handler());
        }

        @Override // android.media.MediaCodec.OnFrameRenderedListener
        public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
            if (this != d.this.j) {
                return;
            }
            d.this.s();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.player.c.e.b
    public final boolean a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) {
        long j4;
        long j5;
        long j6;
        if (!z) {
            if (!this.u) {
                if (t.a >= 21) {
                    a(mediaCodec, i, System.nanoTime());
                } else {
                    a(mediaCodec, i);
                }
                return true;
            }
            if (this.c != 2) {
                return false;
            }
            long jElapsedRealtime = (j3 - j) - ((SystemClock.elapsedRealtime() * 1000) - j2);
            long jNanoTime = System.nanoTime();
            long j7 = (jElapsedRealtime * 1000) + jNanoTime;
            e eVar = this.l;
            long j8 = j3 * 1000;
            if (eVar.h) {
                if (j3 != eVar.e) {
                    eVar.k++;
                    eVar.f = eVar.g;
                }
                if (eVar.k >= 6) {
                    long j9 = eVar.f + ((j8 - eVar.j) / eVar.k);
                    if (eVar.a(j9, j7)) {
                        eVar.h = false;
                    } else {
                        long j10 = (eVar.i + j9) - eVar.j;
                        j4 = j9;
                        j5 = j10;
                    }
                } else if (eVar.a(j8, j7)) {
                    eVar.h = false;
                }
                j4 = j8;
                j5 = j7;
            } else {
                j4 = j8;
                j5 = j7;
            }
            if (!eVar.h) {
                eVar.j = j8;
                eVar.i = j7;
                eVar.k = 0L;
                eVar.h = true;
            }
            eVar.e = j3;
            eVar.g = j4;
            if (eVar.a != null && eVar.a.a != 0) {
                long j11 = eVar.a.a;
                long j12 = eVar.c;
                long j13 = j11 + (((j5 - j11) / j12) * j12);
                if (j5 <= j13) {
                    j6 = j13 - j12;
                } else {
                    j13 = j12 + j13;
                    j6 = j13;
                }
                if (j13 - j5 >= j5 - j6) {
                    j13 = j6;
                }
                j5 = j13 - eVar.d;
            }
            long j14 = (j5 - jNanoTime) / 1000;
            if (!(j14 < -30000)) {
                if (t.a >= 21) {
                    if (j14 >= 50000) {
                        return false;
                    }
                    a(mediaCodec, i, j5);
                    return true;
                }
                if (j14 >= 30000) {
                    return false;
                }
                if (j14 > 11000) {
                    try {
                        Thread.sleep((j14 - 10000) / 1000);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                a(mediaCodec, i);
                return true;
            }
            s.a("dropVideoBuffer");
            mediaCodec.releaseOutputBuffer(i, false);
            s.a();
            this.i.f++;
            this.x++;
            this.y++;
            this.i.g = Math.max(this.y, this.i.g);
            if (this.x != this.o) {
                return true;
            }
            D();
            return true;
        }
        s.a("skipVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        s.a();
        this.i.e++;
        return true;
    }
}
