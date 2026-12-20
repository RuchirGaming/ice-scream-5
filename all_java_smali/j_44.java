package com.fyber.inneractive.sdk.player.c.d.f;

import android.util.SparseArray;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class j implements h {
    private final s a;
    private final boolean b;
    private final boolean c;
    private long g;
    private String i;
    private com.fyber.inneractive.sdk.player.c.d.n j;
    private a k;
    private boolean l;
    private long m;
    private final boolean[] h = new boolean[3];
    private final n d = new n(7);
    private final n e = new n(8);
    private final n f = new n(6);
    private final com.fyber.inneractive.sdk.player.c.k.k n = new com.fyber.inneractive.sdk.player.c.k.k();

    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void b() {
    }

    public j(s sVar, boolean z, boolean z2) {
        this.a = sVar;
        this.b = z;
        this.c = z2;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void a() {
        com.fyber.inneractive.sdk.player.c.k.i.a(this.h);
        this.d.a();
        this.e.a();
        this.f.a();
        this.k.a();
        this.g = 0L;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void a(com.fyber.inneractive.sdk.player.c.d.h hVar, v.d dVar) {
        dVar.a();
        this.i = dVar.c();
        com.fyber.inneractive.sdk.player.c.d.n nVarA = hVar.a(dVar.b());
        this.j = nVarA;
        this.k = new a(nVarA, this.b, this.c);
        this.a.a(hVar, dVar);
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void a(long j, boolean z) {
        this.m = j;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0111  */
    /* JADX WARN: Code duplicated, block: B:49:0x0113  */
    /* JADX WARN: Code duplicated, block: B:51:0x0116  */
    /* JADX WARN: Code duplicated, block: B:53:0x011e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0125  */
    /* JADX WARN: Code duplicated, block: B:57:0x012a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0134  */
    /* JADX WARN: Code duplicated, block: B:65:0x0154  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    private void a(byte[] bArr, int i, int i2) {
        boolean zB;
        boolean zB2;
        boolean z;
        boolean z2;
        int iE;
        int iC;
        int i3;
        int iD;
        int iD2;
        if (!this.l || this.k.c) {
            this.d.a(bArr, i, i2);
            this.e.a(bArr, i, i2);
        }
        this.f.a(bArr, i, i2);
        a aVar = this.k;
        if (aVar.k) {
            int i4 = i2 - i;
            if (aVar.g.length < aVar.h + i4) {
                aVar.g = Arrays.copyOf(aVar.g, (aVar.h + i4) * 2);
            }
            System.arraycopy(bArr, i, aVar.g, aVar.h, i4);
            aVar.h += i4;
            aVar.f.a(aVar.g, 0, aVar.h);
            if (aVar.f.b(8)) {
                aVar.f.a();
                int iC2 = aVar.f.c(2);
                aVar.f.a(5);
                if (aVar.f.c()) {
                    aVar.f.e();
                    if (aVar.f.c()) {
                        int iE2 = aVar.f.e();
                        if (!aVar.c) {
                            aVar.k = false;
                            a.C0105a c0105a = aVar.n;
                            c0105a.e = iE2;
                            c0105a.b = true;
                            return;
                        }
                        if (aVar.f.c()) {
                            int iE3 = aVar.f.e();
                            if (aVar.e.indexOfKey(iE3) < 0) {
                                aVar.k = false;
                                return;
                            }
                            com.fyber.inneractive.sdk.player.c.k.i.a aVar2 = aVar.e.get(iE3);
                            com.fyber.inneractive.sdk.player.c.k.i.b bVar = aVar.d.get(aVar2.b);
                            if (bVar.e) {
                                if (!aVar.f.b(2)) {
                                    return;
                                } else {
                                    aVar.f.a(2);
                                }
                            }
                            if (aVar.f.b(bVar.g)) {
                                int iC3 = aVar.f.c(bVar.g);
                                if (!bVar.f) {
                                    if (aVar.f.b(1)) {
                                        zB = aVar.f.b();
                                        if (zB) {
                                            if (!aVar.f.b(1)) {
                                                return;
                                            }
                                            zB2 = aVar.f.b();
                                            z = true;
                                        }
                                        if (aVar.i == 5) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            iE = 0;
                                        } else if (aVar.f.c()) {
                                            return;
                                        } else {
                                            iE = aVar.f.e();
                                        }
                                        if (bVar.h == 0) {
                                            if (aVar.f.b(bVar.i)) {
                                                return;
                                            }
                                            iC = aVar.f.c(bVar.i);
                                            if (aVar2.c || zB) {
                                                iD = 0;
                                                i3 = 0;
                                                iD2 = 0;
                                            } else {
                                                if (!aVar.f.c()) {
                                                    return;
                                                }
                                                iD2 = aVar.f.d();
                                                iD = 0;
                                                i3 = 0;
                                            }
                                        } else if (bVar.h == 1 || bVar.j) {
                                            iC = 0;
                                            iD = 0;
                                            i3 = 0;
                                            iD2 = 0;
                                        } else {
                                            if (!aVar.f.c()) {
                                                return;
                                            }
                                            int iD3 = aVar.f.d();
                                            if (!aVar2.c || zB) {
                                                i3 = iD3;
                                                iC = 0;
                                                iD = 0;
                                                iD2 = 0;
                                            } else {
                                                if (!aVar.f.c()) {
                                                    return;
                                                }
                                                iD = aVar.f.d();
                                                iD2 = 0;
                                                i3 = iD3;
                                                iC = 0;
                                            }
                                        }
                                        a.C0105a c0105a2 = aVar.n;
                                        c0105a2.c = bVar;
                                        c0105a2.d = iC2;
                                        c0105a2.e = iE2;
                                        c0105a2.f = iC3;
                                        c0105a2.g = iE3;
                                        c0105a2.h = zB;
                                        c0105a2.i = z;
                                        c0105a2.j = zB2;
                                        c0105a2.k = z2;
                                        c0105a2.l = iE;
                                        c0105a2.m = iC;
                                        c0105a2.n = iD2;
                                        c0105a2.o = i3;
                                        c0105a2.p = iD;
                                        c0105a2.a = true;
                                        c0105a2.b = true;
                                        aVar.k = false;
                                    }
                                    return;
                                }
                                zB = false;
                                zB2 = false;
                                z = false;
                                if (aVar.i == 5) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    iE = 0;
                                } else if (aVar.f.c()) {
                                    return;
                                } else {
                                    iE = aVar.f.e();
                                }
                                if (bVar.h == 0) {
                                    if (aVar.f.b(bVar.i)) {
                                        return;
                                    }
                                    iC = aVar.f.c(bVar.i);
                                    if (aVar2.c) {
                                    }
                                    iD = 0;
                                    i3 = 0;
                                    iD2 = 0;
                                } else {
                                    if (bVar.h == 1) {
                                    }
                                    iC = 0;
                                    iD = 0;
                                    i3 = 0;
                                    iD2 = 0;
                                }
                                a.C0105a c0105a3 = aVar.n;
                                c0105a3.c = bVar;
                                c0105a3.d = iC2;
                                c0105a3.e = iE2;
                                c0105a3.f = iC3;
                                c0105a3.g = iE3;
                                c0105a3.h = zB;
                                c0105a3.i = z;
                                c0105a3.j = zB2;
                                c0105a3.k = z2;
                                c0105a3.l = iE;
                                c0105a3.m = iC;
                                c0105a3.n = iD2;
                                c0105a3.o = i3;
                                c0105a3.p = iD;
                                c0105a3.a = true;
                                c0105a3.b = true;
                                aVar.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    private static final class a {
        final com.fyber.inneractive.sdk.player.c.d.n a;
        final boolean b;
        final boolean c;
        final SparseArray<com.fyber.inneractive.sdk.player.c.k.i.b> d = new SparseArray<>();
        final SparseArray<com.fyber.inneractive.sdk.player.c.k.i.a> e = new SparseArray<>();
        final com.fyber.inneractive.sdk.player.c.k.l f;
        byte[] g;
        int h;
        int i;
        long j;
        boolean k;
        long l;
        C0105a m;
        C0105a n;
        boolean o;
        long p;
        long q;
        boolean r;

        public a(com.fyber.inneractive.sdk.player.c.d.n nVar, boolean z, boolean z2) {
            this.a = nVar;
            this.b = z;
            this.c = z2;
            byte b = 0;
            this.m = new C0105a(b);
            this.n = new C0105a(b);
            byte[] bArr = new byte[128];
            this.g = bArr;
            this.f = new com.fyber.inneractive.sdk.player.c.k.l(bArr, 0, 0);
            a();
        }

        public final void a(com.fyber.inneractive.sdk.player.c.k.i.b bVar) {
            this.d.append(bVar.a, bVar);
        }

        public final void a(com.fyber.inneractive.sdk.player.c.k.i.a aVar) {
            this.e.append(aVar.a, aVar);
        }

        public final void a() {
            this.k = false;
            this.o = false;
            this.n.a();
        }

        /* JADX INFO: renamed from: com.fyber.inneractive.sdk.player.c.d.f.j$a$a, reason: collision with other inner class name */
        private static final class C0105a {
            boolean a;
            boolean b;
            com.fyber.inneractive.sdk.player.c.k.i.b c;
            int d;
            int e;
            int f;
            int g;
            boolean h;
            boolean i;
            boolean j;
            boolean k;
            int l;
            int m;
            int n;
            int o;
            int p;

            private C0105a() {
            }

            /* synthetic */ C0105a(byte b) {
                this();
            }

            public final void a() {
                this.b = false;
                this.a = false;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0237  */
    /* JADX WARN: Code duplicated, block: B:134:0x027f  */
    /* JADX WARN: Code duplicated, block: B:19:0x004c  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:93:0x01eb  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void a(com.fyber.inneractive.sdk.player.c.k.k kVar) {
        int i;
        int i2;
        byte[] bArr;
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        int i7 = kVar.b;
        int i8 = kVar.c;
        byte[] bArr2 = kVar.a;
        this.g += (long) kVar.b();
        this.j.a(kVar, kVar.b());
        while (true) {
            int iA = com.fyber.inneractive.sdk.player.c.k.i.a(bArr2, i7, i8, this.h);
            if (iA == i8) {
                a(bArr2, i7, i8);
                return;
            }
            int iB = com.fyber.inneractive.sdk.player.c.k.i.b(bArr2, iA);
            int i9 = iA - i7;
            if (i9 > 0) {
                a(bArr2, i7, iA);
            }
            int i10 = i8 - iA;
            long j = this.g - ((long) i10);
            int i11 = i9 < 0 ? -i9 : 0;
            long j2 = this.m;
            if (!this.l || this.k.c) {
                this.d.b(i11);
                this.e.b(i11);
                if (!this.l) {
                    if (this.d.a && this.e.a) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(Arrays.copyOf(this.d.b, this.d.c));
                        arrayList.add(Arrays.copyOf(this.e.b, this.e.c));
                        com.fyber.inneractive.sdk.player.c.k.i.b bVarA = com.fyber.inneractive.sdk.player.c.k.i.a(this.d.b, 3, this.d.c);
                        com.fyber.inneractive.sdk.player.c.k.i.a aVarD = com.fyber.inneractive.sdk.player.c.k.i.d(this.e.b, this.e.c);
                        i2 = i8;
                        bArr = bArr2;
                        i = iA;
                        i3 = iB;
                        this.j.a(com.fyber.inneractive.sdk.player.c.h.a(this.i, MimeTypes.VIDEO_H264, bVarA.b, bVarA.c, arrayList, bVarA.d));
                        this.l = true;
                        this.k.a(bVarA);
                        this.k.a(aVarD);
                        this.d.a();
                        this.e.a();
                    } else {
                        i = iA;
                        i2 = i8;
                        bArr = bArr2;
                        i3 = iB;
                    }
                } else {
                    i = iA;
                    i2 = i8;
                    bArr = bArr2;
                    i3 = iB;
                    if (this.d.a) {
                        this.k.a(com.fyber.inneractive.sdk.player.c.k.i.a(this.d.b, 3, this.d.c));
                        this.d.a();
                    } else if (this.e.a) {
                        this.k.a(com.fyber.inneractive.sdk.player.c.k.i.d(this.e.b, this.e.c));
                        this.e.a();
                    }
                }
            } else {
                i = iA;
                i2 = i8;
                bArr = bArr2;
                i3 = iB;
            }
            if (this.f.b(i11)) {
                this.n.a(this.f.b, com.fyber.inneractive.sdk.player.c.k.i.a(this.f.b, this.f.c));
                this.n.c(4);
                this.a.a(j2, this.n);
            }
            a aVar = this.k;
            if (aVar.i == 9) {
                if (aVar.o) {
                    aVar.a.a(aVar.q, aVar.r ? 1 : 0, (int) (aVar.j - aVar.p), i10 + ((int) (j - aVar.j)), null);
                }
                aVar.p = aVar.j;
                aVar.q = aVar.l;
                aVar.r = false;
                i4 = 1;
                aVar.o = true;
            } else {
                if (aVar.c) {
                    a.C0105a c0105a = aVar.n;
                    a.C0105a c0105a2 = aVar.m;
                    if (c0105a.a && !(c0105a2.a && c0105a.f == c0105a2.f && c0105a.g == c0105a2.g && c0105a.h == c0105a2.h && ((!c0105a.i || !c0105a2.i || c0105a.j == c0105a2.j) && ((c0105a.d == c0105a2.d || (c0105a.d != 0 && c0105a2.d != 0)) && ((c0105a.c.h != 0 || c0105a2.c.h != 0 || (c0105a.m == c0105a2.m && c0105a.n == c0105a2.n)) && ((c0105a.c.h != 1 || c0105a2.c.h != 1 || (c0105a.o == c0105a2.o && c0105a.p == c0105a2.p)) && c0105a.k == c0105a2.k && (!c0105a.k || !c0105a2.k || c0105a.l == c0105a2.l))))))) {
                        if (aVar.o) {
                            aVar.a.a(aVar.q, aVar.r ? 1 : 0, (int) (aVar.j - aVar.p), i10 + ((int) (j - aVar.j)), null);
                        }
                        aVar.p = aVar.j;
                        aVar.q = aVar.l;
                        aVar.r = false;
                        i4 = 1;
                        aVar.o = true;
                    }
                }
                i4 = 1;
            }
            boolean z2 = aVar.r;
            if (aVar.i != 5) {
                if (aVar.b && aVar.i == i4) {
                    a.C0105a c0105a3 = aVar.n;
                    z = c0105a3.b && (c0105a3.e == 7 || c0105a3.e == 2);
                }
            }
            aVar.r = z | z2;
            long j3 = this.m;
            if (!this.l || this.k.c) {
                i5 = i3;
                this.d.a(i5);
                this.e.a(i5);
            } else {
                i5 = i3;
            }
            this.f.a(i5);
            a aVar2 = this.k;
            aVar2.i = i5;
            aVar2.l = j3;
            aVar2.j = j;
            if (aVar2.b) {
                i6 = 1;
                if (aVar2.i == 1) {
                    a.C0105a c0105a4 = aVar2.m;
                    aVar2.m = aVar2.n;
                    aVar2.n = c0105a4;
                    aVar2.n.a();
                    aVar2.h = 0;
                    aVar2.k = true;
                }
                i7 = i + 3;
                i8 = i2;
                bArr2 = bArr;
            } else {
                i6 = 1;
            }
            if (aVar2.c && (aVar2.i == 5 || aVar2.i == i6 || aVar2.i == 2)) {
                a.C0105a c0105a5 = aVar2.m;
                aVar2.m = aVar2.n;
                aVar2.n = c0105a5;
                aVar2.n.a();
                aVar2.h = 0;
                aVar2.k = true;
            }
            i7 = i + 3;
            i8 = i2;
            bArr2 = bArr;
        }
    }
}
