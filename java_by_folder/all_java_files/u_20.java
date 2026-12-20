package com.fyber.inneractive.sdk.player.c.d.f;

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

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class u implements com.fyber.inneractive.sdk.player.c.d.f {
    public static final com.fyber.inneractive.sdk.player.c.d.i a = new com.fyber.inneractive.sdk.player.c.d.i() { // from class: com.fyber.inneractive.sdk.player.c.d.f.u.1
        @Override // com.fyber.inneractive.sdk.player.c.d.i
        public final com.fyber.inneractive.sdk.player.c.d.f[] a() {
            return new com.fyber.inneractive.sdk.player.c.d.f[]{new u()};
        }
    };
    private static final long b = com.fyber.inneractive.sdk.player.c.k.t.e("AC-3");
    private static final long c = com.fyber.inneractive.sdk.player.c.k.t.e("EAC3");
    private static final long d = com.fyber.inneractive.sdk.player.c.k.t.e("HEVC");
    private final int e;
    private final List<com.fyber.inneractive.sdk.player.c.k.r> f;
    private final com.fyber.inneractive.sdk.player.c.k.k g;
    private final SparseIntArray h;
    private final v.c i;
    private final SparseArray<v> j;
    private final SparseBooleanArray k;
    private com.fyber.inneractive.sdk.player.c.d.h l;
    private int m;
    private boolean n;
    private v o;

    static /* synthetic */ int b(u uVar) {
        int i = uVar.m;
        uVar.m = i + 1;
        return i;
    }

    static /* synthetic */ boolean k(u uVar) {
        uVar.n = true;
        return true;
    }

    public u() {
        this((byte) 0);
    }

    private u(byte b2) {
        this(1, 0);
    }

    public u(int i, int i2) {
        this(i, new com.fyber.inneractive.sdk.player.c.k.r(0L), new e(i2));
    }

    private u(int i, com.fyber.inneractive.sdk.player.c.k.r rVar, v.c cVar) {
        this.i = (v.c) com.fyber.inneractive.sdk.player.c.k.a.a(cVar);
        this.e = i;
        if (i == 1 || i == 2) {
            this.f = Collections.singletonList(rVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f = arrayList;
            arrayList.add(rVar);
        }
        this.g = new com.fyber.inneractive.sdk.player.c.k.k(940);
        this.k = new SparseBooleanArray();
        this.j = new SparseArray<>();
        this.h = new SparseIntArray();
        d();
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final boolean a(com.fyber.inneractive.sdk.player.c.d.g gVar) throws InterruptedException, IOException {
        int i;
        byte[] bArr = this.g.a;
        gVar.c(bArr, 0, 940);
        for (int i2 = 0; i2 < 188; i2++) {
            while (true) {
                if (i == 5) {
                    gVar.b(i2);
                    return true;
                }
                i = bArr[(i * TsExtractor.TS_PACKET_SIZE) + i2] == 71 ? i + 1 : 0;
            }
        }
        return false;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final void a(com.fyber.inneractive.sdk.player.c.d.h hVar) {
        this.l = hVar;
        hVar.a(new com.fyber.inneractive.sdk.player.c.d.m.a(C.TIME_UNSET));
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final void a(long j, long j2) {
        int size = this.f.size();
        for (int i = 0; i < size; i++) {
            this.f.get(i).b = C.TIME_UNSET;
        }
        this.g.a();
        this.h.clear();
        d();
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final int a(com.fyber.inneractive.sdk.player.c.d.g gVar, com.fyber.inneractive.sdk.player.c.d.l lVar) throws InterruptedException, IOException {
        v vVar;
        byte[] bArr = this.g.a;
        if (940 - this.g.b < 188) {
            int iB = this.g.b();
            if (iB > 0) {
                System.arraycopy(bArr, this.g.b, bArr, 0, iB);
            }
            this.g.a(bArr, iB);
        }
        while (this.g.b() < 188) {
            int i = this.g.c;
            int iA = gVar.a(bArr, i, 940 - i);
            if (iA == -1) {
                return -1;
            }
            this.g.b(i + iA);
        }
        int i2 = this.g.c;
        int i3 = this.g.b;
        while (i3 < i2 && bArr[i3] != 71) {
            i3++;
        }
        this.g.c(i3);
        int i4 = i3 + TsExtractor.TS_PACKET_SIZE;
        if (i4 > i2) {
            return 0;
        }
        int iJ = this.g.j();
        if ((8388608 & iJ) != 0) {
            this.g.c(i4);
            return 0;
        }
        boolean z = true;
        boolean z2 = (4194304 & iJ) != 0;
        int i5 = (2096896 & iJ) >> 8;
        boolean z3 = (iJ & 32) != 0;
        boolean z4 = (iJ & 16) != 0;
        if (this.e != 2) {
            int i6 = iJ & 15;
            int i7 = this.h.get(i5, i6 - 1);
            this.h.put(i5, i6);
            if (i7 == i6) {
                if (z4) {
                    this.g.c(i4);
                    return 0;
                }
            } else if (i6 == ((i7 + 1) & 15)) {
            }
            z = false;
        } else {
            z = false;
        }
        if (z3) {
            this.g.d(this.g.d());
        }
        if (z4 && (vVar = this.j.get(i5)) != null) {
            if (z) {
                vVar.a();
            }
            this.g.b(i4);
            vVar.a(this.g, z2);
            this.g.b(i2);
        }
        this.g.c(i4);
        return 0;
    }

    private void d() {
        this.k.clear();
        this.j.clear();
        SparseArray<v> sparseArrayA = this.i.a();
        int size = sparseArrayA.size();
        for (int i = 0; i < size; i++) {
            this.j.put(sparseArrayA.keyAt(i), sparseArrayA.valueAt(i));
        }
        this.j.put(0, new r(new a()));
        this.o = null;
    }

    private class a implements q {
        private final com.fyber.inneractive.sdk.player.c.k.j b = new com.fyber.inneractive.sdk.player.c.k.j(new byte[4]);

        @Override // com.fyber.inneractive.sdk.player.c.d.f.q
        public final void a(com.fyber.inneractive.sdk.player.c.k.r rVar, com.fyber.inneractive.sdk.player.c.d.h hVar, v.d dVar) {
        }

        public a() {
        }

        @Override // com.fyber.inneractive.sdk.player.c.d.f.q
        public final void a(com.fyber.inneractive.sdk.player.c.k.k kVar) {
            if (kVar.d() != 0) {
                return;
            }
            kVar.d(7);
            int iB = kVar.b() / 4;
            for (int i = 0; i < iB; i++) {
                kVar.a(this.b, 4);
                int iC = this.b.c(16);
                this.b.b(3);
                if (iC == 0) {
                    this.b.b(13);
                } else {
                    int iC2 = this.b.c(13);
                    u.this.j.put(iC2, new r(u.this.new b(iC2)));
                    u.b(u.this);
                }
            }
            if (u.this.e != 2) {
                u.this.j.remove(0);
            }
        }
    }

    private class b implements q {
        private final com.fyber.inneractive.sdk.player.c.k.j b = new com.fyber.inneractive.sdk.player.c.k.j(new byte[5]);
        private final SparseArray<v> c = new SparseArray<>();
        private final SparseIntArray d = new SparseIntArray();
        private final int e;

        @Override // com.fyber.inneractive.sdk.player.c.d.f.q
        public final void a(com.fyber.inneractive.sdk.player.c.k.r rVar, com.fyber.inneractive.sdk.player.c.d.h hVar, v.d dVar) {
        }

        public b(int i) {
            this.e = i;
        }

        /* JADX WARN: Code duplicated, block: B:38:0x0131  */
        /* JADX WARN: Code duplicated, block: B:41:0x013d  */
        @Override // com.fyber.inneractive.sdk.player.c.d.f.q
        public final void a(com.fyber.inneractive.sdk.player.c.k.k kVar) {
            com.fyber.inneractive.sdk.player.c.k.r rVar;
            com.fyber.inneractive.sdk.player.c.k.r rVar2;
            int i;
            com.fyber.inneractive.sdk.player.c.k.r rVar3;
            int i2;
            if (kVar.d() != 2) {
                return;
            }
            if (u.this.e == 1 || u.this.e == 2 || u.this.m == 1) {
                rVar = (com.fyber.inneractive.sdk.player.c.k.r) u.this.f.get(0);
            } else {
                rVar = new com.fyber.inneractive.sdk.player.c.k.r(((com.fyber.inneractive.sdk.player.c.k.r) u.this.f.get(0)).a);
                u.this.f.add(rVar);
            }
            kVar.d(2);
            int iE = kVar.e();
            int i3 = 5;
            kVar.d(5);
            kVar.a(this.b, 2);
            int i4 = 4;
            this.b.b(4);
            int i5 = 12;
            kVar.d(this.b.c(12));
            if (u.this.e == 2 && u.this.o == null) {
                v.b bVar = new v.b(21, null, null, new byte[0]);
                u uVar = u.this;
                uVar.o = uVar.i.a(21, bVar);
                u.this.o.a(rVar, u.this.l, new v.d(iE, 21, 8192));
            }
            this.c.clear();
            this.d.clear();
            int iB = kVar.b();
            while (iB > 0) {
                kVar.a(this.b, i3);
                int iC = this.b.c(8);
                this.b.b(3);
                int iC2 = this.b.c(13);
                this.b.b(i4);
                int iC3 = this.b.c(i5);
                int i6 = kVar.b;
                int i7 = i6 + iC3;
                String strTrim = null;
                int i8 = -1;
                ArrayList arrayList = null;
                while (kVar.b < i7) {
                    int iD = kVar.d();
                    int iD2 = kVar.b + kVar.d();
                    if (iD == i3) {
                        long jH = kVar.h();
                        if (jH == u.b) {
                            rVar3 = rVar;
                            i2 = iE;
                            i8 = TsExtractor.TS_STREAM_TYPE_AC3;
                        } else if (jH == u.c) {
                            rVar3 = rVar;
                            i2 = iE;
                            i8 = TsExtractor.TS_STREAM_TYPE_E_AC3;
                        } else {
                            if (jH == u.d) {
                                i8 = 36;
                            }
                            rVar3 = rVar;
                            i2 = iE;
                        }
                    } else if (iD == 106) {
                        rVar3 = rVar;
                        i2 = iE;
                        i8 = TsExtractor.TS_STREAM_TYPE_AC3;
                    } else if (iD == 122) {
                        rVar3 = rVar;
                        i2 = iE;
                        i8 = TsExtractor.TS_STREAM_TYPE_E_AC3;
                    } else if (iD == 123) {
                        rVar3 = rVar;
                        i2 = iE;
                        i8 = TsExtractor.TS_STREAM_TYPE_DTS;
                    } else {
                        if (iD == 10) {
                            strTrim = kVar.e(3).trim();
                        } else {
                            int i9 = 3;
                            if (iD == 89) {
                                ArrayList arrayList2 = new ArrayList();
                                while (kVar.b < iD2) {
                                    String strTrim2 = kVar.e(i9).trim();
                                    int iD3 = kVar.d();
                                    com.fyber.inneractive.sdk.player.c.k.r rVar4 = rVar;
                                    byte[] bArr = new byte[4];
                                    kVar.a(bArr, 0, 4);
                                    arrayList2.add(new v.a(strTrim2, iD3, bArr));
                                    rVar = rVar4;
                                    iE = iE;
                                    i9 = 3;
                                }
                                rVar3 = rVar;
                                i2 = iE;
                                arrayList = arrayList2;
                                i8 = 89;
                            }
                        }
                        rVar3 = rVar;
                        i2 = iE;
                    }
                    kVar.d(iD2 - kVar.b);
                    rVar = rVar3;
                    iE = i2;
                    i3 = 5;
                }
                com.fyber.inneractive.sdk.player.c.k.r rVar5 = rVar;
                int i10 = iE;
                kVar.c(i7);
                v.b bVar2 = new v.b(i8, strTrim, arrayList, Arrays.copyOfRange(kVar.a, i6, i7));
                if (iC == 6) {
                    iC = bVar2.a;
                }
                iB -= iC3 + 5;
                int i11 = u.this.e == 2 ? iC : iC2;
                if (!u.this.k.get(i11)) {
                    v vVarA = (u.this.e == 2 && iC == 21) ? u.this.o : u.this.i.a(iC, bVar2);
                    if (u.this.e != 2 || iC2 < this.d.get(i11, 8192)) {
                        this.d.put(i11, iC2);
                        this.c.put(i11, vVarA);
                    }
                }
                rVar = rVar5;
                iE = i10;
                i3 = 5;
                i4 = 4;
                i5 = 12;
            }
            com.fyber.inneractive.sdk.player.c.k.r rVar6 = rVar;
            int i12 = iE;
            int size = this.d.size();
            int i13 = 0;
            while (i13 < size) {
                int iKeyAt = this.d.keyAt(i13);
                u.this.k.put(iKeyAt, true);
                v vVarValueAt = this.c.valueAt(i13);
                if (vVarValueAt != null) {
                    if (vVarValueAt != u.this.o) {
                        com.fyber.inneractive.sdk.player.c.d.h hVar = u.this.l;
                        i = i12;
                        v.d dVar = new v.d(i, iKeyAt, 8192);
                        rVar2 = rVar6;
                        vVarValueAt.a(rVar2, hVar, dVar);
                    } else {
                        rVar2 = rVar6;
                        i = i12;
                    }
                    u.this.j.put(this.d.valueAt(i13), vVarValueAt);
                } else {
                    rVar2 = rVar6;
                    i = i12;
                }
                i13++;
                rVar6 = rVar2;
                i12 = i;
            }
            if (u.this.e == 2) {
                if (u.this.n) {
                    return;
                }
                u.this.l.b();
                u.this.m = 0;
                u.k(u.this);
                return;
            }
            u.this.j.remove(this.e);
            u uVar2 = u.this;
            uVar2.m = uVar2.e == 1 ? 0 : u.this.m - 1;
            if (u.this.m == 0) {
                u.this.l.b();
                u.k(u.this);
            }
        }
    }
}
