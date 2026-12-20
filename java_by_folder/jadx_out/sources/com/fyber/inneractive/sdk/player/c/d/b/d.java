package com.fyber.inneractive.sdk.player.c.d.b;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import android.util.SparseArray;
import com.fyber.inneractive.sdk.player.c.d.g;
import com.fyber.inneractive.sdk.player.c.d.h;
import com.fyber.inneractive.sdk.player.c.d.i;
import com.fyber.inneractive.sdk.player.c.d.l;
import com.fyber.inneractive.sdk.player.c.d.m;
import com.fyber.inneractive.sdk.player.c.d.n;
import com.fyber.inneractive.sdk.player.c.k.k;
import com.fyber.inneractive.sdk.player.c.k.t;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class d implements com.fyber.inneractive.sdk.player.c.d.f {
    int[] A;
    int B;
    int C;
    int D;
    boolean E;
    h F;
    private final com.fyber.inneractive.sdk.player.c.d.b.b J;
    private final k K;
    private final k L;
    private final k M;
    private final k N;
    private final k O;
    private final k P;
    private final k Q;
    private ByteBuffer R;
    private long S;
    private int T;
    private boolean U;
    private boolean V;
    private boolean W;
    private boolean X;
    private byte Y;
    private int Z;
    private int aa;
    private int ab;
    private boolean ac;
    final f b;
    final SparseArray<b> c;
    final boolean d;
    final k e;
    final k f;
    long g;
    long h;
    long i;
    long j;
    long k;
    b l;
    boolean m;
    int n;
    long o;
    boolean p;
    long q;
    long r;
    com.fyber.inneractive.sdk.player.c.k.f s;
    com.fyber.inneractive.sdk.player.c.k.f t;
    boolean u;
    int v;
    long w;
    long x;
    int y;
    int z;
    public static final i a = new i() { // from class: com.fyber.inneractive.sdk.player.c.d.b.d.1
        @Override // com.fyber.inneractive.sdk.player.c.d.i
        public final com.fyber.inneractive.sdk.player.c.d.f[] a() {
            return new com.fyber.inneractive.sdk.player.c.d.f[]{new d()};
        }
    };
    private static final byte[] G = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] H = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
    private static final UUID I = new UUID(72057594037932032L, -9223371306706625679L);

    static int a(int i) {
        switch (i) {
            case 131:
            case 136:
            case 155:
            case 159:
            case 176:
            case 179:
            case 186:
            case 215:
            case 231:
            case 241:
            case 251:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 22186:
            case 22203:
            case 25188:
            case 2352003:
            case 2807729:
                return 2;
            case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
            case 17026:
            case 2274716:
                return 3;
            case 160:
            case 174:
            case 183:
            case 187:
            case 224:
            case 225:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case 161:
            case 163:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case 181:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
                return 5;
            default:
                return 0;
        }
    }

    static boolean b(int i) {
        return i == 357149030 || i == 524531317 || i == 475249515 || i == 374648427;
    }

    public d() {
        this(0);
    }

    public d(int i) {
        this(new com.fyber.inneractive.sdk.player.c.d.b.a(), i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private d(com.fyber.inneractive.sdk.player.c.d.b.b bVar, int i) {
        this.h = -1L;
        this.i = C.TIME_UNSET;
        this.j = C.TIME_UNSET;
        this.k = C.TIME_UNSET;
        this.q = -1L;
        this.S = -1L;
        this.r = C.TIME_UNSET;
        this.J = bVar;
        bVar.a(new a(this, 0 == true ? 1 : 0));
        this.d = (i & 1) == 0;
        this.b = new f();
        this.c = new SparseArray<>();
        this.e = new k(4);
        this.M = new k(ByteBuffer.allocate(4).putInt(-1).array());
        this.f = new k(4);
        this.K = new k(com.fyber.inneractive.sdk.player.c.k.i.a);
        this.L = new k(4);
        this.N = new k();
        this.O = new k();
        this.P = new k(8);
        this.Q = new k();
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final boolean a(g gVar) throws InterruptedException, IOException {
        e eVar = new e();
        long jD = gVar.d();
        long j = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        if (jD != -1 && jD <= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
            j = jD;
        }
        int i = (int) j;
        gVar.c(eVar.a.a, 0, 4);
        eVar.b = 4;
        for (long jH = eVar.a.h(); jH != 440786851; jH = ((jH << 8) & (-256)) | ((long) (eVar.a.a[0] & 255))) {
            int i2 = eVar.b + 1;
            eVar.b = i2;
            if (i2 == i) {
                return false;
            }
            gVar.c(eVar.a.a, 0, 1);
        }
        long jA = eVar.a(gVar);
        long j2 = eVar.b;
        if (jA != Long.MIN_VALUE && (jD == -1 || j2 + jA < jD)) {
            while (true) {
                long j3 = j2 + jA;
                if (eVar.b < j3) {
                    if (eVar.a(gVar) == Long.MIN_VALUE) {
                        break;
                    }
                    long jA2 = eVar.a(gVar);
                    if (jA2 < 0 || jA2 > 2147483647L) {
                        return false;
                    }
                    if (jA2 != 0) {
                        gVar.c((int) jA2);
                        eVar.b = (int) (((long) eVar.b) + jA2);
                    }
                } else if (eVar.b == j3) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final void a(h hVar) {
        this.F = hVar;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final void a(long j, long j2) {
        this.r = C.TIME_UNSET;
        this.v = 0;
        this.J.a();
        this.b.a();
        b();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0039 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0005 A[SYNTHETIC] */
    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final int a(g gVar, l lVar) throws InterruptedException, IOException {
        boolean z;
        this.ac = false;
        boolean zA = true;
        while (zA && !this.ac) {
            zA = this.J.a(gVar);
            if (zA) {
                long jC = gVar.c();
                if (this.p) {
                    this.S = jC;
                    lVar.a = this.q;
                    this.p = false;
                } else {
                    if (this.m) {
                        long j = this.S;
                        if (j != -1) {
                            lVar.a = j;
                            this.S = -1L;
                        }
                        if (z) {
                            return 1;
                        }
                    }
                    z = false;
                    if (z) {
                        return 1;
                    }
                }
                z = true;
                if (z) {
                    return 1;
                }
            }
        }
        return zA ? 0 : -1;
    }

    final void a(b bVar, long j) {
        byte[] bArrC;
        if ("S_TEXT/UTF8".equals(bVar.a)) {
            byte[] bArr = this.O.a;
            long j2 = this.x;
            if (j2 == C.TIME_UNSET) {
                bArrC = H;
            } else {
                int i = (int) (j2 / 3600000000L);
                long j3 = j2 - (((long) i) * 3600000000L);
                int i2 = (int) (j3 / 60000000);
                long j4 = j3 - ((long) (60000000 * i2));
                int i3 = (int) (j4 / 1000000);
                bArrC = t.c(String.format(Locale.US, "%02d:%02d:%02d,%03d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - ((long) (1000000 * i3))) / 1000))));
            }
            System.arraycopy(bArrC, 0, bArr, 19, 12);
            n nVar = bVar.O;
            k kVar = this.O;
            nVar.a(kVar, kVar.c);
            this.ab += this.O.c;
        }
        bVar.O.a(j, this.D, this.ab, 0, bVar.g);
        this.ac = true;
        b();
    }

    private void b() {
        this.T = 0;
        this.ab = 0;
        this.aa = 0;
        this.U = false;
        this.V = false;
        this.X = false;
        this.Z = 0;
        this.Y = (byte) 0;
        this.W = false;
        this.N.a();
    }

    final void a(g gVar, int i) throws InterruptedException, IOException {
        if (this.e.c >= i) {
            return;
        }
        if (this.e.c() < i) {
            k kVar = this.e;
            kVar.a(Arrays.copyOf(kVar.a, Math.max(this.e.a.length * 2, i)), this.e.c);
        }
        gVar.b(this.e.a, this.e.c, i - this.e.c);
        this.e.b(i);
    }

    final void a(g gVar, b bVar, int i) throws InterruptedException, IOException {
        int i2;
        if ("S_TEXT/UTF8".equals(bVar.a)) {
            int length = G.length + i;
            if (this.O.c() < length) {
                this.O.a = Arrays.copyOf(G, length + i);
            }
            gVar.b(this.O.a, G.length, i);
            this.O.c(0);
            this.O.b(length);
            return;
        }
        n nVar = bVar.O;
        if (!this.U) {
            if (bVar.e) {
                this.D &= -1073741825;
                if (!this.V) {
                    gVar.b(this.e.a, 0, 1);
                    this.T++;
                    if ((this.e.a[0] & 128) == 128) {
                        throw new com.fyber.inneractive.sdk.player.c.l("Extension bit is set in signal byte");
                    }
                    this.Y = this.e.a[0];
                    this.V = true;
                }
                if ((this.Y & 1) == 1) {
                    boolean z = (this.Y & 2) == 2;
                    this.D |= 1073741824;
                    if (!this.W) {
                        gVar.b(this.P.a, 0, 8);
                        this.T += 8;
                        this.W = true;
                        this.e.a[0] = (byte) ((z ? 128 : 0) | 8);
                        this.e.c(0);
                        nVar.a(this.e, 1);
                        this.ab++;
                        this.P.c(0);
                        nVar.a(this.P, 8);
                        this.ab += 8;
                    }
                    if (z) {
                        if (!this.X) {
                            gVar.b(this.e.a, 0, 1);
                            this.T++;
                            this.e.c(0);
                            this.Z = this.e.d();
                            this.X = true;
                        }
                        int i3 = this.Z * 4;
                        this.e.a(i3);
                        gVar.b(this.e.a, 0, i3);
                        this.T += i3;
                        short s = (short) ((this.Z / 2) + 1);
                        int i4 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.R;
                        if (byteBuffer == null || byteBuffer.capacity() < i4) {
                            this.R = ByteBuffer.allocate(i4);
                        }
                        this.R.position(0);
                        this.R.putShort(s);
                        int i5 = 0;
                        int i6 = 0;
                        while (true) {
                            i2 = this.Z;
                            if (i5 >= i2) {
                                break;
                            }
                            int iN = this.e.n();
                            if (i5 % 2 == 0) {
                                this.R.putShort((short) (iN - i6));
                            } else {
                                this.R.putInt(iN - i6);
                            }
                            i5++;
                            i6 = iN;
                        }
                        int i7 = (i - this.T) - i6;
                        if (i2 % 2 == 1) {
                            this.R.putInt(i7);
                        } else {
                            this.R.putShort((short) i7);
                            this.R.putInt(0);
                        }
                        this.Q.a(this.R.array(), i4);
                        nVar.a(this.Q, i4);
                        this.ab += i4;
                    }
                }
            } else if (bVar.f != null) {
                this.N.a(bVar.f, bVar.f.length);
            }
            this.U = true;
        }
        int i8 = i + this.N.c;
        if (!"V_MPEG4/ISO/AVC".equals(bVar.a) && !"V_MPEGH/ISO/HEVC".equals(bVar.a)) {
            while (true) {
                int i9 = this.T;
                if (i9 >= i8) {
                    break;
                } else {
                    a(gVar, nVar, i8 - i9);
                }
            }
        } else {
            byte[] bArr = this.L.a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i10 = bVar.P;
            int i11 = 4 - bVar.P;
            while (this.T < i8) {
                int i12 = this.aa;
                if (i12 != 0) {
                    this.aa = i12 - a(gVar, nVar, i12);
                } else {
                    int iMin = Math.min(i10, this.N.b());
                    gVar.b(bArr, i11 + iMin, i10 - iMin);
                    if (iMin > 0) {
                        this.N.a(bArr, i11, iMin);
                    }
                    this.T += i10;
                    this.L.c(0);
                    this.aa = this.L.n();
                    this.K.c(0);
                    nVar.a(this.K, 4);
                    this.ab += 4;
                }
            }
        }
        if ("A_VORBIS".equals(bVar.a)) {
            this.M.c(0);
            nVar.a(this.M, 4);
            this.ab += 4;
        }
    }

    private int a(g gVar, n nVar, int i) throws InterruptedException, IOException {
        int iA;
        int iB = this.N.b();
        if (iB > 0) {
            iA = Math.min(i, iB);
            nVar.a(this.N, iA);
        } else {
            iA = nVar.a(gVar, i, false);
        }
        this.T += iA;
        this.ab += iA;
        return iA;
    }

    final long a(long j) throws com.fyber.inneractive.sdk.player.c.l {
        long j2 = this.i;
        if (j2 == C.TIME_UNSET) {
            throw new com.fyber.inneractive.sdk.player.c.l("Can't scale timecode prior to timecodeScale being set.");
        }
        return t.a(j, j2, 1000L);
    }

    static int[] a(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        return iArr.length >= i ? iArr : new int[Math.max(iArr.length * 2, i)];
    }

    private final class a implements c {
        private a() {
        }

        /* synthetic */ a(d dVar, byte b) {
            this();
        }

        @Override // com.fyber.inneractive.sdk.player.c.d.b.c
        public final int a(int i) {
            return d.a(i);
        }

        @Override // com.fyber.inneractive.sdk.player.c.d.b.c
        public final boolean b(int i) {
            return d.b(i);
        }

        @Override // com.fyber.inneractive.sdk.player.c.d.b.c
        public final void a(int i, long j, long j2) throws com.fyber.inneractive.sdk.player.c.l {
            d dVar = d.this;
            byte b = 0;
            if (i == 160) {
                dVar.E = false;
                return;
            }
            if (i == 174) {
                dVar.l = new b(b);
                return;
            }
            if (i == 187) {
                dVar.u = false;
                return;
            }
            if (i == 19899) {
                dVar.n = -1;
                dVar.o = -1L;
                return;
            }
            if (i == 20533) {
                dVar.l.e = true;
                return;
            }
            if (i == 21968) {
                dVar.l.q = true;
                return;
            }
            if (i == 408125543) {
                if (dVar.h != -1 && dVar.h != j) {
                    throw new com.fyber.inneractive.sdk.player.c.l("Multiple Segment elements not supported");
                }
                dVar.h = j;
                dVar.g = j2;
                return;
            }
            if (i == 475249515) {
                dVar.s = new com.fyber.inneractive.sdk.player.c.k.f();
                dVar.t = new com.fyber.inneractive.sdk.player.c.k.f();
            } else if (i == 524531317 && !dVar.m) {
                if (dVar.d && dVar.q != -1) {
                    dVar.p = true;
                } else {
                    dVar.F.a(new m.a(dVar.k));
                    dVar.m = true;
                }
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:227:0x038b  */
        /* JADX WARN: Code duplicated, block: B:281:0x052f  */
        /* JADX WARN: Code duplicated, block: B:282:0x0532  */
        /* JADX WARN: Code duplicated, block: B:285:0x053c  */
        /* JADX WARN: Code duplicated, block: B:286:0x0560  */
        /* JADX WARN: Code duplicated, block: B:288:0x0566  */
        /* JADX WARN: Code duplicated, block: B:290:0x056a  */
        /* JADX WARN: Code duplicated, block: B:292:0x056f  */
        /* JADX WARN: Code duplicated, block: B:293:0x0572  */
        /* JADX WARN: Code duplicated, block: B:296:0x057a  */
        /* JADX WARN: Code duplicated, block: B:297:0x057d  */
        /* JADX WARN: Code duplicated, block: B:299:0x0582  */
        /* JADX WARN: Code duplicated, block: B:302:0x0589  */
        /* JADX WARN: Code duplicated, block: B:305:0x059f  */
        /* JADX WARN: Code duplicated, block: B:308:0x05a5  */
        /* JADX WARN: Code duplicated, block: B:310:0x05ab  */
        /* JADX WARN: Code duplicated, block: B:330:0x0660  */
        /* JADX WARN: Code duplicated, block: B:332:0x066f  */
        /* JADX WARN: Code duplicated, block: B:334:0x0696  */
        /* JADX WARN: Code duplicated, block: B:336:0x069e  */
        /* JADX WARN: Code duplicated, block: B:337:0x06ab  */
        /* JADX WARN: Code duplicated, block: B:339:0x06b3  */
        @Override // com.fyber.inneractive.sdk.player.c.d.b.c
        public final void c(int i) throws com.fyber.inneractive.sdk.player.c.l {
            b bVar;
            byte b;
            List<byte[]> listSingletonList;
            List<byte[]> listA;
            int i2;
            int iA;
            int i3;
            int i4;
            int i5;
            com.fyber.inneractive.sdk.player.c.h hVarA;
            int i6;
            float f;
            com.fyber.inneractive.sdk.player.c.l.b bVar2;
            byte[] bArr;
            int i7;
            int i8;
            m aVar;
            int i9;
            d dVar = d.this;
            int i10 = 0;
            if (i == 160) {
                if (dVar.v == 2) {
                    if (!dVar.E) {
                        dVar.D |= 1;
                    }
                    dVar.a(dVar.c.get(dVar.B), dVar.w);
                    dVar.v = 0;
                    return;
                }
                return;
            }
            if (i != 174) {
                if (i == 19899) {
                    if (dVar.n == -1 || dVar.o == -1) {
                        throw new com.fyber.inneractive.sdk.player.c.l("Mandatory element SeekID or SeekPosition not found");
                    }
                    if (dVar.n == 475249515) {
                        dVar.q = dVar.o;
                        return;
                    }
                    return;
                }
                if (i == 25152) {
                    if (dVar.l.e) {
                        if (dVar.l.g == null) {
                            throw new com.fyber.inneractive.sdk.player.c.l("Encrypted Track found but ContentEncKeyID was not found");
                        }
                        dVar.l.i = new com.fyber.inneractive.sdk.player.c.c.a(new com.fyber.inneractive.sdk.player.c.c.a.C0100a(com.fyber.inneractive.sdk.player.c.b.b, MimeTypes.VIDEO_WEBM, dVar.l.g));
                        return;
                    }
                    return;
                }
                if (i == 28032) {
                    if (dVar.l.e && dVar.l.f != null) {
                        throw new com.fyber.inneractive.sdk.player.c.l("Combining encryption and compression is not supported");
                    }
                    return;
                }
                if (i == 357149030) {
                    if (dVar.i == C.TIME_UNSET) {
                        dVar.i = 1000000L;
                    }
                    if (dVar.j != C.TIME_UNSET) {
                        dVar.k = dVar.a(dVar.j);
                        return;
                    }
                    return;
                }
                if (i != 374648427) {
                    if (i == 475249515 && !dVar.m) {
                        h hVar = dVar.F;
                        if (dVar.h == -1 || dVar.k == C.TIME_UNSET || dVar.s == null || dVar.s.a == 0 || dVar.t == null || dVar.t.a != dVar.s.a) {
                            dVar.s = null;
                            dVar.t = null;
                            aVar = new m.a(dVar.k);
                        } else {
                            int i11 = dVar.s.a;
                            int[] iArr = new int[i11];
                            long[] jArr = new long[i11];
                            long[] jArr2 = new long[i11];
                            long[] jArr3 = new long[i11];
                            for (int i12 = 0; i12 < i11; i12++) {
                                jArr3[i12] = dVar.s.a(i12);
                                jArr[i12] = dVar.h + dVar.t.a(i12);
                            }
                            while (true) {
                                i9 = i11 - 1;
                                if (i10 >= i9) {
                                    break;
                                }
                                int i13 = i10 + 1;
                                iArr[i10] = (int) (jArr[i13] - jArr[i10]);
                                jArr2[i10] = jArr3[i13] - jArr3[i10];
                                i10 = i13;
                            }
                            iArr[i9] = (int) ((dVar.h + dVar.g) - jArr[i9]);
                            jArr2[i9] = dVar.k - jArr3[i9];
                            dVar.s = null;
                            dVar.t = null;
                            aVar = new com.fyber.inneractive.sdk.player.c.d.a(iArr, jArr, jArr2, jArr3);
                        }
                        hVar.a(aVar);
                        dVar.m = true;
                        return;
                    }
                    return;
                }
                if (dVar.c.size() == 0) {
                    throw new com.fyber.inneractive.sdk.player.c.l("No valid tracks were found");
                }
                dVar.F.b();
                return;
            }
            String str = dVar.l.a;
            if ("V_VP8".equals(str) || "V_VP9".equals(str) || "V_MPEG2".equals(str) || "V_MPEG4/ISO/SP".equals(str) || "V_MPEG4/ISO/ASP".equals(str) || "V_MPEG4/ISO/AP".equals(str) || "V_MPEG4/ISO/AVC".equals(str) || "V_MPEGH/ISO/HEVC".equals(str) || "V_MS/VFW/FOURCC".equals(str) || "V_THEORA".equals(str) || "A_OPUS".equals(str) || "A_VORBIS".equals(str) || "A_AAC".equals(str) || "A_MPEG/L2".equals(str) || "A_MPEG/L3".equals(str) || "A_AC3".equals(str) || "A_EAC3".equals(str) || "A_TRUEHD".equals(str) || "A_DTS".equals(str) || "A_DTS/EXPRESS".equals(str) || "A_DTS/LOSSLESS".equals(str) || "A_FLAC".equals(str) || "A_MS/ACM".equals(str) || "A_PCM/INT/LIT".equals(str) || "S_TEXT/UTF8".equals(str) || "S_VOBSUB".equals(str) || "S_HDMV/PGS".equals(str) || "S_DVBSUB".equals(str)) {
                b bVar3 = dVar.l;
                h hVar2 = dVar.F;
                int i14 = dVar.l.b;
                switch (bVar3.a) {
                    case "V_MPEG4/ISO/AP":
                        b = 5;
                        break;
                    case "V_MPEG4/ISO/SP":
                        b = 3;
                        break;
                    case "A_MS/ACM":
                        b = Ascii.SYN;
                        break;
                    case "A_TRUEHD":
                        b = 17;
                        break;
                    case "A_VORBIS":
                        b = 10;
                        break;
                    case "A_MPEG/L2":
                        b = Ascii.CR;
                        break;
                    case "A_MPEG/L3":
                        b = Ascii.SO;
                        break;
                    case "V_MS/VFW/FOURCC":
                        b = 8;
                        break;
                    case "S_DVBSUB":
                        b = Ascii.ESC;
                        break;
                    case "V_MPEG4/ISO/ASP":
                        b = 4;
                        break;
                    case "V_MPEG4/ISO/AVC":
                        b = 6;
                        break;
                    case "S_VOBSUB":
                        b = Ascii.EM;
                        break;
                    case "A_DTS/LOSSLESS":
                        b = Ascii.DC4;
                        break;
                    case "A_AAC":
                        b = Ascii.FF;
                        break;
                    case "A_AC3":
                        b = Ascii.SI;
                        break;
                    case "A_DTS":
                        b = Ascii.DC2;
                        break;
                    case "V_VP8":
                        b = 0;
                        break;
                    case "V_VP9":
                        b = 1;
                        break;
                    case "S_HDMV/PGS":
                        b = Ascii.SUB;
                        break;
                    case "V_THEORA":
                        b = 9;
                        break;
                    case "A_DTS/EXPRESS":
                        b = 19;
                        break;
                    case "A_PCM/INT/LIT":
                        b = Ascii.ETB;
                        break;
                    case "V_MPEGH/ISO/HEVC":
                        b = 7;
                        break;
                    case "S_TEXT/UTF8":
                        b = Ascii.CAN;
                        break;
                    case "V_MPEG2":
                        b = 2;
                        break;
                    case "A_EAC3":
                        b = Ascii.DLE;
                        break;
                    case "A_FLAC":
                        b = Ascii.NAK;
                        break;
                    case "A_OPUS":
                        b = Ascii.VT;
                        break;
                    default:
                        b = -1;
                        break;
                }
                String str2 = MimeTypes.AUDIO_UNKNOWN;
                switch (b) {
                    case 0:
                        str2 = MimeTypes.VIDEO_VP8;
                        i2 = -1;
                        listA = null;
                        i3 = -1;
                        int i15 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i15 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6 || bVar3.m == i6) {
                                f = -1.0f;
                            } else {
                                f = (bVar3.k * bVar3.l) / (bVar3.j * bVar3.m);
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f || bVar3.x == -1.0f || bVar3.y == -1.0f || bVar3.z == -1.0f || bVar3.A == -1.0f || bVar3.B == -1.0f || bVar3.C == -1.0f || bVar3.D == -1.0f || bVar3.E == -1.0f || bVar3.F == -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = new byte[25];
                                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                                    byteBufferWrap.put((byte) 0);
                                    byteBufferWrap.putShort((short) ((bVar3.w * 50000.0f) + 0.5f));
                                    byteBufferWrap.putShort((short) ((bVar3.x * 50000.0f) + 0.5f));
                                    byteBufferWrap.putShort((short) ((bVar3.y * 50000.0f) + 0.5f));
                                    byteBufferWrap.putShort((short) ((bVar3.z * 50000.0f) + 0.5f));
                                    byteBufferWrap.putShort((short) ((bVar3.A * 50000.0f) + 0.5f));
                                    byteBufferWrap.putShort((short) ((bVar3.B * 50000.0f) + 0.5f));
                                    byteBufferWrap.putShort((short) ((bVar3.C * 50000.0f) + 0.5f));
                                    byteBufferWrap.putShort((short) ((bVar3.D * 50000.0f) + 0.5f));
                                    byteBufferWrap.putShort((short) (bVar3.E + 0.5f));
                                    byteBufferWrap.putShort((short) (bVar3.F + 0.5f));
                                    byteBufferWrap.putShort((short) bVar3.u);
                                    byteBufferWrap.putShort((short) bVar3.v);
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else if (!MimeTypes.APPLICATION_VOBSUB.equals(str2) || MimeTypes.APPLICATION_PGS.equals(str2) || MimeTypes.APPLICATION_DVBSUBS.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        } else {
                            throw new com.fyber.inneractive.sdk.player.c.l("Unexpected MIME type.");
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    case 1:
                        str2 = MimeTypes.VIDEO_VP9;
                        i2 = -1;
                        listA = null;
                        i3 = -1;
                        int i16 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i16 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    case 2:
                        str2 = MimeTypes.VIDEO_MPEG2;
                        i2 = -1;
                        listA = null;
                        i3 = -1;
                        int i17 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i17 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        listSingletonList = bVar3.h == null ? null : Collections.singletonList(bVar3.h);
                        str2 = MimeTypes.VIDEO_MP4V;
                        listA = listSingletonList;
                        i2 = -1;
                        i3 = -1;
                        int i18 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i18 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    case 6:
                        com.fyber.inneractive.sdk.player.c.l.a aVarA = com.fyber.inneractive.sdk.player.c.l.a.a(new k(bVar3.h));
                        listA = aVarA.a;
                        bVar3.P = aVarA.b;
                        str2 = MimeTypes.VIDEO_H264;
                        i2 = -1;
                        i3 = -1;
                        int i19 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i19 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    case 7:
                        com.fyber.inneractive.sdk.player.c.l.c cVarA = com.fyber.inneractive.sdk.player.c.l.c.a(new k(bVar3.h));
                        listA = cVarA.a;
                        bVar3.P = cVarA.b;
                        str2 = MimeTypes.VIDEO_H265;
                        i2 = -1;
                        i3 = -1;
                        int i110 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i110 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    case 8:
                        listSingletonList = b.a(new k(bVar3.h));
                        if (listSingletonList != null) {
                            str2 = MimeTypes.VIDEO_VC1;
                        } else {
                            Log.w("MatroskaExtractor", "Unsupported FourCC. Setting mimeType to video/x-unknown");
                            str2 = MimeTypes.VIDEO_UNKNOWN;
                        }
                        listA = listSingletonList;
                        i2 = -1;
                        i3 = -1;
                        int i111 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i111 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    case 9:
                        str2 = MimeTypes.VIDEO_UNKNOWN;
                        i2 = -1;
                        listA = null;
                        i3 = -1;
                        int i112 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i112 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    case 10:
                        i2 = 8192;
                        listA = b.a(bVar3.h);
                        str2 = MimeTypes.AUDIO_VORBIS;
                        i3 = -1;
                        int i113 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i113 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    case 11:
                        i2 = 5760;
                        ArrayList arrayList = new ArrayList(3);
                        arrayList.add(bVar3.h);
                        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(bVar3.J).array());
                        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(bVar3.K).array());
                        str2 = MimeTypes.AUDIO_OPUS;
                        listA = arrayList;
                        i3 = -1;
                        int i114 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i114 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    case 12:
                        listSingletonList = Collections.singletonList(bVar3.h);
                        str2 = MimeTypes.AUDIO_AAC;
                        listA = listSingletonList;
                        i2 = -1;
                        i3 = -1;
                        int i115 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i115 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    case 13:
                        i2 = 4096;
                        str2 = MimeTypes.AUDIO_MPEG_L2;
                        listA = null;
                        i3 = -1;
                        int i116 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i116 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    case 14:
                        i2 = 4096;
                        str2 = MimeTypes.AUDIO_MPEG;
                        listA = null;
                        i3 = -1;
                        int i117 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i117 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    case 15:
                        str2 = MimeTypes.AUDIO_AC3;
                        i2 = -1;
                        listA = null;
                        i3 = -1;
                        int i118 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i118 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    case 16:
                        str2 = MimeTypes.AUDIO_E_AC3;
                        i2 = -1;
                        listA = null;
                        i3 = -1;
                        int i119 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i119 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    case 17:
                        str2 = MimeTypes.AUDIO_TRUEHD;
                        i2 = -1;
                        listA = null;
                        i3 = -1;
                        int i1110 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i1110 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    case 18:
                    case 19:
                        str2 = MimeTypes.AUDIO_DTS;
                        i2 = -1;
                        listA = null;
                        i3 = -1;
                        int i1111 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i1111 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    case 20:
                        str2 = MimeTypes.AUDIO_DTS_HD;
                        i2 = -1;
                        listA = null;
                        i3 = -1;
                        int i1112 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i1112 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    case 21:
                        listSingletonList = Collections.singletonList(bVar3.h);
                        str2 = MimeTypes.AUDIO_FLAC;
                        listA = listSingletonList;
                        i2 = -1;
                        i3 = -1;
                        int i1113 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i1113 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    case 22:
                        if (b.b(new k(bVar3.h))) {
                            iA = t.a(bVar3.H);
                            if (iA != 0) {
                                str2 = MimeTypes.AUDIO_RAW;
                                i3 = iA;
                                i2 = -1;
                                listA = null;
                                int i1114 = (bVar3.M ? 1 : 0) | 0;
                                if (bVar3.L) {
                                    i4 = 2;
                                } else {
                                    i4 = 0;
                                }
                                i5 = i1114 | i4;
                                if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                                    hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                                } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                                    if (bVar3.n == 0) {
                                        i6 = -1;
                                        if (bVar3.l == -1) {
                                            i7 = bVar3.j;
                                        } else {
                                            i7 = bVar3.l;
                                        }
                                        bVar3.l = i7;
                                        if (bVar3.m == -1) {
                                            i8 = bVar3.k;
                                        } else {
                                            i8 = bVar3.m;
                                        }
                                        bVar3.m = i8;
                                    } else {
                                        i6 = -1;
                                    }
                                    if (bVar3.l != i6) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (bVar3.q) {
                                        if (bVar3.w != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                                    } else {
                                        bVar2 = null;
                                    }
                                    hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                                } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                    hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                                } else {
                                    if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                    }
                                    hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                                }
                                bVar3.O = hVar2.a(bVar3.b);
                                bVar3.O.a(hVarA);
                                dVar.c.put(dVar.l.b, dVar.l);
                                bVar = null;
                            } else {
                                Log.w("MatroskaExtractor", "Unsupported PCM bit depth: " + bVar3.H + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                            }
                        } else {
                            Log.w("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                        }
                        i2 = -1;
                        listA = null;
                        i3 = -1;
                        int i1115 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i1115 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    case 23:
                        iA = t.a(bVar3.H);
                        if (iA == 0) {
                            Log.w("MatroskaExtractor", "Unsupported PCM bit depth: " + bVar3.H + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                            i2 = -1;
                            listA = null;
                            i3 = -1;
                            int i1116 = (bVar3.M ? 1 : 0) | 0;
                            if (bVar3.L) {
                                i4 = 2;
                            } else {
                                i4 = 0;
                            }
                            i5 = i1116 | i4;
                            if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                                hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                            } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                                if (bVar3.n == 0) {
                                    i6 = -1;
                                    if (bVar3.l == -1) {
                                        i7 = bVar3.j;
                                    } else {
                                        i7 = bVar3.l;
                                    }
                                    bVar3.l = i7;
                                    if (bVar3.m == -1) {
                                        i8 = bVar3.k;
                                    } else {
                                        i8 = bVar3.m;
                                    }
                                    bVar3.m = i8;
                                } else {
                                    i6 = -1;
                                }
                                if (bVar3.l != i6) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (bVar3.q) {
                                    if (bVar3.w != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                                } else {
                                    bVar2 = null;
                                }
                                hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                            } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                            } else {
                                if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                            }
                            bVar3.O = hVar2.a(bVar3.b);
                            bVar3.O.a(hVarA);
                            dVar.c.put(dVar.l.b, dVar.l);
                            bVar = null;
                        } else {
                            str2 = MimeTypes.AUDIO_RAW;
                            i3 = iA;
                            i2 = -1;
                            listA = null;
                            int i1117 = (bVar3.M ? 1 : 0) | 0;
                            if (bVar3.L) {
                                i4 = 2;
                            } else {
                                i4 = 0;
                            }
                            i5 = i1117 | i4;
                            if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                                hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                            } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                                if (bVar3.n == 0) {
                                    i6 = -1;
                                    if (bVar3.l == -1) {
                                        i7 = bVar3.j;
                                    } else {
                                        i7 = bVar3.l;
                                    }
                                    bVar3.l = i7;
                                    if (bVar3.m == -1) {
                                        i8 = bVar3.k;
                                    } else {
                                        i8 = bVar3.m;
                                    }
                                    bVar3.m = i8;
                                } else {
                                    i6 = -1;
                                }
                                if (bVar3.l != i6) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (bVar3.q) {
                                    if (bVar3.w != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                                } else {
                                    bVar2 = null;
                                }
                                hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                            } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                                hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                            } else {
                                if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                                }
                                hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                            }
                            bVar3.O = hVar2.a(bVar3.b);
                            bVar3.O.a(hVarA);
                            dVar.c.put(dVar.l.b, dVar.l);
                            bVar = null;
                        }
                        break;
                    case 24:
                        str2 = MimeTypes.APPLICATION_SUBRIP;
                        i2 = -1;
                        listA = null;
                        i3 = -1;
                        int i1118 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i1118 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    case 25:
                        listSingletonList = Collections.singletonList(bVar3.h);
                        str2 = MimeTypes.APPLICATION_VOBSUB;
                        listA = listSingletonList;
                        i2 = -1;
                        i3 = -1;
                        int i1119 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i1119 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    case 26:
                        str2 = MimeTypes.APPLICATION_PGS;
                        i2 = -1;
                        listA = null;
                        i3 = -1;
                        int i11110 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i11110 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    case 27:
                        listSingletonList = Collections.singletonList(new byte[]{bVar3.h[0], bVar3.h[1], bVar3.h[2], bVar3.h[3]});
                        str2 = MimeTypes.APPLICATION_DVBSUBS;
                        listA = listSingletonList;
                        i2 = -1;
                        i3 = -1;
                        int i11111 = (bVar3.M ? 1 : 0) | 0;
                        if (bVar3.L) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i11111 | i4;
                        if (com.fyber.inneractive.sdk.player.c.k.h.a(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, -1, i2, bVar3.G, bVar3.I, i3, listA, bVar3.i, i5, bVar3.N);
                        } else if (com.fyber.inneractive.sdk.player.c.k.h.b(str2)) {
                            if (bVar3.n == 0) {
                                i6 = -1;
                                if (bVar3.l == -1) {
                                    i7 = bVar3.j;
                                } else {
                                    i7 = bVar3.l;
                                }
                                bVar3.l = i7;
                                if (bVar3.m == -1) {
                                    i8 = bVar3.k;
                                } else {
                                    i8 = bVar3.m;
                                }
                                bVar3.m = i8;
                            } else {
                                i6 = -1;
                            }
                            if (bVar3.l != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (bVar3.q) {
                                if (bVar3.w != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                bVar2 = new com.fyber.inneractive.sdk.player.c.l.b(bVar3.r, bVar3.t, bVar3.s, bArr);
                            } else {
                                bVar2 = null;
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i2, bVar3.j, bVar3.k, listA, -1, f, bVar3.o, bVar3.p, bVar2, bVar3.i);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, i5, bVar3.N, bVar3.i);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str2)) {
                            }
                            hVarA = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i14), str2, listA, bVar3.N, bVar3.i);
                        }
                        bVar3.O = hVar2.a(bVar3.b);
                        bVar3.O.a(hVarA);
                        dVar.c.put(dVar.l.b, dVar.l);
                        bVar = null;
                        break;
                    default:
                        throw new com.fyber.inneractive.sdk.player.c.l("Unrecognized codec identifier.");
                }
            } else {
                bVar = null;
            }
            dVar.l = bVar;
        }

        @Override // com.fyber.inneractive.sdk.player.c.d.b.c
        public final void a(int i, long j) throws com.fyber.inneractive.sdk.player.c.l {
            d dVar = d.this;
            if (i == 20529) {
                if (j == 0) {
                    return;
                }
                throw new com.fyber.inneractive.sdk.player.c.l("ContentEncodingOrder " + j + " not supported");
            }
            if (i == 20530) {
                if (j == 1) {
                    return;
                }
                throw new com.fyber.inneractive.sdk.player.c.l("ContentEncodingScope " + j + " not supported");
            }
            switch (i) {
                case 131:
                    dVar.l.c = (int) j;
                    return;
                case 136:
                    dVar.l.L = j == 1;
                    return;
                case 155:
                    dVar.x = dVar.a(j);
                    return;
                case 159:
                    dVar.l.G = (int) j;
                    return;
                case 176:
                    dVar.l.j = (int) j;
                    return;
                case 179:
                    dVar.s.a(dVar.a(j));
                    return;
                case 186:
                    dVar.l.k = (int) j;
                    return;
                case 215:
                    dVar.l.b = (int) j;
                    return;
                case 231:
                    dVar.r = dVar.a(j);
                    return;
                case 241:
                    if (dVar.u) {
                        return;
                    }
                    dVar.t.a(j);
                    dVar.u = true;
                    return;
                case 251:
                    dVar.E = true;
                    return;
                case 16980:
                    if (j == 3) {
                        return;
                    }
                    throw new com.fyber.inneractive.sdk.player.c.l("ContentCompAlgo " + j + " not supported");
                case 17029:
                    if (j < 1 || j > 2) {
                        throw new com.fyber.inneractive.sdk.player.c.l("DocTypeReadVersion " + j + " not supported");
                    }
                    return;
                case 17143:
                    if (j == 1) {
                        return;
                    }
                    throw new com.fyber.inneractive.sdk.player.c.l("EBMLReadVersion " + j + " not supported");
                case 18401:
                    if (j == 5) {
                        return;
                    }
                    throw new com.fyber.inneractive.sdk.player.c.l("ContentEncAlgo " + j + " not supported");
                case 18408:
                    if (j == 1) {
                        return;
                    }
                    throw new com.fyber.inneractive.sdk.player.c.l("AESSettingsCipherMode " + j + " not supported");
                case 21420:
                    dVar.o = j + dVar.h;
                    return;
                case 21432:
                    int i2 = (int) j;
                    if (i2 == 0) {
                        dVar.l.p = 0;
                        return;
                    }
                    if (i2 == 1) {
                        dVar.l.p = 2;
                        return;
                    } else if (i2 == 3) {
                        dVar.l.p = 1;
                        return;
                    } else {
                        if (i2 != 15) {
                            return;
                        }
                        dVar.l.p = 3;
                        return;
                    }
                case 21680:
                    dVar.l.l = (int) j;
                    return;
                case 21682:
                    dVar.l.n = (int) j;
                    return;
                case 21690:
                    dVar.l.m = (int) j;
                    return;
                case 21930:
                    dVar.l.M = j == 1;
                    return;
                case 22186:
                    dVar.l.J = j;
                    return;
                case 22203:
                    dVar.l.K = j;
                    return;
                case 25188:
                    dVar.l.H = (int) j;
                    return;
                case 2352003:
                    dVar.l.d = (int) j;
                    return;
                case 2807729:
                    dVar.i = j;
                    return;
                default:
                    switch (i) {
                        case 21945:
                            int i3 = (int) j;
                            if (i3 == 1) {
                                dVar.l.t = 2;
                                return;
                            } else {
                                if (i3 != 2) {
                                    return;
                                }
                                dVar.l.t = 1;
                                return;
                            }
                        case 21946:
                            int i4 = (int) j;
                            if (i4 != 1) {
                                if (i4 == 16) {
                                    dVar.l.s = 6;
                                    return;
                                } else if (i4 == 18) {
                                    dVar.l.s = 7;
                                    return;
                                } else if (i4 != 6 && i4 != 7) {
                                    return;
                                }
                            }
                            dVar.l.s = 3;
                            return;
                        case 21947:
                            dVar.l.q = true;
                            int i5 = (int) j;
                            if (i5 == 1) {
                                dVar.l.r = 1;
                                return;
                            }
                            if (i5 == 9) {
                                dVar.l.r = 6;
                                return;
                            } else {
                                if (i5 == 4 || i5 == 5 || i5 == 6 || i5 == 7) {
                                    dVar.l.r = 2;
                                    return;
                                }
                                return;
                            }
                        case 21948:
                            dVar.l.u = (int) j;
                            return;
                        case 21949:
                            dVar.l.v = (int) j;
                            return;
                        default:
                            return;
                    }
            }
        }

        @Override // com.fyber.inneractive.sdk.player.c.d.b.c
        public final void a(int i, double d) throws com.fyber.inneractive.sdk.player.c.l {
            d dVar = d.this;
            if (i == 181) {
                dVar.l.I = (int) d;
                return;
            }
            if (i == 17545) {
                dVar.j = (long) d;
                return;
            }
            switch (i) {
                case 21969:
                    dVar.l.w = (float) d;
                    break;
                case 21970:
                    dVar.l.x = (float) d;
                    break;
                case 21971:
                    dVar.l.y = (float) d;
                    break;
                case 21972:
                    dVar.l.z = (float) d;
                    break;
                case 21973:
                    dVar.l.A = (float) d;
                    break;
                case 21974:
                    dVar.l.B = (float) d;
                    break;
                case 21975:
                    dVar.l.C = (float) d;
                    break;
                case 21976:
                    dVar.l.D = (float) d;
                    break;
                case 21977:
                    dVar.l.E = (float) d;
                    break;
                case 21978:
                    dVar.l.F = (float) d;
                    break;
            }
        }

        @Override // com.fyber.inneractive.sdk.player.c.d.b.c
        public final void a(int i, String str) throws com.fyber.inneractive.sdk.player.c.l {
            d dVar = d.this;
            if (i == 134) {
                dVar.l.a = str;
                return;
            }
            if (i != 17026) {
                if (i != 2274716) {
                    return;
                }
                dVar.l.N = str;
            } else {
                if ("webm".equals(str) || "matroska".equals(str)) {
                    return;
                }
                throw new com.fyber.inneractive.sdk.player.c.l("DocType " + str + " not supported");
            }
        }

        @Override // com.fyber.inneractive.sdk.player.c.d.b.c
        public final void a(int i, int i2, g gVar) throws InterruptedException, IOException {
            int i3;
            int i4;
            d dVar = d.this;
            int i5 = 4;
            if (i != 161 && i != 163) {
                if (i == 16981) {
                    dVar.l.f = new byte[i2];
                    gVar.b(dVar.l.f, 0, i2);
                    return;
                }
                if (i == 18402) {
                    dVar.l.g = new byte[i2];
                    gVar.b(dVar.l.g, 0, i2);
                    return;
                }
                if (i == 21419) {
                    Arrays.fill(dVar.f.a, (byte) 0);
                    gVar.b(dVar.f.a, 4 - i2, i2);
                    dVar.f.c(0);
                    dVar.n = (int) dVar.f.h();
                    return;
                }
                if (i == 25506) {
                    dVar.l.h = new byte[i2];
                    gVar.b(dVar.l.h, 0, i2);
                    return;
                } else {
                    if (i == 30322) {
                        dVar.l.o = new byte[i2];
                        gVar.b(dVar.l.o, 0, i2);
                        return;
                    }
                    throw new com.fyber.inneractive.sdk.player.c.l("Unexpected id: " + i);
                }
            }
            int i6 = 1;
            if (dVar.v == 0) {
                dVar.B = (int) dVar.b.a(gVar, false, true, 8);
                dVar.C = dVar.b.a;
                dVar.x = C.TIME_UNSET;
                dVar.v = 1;
                dVar.e.a();
            }
            b bVar = dVar.c.get(dVar.B);
            if (bVar == null) {
                gVar.b(i2 - dVar.C);
                dVar.v = 0;
                return;
            }
            if (dVar.v == 1) {
                dVar.a(gVar, 3);
                int i7 = (dVar.e.a[2] & 6) >> 1;
                if (i7 == 0) {
                    dVar.z = 1;
                    dVar.A = d.a(dVar.A, 1);
                    dVar.A[0] = (i2 - dVar.C) - 3;
                } else {
                    if (i != 163) {
                        throw new com.fyber.inneractive.sdk.player.c.l("Lacing only supported in SimpleBlocks.");
                    }
                    dVar.a(gVar, 4);
                    dVar.z = (dVar.e.a[3] & 255) + 1;
                    dVar.A = d.a(dVar.A, dVar.z);
                    if (i7 == 2) {
                        Arrays.fill(dVar.A, 0, dVar.z, ((i2 - dVar.C) - 4) / dVar.z);
                    } else if (i7 == 1) {
                        int i8 = 0;
                        for (int i9 = 0; i9 < dVar.z - 1; i9++) {
                            dVar.A[i9] = 0;
                            do {
                                i5++;
                                dVar.a(gVar, i5);
                                i4 = dVar.e.a[i5 - 1] & 255;
                                int[] iArr = dVar.A;
                                iArr[i9] = iArr[i9] + i4;
                            } while (i4 == 255);
                            i8 += dVar.A[i9];
                        }
                        dVar.A[dVar.z - 1] = ((i2 - dVar.C) - i5) - i8;
                    } else if (i7 == 3) {
                        int i10 = 0;
                        int i11 = 0;
                        while (i10 < dVar.z - i6) {
                            dVar.A[i10] = 0;
                            i5++;
                            dVar.a(gVar, i5);
                            int i12 = i5 - 1;
                            if (dVar.e.a[i12] == 0) {
                                throw new com.fyber.inneractive.sdk.player.c.l("No valid varint length mask found");
                            }
                            long j = 0;
                            int i13 = 0;
                            while (true) {
                                if (i13 >= 8) {
                                    i3 = i11;
                                    break;
                                }
                                int i14 = i6 << (7 - i13);
                                if ((dVar.e.a[i12] & i14) != 0) {
                                    i5 += i13;
                                    dVar.a(gVar, i5);
                                    i3 = i11;
                                    j = dVar.e.a[i12] & 255 & (i14 ^ (-1));
                                    for (int i15 = i12 + 1; i15 < i5; i15++) {
                                        j = (j << 8) | ((long) (dVar.e.a[i15] & 255));
                                    }
                                    if (i10 <= 0) {
                                        break;
                                    }
                                    j -= (1 << ((i13 * 7) + 6)) - 1;
                                    break;
                                }
                                i13++;
                                i6 = 1;
                            }
                            long j2 = j;
                            if (j2 < -2147483648L || j2 > 2147483647L) {
                                throw new com.fyber.inneractive.sdk.player.c.l("EBML lacing sample size out of range.");
                            }
                            int i16 = (int) j2;
                            int[] iArr2 = dVar.A;
                            if (i10 != 0) {
                                i16 += dVar.A[i10 - 1];
                            }
                            iArr2[i10] = i16;
                            i11 = i3 + dVar.A[i10];
                            i10++;
                            i6 = 1;
                        }
                        dVar.A[dVar.z - 1] = ((i2 - dVar.C) - i5) - i11;
                    } else {
                        throw new com.fyber.inneractive.sdk.player.c.l("Unexpected lacing value: " + i7);
                    }
                }
                dVar.w = dVar.r + dVar.a((dVar.e.a[0] << 8) | (dVar.e.a[1] & 255));
                dVar.D = ((bVar.c == 2 || (i == 163 && (dVar.e.a[2] & 128) == 128)) ? 1 : 0) | ((dVar.e.a[2] & 8) == 8 ? Integer.MIN_VALUE : 0);
                dVar.v = 2;
                dVar.y = 0;
            }
            if (i == 163) {
                while (dVar.y < dVar.z) {
                    dVar.a(gVar, bVar, dVar.A[dVar.y]);
                    dVar.a(bVar, dVar.w + ((long) ((dVar.y * bVar.d) / 1000)));
                    dVar.y++;
                }
                dVar.v = 0;
                return;
            }
            dVar.a(gVar, bVar, dVar.A[0]);
        }
    }

    private static final class b {
        public float A;
        public float B;
        public float C;
        public float D;
        public float E;
        public float F;
        public int G;
        public int H;
        public int I;
        public long J;
        public long K;
        public boolean L;
        public boolean M;
        String N;
        public n O;
        public int P;
        public String a;
        public int b;
        public int c;
        public int d;
        public boolean e;
        public byte[] f;
        public byte[] g;
        public byte[] h;
        public com.fyber.inneractive.sdk.player.c.c.a i;
        public int j;
        public int k;
        public int l;
        public int m;
        public int n;
        public byte[] o;
        public int p;
        public boolean q;
        public int r;
        public int s;
        public int t;
        public int u;
        public int v;
        public float w;
        public float x;
        public float y;
        public float z;

        private b() {
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.n = 0;
            this.o = null;
            this.p = -1;
            this.q = false;
            this.r = -1;
            this.s = -1;
            this.t = -1;
            this.u = 1000;
            this.v = 200;
            this.w = -1.0f;
            this.x = -1.0f;
            this.y = -1.0f;
            this.z = -1.0f;
            this.A = -1.0f;
            this.B = -1.0f;
            this.C = -1.0f;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = -1.0f;
            this.G = 1;
            this.H = -1;
            this.I = 8000;
            this.J = 0L;
            this.K = 0L;
            this.M = true;
            this.N = "eng";
        }

        /* synthetic */ b(byte b) {
            this();
        }

        static List<byte[]> a(k kVar) throws com.fyber.inneractive.sdk.player.c.l {
            try {
                kVar.d(16);
                if (kVar.i() != 826496599) {
                    return null;
                }
                byte[] bArr = kVar.a;
                for (int i = kVar.b + 20; i < bArr.length - 4; i++) {
                    if (bArr[i] == 0 && bArr[i + 1] == 0 && bArr[i + 2] == 1 && bArr[i + 3] == 15) {
                        return Collections.singletonList(Arrays.copyOfRange(bArr, i, bArr.length));
                    }
                }
                throw new com.fyber.inneractive.sdk.player.c.l("Failed to find FourCC VC1 initialization data");
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new com.fyber.inneractive.sdk.player.c.l("Error parsing FourCC VC1 codec private");
            }
        }

        static List<byte[]> a(byte[] bArr) throws com.fyber.inneractive.sdk.player.c.l {
            try {
                if (bArr[0] != 2) {
                    throw new com.fyber.inneractive.sdk.player.c.l("Error parsing vorbis codec private");
                }
                int i = 1;
                int i2 = 0;
                while (bArr[i] == -1) {
                    i2 += 255;
                    i++;
                }
                int i3 = i + 1;
                int i4 = i2 + bArr[i];
                int i5 = 0;
                while (bArr[i3] == -1) {
                    i5 += 255;
                    i3++;
                }
                int i6 = i3 + 1;
                int i7 = i5 + bArr[i3];
                if (bArr[i6] != 1) {
                    throw new com.fyber.inneractive.sdk.player.c.l("Error parsing vorbis codec private");
                }
                byte[] bArr2 = new byte[i4];
                System.arraycopy(bArr, i6, bArr2, 0, i4);
                int i8 = i6 + i4;
                if (bArr[i8] != 3) {
                    throw new com.fyber.inneractive.sdk.player.c.l("Error parsing vorbis codec private");
                }
                int i9 = i8 + i7;
                if (bArr[i9] != 5) {
                    throw new com.fyber.inneractive.sdk.player.c.l("Error parsing vorbis codec private");
                }
                byte[] bArr3 = new byte[bArr.length - i9];
                System.arraycopy(bArr, i9, bArr3, 0, bArr.length - i9);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new com.fyber.inneractive.sdk.player.c.l("Error parsing vorbis codec private");
            }
        }

        static boolean b(k kVar) throws com.fyber.inneractive.sdk.player.c.l {
            try {
                int iF = kVar.f();
                if (iF == 1) {
                    return true;
                }
                if (iF == 65534) {
                    kVar.c(24);
                    if (kVar.l() == d.I.getMostSignificantBits() && kVar.l() == d.I.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new com.fyber.inneractive.sdk.player.c.l("Error parsing MS/ACM codec private");
            }
        }
    }
}
