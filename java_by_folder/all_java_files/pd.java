package com.yandex.mobile.ads.impl;

import android.util.Pair;
import android.util.SparseArray;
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

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class pd implements ob {
    public static final of a = new of() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$pd$6zMbIdiB0rpsrqYdSPIdQZ8G2Kw
        @Override // com.yandex.mobile.ads.impl.of
        public final ob[] createExtractors() {
            return pd.e();
        }
    };
    private static final byte[] b = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] c = yw.c("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    private static final byte[] d = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    private static final UUID e = new UUID(72057594037932032L, -9223371306706625679L);
    private boolean A;
    private int B;
    private long C;
    private boolean D;
    private long E;
    private long F;
    private long G;
    private yf H;
    private yf I;
    private boolean J;
    private boolean K;
    private int L;
    private long M;
    private long N;
    private int O;
    private int P;
    private int[] Q;
    private int R;
    private int S;
    private int T;
    private int U;
    private boolean V;
    private int W;
    private int X;
    private int Y;
    private boolean Z;
    private boolean aa;
    private boolean ab;
    private int ac;
    private byte ad;
    private boolean ae;
    private od af;
    private final pc f;
    private final pf g;
    private final SparseArray<b> h;
    private final boolean i;
    private final yk j;
    private final yk k;
    private final yk l;
    private final yk m;
    private final yk n;
    private final yk o;
    private final yk p;
    private final yk q;
    private final yk r;
    private final yk s;
    private ByteBuffer t;
    private long u;
    private long v;
    private long w;
    private long x;
    private long y;
    private b z;

    protected static int a(int i) {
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
            case 238:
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
            case 21998:
            case 22186:
            case 22203:
            case 25188:
            case 30321:
            case 2352003:
            case 2807729:
                return 2;
            case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
            case 17026:
            case 21358:
            case 2274716:
                return 3;
            case 160:
            case 166:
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
            case 30113:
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
            case 165:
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
            case 30323:
            case 30324:
            case 30325:
                return 5;
            default:
                return 0;
        }
    }

    protected static boolean b(int i) {
        return i == 357149030 || i == 524531317 || i == 475249515 || i == 374648427;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ob[] e() {
        return new ob[]{new pd()};
    }

    public pd() {
        this(0);
    }

    public pd(int i) {
        this(new pa(), i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private pd(pc pcVar, int i) {
        this.v = -1L;
        this.w = C.TIME_UNSET;
        this.x = C.TIME_UNSET;
        this.y = C.TIME_UNSET;
        this.E = -1L;
        this.F = -1L;
        this.G = C.TIME_UNSET;
        this.f = pcVar;
        pcVar.a(new a(this, 0 == true ? 1 : 0));
        this.i = (i & 1) == 0;
        this.g = new pf();
        this.h = new SparseArray<>();
        this.l = new yk(4);
        this.m = new yk(ByteBuffer.allocate(4).putInt(-1).array());
        this.n = new yk(4);
        this.j = new yk(yi.a);
        this.k = new yk(4);
        this.o = new yk();
        this.p = new yk();
        this.q = new yk(8);
        this.r = new yk();
        this.s = new yk();
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final boolean a(oc ocVar) throws InterruptedException, IOException {
        return new pe().a(ocVar);
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(od odVar) {
        this.af = odVar;
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(long j, long j2) {
        this.G = C.TIME_UNSET;
        this.L = 0;
        this.f.a();
        this.g.a();
        d();
        for (int i = 0; i < this.h.size(); i++) {
            b bVarValueAt = this.h.valueAt(i);
            if (bVarValueAt.R != null) {
                bVarValueAt.R.a();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0039 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0005 A[SYNTHETIC] */
    @Override // com.yandex.mobile.ads.impl.ob
    public final int a(oc ocVar, om omVar) throws InterruptedException, IOException {
        boolean z;
        this.K = false;
        boolean zA = true;
        while (zA && !this.K) {
            zA = this.f.a(ocVar);
            if (zA) {
                long jC = ocVar.c();
                if (this.D) {
                    this.F = jC;
                    omVar.a = this.E;
                    this.D = false;
                } else {
                    if (this.A) {
                        long j = this.F;
                        if (j != -1) {
                            omVar.a = j;
                            this.F = -1L;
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
        if (zA) {
            return 0;
        }
        for (int i = 0; i < this.h.size(); i++) {
            b bVarValueAt = this.h.valueAt(i);
            if (bVarValueAt.R != null) {
                bVarValueAt.R.a(bVarValueAt);
            }
        }
        return -1;
    }

    protected final void a(int i, long j, long j2) throws lk {
        byte b2 = 0;
        if (i == 160) {
            this.V = false;
            return;
        }
        if (i == 174) {
            this.z = new b(b2);
            return;
        }
        if (i == 187) {
            this.J = false;
            return;
        }
        if (i == 19899) {
            this.B = -1;
            this.C = -1L;
            return;
        }
        if (i == 20533) {
            this.z.g = true;
            return;
        }
        if (i == 21968) {
            this.z.w = true;
            return;
        }
        if (i == 408125543) {
            long j3 = this.v;
            if (j3 != -1 && j3 != j) {
                throw new lk("Multiple Segment elements not supported");
            }
            this.v = j;
            this.u = j2;
            return;
        }
        if (i == 475249515) {
            this.H = new yf();
            this.I = new yf();
        } else if (i == 524531317 && !this.A) {
            if (this.i && this.E != -1) {
                this.D = true;
            } else {
                this.af.a(new on.b(this.y));
                this.A = true;
            }
        }
    }

    protected final void c(int i) throws lk {
        on bVar;
        yf yfVar;
        yf yfVar2;
        int i2;
        int i3 = 0;
        if (i == 160) {
            if (this.L != 2) {
                return;
            }
            int i4 = 0;
            for (int i5 = 0; i5 < this.P; i5++) {
                i4 += this.Q[i5];
            }
            b bVar2 = this.h.get(this.R);
            for (int i6 = 0; i6 < this.P; i6++) {
                long j = ((long) ((bVar2.e * i6) / 1000)) + this.M;
                int i7 = this.T;
                if (i6 == 0 && !this.V) {
                    i7 |= 1;
                }
                int i8 = this.Q[i6];
                i4 -= i8;
                a(bVar2, j, i7, i8, i4);
            }
            this.L = 0;
            return;
        }
        if (i == 174) {
            String str = this.z.b;
            if ((("V_VP8".equals(str) || "V_VP9".equals(str) || "V_AV1".equals(str) || "V_MPEG2".equals(str) || "V_MPEG4/ISO/SP".equals(str) || "V_MPEG4/ISO/ASP".equals(str) || "V_MPEG4/ISO/AP".equals(str) || "V_MPEG4/ISO/AVC".equals(str) || "V_MPEGH/ISO/HEVC".equals(str) || "V_MS/VFW/FOURCC".equals(str) || "V_THEORA".equals(str) || "A_OPUS".equals(str) || "A_VORBIS".equals(str) || "A_AAC".equals(str) || "A_MPEG/L2".equals(str) || "A_MPEG/L3".equals(str) || "A_AC3".equals(str) || "A_EAC3".equals(str) || "A_TRUEHD".equals(str) || "A_DTS".equals(str) || "A_DTS/EXPRESS".equals(str) || "A_DTS/LOSSLESS".equals(str) || "A_FLAC".equals(str) || "A_MS/ACM".equals(str) || "A_PCM/INT/LIT".equals(str) || "S_TEXT/UTF8".equals(str) || "S_TEXT/ASS".equals(str) || "S_VOBSUB".equals(str) || "S_HDMV/PGS".equals(str) || "S_DVBSUB".equals(str)) ? 1 : 0) != 0) {
                b bVar3 = this.z;
                bVar3.a(this.af, bVar3.c);
                this.h.put(this.z.c, this.z);
            }
            this.z = null;
            return;
        }
        if (i == 19899) {
            int i9 = this.B;
            if (i9 != -1) {
                long j2 = this.C;
                if (j2 != -1) {
                    if (i9 == 475249515) {
                        this.E = j2;
                        return;
                    }
                    return;
                }
            }
            throw new lk("Mandatory element SeekID or SeekPosition not found");
        }
        if (i == 25152) {
            if (this.z.g) {
                if (this.z.i == null) {
                    throw new lk("Encrypted Track found but ContentEncKeyID was not found");
                }
                this.z.k = new nk(new nk.a(kv.a, MimeTypes.VIDEO_WEBM, this.z.i.b));
                return;
            }
            return;
        }
        if (i == 28032) {
            if (this.z.g && this.z.h != null) {
                throw new lk("Combining encryption and compression is not supported");
            }
            return;
        }
        if (i == 357149030) {
            if (this.w == C.TIME_UNSET) {
                this.w = 1000000L;
            }
            long j3 = this.x;
            if (j3 != C.TIME_UNSET) {
                this.y = a(j3);
                return;
            }
            return;
        }
        if (i != 374648427) {
            if (i == 475249515 && !this.A) {
                od odVar = this.af;
                if (this.v == -1 || this.y == C.TIME_UNSET || (yfVar = this.H) == null || yfVar.a() == 0 || (yfVar2 = this.I) == null || yfVar2.a() != this.H.a()) {
                    this.H = null;
                    this.I = null;
                    bVar = new on.b(this.y);
                } else {
                    int iA = this.H.a();
                    int[] iArrCopyOf = new int[iA];
                    long[] jArrCopyOf = new long[iA];
                    long[] jArrCopyOf2 = new long[iA];
                    long[] jArrCopyOf3 = new long[iA];
                    for (int i10 = 0; i10 < iA; i10++) {
                        jArrCopyOf3[i10] = this.H.a(i10);
                        jArrCopyOf[i10] = this.v + this.I.a(i10);
                    }
                    while (true) {
                        i2 = iA - 1;
                        if (i3 >= i2) {
                            break;
                        }
                        int i11 = i3 + 1;
                        iArrCopyOf[i3] = (int) (jArrCopyOf[i11] - jArrCopyOf[i3]);
                        jArrCopyOf2[i3] = jArrCopyOf3[i11] - jArrCopyOf3[i3];
                        i3 = i11;
                    }
                    iArrCopyOf[i2] = (int) ((this.v + this.u) - jArrCopyOf[i2]);
                    jArrCopyOf2[i2] = this.y - jArrCopyOf3[i2];
                    long j4 = jArrCopyOf2[i2];
                    if (j4 <= 0) {
                        ye.c("MatroskaExtractor", "Discarding last cue point with unexpected duration: ".concat(String.valueOf(j4)));
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i2);
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2);
                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i2);
                        jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i2);
                    }
                    this.H = null;
                    this.I = null;
                    bVar = new nw(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
                }
                odVar.a(bVar);
                this.A = true;
                return;
            }
            return;
        }
        if (this.h.size() == 0) {
            throw new lk("No valid tracks were found");
        }
        this.af.a();
    }

    protected final void a(int i, long j) throws lk {
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            throw new lk("ContentEncodingOrder " + j + " not supported");
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            throw new lk("ContentEncodingScope " + j + " not supported");
        }
        switch (i) {
            case 131:
                this.z.d = (int) j;
                return;
            case 136:
                this.z.T = j == 1;
                return;
            case 155:
                this.N = a(j);
                return;
            case 159:
                this.z.M = (int) j;
                return;
            case 176:
                this.z.l = (int) j;
                return;
            case 179:
                this.H.a(a(j));
                return;
            case 186:
                this.z.m = (int) j;
                return;
            case 215:
                this.z.c = (int) j;
                return;
            case 231:
                this.G = a(j);
                return;
            case 238:
                this.U = (int) j;
                return;
            case 241:
                if (this.J) {
                    return;
                }
                this.I.a(j);
                this.J = true;
                return;
            case 251:
                this.V = true;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                throw new lk("ContentCompAlgo " + j + " not supported");
            case 17029:
                if (j < 1 || j > 2) {
                    throw new lk("DocTypeReadVersion " + j + " not supported");
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                throw new lk("EBMLReadVersion " + j + " not supported");
            case 18401:
                if (j == 5) {
                    return;
                }
                throw new lk("ContentEncAlgo " + j + " not supported");
            case 18408:
                if (j == 1) {
                    return;
                }
                throw new lk("AESSettingsCipherMode " + j + " not supported");
            case 21420:
                this.C = j + this.v;
                return;
            case 21432:
                int i2 = (int) j;
                if (i2 == 0) {
                    this.z.v = 0;
                    return;
                }
                if (i2 == 1) {
                    this.z.v = 2;
                    return;
                } else if (i2 == 3) {
                    this.z.v = 1;
                    return;
                } else {
                    if (i2 != 15) {
                        return;
                    }
                    this.z.v = 3;
                    return;
                }
            case 21680:
                this.z.n = (int) j;
                return;
            case 21682:
                this.z.p = (int) j;
                return;
            case 21690:
                this.z.o = (int) j;
                return;
            case 21930:
                this.z.S = j == 1;
                return;
            case 21998:
                this.z.f = (int) j;
                return;
            case 22186:
                this.z.P = j;
                return;
            case 22203:
                this.z.Q = j;
                return;
            case 25188:
                this.z.N = (int) j;
                return;
            case 30321:
                int i3 = (int) j;
                if (i3 == 0) {
                    this.z.q = 0;
                    return;
                }
                if (i3 == 1) {
                    this.z.q = 1;
                    return;
                } else if (i3 == 2) {
                    this.z.q = 2;
                    return;
                } else {
                    if (i3 != 3) {
                        return;
                    }
                    this.z.q = 3;
                    return;
                }
            case 2352003:
                this.z.e = (int) j;
                return;
            case 2807729:
                this.w = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        int i4 = (int) j;
                        if (i4 == 1) {
                            this.z.z = 2;
                            return;
                        } else {
                            if (i4 != 2) {
                                return;
                            }
                            this.z.z = 1;
                            return;
                        }
                    case 21946:
                        int i5 = (int) j;
                        if (i5 != 1) {
                            if (i5 == 16) {
                                this.z.y = 6;
                                return;
                            } else if (i5 == 18) {
                                this.z.y = 7;
                                return;
                            } else if (i5 != 6 && i5 != 7) {
                                return;
                            }
                        }
                        this.z.y = 3;
                        return;
                    case 21947:
                        this.z.w = true;
                        int i6 = (int) j;
                        if (i6 == 1) {
                            this.z.x = 1;
                            return;
                        }
                        if (i6 == 9) {
                            this.z.x = 6;
                            return;
                        } else {
                            if (i6 == 4 || i6 == 5 || i6 == 6 || i6 == 7) {
                                this.z.x = 2;
                                return;
                            }
                            return;
                        }
                    case 21948:
                        this.z.A = (int) j;
                        return;
                    case 21949:
                        this.z.B = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    protected final void a(int i, double d2) throws lk {
        if (i == 181) {
            this.z.O = (int) d2;
            return;
        }
        if (i == 17545) {
            this.x = (long) d2;
            return;
        }
        switch (i) {
            case 21969:
                this.z.C = (float) d2;
                break;
            case 21970:
                this.z.D = (float) d2;
                break;
            case 21971:
                this.z.E = (float) d2;
                break;
            case 21972:
                this.z.F = (float) d2;
                break;
            case 21973:
                this.z.G = (float) d2;
                break;
            case 21974:
                this.z.H = (float) d2;
                break;
            case 21975:
                this.z.I = (float) d2;
                break;
            case 21976:
                this.z.J = (float) d2;
                break;
            case 21977:
                this.z.K = (float) d2;
                break;
            case 21978:
                this.z.L = (float) d2;
                break;
            default:
                switch (i) {
                    case 30323:
                        this.z.r = (float) d2;
                        break;
                    case 30324:
                        this.z.s = (float) d2;
                        break;
                    case 30325:
                        this.z.t = (float) d2;
                        break;
                }
                break;
        }
    }

    protected final void a(int i, String str) throws lk {
        if (i == 134) {
            this.z.b = str;
            return;
        }
        if (i != 17026) {
            if (i == 21358) {
                this.z.a = str;
                return;
            } else {
                if (i != 2274716) {
                    return;
                }
                this.z.W = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            return;
        }
        throw new lk("DocType " + str + " not supported");
    }

    protected final void a(int i, int i2, oc ocVar) throws InterruptedException, IOException {
        int i3;
        int i4;
        int[] iArr;
        int i5 = 4;
        int i6 = 0;
        int i7 = 1;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (this.L != 2) {
                    return;
                }
                b bVar = this.h.get(this.R);
                if (this.U == 4 && "V_VP9".equals(bVar.b)) {
                    this.s.a(i2);
                    ocVar.b(this.s.a, 0, i2);
                    return;
                } else {
                    ocVar.b(i2);
                    return;
                }
            }
            if (i == 16981) {
                this.z.h = new byte[i2];
                ocVar.b(this.z.h, 0, i2);
                return;
            }
            if (i == 18402) {
                byte[] bArr = new byte[i2];
                ocVar.b(bArr, 0, i2);
                this.z.i = new op.a(1, bArr, 0, 0);
                return;
            } else {
                if (i == 21419) {
                    Arrays.fill(this.n.a, (byte) 0);
                    ocVar.b(this.n.a, 4 - i2, i2);
                    this.n.c(0);
                    this.B = (int) this.n.m();
                    return;
                }
                if (i == 25506) {
                    this.z.j = new byte[i2];
                    ocVar.b(this.z.j, 0, i2);
                    return;
                } else {
                    if (i == 30322) {
                        this.z.u = new byte[i2];
                        ocVar.b(this.z.u, 0, i2);
                        return;
                    }
                    throw new lk("Unexpected id: ".concat(String.valueOf(i)));
                }
            }
        }
        int i8 = 8;
        if (this.L == 0) {
            this.R = (int) this.g.a(ocVar, false, true, 8);
            this.S = this.g.b();
            this.N = C.TIME_UNSET;
            this.L = 1;
            this.l.a();
        }
        b bVar2 = this.h.get(this.R);
        if (bVar2 == null) {
            ocVar.b(i2 - this.S);
            this.L = 0;
            return;
        }
        if (this.L == 1) {
            a(ocVar, 3);
            int i9 = (this.l.a[2] & 6) >> 1;
            if (i9 == 0) {
                this.P = 1;
                int[] iArrA = a(this.Q, 1);
                this.Q = iArrA;
                iArrA[0] = (i2 - this.S) - 3;
            } else {
                a(ocVar, 4);
                int i10 = (this.l.a[3] & 255) + 1;
                this.P = i10;
                int[] iArrA2 = a(this.Q, i10);
                this.Q = iArrA2;
                if (i9 == 2) {
                    int i11 = (i2 - this.S) - 4;
                    int i12 = this.P;
                    Arrays.fill(iArrA2, 0, i12, i11 / i12);
                } else if (i9 == 1) {
                    int i13 = 0;
                    int i14 = 0;
                    while (true) {
                        i3 = this.P;
                        if (i13 >= i3 - 1) {
                            break;
                        }
                        this.Q[i13] = 0;
                        do {
                            i5++;
                            a(ocVar, i5);
                            i4 = this.l.a[i5 - 1] & 255;
                            iArr = this.Q;
                            iArr[i13] = iArr[i13] + i4;
                        } while (i4 == 255);
                        i14 += iArr[i13];
                        i13++;
                    }
                    this.Q[i3 - 1] = ((i2 - this.S) - i5) - i14;
                } else {
                    if (i9 != 3) {
                        throw new lk("Unexpected lacing value: ".concat(String.valueOf(i9)));
                    }
                    int i15 = 0;
                    int i16 = 0;
                    while (true) {
                        int i17 = this.P;
                        if (i15 < i17 - 1) {
                            this.Q[i15] = i6;
                            i5++;
                            a(ocVar, i5);
                            int i18 = i5 - 1;
                            if (this.l.a[i18] == 0) {
                                throw new lk("No valid varint length mask found");
                            }
                            long j = 0;
                            int i19 = 0;
                            while (i19 < i8) {
                                int i20 = i7 << (7 - i19);
                                if ((this.l.a[i18] & i20) != 0) {
                                    i5 += i19;
                                    a(ocVar, i5);
                                    int i21 = i18 + 1;
                                    j = this.l.a[i18] & 255 & (i20 ^ (-1));
                                    while (i21 < i5) {
                                        long j2 = ((long) (this.l.a[i21] & 255)) | (j << i8);
                                        i21++;
                                        j = j2;
                                        i8 = 8;
                                    }
                                    if (i15 <= 0) {
                                        break;
                                    }
                                    j -= (1 << ((i19 * 7) + 6)) - 1;
                                    break;
                                }
                                i19++;
                                i8 = 8;
                                i7 = 1;
                            }
                            long j3 = j;
                            if (j3 < -2147483648L || j3 > 2147483647L) {
                                throw new lk("EBML lacing sample size out of range.");
                            }
                            int i22 = (int) j3;
                            int[] iArr2 = this.Q;
                            if (i15 != 0) {
                                i22 += iArr2[i15 - 1];
                            }
                            iArr2[i15] = i22;
                            i16 += this.Q[i15];
                            i15++;
                            i8 = 8;
                            i6 = 0;
                            i7 = 1;
                        } else {
                            this.Q[i17 - 1] = ((i2 - this.S) - i5) - i16;
                            break;
                        }
                    }
                }
            }
            this.M = this.G + a((this.l.a[0] << 8) | (this.l.a[1] & 255));
            this.T = ((this.l.a[2] & 8) == 8 ? Integer.MIN_VALUE : 0) | ((bVar2.d == 2 || (i == 163 && (this.l.a[2] & 128) == 128)) ? 1 : 0);
            this.L = 2;
            this.O = 0;
        }
        if (i == 163) {
            while (true) {
                int i23 = this.O;
                if (i23 < this.P) {
                    a(bVar2, ((long) ((this.O * bVar2.e) / 1000)) + this.M, this.T, a(ocVar, bVar2, this.Q[i23]), 0);
                    this.O++;
                } else {
                    this.L = 0;
                    return;
                }
            }
        } else {
            while (true) {
                int i24 = this.O;
                if (i24 >= this.P) {
                    return;
                }
                int[] iArr3 = this.Q;
                iArr3[i24] = a(ocVar, bVar2, iArr3[i24]);
                this.O++;
            }
        }
    }

    private void a(b bVar, long j, int i, int i2, int i3) {
        if (bVar.R != null) {
            bVar.R.a(bVar, j, i, i2, i3);
        } else {
            if ("S_TEXT/UTF8".equals(bVar.b) || "S_TEXT/ASS".equals(bVar.b)) {
                if (this.P > 1) {
                    ye.c("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else if (this.N == C.TIME_UNSET) {
                    ye.c("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                } else {
                    a(bVar.b, this.N, this.p.a);
                    op opVar = bVar.U;
                    yk ykVar = this.p;
                    opVar.a(ykVar, ykVar.c());
                    i2 += this.p.c();
                }
            }
            if ((268435456 & i) != 0) {
                if (this.P > 1) {
                    i &= -268435457;
                } else {
                    int iC = this.s.c();
                    bVar.U.a(this.s, iC);
                    i2 += iC;
                }
            }
            bVar.U.a(j, i, i2, i3, bVar.i);
        }
        this.K = true;
    }

    private void a(oc ocVar, int i) throws InterruptedException, IOException {
        if (this.l.c() >= i) {
            return;
        }
        if (this.l.a.length < i) {
            yk ykVar = this.l;
            ykVar.a(Arrays.copyOf(ykVar.a, Math.max(this.l.a.length * 2, i)), this.l.c());
        }
        ocVar.b(this.l.a, this.l.c(), i - this.l.c());
        this.l.b(i);
    }

    private int a(oc ocVar, b bVar, int i) throws InterruptedException, IOException {
        int i2;
        if ("S_TEXT/UTF8".equals(bVar.b)) {
            a(ocVar, b, i);
            return c();
        }
        if ("S_TEXT/ASS".equals(bVar.b)) {
            a(ocVar, d, i);
            return c();
        }
        op opVar = bVar.U;
        if (!this.Z) {
            if (bVar.g) {
                this.T &= -1073741825;
                if (!this.aa) {
                    ocVar.b(this.l.a, 0, 1);
                    this.W++;
                    if ((this.l.a[0] & 128) == 128) {
                        throw new lk("Extension bit is set in signal byte");
                    }
                    this.ad = this.l.a[0];
                    this.aa = true;
                }
                if ((this.ad & 1) == 1) {
                    boolean z = (this.ad & 2) == 2;
                    this.T |= 1073741824;
                    if (!this.ae) {
                        ocVar.b(this.q.a, 0, 8);
                        this.W += 8;
                        this.ae = true;
                        this.l.a[0] = (byte) ((z ? 128 : 0) | 8);
                        this.l.c(0);
                        opVar.a(this.l, 1);
                        this.X++;
                        this.q.c(0);
                        opVar.a(this.q, 8);
                        this.X += 8;
                    }
                    if (z) {
                        if (!this.ab) {
                            ocVar.b(this.l.a, 0, 1);
                            this.W++;
                            this.l.c(0);
                            this.ac = this.l.g();
                            this.ab = true;
                        }
                        int i3 = this.ac * 4;
                        this.l.a(i3);
                        ocVar.b(this.l.a, 0, i3);
                        this.W += i3;
                        short s = (short) ((this.ac / 2) + 1);
                        int i4 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.t;
                        if (byteBuffer == null || byteBuffer.capacity() < i4) {
                            this.t = ByteBuffer.allocate(i4);
                        }
                        this.t.position(0);
                        this.t.putShort(s);
                        int i5 = 0;
                        int i6 = 0;
                        while (true) {
                            i2 = this.ac;
                            if (i5 >= i2) {
                                break;
                            }
                            int iU = this.l.u();
                            if (i5 % 2 == 0) {
                                this.t.putShort((short) (iU - i6));
                            } else {
                                this.t.putInt(iU - i6);
                            }
                            i5++;
                            i6 = iU;
                        }
                        int i7 = (i - this.W) - i6;
                        if (i2 % 2 == 1) {
                            this.t.putInt(i7);
                        } else {
                            this.t.putShort((short) i7);
                            this.t.putInt(0);
                        }
                        this.r.a(this.t.array(), i4);
                        opVar.a(this.r, i4);
                        this.X += i4;
                    }
                }
            } else if (bVar.h != null) {
                this.o.a(bVar.h, bVar.h.length);
            }
            if (bVar.f > 0) {
                this.T |= 268435456;
                this.s.a();
                this.l.a(4);
                this.l.a[0] = (byte) ((i >> 24) & 255);
                this.l.a[1] = (byte) ((i >> 16) & 255);
                this.l.a[2] = (byte) ((i >> 8) & 255);
                this.l.a[3] = (byte) (i & 255);
                opVar.a(this.l, 4);
                this.X += 4;
            }
            this.Z = true;
        }
        int iC = i + this.o.c();
        if ("V_MPEG4/ISO/AVC".equals(bVar.b) || "V_MPEGH/ISO/HEVC".equals(bVar.b)) {
            byte[] bArr = this.k.a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i8 = bVar.V;
            int i9 = 4 - bVar.V;
            while (this.W < iC) {
                int i10 = this.Y;
                if (i10 != 0) {
                    int iA = a(ocVar, opVar, i10);
                    this.W += iA;
                    this.X += iA;
                    this.Y -= iA;
                } else {
                    int iMin = Math.min(i8, this.o.b());
                    ocVar.b(bArr, i9 + iMin, i8 - iMin);
                    if (iMin > 0) {
                        this.o.a(bArr, i9, iMin);
                    }
                    this.W += i8;
                    this.k.c(0);
                    this.Y = this.k.u();
                    this.j.c(0);
                    opVar.a(this.j, 4);
                    this.X += 4;
                }
            }
        } else {
            if (bVar.R != null) {
                xu.b(this.o.c() == 0);
                bVar.R.a(ocVar);
            }
            while (true) {
                int i11 = this.W;
                if (i11 >= iC) {
                    break;
                }
                int iA2 = a(ocVar, opVar, iC - i11);
                this.W += iA2;
                this.X += iA2;
            }
        }
        if ("A_VORBIS".equals(bVar.b)) {
            this.m.c(0);
            opVar.a(this.m, 4);
            this.X += 4;
        }
        return c();
    }

    private int c() {
        int i = this.X;
        d();
        return i;
    }

    private void d() {
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        this.Z = false;
        this.aa = false;
        this.ab = false;
        this.ac = 0;
        this.ad = (byte) 0;
        this.ae = false;
        this.o.a();
    }

    private void a(oc ocVar, byte[] bArr, int i) throws InterruptedException, IOException {
        int length = bArr.length + i;
        if (this.p.a.length < length) {
            this.p.a = Arrays.copyOf(bArr, length + i);
        } else {
            System.arraycopy(bArr, 0, this.p.a, 0, bArr.length);
        }
        ocVar.b(this.p.a, bArr.length, i);
        this.p.a(length);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    private static void a(String str, long j, byte[] bArr) {
        byte b2;
        byte[] bArrA;
        int i;
        int iHashCode = str.hashCode();
        if (iHashCode != 738597099) {
            if (iHashCode == 1422270023 && str.equals("S_TEXT/UTF8")) {
                b2 = 0;
            } else {
                b2 = -1;
            }
        } else if (str.equals("S_TEXT/ASS")) {
            b2 = 1;
        } else {
            b2 = -1;
        }
        if (b2 == 0) {
            bArrA = a(j, "%02d:%02d:%02d,%03d", 1000L);
            i = 19;
        } else if (b2 == 1) {
            bArrA = a(j, "%01d:%02d:%02d:%02d", 10000L);
            i = 21;
        } else {
            throw new IllegalArgumentException();
        }
        System.arraycopy(bArrA, 0, bArr, i, bArrA.length);
    }

    private static byte[] a(long j, String str, long j2) {
        xu.a(j != C.TIME_UNSET);
        int i = (int) (j / 3600000000L);
        long j3 = j - (((long) (i * 3600)) * 1000000);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (((long) (i2 * 60)) * 1000000);
        int i3 = (int) (j4 / 1000000);
        return yw.c(String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (((long) i3) * 1000000)) / j2))));
    }

    private int a(oc ocVar, op opVar, int i) throws InterruptedException, IOException {
        int iB = this.o.b();
        if (iB > 0) {
            int iMin = Math.min(i, iB);
            opVar.a(this.o, iMin);
            return iMin;
        }
        return opVar.a(ocVar, i, false);
    }

    private long a(long j) throws lk {
        long j2 = this.w;
        if (j2 == C.TIME_UNSET) {
            throw new lk("Can't scale timecode prior to timecodeScale being set.");
        }
        return yw.b(j, j2, 1000L);
    }

    private static int[] a(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        return iArr.length >= i ? iArr : new int[Math.max(iArr.length * 2, i)];
    }

    private final class a implements pb {
        private a() {
        }

        /* synthetic */ a(pd pdVar, byte b) {
            this();
        }

        @Override // com.yandex.mobile.ads.impl.pb
        public final int a(int i) {
            return pd.a(i);
        }

        @Override // com.yandex.mobile.ads.impl.pb
        public final boolean b(int i) {
            return pd.b(i);
        }

        @Override // com.yandex.mobile.ads.impl.pb
        public final void a(int i, long j, long j2) throws lk {
            pd.this.a(i, j, j2);
        }

        @Override // com.yandex.mobile.ads.impl.pb
        public final void c(int i) throws lk {
            pd.this.c(i);
        }

        @Override // com.yandex.mobile.ads.impl.pb
        public final void a(int i, long j) throws lk {
            pd.this.a(i, j);
        }

        @Override // com.yandex.mobile.ads.impl.pb
        public final void a(int i, double d) throws lk {
            pd.this.a(i, d);
        }

        @Override // com.yandex.mobile.ads.impl.pb
        public final void a(int i, String str) throws lk {
            pd.this.a(i, str);
        }

        @Override // com.yandex.mobile.ads.impl.pb
        public final void a(int i, int i2, oc ocVar) throws InterruptedException, IOException {
            pd.this.a(i, i2, ocVar);
        }
    }

    private static final class c {
        private final byte[] a = new byte[10];
        private boolean b;
        private int c;
        private long d;
        private int e;
        private int f;
        private int g;

        public final void a() {
            this.b = false;
            this.c = 0;
        }

        public final void a(oc ocVar) throws InterruptedException, IOException {
            if (this.b) {
                return;
            }
            ocVar.d(this.a, 0, 10);
            ocVar.a();
            if (ma.b(this.a) == 0) {
                return;
            }
            this.b = true;
        }

        public final void a(b bVar, long j, int i, int i2, int i3) {
            if (this.b) {
                int i4 = this.c;
                this.c = i4 + 1;
                if (i4 == 0) {
                    this.d = j;
                    this.e = i;
                    this.f = 0;
                }
                this.f += i2;
                this.g = i3;
                if (this.c >= 16) {
                    a(bVar);
                }
            }
        }

        public final void a(b bVar) {
            if (this.c > 0) {
                bVar.U.a(this.d, this.e, this.f, this.g, bVar.i);
                this.c = 0;
            }
        }
    }

    private static final class b {
        public int A;
        public int B;
        public float C;
        public float D;
        public float E;
        public float F;
        public float G;
        public float H;
        public float I;
        public float J;
        public float K;
        public float L;
        public int M;
        public int N;
        public int O;
        public long P;
        public long Q;
        public c R;
        public boolean S;
        public boolean T;
        public op U;
        public int V;
        private String W;
        public String a;
        public String b;
        public int c;
        public int d;
        public int e;
        public int f;
        public boolean g;
        public byte[] h;
        public op.a i;
        public byte[] j;
        public nk k;
        public int l;
        public int m;
        public int n;
        public int o;
        public int p;
        public int q;
        public float r;
        public float s;
        public float t;
        public byte[] u;
        public int v;
        public boolean w;
        public int x;
        public int y;
        public int z;

        private b() {
            this.l = -1;
            this.m = -1;
            this.n = -1;
            this.o = -1;
            this.p = 0;
            this.q = -1;
            this.r = 0.0f;
            this.s = 0.0f;
            this.t = 0.0f;
            this.u = null;
            this.v = -1;
            this.w = false;
            this.x = -1;
            this.y = -1;
            this.z = -1;
            this.A = 1000;
            this.B = 200;
            this.C = -1.0f;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = -1.0f;
            this.G = -1.0f;
            this.H = -1.0f;
            this.I = -1.0f;
            this.J = -1.0f;
            this.K = -1.0f;
            this.L = -1.0f;
            this.M = 1;
            this.N = -1;
            this.O = 8000;
            this.P = 0L;
            this.Q = 0L;
            this.T = true;
            this.W = "eng";
        }

        /* synthetic */ b(byte b) {
            this();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:108:0x01dc A[PHI: r1
          0x01dc: PHI (r1v93 int) = (r1v90 int), (r1v96 int) binds: [B:112:0x01f5, B:106:0x01be] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:147:0x0313  */
        /* JADX WARN: Code duplicated, block: B:148:0x0315  */
        /* JADX WARN: Code duplicated, block: B:151:0x031d  */
        /* JADX WARN: Code duplicated, block: B:152:0x0341  */
        /* JADX WARN: Code duplicated, block: B:154:0x0347  */
        /* JADX WARN: Code duplicated, block: B:156:0x034b  */
        /* JADX WARN: Code duplicated, block: B:158:0x0350  */
        /* JADX WARN: Code duplicated, block: B:161:0x0358  */
        /* JADX WARN: Code duplicated, block: B:163:0x035d  */
        /* JADX WARN: Code duplicated, block: B:166:0x0364  */
        /* JADX WARN: Code duplicated, block: B:169:0x0376  */
        /* JADX WARN: Code duplicated, block: B:172:0x037c  */
        /* JADX WARN: Code duplicated, block: B:174:0x0382  */
        /* JADX WARN: Code duplicated, block: B:194:0x043d  */
        /* JADX WARN: Code duplicated, block: B:196:0x044d  */
        /* JADX WARN: Code duplicated, block: B:199:0x0459  */
        /* JADX WARN: Code duplicated, block: B:200:0x045b  */
        /* JADX WARN: Code duplicated, block: B:202:0x0465  */
        /* JADX WARN: Code duplicated, block: B:203:0x0468  */
        /* JADX WARN: Code duplicated, block: B:205:0x0472  */
        /* JADX WARN: Code duplicated, block: B:206:0x0475  */
        /* JADX WARN: Code duplicated, block: B:208:0x047f  */
        /* JADX WARN: Code duplicated, block: B:209:0x0482  */
        /* JADX WARN: Code duplicated, block: B:212:0x0487  */
        /* JADX WARN: Code duplicated, block: B:231:0x04db  */
        /* JADX WARN: Code duplicated, block: B:233:0x0501  */
        /* JADX WARN: Code duplicated, block: B:235:0x0507  */
        /* JADX WARN: Code duplicated, block: B:236:0x0514  */
        /* JADX WARN: Code duplicated, block: B:238:0x051a  */
        /* JADX WARN: Code duplicated, block: B:239:0x0549  */
        /* JADX WARN: Code duplicated, block: B:241:0x054f  */
        /* JADX WARN: Code duplicated, block: B:95:0x016b  */
        public final void a(od odVar, int i) throws lk {
            byte b;
            List<byte[]> listSingletonList;
            List<byte[]> list;
            int i2;
            int i3;
            int iB;
            int i4;
            int i5;
            le leVarA;
            int i6;
            int i7;
            float f;
            yz yzVar;
            int i8;
            int i9;
            byte[] bArr;
            int i10;
            int i11;
            int i12;
            switch (this.b) {
                case "V_MPEG4/ISO/AP":
                    b = 6;
                    break;
                case "V_MPEG4/ISO/SP":
                    b = 4;
                    break;
                case "A_MS/ACM":
                    b = Ascii.ETB;
                    break;
                case "A_TRUEHD":
                    b = Ascii.DC2;
                    break;
                case "A_VORBIS":
                    b = Ascii.VT;
                    break;
                case "A_MPEG/L2":
                    b = Ascii.SO;
                    break;
                case "A_MPEG/L3":
                    b = Ascii.SI;
                    break;
                case "V_MS/VFW/FOURCC":
                    b = 9;
                    break;
                case "S_DVBSUB":
                    b = Ascii.GS;
                    break;
                case "V_MPEG4/ISO/ASP":
                    b = 5;
                    break;
                case "V_MPEG4/ISO/AVC":
                    b = 7;
                    break;
                case "S_VOBSUB":
                    b = Ascii.ESC;
                    break;
                case "A_DTS/LOSSLESS":
                    b = Ascii.NAK;
                    break;
                case "A_AAC":
                    b = Ascii.CR;
                    break;
                case "A_AC3":
                    b = Ascii.DLE;
                    break;
                case "A_DTS":
                    b = 19;
                    break;
                case "V_AV1":
                    b = 2;
                    break;
                case "V_VP8":
                    b = 0;
                    break;
                case "V_VP9":
                    b = 1;
                    break;
                case "S_HDMV/PGS":
                    b = Ascii.FS;
                    break;
                case "V_THEORA":
                    b = 10;
                    break;
                case "A_DTS/EXPRESS":
                    b = Ascii.DC4;
                    break;
                case "A_PCM/INT/LIT":
                    b = Ascii.CAN;
                    break;
                case "S_TEXT/ASS":
                    b = Ascii.SUB;
                    break;
                case "V_MPEGH/ISO/HEVC":
                    b = 8;
                    break;
                case "S_TEXT/UTF8":
                    b = Ascii.EM;
                    break;
                case "V_MPEG2":
                    b = 3;
                    break;
                case "A_EAC3":
                    b = 17;
                    break;
                case "A_FLAC":
                    b = Ascii.SYN;
                    break;
                case "A_OPUS":
                    b = Ascii.FF;
                    break;
                default:
                    b = -1;
                    break;
            }
            String str = MimeTypes.AUDIO_RAW;
            switch (b) {
                case 0:
                    str = MimeTypes.VIDEO_VP8;
                    listSingletonList = null;
                    i2 = -1;
                    i3 = -1;
                    int i13 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i13 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else if (yh.b(str)) {
                        if (this.p == 0) {
                            i11 = this.n;
                            i6 = -1;
                            if (i11 == -1) {
                                i11 = this.l;
                            }
                            this.n = i11;
                            i12 = this.o;
                            if (i12 == -1) {
                                i12 = this.m;
                            }
                            this.o = i12;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.n;
                        if (i7 != i6 || (i10 = this.o) == i6) {
                            f = -1.0f;
                        } else {
                            f = (this.m * i7) / (this.l * i10);
                        }
                        if (this.w) {
                            if (this.C != -1.0f || this.D == -1.0f || this.E == -1.0f || this.F == -1.0f || this.G == -1.0f || this.H == -1.0f || this.I == -1.0f || this.J == -1.0f || this.K == -1.0f || this.L == -1.0f) {
                                bArr = null;
                            } else {
                                bArr = new byte[25];
                                ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferOrder.put((byte) 0);
                                byteBufferOrder.putShort((short) ((this.C * 50000.0f) + 0.5f));
                                byteBufferOrder.putShort((short) ((this.D * 50000.0f) + 0.5f));
                                byteBufferOrder.putShort((short) ((this.E * 50000.0f) + 0.5f));
                                byteBufferOrder.putShort((short) ((this.F * 50000.0f) + 0.5f));
                                byteBufferOrder.putShort((short) ((this.G * 50000.0f) + 0.5f));
                                byteBufferOrder.putShort((short) ((this.H * 50000.0f) + 0.5f));
                                byteBufferOrder.putShort((short) ((this.I * 50000.0f) + 0.5f));
                                byteBufferOrder.putShort((short) ((this.J * 50000.0f) + 0.5f));
                                byteBufferOrder.putShort((short) (this.K + 0.5f));
                                byteBufferOrder.putShort((short) (this.L + 0.5f));
                                byteBufferOrder.putShort((short) this.A);
                                byteBufferOrder.putShort((short) this.B);
                            }
                            yzVar = new yz(this.x, this.z, this.y, bArr);
                        } else {
                            yzVar = null;
                        }
                        if ("htc_video_rotA-000".equals(this.a)) {
                            i8 = 0;
                        } else if ("htc_video_rotA-090".equals(this.a)) {
                            i8 = 90;
                        } else if ("htc_video_rotA-180".equals(this.a)) {
                            i8 = 180;
                        } else if ("htc_video_rotA-270".equals(this.a)) {
                            i8 = 270;
                        } else {
                            i8 = -1;
                        }
                        if (this.q == 0 || Float.compare(this.r, 0.0f) != 0 || Float.compare(this.s, 0.0f) != 0) {
                            i9 = i8;
                        } else if (Float.compare(this.t, 0.0f) == 0) {
                            i9 = 0;
                        } else if (Float.compare(this.s, 90.0f) == 0) {
                            i9 = 90;
                        } else if (Float.compare(this.s, -180.0f) == 0 || Float.compare(this.s, 180.0f) == 0) {
                            i9 = 180;
                        } else if (Float.compare(this.s, -90.0f) == 0) {
                            i9 = 270;
                        } else {
                            i9 = i8;
                        }
                        leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                    } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                        leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                    } else if (MimeTypes.TEXT_SSA.equals(str)) {
                        ArrayList arrayList = new ArrayList(2);
                        arrayList.add(pd.c);
                        arrayList.add(this.j);
                        leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList);
                    } else if (!MimeTypes.APPLICATION_VOBSUB.equals(str) || MimeTypes.APPLICATION_PGS.equals(str) || MimeTypes.APPLICATION_DVBSUBS.equals(str)) {
                        leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                    } else {
                        throw new lk("Unexpected MIME type.");
                    }
                    op opVarA = odVar.a(this.c);
                    this.U = opVarA;
                    opVarA.a(leVarA);
                    return;
                case 1:
                    str = MimeTypes.VIDEO_VP9;
                    listSingletonList = null;
                    i2 = -1;
                    i3 = -1;
                    int i14 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i14 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList2 = new ArrayList(2);
                            arrayList2.add(pd.c);
                            arrayList2.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList2);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA2 = odVar.a(this.c);
                    this.U = opVarA2;
                    opVarA2.a(leVarA);
                    return;
                case 2:
                    str = MimeTypes.VIDEO_AV1;
                    listSingletonList = null;
                    i2 = -1;
                    i3 = -1;
                    int i15 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i15 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList3 = new ArrayList(2);
                            arrayList3.add(pd.c);
                            arrayList3.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList3);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA3 = odVar.a(this.c);
                    this.U = opVarA3;
                    opVarA3.a(leVarA);
                    return;
                case 3:
                    str = MimeTypes.VIDEO_MPEG2;
                    listSingletonList = null;
                    i2 = -1;
                    i3 = -1;
                    int i16 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i16 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList4 = new ArrayList(2);
                            arrayList4.add(pd.c);
                            arrayList4.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList4);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA4 = odVar.a(this.c);
                    this.U = opVarA4;
                    opVarA4.a(leVarA);
                    return;
                case 4:
                case 5:
                case 6:
                    byte[] bArr2 = this.j;
                    listSingletonList = bArr2 == null ? null : Collections.singletonList(bArr2);
                    str = MimeTypes.VIDEO_MP4V;
                    i2 = -1;
                    i3 = -1;
                    int i17 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i17 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList5 = new ArrayList(2);
                            arrayList5.add(pd.c);
                            arrayList5.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList5);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA5 = odVar.a(this.c);
                    this.U = opVarA5;
                    opVarA5.a(leVarA);
                    return;
                case 7:
                    yy yyVarA = yy.a(new yk(this.j));
                    list = yyVarA.a;
                    this.V = yyVarA.b;
                    str = MimeTypes.VIDEO_H264;
                    listSingletonList = list;
                    i2 = -1;
                    i3 = -1;
                    int i18 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i18 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList6 = new ArrayList(2);
                            arrayList6.add(pd.c);
                            arrayList6.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList6);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA6 = odVar.a(this.c);
                    this.U = opVarA6;
                    opVarA6.a(leVarA);
                    return;
                case 8:
                    zc zcVarA = zc.a(new yk(this.j));
                    list = zcVarA.a;
                    this.V = zcVarA.b;
                    str = MimeTypes.VIDEO_H265;
                    listSingletonList = list;
                    i2 = -1;
                    i3 = -1;
                    int i19 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i19 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList7 = new ArrayList(2);
                            arrayList7.add(pd.c);
                            arrayList7.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList7);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA7 = odVar.a(this.c);
                    this.U = opVarA7;
                    opVarA7.a(leVarA);
                    return;
                case 9:
                    Pair<String, List<byte[]>> pairA = a(new yk(this.j));
                    str = (String) pairA.first;
                    listSingletonList = (List) pairA.second;
                    i2 = -1;
                    i3 = -1;
                    int i110 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i110 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList8 = new ArrayList(2);
                            arrayList8.add(pd.c);
                            arrayList8.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList8);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA8 = odVar.a(this.c);
                    this.U = opVarA8;
                    opVarA8.a(leVarA);
                    return;
                case 10:
                    str = MimeTypes.VIDEO_UNKNOWN;
                    listSingletonList = null;
                    i2 = -1;
                    i3 = -1;
                    int i111 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i111 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList9 = new ArrayList(2);
                            arrayList9.add(pd.c);
                            arrayList9.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList9);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA9 = odVar.a(this.c);
                    this.U = opVarA9;
                    opVarA9.a(leVarA);
                    return;
                case 11:
                    listSingletonList = a(this.j);
                    str = MimeTypes.AUDIO_VORBIS;
                    i2 = -1;
                    i3 = 8192;
                    int i112 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i112 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList10 = new ArrayList(2);
                            arrayList10.add(pd.c);
                            arrayList10.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList10);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA10 = odVar.a(this.c);
                    this.U = opVarA10;
                    opVarA10.a(leVarA);
                    return;
                case 12:
                    listSingletonList = new ArrayList<>(3);
                    listSingletonList.add(this.j);
                    listSingletonList.add(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.P).array());
                    listSingletonList.add(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.Q).array());
                    str = MimeTypes.AUDIO_OPUS;
                    i2 = -1;
                    i3 = 5760;
                    int i113 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i113 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList11 = new ArrayList(2);
                            arrayList11.add(pd.c);
                            arrayList11.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList11);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA11 = odVar.a(this.c);
                    this.U = opVarA11;
                    opVarA11.a(leVarA);
                    return;
                case 13:
                    listSingletonList = Collections.singletonList(this.j);
                    str = MimeTypes.AUDIO_AAC;
                    i2 = -1;
                    i3 = -1;
                    int i114 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i114 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList12 = new ArrayList(2);
                            arrayList12.add(pd.c);
                            arrayList12.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList12);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA12 = odVar.a(this.c);
                    this.U = opVarA12;
                    opVarA12.a(leVarA);
                    return;
                case 14:
                    str = MimeTypes.AUDIO_MPEG_L2;
                    listSingletonList = null;
                    i2 = -1;
                    i3 = 4096;
                    int i115 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i115 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList13 = new ArrayList(2);
                            arrayList13.add(pd.c);
                            arrayList13.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList13);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA13 = odVar.a(this.c);
                    this.U = opVarA13;
                    opVarA13.a(leVarA);
                    return;
                case 15:
                    str = MimeTypes.AUDIO_MPEG;
                    listSingletonList = null;
                    i2 = -1;
                    i3 = 4096;
                    int i116 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i116 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList14 = new ArrayList(2);
                            arrayList14.add(pd.c);
                            arrayList14.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList14);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA14 = odVar.a(this.c);
                    this.U = opVarA14;
                    opVarA14.a(leVarA);
                    return;
                case 16:
                    str = MimeTypes.AUDIO_AC3;
                    listSingletonList = null;
                    i2 = -1;
                    i3 = -1;
                    int i117 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i117 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList15 = new ArrayList(2);
                            arrayList15.add(pd.c);
                            arrayList15.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList15);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA15 = odVar.a(this.c);
                    this.U = opVarA15;
                    opVarA15.a(leVarA);
                    return;
                case 17:
                    str = MimeTypes.AUDIO_E_AC3;
                    listSingletonList = null;
                    i2 = -1;
                    i3 = -1;
                    int i118 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i118 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList16 = new ArrayList(2);
                            arrayList16.add(pd.c);
                            arrayList16.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList16);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA16 = odVar.a(this.c);
                    this.U = opVarA16;
                    opVarA16.a(leVarA);
                    return;
                case 18:
                    this.R = new c();
                    str = MimeTypes.AUDIO_TRUEHD;
                    listSingletonList = null;
                    i2 = -1;
                    i3 = -1;
                    int i119 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i119 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList17 = new ArrayList(2);
                            arrayList17.add(pd.c);
                            arrayList17.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList17);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA17 = odVar.a(this.c);
                    this.U = opVarA17;
                    opVarA17.a(leVarA);
                    return;
                case 19:
                case 20:
                    str = MimeTypes.AUDIO_DTS;
                    listSingletonList = null;
                    i2 = -1;
                    i3 = -1;
                    int i1110 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i1110 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList18 = new ArrayList(2);
                            arrayList18.add(pd.c);
                            arrayList18.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList18);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA18 = odVar.a(this.c);
                    this.U = opVarA18;
                    opVarA18.a(leVarA);
                    return;
                case 21:
                    str = MimeTypes.AUDIO_DTS_HD;
                    listSingletonList = null;
                    i2 = -1;
                    i3 = -1;
                    int i1111 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i1111 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList19 = new ArrayList(2);
                            arrayList19.add(pd.c);
                            arrayList19.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList19);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA19 = odVar.a(this.c);
                    this.U = opVarA19;
                    opVarA19.a(leVarA);
                    return;
                case 22:
                    listSingletonList = Collections.singletonList(this.j);
                    str = MimeTypes.AUDIO_FLAC;
                    i2 = -1;
                    i3 = -1;
                    int i1112 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i1112 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList110 = new ArrayList(2);
                            arrayList110.add(pd.c);
                            arrayList110.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList110);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA110 = odVar.a(this.c);
                    this.U = opVarA110;
                    opVarA110.a(leVarA);
                    return;
                case 23:
                    if (b(new yk(this.j))) {
                        iB = yw.b(this.N);
                        if (iB == 0) {
                            ye.c("MatroskaExtractor", "Unsupported PCM bit depth: " + this.N + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                        } else {
                            i2 = iB;
                            listSingletonList = null;
                        }
                        i3 = -1;
                        int i1113 = (this.T ? 1 : 0) | 0;
                        if (this.S) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        i5 = i1113 | i4;
                        if (yh.a(str)) {
                            leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                        } else {
                            if (yh.b(str)) {
                                if (this.p == 0) {
                                    i11 = this.n;
                                    i6 = -1;
                                    if (i11 == -1) {
                                        i11 = this.l;
                                    }
                                    this.n = i11;
                                    i12 = this.o;
                                    if (i12 == -1) {
                                        i12 = this.m;
                                    }
                                    this.o = i12;
                                } else {
                                    i6 = -1;
                                }
                                i7 = this.n;
                                if (i7 != i6) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (this.w) {
                                    if (this.C != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    yzVar = new yz(this.x, this.z, this.y, bArr);
                                } else {
                                    yzVar = null;
                                }
                                if ("htc_video_rotA-000".equals(this.a)) {
                                    i8 = 0;
                                } else if ("htc_video_rotA-090".equals(this.a)) {
                                    i8 = 90;
                                } else if ("htc_video_rotA-180".equals(this.a)) {
                                    i8 = 180;
                                } else if ("htc_video_rotA-270".equals(this.a)) {
                                    i8 = 270;
                                } else {
                                    i8 = -1;
                                }
                                if (this.q == 0) {
                                    i9 = i8;
                                } else {
                                    i9 = i8;
                                }
                                leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                            } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                                leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                            } else if (MimeTypes.TEXT_SSA.equals(str)) {
                                ArrayList arrayList111 = new ArrayList(2);
                                arrayList111.add(pd.c);
                                arrayList111.add(this.j);
                                leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList111);
                            } else {
                                if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                                }
                                leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                            }
                            break;
                        }
                        op opVarA111 = odVar.a(this.c);
                        this.U = opVarA111;
                        opVarA111.a(leVarA);
                        return;
                    }
                    ye.c("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to ".concat(MimeTypes.AUDIO_UNKNOWN));
                    str = MimeTypes.AUDIO_UNKNOWN;
                    listSingletonList = null;
                    i2 = -1;
                    i3 = -1;
                    int i1114 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i1114 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList112 = new ArrayList(2);
                            arrayList112.add(pd.c);
                            arrayList112.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList112);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA112 = odVar.a(this.c);
                    this.U = opVarA112;
                    opVarA112.a(leVarA);
                    return;
                case 24:
                    iB = yw.b(this.N);
                    if (iB == 0) {
                        ye.c("MatroskaExtractor", "Unsupported PCM bit depth: " + this.N + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                        str = MimeTypes.AUDIO_UNKNOWN;
                        listSingletonList = null;
                        i2 = -1;
                    } else {
                        i2 = iB;
                        listSingletonList = null;
                    }
                    i3 = -1;
                    int i1115 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i1115 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList113 = new ArrayList(2);
                            arrayList113.add(pd.c);
                            arrayList113.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList113);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA113 = odVar.a(this.c);
                    this.U = opVarA113;
                    opVarA113.a(leVarA);
                    return;
                case 25:
                    str = MimeTypes.APPLICATION_SUBRIP;
                    listSingletonList = null;
                    i2 = -1;
                    i3 = -1;
                    int i1116 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i1116 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList114 = new ArrayList(2);
                            arrayList114.add(pd.c);
                            arrayList114.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList114);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA114 = odVar.a(this.c);
                    this.U = opVarA114;
                    opVarA114.a(leVarA);
                    return;
                case 26:
                    str = MimeTypes.TEXT_SSA;
                    listSingletonList = null;
                    i2 = -1;
                    i3 = -1;
                    int i1117 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i1117 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList115 = new ArrayList(2);
                            arrayList115.add(pd.c);
                            arrayList115.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList115);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA115 = odVar.a(this.c);
                    this.U = opVarA115;
                    opVarA115.a(leVarA);
                    return;
                case 27:
                    listSingletonList = Collections.singletonList(this.j);
                    str = MimeTypes.APPLICATION_VOBSUB;
                    i2 = -1;
                    i3 = -1;
                    int i1118 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i1118 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList116 = new ArrayList(2);
                            arrayList116.add(pd.c);
                            arrayList116.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList116);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA116 = odVar.a(this.c);
                    this.U = opVarA116;
                    opVarA116.a(leVarA);
                    return;
                case 28:
                    str = MimeTypes.APPLICATION_PGS;
                    listSingletonList = null;
                    i2 = -1;
                    i3 = -1;
                    int i1119 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i1119 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList117 = new ArrayList(2);
                            arrayList117.add(pd.c);
                            arrayList117.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList117);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA117 = odVar.a(this.c);
                    this.U = opVarA117;
                    opVarA117.a(leVarA);
                    return;
                case 29:
                    byte[] bArr3 = this.j;
                    listSingletonList = Collections.singletonList(new byte[]{bArr3[0], bArr3[1], bArr3[2], bArr3[3]});
                    str = MimeTypes.APPLICATION_DVBSUBS;
                    i2 = -1;
                    i3 = -1;
                    int i11110 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    i5 = i11110 | i4;
                    if (yh.a(str)) {
                        leVarA = le.a(Integer.toString(i), str, -1, i3, this.M, this.O, i2, listSingletonList, this.k, i5, this.W);
                    } else {
                        if (yh.b(str)) {
                            if (this.p == 0) {
                                i11 = this.n;
                                i6 = -1;
                                if (i11 == -1) {
                                    i11 = this.l;
                                }
                                this.n = i11;
                                i12 = this.o;
                                if (i12 == -1) {
                                    i12 = this.m;
                                }
                                this.o = i12;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.n;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.w) {
                                if (this.C != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                yzVar = new yz(this.x, this.z, this.y, bArr);
                            } else {
                                yzVar = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i8 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i8 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i8 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i8 = 270;
                            } else {
                                i8 = -1;
                            }
                            if (this.q == 0) {
                                i9 = i8;
                            } else {
                                i9 = i8;
                            }
                            leVarA = le.a(Integer.toString(i), str, null, i3, this.l, this.m, listSingletonList, i9, f, this.u, this.v, yzVar, this.k);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, this.k);
                        } else if (MimeTypes.TEXT_SSA.equals(str)) {
                            ArrayList arrayList118 = new ArrayList(2);
                            arrayList118.add(pd.c);
                            arrayList118.add(this.j);
                            leVarA = le.a(Integer.toString(i), str, i5, this.W, -1, this.k, Long.MAX_VALUE, arrayList118);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            leVarA = le.a(Integer.toString(i), str, i5, listSingletonList, this.W, this.k);
                        }
                        break;
                    }
                    op opVarA118 = odVar.a(this.c);
                    this.U = opVarA118;
                    opVarA118.a(leVarA);
                    return;
                default:
                    throw new lk("Unrecognized codec identifier.");
            }
        }

        private static Pair<String, List<byte[]>> a(yk ykVar) throws lk {
            try {
                ykVar.d(16);
                long jN = ykVar.n();
                if (jN == 1482049860) {
                    return new Pair<>(MimeTypes.VIDEO_DIVX, null);
                }
                if (jN == 859189832) {
                    return new Pair<>(MimeTypes.VIDEO_H263, null);
                }
                if (jN == 826496599) {
                    byte[] bArr = ykVar.a;
                    for (int iD = ykVar.d() + 20; iD < bArr.length - 4; iD++) {
                        if (bArr[iD] == 0 && bArr[iD + 1] == 0 && bArr[iD + 2] == 1 && bArr[iD + 3] == 15) {
                            return new Pair<>(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(bArr, iD, bArr.length)));
                        }
                    }
                    throw new lk("Failed to find FourCC VC1 initialization data");
                }
                ye.c("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair<>(MimeTypes.VIDEO_UNKNOWN, null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new lk("Error parsing FourCC private data");
            }
        }

        private static List<byte[]> a(byte[] bArr) throws lk {
            try {
                if (bArr[0] != 2) {
                    throw new lk("Error parsing vorbis codec private");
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
                    throw new lk("Error parsing vorbis codec private");
                }
                byte[] bArr2 = new byte[i4];
                System.arraycopy(bArr, i6, bArr2, 0, i4);
                int i8 = i6 + i4;
                if (bArr[i8] != 3) {
                    throw new lk("Error parsing vorbis codec private");
                }
                int i9 = i8 + i7;
                if (bArr[i9] != 5) {
                    throw new lk("Error parsing vorbis codec private");
                }
                byte[] bArr3 = new byte[bArr.length - i9];
                System.arraycopy(bArr, i9, bArr3, 0, bArr.length - i9);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new lk("Error parsing vorbis codec private");
            }
        }

        private static boolean b(yk ykVar) throws lk {
            try {
                int i = ykVar.i();
                if (i == 1) {
                    return true;
                }
                if (i == 65534) {
                    ykVar.c(24);
                    if (ykVar.q() == pd.e.getMostSignificantBits() && ykVar.q() == pd.e.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new lk("Error parsing MS/ACM codec private");
            }
        }
    }
}
