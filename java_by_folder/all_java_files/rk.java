package com.yandex.mobile.ads.impl;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class rk implements ob {
    public static final of a = new of() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$rk$VnPzd9gGJrRL7c2Cu9F0UDF7LFw
        @Override // com.yandex.mobile.ads.impl.of
        public final ob[] createExtractors() {
            return rk.b();
        }
    };
    private final int b;
    private final List<yu> c;
    private final yk d;
    private final SparseIntArray e;
    private final rl.c f;
    private final SparseArray<rl> g;
    private final SparseBooleanArray h;
    private final SparseBooleanArray i;
    private final rj j;
    private ri k;
    private od l;
    private int m;
    private boolean n;
    private boolean o;
    private boolean p;
    private rl q;
    private int r;
    private int s;

    static /* synthetic */ int b(rk rkVar) {
        int i = rkVar.m;
        rkVar.m = i + 1;
        return i;
    }

    static /* synthetic */ boolean l(rk rkVar) {
        rkVar.n = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ob[] b() {
        return new ob[]{new rk()};
    }

    public rk() {
        this((byte) 0);
    }

    private rk(byte b2) {
        this(1, 0);
    }

    public rk(int i, int i2) {
        this(i, new yu(0L), new qp(i2));
    }

    private rk(int i, yu yuVar, rl.c cVar) {
        this.f = (rl.c) xu.b(cVar);
        this.b = i;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(yuVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(yuVar);
        }
        this.d = new yk(new byte[9400], 0);
        this.h = new SparseBooleanArray();
        this.i = new SparseBooleanArray();
        this.g = new SparseArray<>();
        this.e = new SparseIntArray();
        this.j = new rj();
        this.s = -1;
        a();
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final boolean a(oc ocVar) throws InterruptedException, IOException {
        boolean z;
        byte[] bArr = this.d.a;
        ocVar.d(bArr, 0, 940);
        for (int i = 0; i < 188; i++) {
            int i2 = 0;
            while (true) {
                if (i2 >= 5) {
                    z = true;
                    break;
                }
                if (bArr[(i2 * TsExtractor.TS_PACKET_SIZE) + i] != 71) {
                    z = false;
                    break;
                }
                i2++;
            }
            if (z) {
                ocVar.b(i);
                return true;
            }
        }
        return false;
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(od odVar) {
        this.l = odVar;
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(long j, long j2) {
        ri riVar;
        xu.b(this.b != 2);
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            yu yuVar = this.c.get(i);
            if ((yuVar.c() == C.TIME_UNSET) || (yuVar.c() != 0 && yuVar.a() != j2)) {
                yuVar.d();
                yuVar.a(j2);
            }
        }
        if (j2 != 0 && (riVar = this.k) != null) {
            riVar.a(j2);
        }
        this.d.a();
        this.e.clear();
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            this.g.valueAt(i2).a();
        }
        this.r = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    @Override // com.yandex.mobile.ads.impl.ob
    public final int a(oc ocVar, om omVar) throws InterruptedException, IOException {
        ?? r14;
        boolean z;
        boolean z2;
        long jD = ocVar.d();
        if (this.n) {
            if (((jD == -1 || this.b == 2) ? false : true) && !this.j.a()) {
                return this.j.a(ocVar, omVar, this.s);
            }
            if (this.o) {
                z2 = false;
            } else {
                this.o = true;
                if (this.j.b() != C.TIME_UNSET) {
                    z2 = false;
                    ri riVar = new ri(this.j.c(), this.j.b(), jD, this.s);
                    this.k = riVar;
                    this.l.a(riVar.a());
                } else {
                    z2 = false;
                    this.l.a(new on.b(this.j.b()));
                }
            }
            if (this.p) {
                this.p = z2;
                a(0L, 0L);
                if (ocVar.c() != 0) {
                    omVar.a = 0L;
                    return 1;
                }
            }
            ri riVar2 = this.k;
            r14 = z2;
            if (riVar2 != null) {
                r14 = z2;
                if (riVar2.b()) {
                    return this.k.a(ocVar, omVar);
                }
            }
        } else {
            r14 = 0;
        }
        byte[] bArr = this.d.a;
        if (9400 - this.d.d() < 188) {
            int iB = this.d.b();
            if (iB > 0) {
                System.arraycopy(bArr, this.d.d(), bArr, r14, iB);
            }
            this.d.a(bArr, iB);
        }
        while (true) {
            if (this.d.b() >= 188) {
                z = true;
                break;
            }
            int iC = this.d.c();
            int iA = ocVar.a(bArr, iC, 9400 - iC);
            if (iA == -1) {
                z = false;
                break;
            }
            this.d.b(iC + iA);
        }
        if (!z) {
            return -1;
        }
        int iD = this.d.d();
        int iC2 = this.d.c();
        int iA2 = rm.a(this.d.a, iD, iC2);
        this.d.c(iA2);
        int i = iA2 + TsExtractor.TS_PACKET_SIZE;
        if (i > iC2) {
            int i2 = this.r + (iA2 - iD);
            this.r = i2;
            if (this.b == 2 && i2 > 376) {
                throw new lk("Cannot find sync byte. Most likely not a Transport Stream.");
            }
        } else {
            this.r = r14;
        }
        int iC3 = this.d.c();
        if (i > iC3) {
            return r14;
        }
        int iO = this.d.o();
        if ((8388608 & iO) != 0) {
            this.d.c(i);
            return r14;
        }
        int i3 = ((4194304 & iO) != 0 ? 1 : 0) | 0;
        int i4 = (2096896 & iO) >> 8;
        boolean z3 = (iO & 32) != 0;
        rl rlVar = (iO & 16) != 0 ? this.g.get(i4) : null;
        if (rlVar == null) {
            this.d.c(i);
            return r14;
        }
        if (this.b != 2) {
            int i5 = iO & 15;
            int i6 = this.e.get(i4, i5 - 1);
            this.e.put(i4, i5);
            if (i6 == i5) {
                this.d.c(i);
                return r14;
            }
            if (i5 != ((i6 + 1) & 15)) {
                rlVar.a();
            }
        }
        if (z3) {
            int iG = this.d.g();
            i3 |= (this.d.g() & 64) != 0 ? 2 : 0;
            this.d.d(iG - 1);
        }
        boolean z4 = this.n;
        if (this.b == 2 || z4 || !this.i.get(i4, r14)) {
            this.d.b(i);
            rlVar.a(this.d, i3);
            this.d.b(iC3);
        }
        if (this.b != 2 && !z4 && this.n && jD != -1) {
            this.p = true;
        }
        this.d.c(i);
        return r14;
    }

    private void a() {
        this.h.clear();
        this.g.clear();
        SparseArray<rl> sparseArrayA = this.f.a();
        int size = sparseArrayA.size();
        for (int i = 0; i < size; i++) {
            this.g.put(sparseArrayA.keyAt(i), sparseArrayA.valueAt(i));
        }
        this.g.put(0, new rf(new a()));
        this.q = null;
    }

    private class a implements re {
        private final yj b = new yj(new byte[4]);

        @Override // com.yandex.mobile.ads.impl.re
        public final void a(yu yuVar, od odVar, rl.d dVar) {
        }

        public a() {
        }

        @Override // com.yandex.mobile.ads.impl.re
        public final void a(yk ykVar) {
            if (ykVar.g() == 0 && (ykVar.g() & 128) != 0) {
                ykVar.d(6);
                int iB = ykVar.b() / 4;
                for (int i = 0; i < iB; i++) {
                    ykVar.a(this.b, 4);
                    int iC = this.b.c(16);
                    this.b.b(3);
                    if (iC == 0) {
                        this.b.b(13);
                    } else {
                        int iC2 = this.b.c(13);
                        rk.this.g.put(iC2, new rf(rk.this.new b(iC2)));
                        rk.b(rk.this);
                    }
                }
                if (rk.this.b != 2) {
                    rk.this.g.remove(0);
                }
            }
        }
    }

    private class b implements re {
        private final yj b = new yj(new byte[5]);
        private final SparseArray<rl> c = new SparseArray<>();
        private final SparseIntArray d = new SparseIntArray();
        private final int e;

        @Override // com.yandex.mobile.ads.impl.re
        public final void a(yu yuVar, od odVar, rl.d dVar) {
        }

        public b(int i) {
            this.e = i;
        }

        /* JADX WARN: Code duplicated, block: B:43:0x015d  */
        /* JADX WARN: Code duplicated, block: B:47:0x0168  */
        @Override // com.yandex.mobile.ads.impl.re
        public final void a(yk ykVar) {
            yu yuVar;
            yu yuVar2;
            if (ykVar.g() != 2) {
                return;
            }
            if (rk.this.b == 1 || rk.this.b == 2 || rk.this.m == 1) {
                yuVar = (yu) rk.this.c.get(0);
            } else {
                yuVar = new yu(((yu) rk.this.c.get(0)).a());
                rk.this.c.add(yuVar);
            }
            if ((ykVar.g() & 128) == 0) {
                return;
            }
            ykVar.d(1);
            int iH = ykVar.h();
            int i = 3;
            ykVar.d(3);
            ykVar.a(this.b, 2);
            this.b.b(3);
            int i2 = 13;
            rk.this.s = this.b.c(13);
            ykVar.a(this.b, 2);
            int i3 = 4;
            this.b.b(4);
            int i4 = 12;
            ykVar.d(this.b.c(12));
            int i5 = 21;
            if (rk.this.b == 2 && rk.this.q == null) {
                rl.b bVar = new rl.b(21, null, null, yw.f);
                rk rkVar = rk.this;
                rkVar.q = rkVar.f.a(21, bVar);
                rk.this.q.a(yuVar, rk.this.l, new rl.d(iH, 21, 8192));
            }
            this.c.clear();
            this.d.clear();
            int iB = ykVar.b();
            while (iB > 0) {
                int i6 = 5;
                ykVar.a(this.b, 5);
                int iC = this.b.c(8);
                this.b.b(i);
                int iC2 = this.b.c(i2);
                this.b.b(i3);
                int iC3 = this.b.c(i4);
                int iD = ykVar.d();
                int i7 = iD + iC3;
                int i8 = -1;
                String strTrim = null;
                ArrayList arrayList = null;
                while (ykVar.d() < i7) {
                    int iG = ykVar.g();
                    int iD2 = ykVar.d() + ykVar.g();
                    if (iG == i6) {
                        long jM = ykVar.m();
                        if (jM == 1094921523) {
                            i8 = TsExtractor.TS_STREAM_TYPE_AC3;
                        } else if (jM == 1161904947) {
                            i8 = TsExtractor.TS_STREAM_TYPE_E_AC3;
                        } else if (jM == 1094921524) {
                            i8 = TsExtractor.TS_STREAM_TYPE_AC4;
                        } else if (jM == 1212503619) {
                            i8 = 36;
                        }
                    } else if (iG == 106) {
                        i8 = TsExtractor.TS_STREAM_TYPE_AC3;
                    } else if (iG == 122) {
                        i8 = TsExtractor.TS_STREAM_TYPE_E_AC3;
                    } else if (iG == 127) {
                        if (ykVar.g() == i5) {
                            i8 = TsExtractor.TS_STREAM_TYPE_AC4;
                        }
                    } else if (iG == 123) {
                        i8 = TsExtractor.TS_STREAM_TYPE_DTS;
                    } else if (iG == 10) {
                        strTrim = ykVar.e(3).trim();
                    } else {
                        int i9 = 3;
                        if (iG == 89) {
                            ArrayList arrayList2 = new ArrayList();
                            while (ykVar.d() < iD2) {
                                String strTrim2 = ykVar.e(i9).trim();
                                int iG2 = ykVar.g();
                                byte[] bArr = new byte[4];
                                ykVar.a(bArr, 0, 4);
                                arrayList2.add(new rl.a(strTrim2, iG2, bArr));
                                yuVar = yuVar;
                                i9 = 3;
                            }
                            yuVar = yuVar;
                            arrayList = arrayList2;
                            i8 = 89;
                        }
                    }
                    ykVar.d(iD2 - ykVar.d());
                    yuVar = yuVar;
                    i5 = 21;
                    i6 = 5;
                }
                yu yuVar3 = yuVar;
                ykVar.c(i7);
                rl.b bVar2 = new rl.b(i8, strTrim, arrayList, Arrays.copyOfRange(ykVar.a, iD, i7));
                if (iC == 6) {
                    iC = bVar2.a;
                }
                iB -= iC3 + 5;
                int i10 = rk.this.b == 2 ? iC : iC2;
                if (!rk.this.h.get(i10)) {
                    rl rlVarA = (rk.this.b == 2 && iC == 21) ? rk.this.q : rk.this.f.a(iC, bVar2);
                    if (rk.this.b != 2 || iC2 < this.d.get(i10, 8192)) {
                        this.d.put(i10, iC2);
                        this.c.put(i10, rlVarA);
                    }
                }
                yuVar = yuVar3;
                i = 3;
                i3 = 4;
                i2 = 13;
                i4 = 12;
                i5 = 21;
            }
            yu yuVar4 = yuVar;
            int size = this.d.size();
            int i11 = 0;
            while (i11 < size) {
                int iKeyAt = this.d.keyAt(i11);
                int iValueAt = this.d.valueAt(i11);
                rk.this.h.put(iKeyAt, true);
                rk.this.i.put(iValueAt, true);
                rl rlVarValueAt = this.c.valueAt(i11);
                if (rlVarValueAt != null) {
                    if (rlVarValueAt != rk.this.q) {
                        od odVar = rk.this.l;
                        rl.d dVar = new rl.d(iH, iKeyAt, 8192);
                        yuVar2 = yuVar4;
                        rlVarValueAt.a(yuVar2, odVar, dVar);
                    } else {
                        yuVar2 = yuVar4;
                    }
                    rk.this.g.put(iValueAt, rlVarValueAt);
                } else {
                    yuVar2 = yuVar4;
                }
                i11++;
                yuVar4 = yuVar2;
            }
            if (rk.this.b == 2) {
                if (rk.this.n) {
                    return;
                }
                rk.this.l.a();
                rk.this.m = 0;
                rk.l(rk.this);
                return;
            }
            rk.this.g.remove(this.e);
            rk rkVar2 = rk.this;
            rkVar2.m = rkVar2.b == 1 ? 0 : rk.this.m - 1;
            if (rk.this.m == 0) {
                rk.this.l.a();
                rk.l(rk.this);
            }
        }
    }
}
