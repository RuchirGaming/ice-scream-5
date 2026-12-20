package com.yandex.mobile.ads.impl;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class uj extends um {
    private static final int[] a = {11, 1, 3, 12, 14, 5, 7, 9};
    private static final int[] b = {0, 4, 8, 12, 16, 20, 24, 28};
    private static final int[] c = {-1, -16711936, -16776961, -16711681, SupportMenu.CATEGORY_MASK, InputDeviceCompat.SOURCE_ANY, -65281};
    private static final int[] d = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
    private static final int[] e = {174, 176, PsExtractor.PRIVATE_STREAM_1, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    private static final int[] f = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, PsExtractor.AUDIO_STREAM, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};
    private static final int[] g = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    private static final boolean[] h = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    private final int j;
    private final int k;
    private final int l;
    private List<ty> o;
    private List<ty> p;
    private int q;
    private int r;
    private boolean s;
    private boolean t;
    private byte u;
    private byte v;
    private boolean x;
    private final yk i = new yk();
    private final ArrayList<a> m = new ArrayList<>();
    private a n = new a(0, 4);
    private int w = 0;

    private static boolean b(byte b2) {
        return (b2 & 224) == 0;
    }

    @Override // com.yandex.mobile.ads.impl.um, com.yandex.mobile.ads.impl.nc
    public final void d() {
    }

    @Override // com.yandex.mobile.ads.impl.um, com.yandex.mobile.ads.impl.uc
    public final /* bridge */ /* synthetic */ void a(long j) {
        super.a(j);
    }

    @Override // com.yandex.mobile.ads.impl.um
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void a(uf ufVar) throws ud {
        super.a(ufVar);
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

    public uj(String str, int i) {
        this.j = MimeTypes.APPLICATION_MP4CEA608.equals(str) ? 2 : 3;
        if (i == 1) {
            this.l = 0;
            this.k = 0;
        } else if (i == 2) {
            this.l = 1;
            this.k = 0;
        } else if (i == 3) {
            this.l = 0;
            this.k = 1;
        } else if (i == 4) {
            this.l = 1;
            this.k = 1;
        } else {
            ye.c("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.l = 0;
            this.k = 0;
        }
        a(0);
        k();
        this.x = true;
    }

    @Override // com.yandex.mobile.ads.impl.um, com.yandex.mobile.ads.impl.nc
    public final void c() {
        super.c();
        this.o = null;
        this.p = null;
        a(0);
        b(4);
        k();
        this.s = false;
        this.t = false;
        this.u = (byte) 0;
        this.v = (byte) 0;
        this.w = 0;
        this.x = true;
    }

    @Override // com.yandex.mobile.ads.impl.um
    protected final boolean e() {
        return this.o != this.p;
    }

    @Override // com.yandex.mobile.ads.impl.um
    protected final ub f() {
        List<ty> list = this.o;
        this.p = list;
        return new un(list);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c1 A[FALL_THROUGH] */
    @Override // com.yandex.mobile.ads.impl.um
    protected final void a(uf ufVar) {
        boolean z;
        boolean z2;
        int i;
        this.i.a(ufVar.b.array(), ufVar.b.limit());
        boolean z3 = false;
        while (true) {
            int iB = this.i.b();
            int i2 = this.j;
            if (iB < i2) {
                if (z3) {
                    int i3 = this.q;
                    if (i3 == 1 || i3 == 3) {
                        this.o = j();
                        return;
                    }
                    return;
                }
                return;
            }
            byte bG = i2 == 2 ? (byte) -4 : (byte) this.i.g();
            int iG = this.i.g();
            int iG2 = this.i.g();
            if ((bG & 2) == 0 && (bG & 1) == this.k) {
                byte b2 = (byte) (iG & 127);
                byte b3 = (byte) (iG2 & 127);
                if (b2 != 0 || b3 != 0) {
                    boolean z4 = this.s;
                    if ((bG & 4) == 4) {
                        boolean[] zArr = h;
                        if (zArr[iG] && zArr[iG2]) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    this.s = z;
                    if (z) {
                        if ((b2 & 240) == 16) {
                            if (this.t && this.u == b2 && this.v == b3) {
                                this.t = false;
                                z2 = true;
                            } else {
                                this.t = true;
                                this.u = b2;
                                this.v = b3;
                            }
                        } else {
                            this.t = false;
                        }
                        z2 = false;
                    } else {
                        this.t = false;
                        z2 = false;
                    }
                    if (!z2) {
                        if (this.s) {
                            if (b2 > 0 && b2 <= 15) {
                                this.x = false;
                            } else if ((b2 & 247) == 20) {
                                if (b3 != 32 && b3 != 47) {
                                    switch (b3) {
                                        default:
                                            switch (b3) {
                                                case 42:
                                                case 43:
                                                    this.x = false;
                                                    break;
                                            }
                                        case 37:
                                        case 38:
                                        case 39:
                                            this.x = true;
                                            break;
                                    }
                                } else {
                                    this.x = true;
                                }
                            }
                            if (this.x) {
                                if (b(b2)) {
                                    this.w = (b2 >> 3) & 1;
                                }
                                if (this.w == this.l) {
                                    if (b(b2)) {
                                        int i4 = b2 & 247;
                                        if (i4 == 17 && (b3 & 240) == 48) {
                                            this.n.a((char) e[b3 & Ascii.SI]);
                                        } else {
                                            int i5 = b2 & 246;
                                            if (i5 == 18 && (b3 & 224) == 32) {
                                                this.n.b();
                                                a aVar = this.n;
                                                if ((b2 & 1) == 0) {
                                                    i = f[b3 & Ascii.US];
                                                } else {
                                                    i = g[b3 & Ascii.US];
                                                }
                                                aVar.a((char) i);
                                            } else if (i4 == 17 && (b3 & 240) == 32) {
                                                this.n.a(' ');
                                                this.n.a((b3 >> 1) & 7, (b3 & 1) == 1);
                                            } else if ((b2 & 240) == 16 && (b3 & 192) == 64) {
                                                int i6 = a[b2 & 7];
                                                if ((b3 & 32) != 0) {
                                                    i6++;
                                                }
                                                if (i6 != this.n.d) {
                                                    if (this.q != 1 && !this.n.a()) {
                                                        a aVar2 = new a(this.q, this.r);
                                                        this.n = aVar2;
                                                        this.m.add(aVar2);
                                                    }
                                                    this.n.d = i6;
                                                }
                                                boolean z5 = (b3 & Ascii.DLE) == 16;
                                                int i7 = (b3 >> 1) & 7;
                                                this.n.a(z5 ? 8 : i7, (b3 & 1) == 1);
                                                if (z5) {
                                                    this.n.e = b[i7];
                                                }
                                            } else if (i4 == 23 && b3 >= 33 && b3 <= 35) {
                                                this.n.f = b3 - 32;
                                            } else if (i5 == 20 && (b3 & 240) == 32) {
                                                if (b3 == 32) {
                                                    a(2);
                                                } else if (b3 != 41) {
                                                    switch (b3) {
                                                        case 37:
                                                            a(1);
                                                            b(2);
                                                            break;
                                                        case 38:
                                                            a(1);
                                                            b(3);
                                                            break;
                                                        case 39:
                                                            a(1);
                                                            b(4);
                                                            break;
                                                        default:
                                                            int i8 = this.q;
                                                            if (i8 != 0) {
                                                                if (b3 != 33) {
                                                                    switch (b3) {
                                                                        case 44:
                                                                            this.o = Collections.emptyList();
                                                                            int i9 = this.q;
                                                                            if (i9 == 1 || i9 == 3) {
                                                                                k();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i8 == 1 && !this.n.a()) {
                                                                                this.n.c();
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            k();
                                                                            break;
                                                                        case 47:
                                                                            this.o = j();
                                                                            k();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.n.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    a(3);
                                                }
                                            }
                                        }
                                    } else {
                                        this.n.a(a(b2));
                                        if ((b3 & 224) != 0) {
                                            this.n.a(a(b3));
                                        }
                                    }
                                    z3 = true;
                                }
                            }
                        } else if (z4) {
                            k();
                            z3 = true;
                        }
                    }
                }
            }
        }
    }

    private List<ty> j() {
        int size = this.m.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i = 0; i < size; i++) {
            ty tyVarD = this.m.get(i).d(Integer.MIN_VALUE);
            arrayList.add(tyVarD);
            if (tyVarD != null) {
                iMin = Math.min(iMin, tyVarD.i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            ty tyVarD2 = (ty) arrayList.get(i2);
            if (tyVarD2 != null) {
                if (tyVarD2.i != iMin) {
                    tyVarD2 = this.m.get(i2).d(iMin);
                }
                arrayList2.add(tyVarD2);
            }
        }
        return arrayList2;
    }

    private void a(int i) {
        int i2 = this.q;
        if (i2 == i) {
            return;
        }
        this.q = i;
        if (i == 3) {
            for (int i3 = 0; i3 < this.m.size(); i3++) {
                this.m.get(i3).b(i);
            }
            return;
        }
        k();
        if (i2 == 3 || i == 1 || i == 0) {
            this.o = Collections.emptyList();
        }
    }

    private void b(int i) {
        this.r = i;
        this.n.c(i);
    }

    private void k() {
        this.n.a(this.q);
        this.m.clear();
        this.m.add(this.n);
    }

    private static char a(byte b2) {
        return (char) d[(b2 & 127) - 32];
    }

    private static class a {
        private final List<C0205a> a = new ArrayList();
        private final List<SpannableString> b = new ArrayList();
        private final StringBuilder c = new StringBuilder();
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;

        public a(int i, int i2) {
            a(i);
            this.h = i2;
        }

        public final void a(int i) {
            this.g = i;
            this.a.clear();
            this.b.clear();
            this.c.setLength(0);
            this.d = 15;
            this.e = 0;
            this.f = 0;
        }

        public final boolean a() {
            return this.a.isEmpty() && this.b.isEmpty() && this.c.length() == 0;
        }

        public final void b(int i) {
            this.g = i;
        }

        public final void c(int i) {
            this.h = i;
        }

        public final void a(int i, boolean z) {
            this.a.add(new C0205a(i, z, this.c.length()));
        }

        public final void b() {
            int length = this.c.length();
            if (length > 0) {
                this.c.delete(length - 1, length);
                for (int size = this.a.size() - 1; size >= 0; size--) {
                    C0205a c0205a = this.a.get(size);
                    if (c0205a.c != length) {
                        return;
                    }
                    c0205a.c--;
                }
            }
        }

        public final void a(char c) {
            this.c.append(c);
        }

        public final void c() {
            this.b.add(d());
            this.c.setLength(0);
            this.a.clear();
            int iMin = Math.min(this.h, this.d);
            while (this.b.size() >= iMin) {
                this.b.remove(0);
            }
        }

        public final ty d(int i) {
            float f;
            int i2;
            int i3;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i4 = 0; i4 < this.b.size(); i4++) {
                spannableStringBuilder.append((CharSequence) this.b.get(i4));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) d());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i5 = this.e + this.f;
            int length = (32 - i5) - spannableStringBuilder.length();
            int i6 = i5 - length;
            if (i == Integer.MIN_VALUE) {
                if (this.g != 2 || (Math.abs(i6) >= 3 && length >= 0)) {
                    i = (this.g != 2 || i6 <= 0) ? 0 : 2;
                } else {
                    i = 1;
                }
            }
            if (i != 1) {
                if (i == 2) {
                    i5 = 32 - length;
                }
                f = ((i5 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f = 0.5f;
            }
            if (this.g == 1 || (i2 = this.d) > 7) {
                i2 = (this.d - 15) - 2;
                i3 = 2;
            } else {
                i3 = 0;
            }
            return new ty(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, i2, 1, i3, f, i, -3.4028235E38f);
        }

        private SpannableString d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.c);
            int length = spannableStringBuilder.length();
            int i = 0;
            int i2 = -1;
            int i3 = -1;
            int i4 = 0;
            int i5 = -1;
            int i6 = -1;
            boolean z = false;
            while (i < this.a.size()) {
                C0205a c0205a = this.a.get(i);
                boolean z2 = c0205a.b;
                int i7 = c0205a.a;
                if (i7 != 8) {
                    boolean z3 = i7 == 7;
                    if (i7 != 7) {
                        i6 = uj.c[i7];
                    }
                    z = z3;
                }
                int i8 = c0205a.c;
                i++;
                if (i8 != (i < this.a.size() ? this.a.get(i).c : length)) {
                    if (i2 != -1 && !z2) {
                        a(spannableStringBuilder, i2, i8);
                        i2 = -1;
                    } else if (i2 == -1 && z2) {
                        i2 = i8;
                    }
                    if (i3 != -1 && !z) {
                        b(spannableStringBuilder, i3, i8);
                        i3 = -1;
                    } else if (i3 == -1 && z) {
                        i3 = i8;
                    }
                    if (i6 != i5) {
                        a(spannableStringBuilder, i4, i8, i5);
                        i5 = i6;
                        i4 = i8;
                    }
                }
            }
            if (i2 != -1 && i2 != length) {
                a(spannableStringBuilder, i2, length);
            }
            if (i3 != -1 && i3 != length) {
                b(spannableStringBuilder, i3, length);
            }
            if (i4 != length) {
                a(spannableStringBuilder, i4, length, i5);
            }
            return new SpannableString(spannableStringBuilder);
        }

        private static void a(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }

        private static void b(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i, i2, 33);
        }

        private static void a(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3) {
            if (i3 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i, i2, 33);
        }

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uj$a$a, reason: collision with other inner class name */
        private static class C0205a {
            public final int a;
            public final boolean b;
            public int c;

            public C0205a(int i, boolean z, int i2) {
                this.a = i;
                this.b = z;
                this.c = i2;
            }
        }
    }
}
