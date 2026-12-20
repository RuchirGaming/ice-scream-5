package com.yandex.mobile.ads.impl;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.text.Typography;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ul extends um {
    private final yk a = new yk();
    private final yj b = new yj();
    private final int c;
    private final a[] d;
    private a e;
    private List<ty> f;
    private List<ty> g;
    private b h;
    private int i;

    @Override // com.yandex.mobile.ads.impl.um, com.yandex.mobile.ads.impl.uc
    public final /* bridge */ /* synthetic */ void a(long j) {
        super.a(j);
    }

    @Override // com.yandex.mobile.ads.impl.um
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void a(uf ufVar) throws ud {
        super.a(ufVar);
    }

    @Override // com.yandex.mobile.ads.impl.um, com.yandex.mobile.ads.impl.nc
    public final /* bridge */ /* synthetic */ void d() {
        super.d();
    }

    @Override // com.yandex.mobile.ads.impl.um
    /* JADX INFO: renamed from: g */
    public final /* bridge */ /* synthetic */ ug b() throws ud {
        return super.b();
    }

    @Override // com.yandex.mobile.ads.impl.um
    /* JADX INFO: renamed from: h */
    public final /* bridge */ /* synthetic */ uf a() throws ud {
        return super.a();
    }

    public ul(int i) {
        this.c = i == -1 ? 1 : i;
        this.d = new a[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.d[i2] = new a();
        }
        this.e = this.d[0];
        l();
    }

    @Override // com.yandex.mobile.ads.impl.um, com.yandex.mobile.ads.impl.nc
    public final void c() {
        super.c();
        this.f = null;
        this.g = null;
        this.i = 0;
        this.e = this.d[0];
        l();
        this.h = null;
    }

    @Override // com.yandex.mobile.ads.impl.um
    protected final boolean e() {
        return this.f != this.g;
    }

    @Override // com.yandex.mobile.ads.impl.um
    protected final ub f() {
        List<ty> list = this.f;
        this.g = list;
        return new un(list);
    }

    @Override // com.yandex.mobile.ads.impl.um
    protected final void a(uf ufVar) {
        this.a.a(ufVar.b.array(), ufVar.b.limit());
        while (this.a.b() >= 3) {
            int iG = this.a.g() & 7;
            int i = iG & 3;
            boolean z = (iG & 4) == 4;
            byte bG = (byte) this.a.g();
            byte bG2 = (byte) this.a.g();
            if (i == 2 || i == 3) {
                if (z) {
                    if (i == 3) {
                        i();
                        int i2 = (bG & 192) >> 6;
                        int i3 = bG & 63;
                        if (i3 == 0) {
                            i3 = 64;
                        }
                        b bVar = new b(i2, i3);
                        this.h = bVar;
                        byte[] bArr = bVar.c;
                        b bVar2 = this.h;
                        int i4 = bVar2.d;
                        bVar2.d = i4 + 1;
                        bArr[i4] = bG2;
                    } else {
                        xu.a(i == 2);
                        b bVar3 = this.h;
                        if (bVar3 == null) {
                            ye.d("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = bVar3.c;
                            b bVar4 = this.h;
                            int i5 = bVar4.d;
                            bVar4.d = i5 + 1;
                            bArr2[i5] = bG;
                            byte[] bArr3 = this.h.c;
                            b bVar5 = this.h;
                            int i6 = bVar5.d;
                            bVar5.d = i6 + 1;
                            bArr3[i6] = bG2;
                        }
                    }
                    if (this.h.d == (this.h.b * 2) - 1) {
                        i();
                    }
                }
            }
        }
    }

    private void i() {
        if (this.h == null) {
            return;
        }
        j();
        this.h = null;
    }

    private void j() {
        if (this.h.d != (this.h.b * 2) - 1) {
            ye.c("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.h.b * 2) - 1) + ", but current index is " + this.h.d + " (sequence number " + this.h.a + "); ignoring packet");
            return;
        }
        this.b.a(this.h.c, this.h.d);
        int iC = this.b.c(3);
        int iC2 = this.b.c(5);
        if (iC == 7) {
            this.b.b(2);
            iC = this.b.c(6);
            if (iC < 7) {
                ye.c("Cea708Decoder", "Invalid extended service number: ".concat(String.valueOf(iC)));
            }
        }
        if (iC2 == 0) {
            if (iC != 0) {
                ye.c("Cea708Decoder", "serviceNumber is non-zero (" + iC + ") when blockSize is 0");
                return;
            }
            return;
        }
        if (iC != this.c) {
            return;
        }
        boolean z = false;
        while (this.b.a() > 0) {
            int iC3 = this.b.c(8);
            if (iC3 == 16) {
                int iC4 = this.b.c(8);
                if (iC4 <= 31) {
                    c(iC4);
                } else {
                    if (iC4 <= 127) {
                        g(iC4);
                    } else if (iC4 <= 159) {
                        d(iC4);
                    } else if (iC4 <= 255) {
                        h(iC4);
                    } else {
                        ye.c("Cea708Decoder", "Invalid extended command: ".concat(String.valueOf(iC4)));
                    }
                    z = true;
                }
            } else if (iC3 <= 31) {
                a(iC3);
            } else {
                if (iC3 <= 127) {
                    e(iC3);
                } else if (iC3 <= 159) {
                    b(iC3);
                } else if (iC3 <= 255) {
                    f(iC3);
                } else {
                    ye.c("Cea708Decoder", "Invalid base command: ".concat(String.valueOf(iC3)));
                }
                z = true;
            }
        }
        if (z) {
            this.f = k();
        }
    }

    private void a(int i) {
        if (i != 0) {
            if (i == 3) {
                this.f = k();
                return;
            }
            if (i == 8) {
                this.e.f();
                return;
            }
            switch (i) {
                case 12:
                    l();
                    break;
                case 13:
                    this.e.a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i >= 17 && i <= 23) {
                        ye.c("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: ".concat(String.valueOf(i)));
                        this.b.b(8);
                    } else if (i >= 24 && i <= 31) {
                        ye.c("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: ".concat(String.valueOf(i)));
                        this.b.b(16);
                    } else {
                        ye.c("Cea708Decoder", "Invalid C0 command: ".concat(String.valueOf(i)));
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void b(int i) {
        int i2 = 1;
        switch (i) {
            case 128:
            case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
            case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
            case 131:
            case 132:
            case 133:
            case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
            case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                int i3 = i - 128;
                if (this.i != i3) {
                    this.i = i3;
                    this.e = this.d[i3];
                }
                break;
            case 136:
                while (i2 <= 8) {
                    if (this.b.e()) {
                        this.d[8 - i2].c();
                    }
                    i2++;
                }
                break;
            case 137:
                for (int i4 = 1; i4 <= 8; i4++) {
                    if (this.b.e()) {
                        this.d[8 - i4].a(true);
                    }
                }
                break;
            case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
                while (i2 <= 8) {
                    if (this.b.e()) {
                        this.d[8 - i2].a(false);
                    }
                    i2++;
                }
                break;
            case 139:
                for (int i5 = 1; i5 <= 8; i5++) {
                    if (this.b.e()) {
                        a aVar = this.d[8 - i5];
                        aVar.a(!aVar.e());
                    }
                }
                break;
            case IronSourceConstants.USING_CACHE_FOR_INIT_EVENT /* 140 */:
                while (i2 <= 8) {
                    if (this.b.e()) {
                        this.d[8 - i2].b();
                    }
                    i2++;
                }
                break;
            case 141:
                this.b.b(8);
                break;
            case 142:
                break;
            case 143:
                l();
                break;
            case 144:
                if (!this.e.d()) {
                    this.b.b(16);
                } else {
                    this.b.c(4);
                    this.b.c(2);
                    this.b.c(2);
                    boolean zE = this.b.e();
                    boolean zE2 = this.b.e();
                    this.b.c(3);
                    this.b.c(3);
                    this.e.a(zE, zE2);
                }
                break;
            case 145:
                if (!this.e.d()) {
                    this.b.b(24);
                } else {
                    int iA = a.a(this.b.c(2), this.b.c(2), this.b.c(2), this.b.c(2));
                    int iA2 = a.a(this.b.c(2), this.b.c(2), this.b.c(2), this.b.c(2));
                    this.b.b(2);
                    a.a(this.b.c(2), this.b.c(2), this.b.c(2));
                    this.e.b(iA, iA2);
                }
                break;
            case 146:
                if (!this.e.d()) {
                    this.b.b(16);
                } else {
                    this.b.b(4);
                    int iC = this.b.c(4);
                    this.b.b(2);
                    this.b.c(6);
                    this.e.a(iC);
                }
                break;
            case 147:
            case 148:
            case 149:
            case IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED /* 150 */:
            default:
                ye.c("Cea708Decoder", "Invalid C1 command: ".concat(String.valueOf(i)));
                break;
            case 151:
                if (!this.e.d()) {
                    this.b.b(32);
                } else {
                    int iA3 = a.a(this.b.c(2), this.b.c(2), this.b.c(2), this.b.c(2));
                    this.b.c(2);
                    a.a(this.b.c(2), this.b.c(2), this.b.c(2));
                    this.b.e();
                    this.b.e();
                    this.b.c(2);
                    this.b.c(2);
                    int iC2 = this.b.c(2);
                    this.b.b(8);
                    this.e.a(iA3, iC2);
                }
                break;
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
                int i6 = i - 152;
                a aVar2 = this.d[i6];
                this.b.b(2);
                boolean zE3 = this.b.e();
                boolean zE4 = this.b.e();
                this.b.e();
                int iC3 = this.b.c(3);
                boolean zE5 = this.b.e();
                int iC4 = this.b.c(7);
                int iC5 = this.b.c(8);
                int iC6 = this.b.c(4);
                int iC7 = this.b.c(4);
                this.b.b(2);
                this.b.c(6);
                this.b.b(2);
                aVar2.a(zE3, zE4, iC3, zE5, iC4, iC5, iC7, iC6, this.b.c(3), this.b.c(3));
                if (this.i != i6) {
                    this.i = i6;
                    this.e = this.d[i6];
                }
                break;
        }
    }

    private void c(int i) {
        if (i > 7) {
            if (i <= 15) {
                this.b.b(8);
            } else if (i <= 23) {
                this.b.b(16);
            } else if (i <= 31) {
                this.b.b(24);
            }
        }
    }

    private void d(int i) {
        if (i <= 135) {
            this.b.b(32);
            return;
        }
        if (i <= 143) {
            this.b.b(40);
        } else if (i <= 159) {
            this.b.b(2);
            this.b.b(this.b.c(6) * 8);
        }
    }

    private void e(int i) {
        if (i == 127) {
            this.e.a((char) 9835);
        } else {
            this.e.a((char) (i & 255));
        }
    }

    private void f(int i) {
        this.e.a((char) (i & 255));
    }

    private void g(int i) {
        if (i == 32) {
            this.e.a(' ');
            return;
        }
        if (i == 33) {
            this.e.a(Typography.nbsp);
            return;
        }
        if (i == 37) {
            this.e.a(Typography.ellipsis);
            return;
        }
        if (i == 42) {
            this.e.a((char) 352);
            return;
        }
        if (i == 44) {
            this.e.a((char) 338);
            return;
        }
        if (i == 63) {
            this.e.a((char) 376);
            return;
        }
        if (i == 57) {
            this.e.a(Typography.tm);
            return;
        }
        if (i == 58) {
            this.e.a((char) 353);
            return;
        }
        if (i == 60) {
            this.e.a((char) 339);
            return;
        }
        if (i != 61) {
            switch (i) {
                case 48:
                    this.e.a((char) 9608);
                    break;
                case 49:
                    this.e.a(Typography.leftSingleQuote);
                    break;
                case 50:
                    this.e.a(Typography.rightSingleQuote);
                    break;
                case 51:
                    this.e.a(Typography.leftDoubleQuote);
                    break;
                case 52:
                    this.e.a(Typography.rightDoubleQuote);
                    break;
                case 53:
                    this.e.a(Typography.bullet);
                    break;
                default:
                    switch (i) {
                        case 118:
                            this.e.a((char) 8539);
                            break;
                        case 119:
                            this.e.a((char) 8540);
                            break;
                        case 120:
                            this.e.a((char) 8541);
                            break;
                        case 121:
                            this.e.a((char) 8542);
                            break;
                        case 122:
                            this.e.a((char) 9474);
                            break;
                        case 123:
                            this.e.a((char) 9488);
                            break;
                        case 124:
                            this.e.a((char) 9492);
                            break;
                        case 125:
                            this.e.a((char) 9472);
                            break;
                        case 126:
                            this.e.a((char) 9496);
                            break;
                        case 127:
                            this.e.a((char) 9484);
                            break;
                        default:
                            ye.c("Cea708Decoder", "Invalid G2 character: ".concat(String.valueOf(i)));
                            break;
                    }
                    break;
            }
            return;
        }
        this.e.a((char) 8480);
    }

    private void h(int i) {
        if (i == 160) {
            this.e.a((char) 13252);
        } else {
            ye.c("Cea708Decoder", "Invalid G3 character: ".concat(String.valueOf(i)));
            this.e.a('_');
        }
    }

    private List<ty> k() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            if (!this.d[i].a() && this.d[i].e()) {
                arrayList.add(this.d[i].g());
            }
        }
        Collections.sort(arrayList);
        return Collections.unmodifiableList(arrayList);
    }

    private void l() {
        for (int i = 0; i < 8; i++) {
            this.d[i].b();
        }
    }

    private static final class b {
        public final int a;
        public final int b;
        public final byte[] c;
        int d = 0;

        public b(int i, int i2) {
            this.a = i;
            this.b = i2;
            this.c = new byte[(i2 * 2) - 1];
        }
    }

    private static final class a {
        public static final int a = a(2, 2, 2, 0);
        public static final int b = a(0, 0, 0, 0);
        public static final int c;
        private static final int[] d;
        private static final int[] e;
        private static final int[] f;
        private static final boolean[] g;
        private static final int[] h;
        private static final int[] i;
        private static final int[] j;
        private static final int[] k;
        private int A;
        private int B;
        private int C;
        private int D;
        private int E;
        private int F;
        private int G;
        private final List<SpannableString> l = new ArrayList();
        private final SpannableStringBuilder m = new SpannableStringBuilder();
        private boolean n;
        private boolean o;
        private int p;
        private boolean q;
        private int r;
        private int s;
        private int t;
        private int u;
        private boolean v;
        private int w;
        private int x;
        private int y;
        private int z;

        static {
            int iA = a(0, 0, 0, 3);
            c = iA;
            d = new int[]{0, 0, 0, 0, 0, 2, 0};
            e = new int[]{0, 0, 0, 0, 0, 0, 2};
            f = new int[]{3, 3, 3, 3, 3, 3, 1};
            g = new boolean[]{false, false, false, true, true, true, false};
            int i2 = b;
            h = new int[]{i2, iA, i2, i2, iA, i2, i2};
            i = new int[]{0, 1, 2, 3, 4, 3, 4};
            j = new int[]{0, 0, 0, 0, 0, 3, 3};
            k = new int[]{i2, i2, i2, i2, i2, iA, iA};
        }

        public a() {
            b();
        }

        public final void b() {
            c();
            this.n = false;
            this.o = false;
            this.p = 4;
            this.q = false;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = 15;
            this.v = true;
            this.w = 0;
            this.x = 0;
            this.y = 0;
            int i2 = b;
            this.z = i2;
            this.D = a;
            this.F = i2;
        }

        public final void c() {
            this.l.clear();
            this.m.clear();
            this.A = -1;
            this.B = -1;
            this.C = -1;
            this.E = -1;
            this.G = 0;
        }

        public final boolean d() {
            return this.n;
        }

        public final void a(boolean z) {
            this.o = z;
        }

        public final boolean e() {
            return this.o;
        }

        public final void a(boolean z, boolean z2, int i2, boolean z3, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.n = true;
            this.o = z;
            this.v = z2;
            this.p = i2;
            this.q = z3;
            this.r = i3;
            this.s = i4;
            this.t = i6;
            int i9 = i5 + 1;
            if (this.u != i9) {
                this.u = i9;
                while (true) {
                    if ((!z2 || this.l.size() < this.u) && this.l.size() < 15) {
                        break;
                    } else {
                        this.l.remove(0);
                    }
                }
            }
            if (i7 != 0 && this.x != i7) {
                this.x = i7;
                int i10 = i7 - 1;
                a(h[i10], d[i10]);
            }
            if (i8 == 0 || this.y == i8) {
                return;
            }
            this.y = i8;
            a(false, false);
            b(a, k[i8 - 1]);
        }

        public final void a(int i2, int i3) {
            this.z = i2;
            this.w = i3;
        }

        public final void a(boolean z, boolean z2) {
            if (this.A != -1) {
                if (!z) {
                    this.m.setSpan(new StyleSpan(2), this.A, this.m.length(), 33);
                    this.A = -1;
                }
            } else if (z) {
                this.A = this.m.length();
            }
            if (this.B == -1) {
                if (z2) {
                    this.B = this.m.length();
                }
            } else {
                if (z2) {
                    return;
                }
                this.m.setSpan(new UnderlineSpan(), this.B, this.m.length(), 33);
                this.B = -1;
            }
        }

        public final void b(int i2, int i3) {
            if (this.C != -1 && this.D != i2) {
                this.m.setSpan(new ForegroundColorSpan(this.D), this.C, this.m.length(), 33);
            }
            if (i2 != a) {
                this.C = this.m.length();
                this.D = i2;
            }
            if (this.E != -1 && this.F != i3) {
                this.m.setSpan(new BackgroundColorSpan(this.F), this.E, this.m.length(), 33);
            }
            if (i3 != b) {
                this.E = this.m.length();
                this.F = i3;
            }
        }

        public final void a(int i2) {
            if (this.G != i2) {
                a('\n');
            }
            this.G = i2;
        }

        public final void f() {
            int length = this.m.length();
            if (length > 0) {
                this.m.delete(length - 1, length);
            }
        }

        public final void a(char c2) {
            if (c2 == '\n') {
                this.l.add(h());
                this.m.clear();
                if (this.A != -1) {
                    this.A = 0;
                }
                if (this.B != -1) {
                    this.B = 0;
                }
                if (this.C != -1) {
                    this.C = 0;
                }
                if (this.E != -1) {
                    this.E = 0;
                }
                while (true) {
                    if ((!this.v || this.l.size() < this.u) && this.l.size() < 15) {
                        return;
                    } else {
                        this.l.remove(0);
                    }
                }
            } else {
                this.m.append(c2);
            }
        }

        private SpannableString h() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.m);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.A != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.A, length, 33);
                }
                if (this.B != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.B, length, 33);
                }
                if (this.C != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.D), this.C, length, 33);
                }
                if (this.E != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.F), this.E, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public final uk g() {
            Layout.Alignment alignment;
            float f2;
            float f3;
            int i2;
            int i3;
            if (a()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i4 = 0; i4 < this.l.size(); i4++) {
                spannableStringBuilder.append((CharSequence) this.l.get(i4));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) h());
            int i5 = this.w;
            if (i5 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i5 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i5 != 2) {
                if (i5 != 3) {
                    throw new IllegalArgumentException("Unexpected justification value: " + this.w);
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            Layout.Alignment alignment2 = alignment;
            if (this.q) {
                f2 = this.s / 99.0f;
                f3 = this.r / 99.0f;
            } else {
                f2 = this.s / 209.0f;
                f3 = this.r / 74.0f;
            }
            float f4 = (f2 * 0.9f) + 0.05f;
            float f5 = (f3 * 0.9f) + 0.05f;
            int i6 = this.t;
            if (i6 % 3 == 0) {
                i2 = 0;
            } else {
                i2 = i6 % 3 == 1 ? 1 : 2;
            }
            int i7 = this.t;
            if (i7 / 3 == 0) {
                i3 = 0;
            } else {
                i3 = i7 / 3 == 1 ? 1 : 2;
            }
            return new uk(spannableStringBuilder, alignment2, f5, i2, f4, i3, this.z != b, this.z, this.p);
        }

        public static int a(int i2, int i3, int i4) {
            return a(i2, i3, i4, 0);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0021  */
        public static int a(int i2, int i3, int i4, int i5) {
            int i6;
            xu.a(i2, 4);
            xu.a(i3, 4);
            xu.a(i4, 4);
            xu.a(i5, 4);
            if (i5 == 0 || i5 == 1) {
                i6 = 255;
            } else if (i5 == 2) {
                i6 = 127;
            } else if (i5 != 3) {
                i6 = 255;
            } else {
                i6 = 0;
            }
            return Color.argb(i6, i2 > 1 ? 255 : 0, i3 > 1 ? 255 : 0, i4 > 1 ? 255 : 0);
        }

        public final boolean a() {
            if (this.n) {
                return this.l.isEmpty() && this.m.length() == 0;
            }
            return true;
        }
    }
}
