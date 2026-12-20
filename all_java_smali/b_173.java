package com.fyber.inneractive.sdk.player.c.d.d;

import android.util.Log;
import android.util.Pair;
import com.fyber.inneractive.sdk.player.c.k.t;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class b {
    private static final int a = t.e("vide");
    private static final int b = t.e("soun");
    private static final int c = t.e("text");
    private static final int d = t.e("sbtl");
    private static final int e = t.e("subt");
    private static final int f = t.e("clcp");
    private static final int g = t.e(C.CENC_TYPE_cenc);
    private static final int h = t.e("meta");

    /* JADX INFO: renamed from: com.fyber.inneractive.sdk.player.c.d.d.b$b, reason: collision with other inner class name */
    private interface InterfaceC0103b {
        int a();

        int b();

        boolean c();
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:68:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:72:0x0102  */
    /* JADX WARN: Code duplicated, block: B:73:0x0105  */
    /* JADX WARN: Code duplicated, block: B:77:0x0113  */
    /* JADX WARN: Code duplicated, block: B:80:0x013e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0141  */
    /* JADX WARN: Code duplicated, block: B:84:0x014c  */
    /* JADX WARN: Code duplicated, block: B:87:0x01af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x01b0  */
    public static i a(com.fyber.inneractive.sdk.player.c.d.d.a.C0102a c0102a, com.fyber.inneractive.sdk.player.c.d.d.a.b bVar, long j, com.fyber.inneractive.sdk.player.c.c.a aVar, boolean z) throws com.fyber.inneractive.sdk.player.c.l {
        int i;
        boolean z2;
        long jH;
        int iJ;
        f fVar;
        long j2;
        com.fyber.inneractive.sdk.player.c.k.k kVar;
        int i2;
        long jH2;
        int iA;
        int i3;
        Pair pairCreate;
        c cVarA;
        Pair<long[], long[]> pairA;
        com.fyber.inneractive.sdk.player.c.d.d.a.C0102a c0102aE = c0102a.e(com.fyber.inneractive.sdk.player.c.d.d.a.E);
        com.fyber.inneractive.sdk.player.c.k.k kVar2 = c0102aE.d(com.fyber.inneractive.sdk.player.c.d.d.a.S).aQ;
        kVar2.c(16);
        int iJ2 = kVar2.j();
        if (iJ2 == b) {
            i = 1;
        } else if (iJ2 == a) {
            i = 2;
        } else if (iJ2 == c || iJ2 == d || iJ2 == e || iJ2 == f) {
            i = 3;
        } else {
            i = iJ2 == h ? 4 : -1;
        }
        if (i == -1) {
            return null;
        }
        com.fyber.inneractive.sdk.player.c.k.k kVar3 = c0102a.d(com.fyber.inneractive.sdk.player.c.d.d.a.O).aQ;
        kVar3.c(8);
        int iA2 = com.fyber.inneractive.sdk.player.c.d.d.a.a(kVar3.j());
        kVar3.d(iA2 == 0 ? 8 : 16);
        int iJ3 = kVar3.j();
        kVar3.d(4);
        int i4 = kVar3.b;
        int i5 = iA2 == 0 ? 4 : 8;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i7 >= i5) {
                z2 = true;
                break;
            }
            if (kVar3.a[i4 + i7] != -1) {
                z2 = false;
                break;
            }
            i7++;
        }
        long jA = C.TIME_UNSET;
        if (z2) {
            kVar3.d(i5);
        } else {
            jH = iA2 == 0 ? kVar3.h() : kVar3.p();
            if (jH == 0) {
            }
            kVar3.d(16);
            iJ = kVar3.j();
            int iJ4 = kVar3.j();
            kVar3.d(4);
            int iJ5 = kVar3.j();
            int iJ6 = kVar3.j();
            if (iJ != 0 && iJ4 == 65536 && iJ5 == -65536 && iJ6 == 0) {
                i6 = 90;
            } else if (iJ != 0 && iJ4 == -65536 && iJ5 == 65536 && iJ6 == 0) {
                i6 = 270;
            } else if (iJ == -65536 && iJ4 == 0 && iJ5 == 0 && iJ6 == -65536) {
                i6 = 180;
            }
            fVar = new f(iJ3, jH, i6);
            if (j == C.TIME_UNSET) {
                j2 = fVar.b;
            } else {
                j2 = j;
            }
            kVar = bVar.aQ;
            kVar.c(8);
            if (com.fyber.inneractive.sdk.player.c.d.d.a.a(kVar.j()) == 0) {
                i2 = 8;
            } else {
                i2 = 16;
            }
            kVar.d(i2);
            jH2 = kVar.h();
            if (j2 != C.TIME_UNSET) {
                jA = t.a(j2, 1000000L, jH2);
            }
            com.fyber.inneractive.sdk.player.c.d.d.a.C0102a c0102aE2 = c0102aE.e(com.fyber.inneractive.sdk.player.c.d.d.a.F).e(com.fyber.inneractive.sdk.player.c.d.d.a.G);
            com.fyber.inneractive.sdk.player.c.k.k kVar4 = c0102aE.d(com.fyber.inneractive.sdk.player.c.d.d.a.R).aQ;
            kVar4.c(8);
            iA = com.fyber.inneractive.sdk.player.c.d.d.a.a(kVar4.j());
            if (iA == 0) {
                i3 = 8;
            } else {
                i3 = 16;
            }
            kVar4.d(i3);
            long jH3 = kVar4.h();
            kVar4.d(iA == 0 ? 4 : 8);
            int iE = kVar4.e();
            StringBuilder sb = new StringBuilder();
            sb.append((char) (((iE >> 10) & 31) + 96));
            sb.append((char) (((iE >> 5) & 31) + 96));
            sb.append((char) ((iE & 31) + 96));
            pairCreate = Pair.create(Long.valueOf(jH3), sb.toString());
            cVarA = a(c0102aE2.d(com.fyber.inneractive.sdk.player.c.d.d.a.T).aQ, fVar.a, fVar.c, (String) pairCreate.second, aVar, z);
            pairA = a(c0102a.e(com.fyber.inneractive.sdk.player.c.d.d.a.P));
            if (cVarA.b == null) {
                return null;
            }
            return new i(fVar.a, i, ((Long) pairCreate.first).longValue(), jH2, jA, cVarA.b, cVarA.d, cVarA.a, cVarA.c, (long[]) pairA.first, (long[]) pairA.second);
        }
        jH = -9223372036854775807L;
        kVar3.d(16);
        iJ = kVar3.j();
        int iJ7 = kVar3.j();
        kVar3.d(4);
        int iJ8 = kVar3.j();
        int iJ9 = kVar3.j();
        if (iJ != 0) {
            if (iJ != 0) {
                if (iJ == -65536) {
                    i6 = 180;
                }
            } else if (iJ == -65536) {
                i6 = 180;
            }
        } else if (iJ != 0) {
            if (iJ == -65536) {
                i6 = 180;
            }
        } else if (iJ == -65536) {
            i6 = 180;
        }
        fVar = new f(iJ3, jH, i6);
        if (j == C.TIME_UNSET) {
            j2 = fVar.b;
        } else {
            j2 = j;
        }
        kVar = bVar.aQ;
        kVar.c(8);
        if (com.fyber.inneractive.sdk.player.c.d.d.a.a(kVar.j()) == 0) {
            i2 = 8;
        } else {
            i2 = 16;
        }
        kVar.d(i2);
        jH2 = kVar.h();
        if (j2 != C.TIME_UNSET) {
            jA = t.a(j2, 1000000L, jH2);
        }
        com.fyber.inneractive.sdk.player.c.d.d.a.C0102a c0102aE3 = c0102aE.e(com.fyber.inneractive.sdk.player.c.d.d.a.F).e(com.fyber.inneractive.sdk.player.c.d.d.a.G);
        com.fyber.inneractive.sdk.player.c.k.k kVar5 = c0102aE.d(com.fyber.inneractive.sdk.player.c.d.d.a.R).aQ;
        kVar5.c(8);
        iA = com.fyber.inneractive.sdk.player.c.d.d.a.a(kVar5.j());
        if (iA == 0) {
            i3 = 8;
        } else {
            i3 = 16;
        }
        kVar5.d(i3);
        long jH4 = kVar5.h();
        kVar5.d(iA == 0 ? 4 : 8);
        int iE2 = kVar5.e();
        StringBuilder sb2 = new StringBuilder();
        sb2.append((char) (((iE2 >> 10) & 31) + 96));
        sb2.append((char) (((iE2 >> 5) & 31) + 96));
        sb2.append((char) ((iE2 & 31) + 96));
        pairCreate = Pair.create(Long.valueOf(jH4), sb2.toString());
        cVarA = a(c0102aE3.d(com.fyber.inneractive.sdk.player.c.d.d.a.T).aQ, fVar.a, fVar.c, (String) pairCreate.second, aVar, z);
        pairA = a(c0102a.e(com.fyber.inneractive.sdk.player.c.d.d.a.P));
        if (cVarA.b == null) {
            return null;
        }
        return new i(fVar.a, i, ((Long) pairCreate.first).longValue(), jH2, jA, cVarA.b, cVarA.d, cVarA.a, cVarA.c, (long[]) pairA.first, (long[]) pairA.second);
    }

    public static l a(i iVar, com.fyber.inneractive.sdk.player.c.d.d.a.C0102a c0102a, com.fyber.inneractive.sdk.player.c.d.j jVar) throws com.fyber.inneractive.sdk.player.c.l {
        InterfaceC0103b eVar;
        boolean z;
        int iN;
        int iN2;
        i iVar2;
        int i;
        long[] jArr;
        int[] iArr;
        int i2;
        long[] jArr2;
        int[] iArr2;
        long j;
        boolean z2;
        long[] jArr3;
        int[] iArr3;
        long[] jArr4;
        int i3;
        int iN3;
        int iN4;
        com.fyber.inneractive.sdk.player.c.d.d.a.b bVarD = c0102a.d(com.fyber.inneractive.sdk.player.c.d.d.a.aq);
        if (bVarD != null) {
            eVar = new d(bVarD);
        } else {
            com.fyber.inneractive.sdk.player.c.d.d.a.b bVarD2 = c0102a.d(com.fyber.inneractive.sdk.player.c.d.d.a.ar);
            if (bVarD2 == null) {
                throw new com.fyber.inneractive.sdk.player.c.l("Track has no sample table size information");
            }
            eVar = new e(bVarD2);
        }
        int iA = eVar.a();
        if (iA == 0) {
            return new l(new long[0], new int[0], 0, new long[0], new int[0]);
        }
        com.fyber.inneractive.sdk.player.c.d.d.a.b bVarD3 = c0102a.d(com.fyber.inneractive.sdk.player.c.d.d.a.as);
        if (bVarD3 == null) {
            bVarD3 = c0102a.d(com.fyber.inneractive.sdk.player.c.d.d.a.at);
            z = true;
        } else {
            z = false;
        }
        com.fyber.inneractive.sdk.player.c.k.k kVar = bVarD3.aQ;
        com.fyber.inneractive.sdk.player.c.k.k kVar2 = c0102a.d(com.fyber.inneractive.sdk.player.c.d.d.a.ap).aQ;
        com.fyber.inneractive.sdk.player.c.k.k kVar3 = c0102a.d(com.fyber.inneractive.sdk.player.c.d.d.a.am).aQ;
        com.fyber.inneractive.sdk.player.c.d.d.a.b bVarD4 = c0102a.d(com.fyber.inneractive.sdk.player.c.d.d.a.an);
        com.fyber.inneractive.sdk.player.c.k.k kVar4 = null;
        com.fyber.inneractive.sdk.player.c.k.k kVar5 = bVarD4 != null ? bVarD4.aQ : null;
        com.fyber.inneractive.sdk.player.c.d.d.a.b bVarD5 = c0102a.d(com.fyber.inneractive.sdk.player.c.d.d.a.ao);
        com.fyber.inneractive.sdk.player.c.k.k kVar6 = bVarD5 != null ? bVarD5.aQ : null;
        a aVar = new a(kVar2, kVar, z);
        kVar3.c(12);
        int iN5 = kVar3.n() - 1;
        int iN6 = kVar3.n();
        int iN7 = kVar3.n();
        if (kVar6 != null) {
            kVar6.c(12);
            iN = kVar6.n();
        } else {
            iN = 0;
        }
        int iN8 = -1;
        if (kVar5 != null) {
            kVar5.c(12);
            iN2 = kVar5.n();
            if (iN2 > 0) {
                iN8 = kVar5.n() - 1;
                kVar4 = kVar5;
            }
        } else {
            kVar4 = kVar5;
            iN2 = 0;
        }
        long j2 = 0;
        if (!(eVar.c() && MimeTypes.AUDIO_RAW.equals(iVar.f.f) && iN5 == 0 && iN == 0 && iN2 == 0)) {
            long[] jArr5 = new long[iA];
            iArr = new int[iA];
            jArr2 = new long[iA];
            int i4 = iN2;
            iArr2 = new int[iA];
            int iN9 = iN8;
            long j3 = 0;
            j = 0;
            int i5 = 0;
            i2 = 0;
            int iN10 = 0;
            int i6 = 0;
            int iJ = 0;
            int i7 = iN;
            int i8 = iN7;
            int i9 = iN6;
            int i10 = iN5;
            int i11 = i4;
            while (i5 < iA) {
                while (i6 == 0) {
                    com.fyber.inneractive.sdk.player.c.k.a.b(aVar.a());
                    j3 = aVar.d;
                    i6 = aVar.c;
                    i8 = i8;
                    i9 = i9;
                }
                int i12 = i9;
                int i13 = i8;
                if (kVar6 != null) {
                    while (iN10 == 0 && i7 > 0) {
                        iN10 = kVar6.n();
                        iJ = kVar6.j();
                        i7--;
                    }
                    iN10--;
                }
                int i14 = iJ;
                jArr5[i5] = j3;
                iArr[i5] = eVar.b();
                if (iArr[i5] > i2) {
                    i2 = iArr[i5];
                }
                int i15 = iA;
                InterfaceC0103b interfaceC0103b = eVar;
                jArr2[i5] = j + ((long) i14);
                iArr2[i5] = kVar4 == null ? 1 : 0;
                if (i5 == iN9) {
                    iArr2[i5] = 1;
                    i11--;
                    if (i11 > 0) {
                        iN9 = kVar4.n() - 1;
                    }
                }
                long[] jArr6 = jArr5;
                j += (long) i13;
                int i16 = i12 - 1;
                if (i16 != 0 || i10 <= 0) {
                    iN3 = i13;
                    iN4 = i16;
                } else {
                    iN4 = kVar3.n();
                    iN3 = kVar3.n();
                    i10--;
                }
                int i17 = iN4;
                j3 += (long) iArr[i5];
                i6--;
                i5++;
                iA = i15;
                jArr5 = jArr6;
                iN9 = iN9;
                iJ = i14;
                i9 = i17;
                i8 = iN3;
                eVar = interfaceC0103b;
            }
            i = iA;
            long[] jArr7 = jArr5;
            int i18 = i9;
            com.fyber.inneractive.sdk.player.c.k.a.a(iN10 == 0);
            while (i7 > 0) {
                com.fyber.inneractive.sdk.player.c.k.a.a(kVar6.n() == 0);
                kVar6.j();
                i7--;
            }
            if (i11 == 0 && i18 == 0) {
                i3 = i6;
                if (i3 == 0 && i10 == 0) {
                    iVar2 = iVar;
                }
                jArr = jArr7;
            } else {
                i3 = i6;
            }
            StringBuilder sb = new StringBuilder("Inconsistent stbl box for track ");
            iVar2 = iVar;
            sb.append(iVar2.a);
            sb.append(": remainingSynchronizationSamples ");
            sb.append(i11);
            sb.append(", remainingSamplesAtTimestampDelta ");
            sb.append(i18);
            sb.append(", remainingSamplesInChunk ");
            sb.append(i3);
            sb.append(", remainingTimestampDeltaChanges ");
            sb.append(i10);
            Log.w("AtomParsers", sb.toString());
            jArr = jArr7;
        } else {
            iVar2 = iVar;
            i = iA;
            InterfaceC0103b interfaceC0103b2 = eVar;
            long[] jArr8 = new long[aVar.a];
            int[] iArr4 = new int[aVar.a];
            while (aVar.a()) {
                jArr8[aVar.b] = aVar.d;
                iArr4[aVar.b] = aVar.c;
            }
            com.fyber.inneractive.sdk.player.c.d.d.d.a aVarA = com.fyber.inneractive.sdk.player.c.d.d.d.a(interfaceC0103b2.b(), jArr8, iArr4, iN7);
            jArr = aVarA.a;
            iArr = aVarA.b;
            i2 = aVarA.c;
            jArr2 = aVarA.d;
            iArr2 = aVarA.e;
            j = 0;
        }
        if (iVar2.i == null || jVar.a()) {
            t.a(jArr2, iVar2.c);
            return new l(jArr, iArr, i2, jArr2, iArr2);
        }
        if (iVar2.i.length == 1 && iVar2.b == 1 && jArr2.length >= 2) {
            long j4 = iVar2.j[0];
            long jA = t.a(iVar2.i[0], iVar2.c, iVar2.d) + j4;
            if (jArr2[0] <= j4 && j4 < jArr2[1] && jArr2[jArr2.length - 1] < jA && jA <= j) {
                long jA2 = t.a(j4 - jArr2[0], iVar2.f.s, iVar2.c);
                long jA3 = t.a(j - jA, iVar2.f.s, iVar2.c);
                if ((jA2 != 0 || jA3 != 0) && jA2 <= 2147483647L && jA3 <= 2147483647L) {
                    jVar.b = (int) jA2;
                    jVar.c = (int) jA3;
                    t.a(jArr2, iVar2.c);
                    return new l(jArr, iArr, i2, jArr2, iArr2);
                }
            }
        }
        if (iVar2.i.length == 1) {
            char c2 = 0;
            if (iVar2.i[0] == 0) {
                int i19 = 0;
                while (i19 < jArr2.length) {
                    jArr2[i19] = t.a(jArr2[i19] - iVar2.j[c2], 1000000L, iVar2.c);
                    i19++;
                    c2 = 0;
                }
                return new l(jArr, iArr, i2, jArr2, iArr2);
            }
        }
        boolean z3 = iVar2.b == 1;
        boolean z4 = false;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        while (i20 < iVar2.i.length) {
            long j5 = iVar2.j[i20];
            if (j5 != -1) {
                long jA4 = t.a(iVar2.i[i20], iVar2.c, iVar2.d);
                int iA2 = t.a(jArr2, j5, true, true);
                int iA3 = t.a(jArr2, j5 + jA4, z3, false);
                i21 += iA3 - iA2;
                z4 |= i22 != iA2;
                i22 = iA3;
            }
            i20++;
            i2 = i2;
        }
        int i23 = i2;
        boolean z5 = z4 | (i21 != i);
        long[] jArr9 = z5 ? new long[i21] : jArr;
        int[] iArr5 = z5 ? new int[i21] : iArr;
        int i24 = z5 ? 0 : i23;
        int[] iArr6 = z5 ? new int[i21] : iArr2;
        long[] jArr10 = new long[i21];
        int i25 = i24;
        int i26 = 0;
        int i27 = 0;
        while (i26 < iVar2.i.length) {
            long j6 = iVar2.j[i26];
            long j7 = iVar2.i[i26];
            if (j6 != -1) {
                int[] iArr7 = iArr6;
                jArr3 = jArr10;
                long[] jArr11 = jArr;
                long jA5 = t.a(j7, iVar2.c, iVar2.d) + j6;
                int iA4 = t.a(jArr2, j6, true, true);
                int iA5 = t.a(jArr2, jA5, z3, false);
                if (z5) {
                    int i28 = iA5 - iA4;
                    jArr4 = jArr11;
                    System.arraycopy(jArr4, iA4, jArr9, i27, i28);
                    System.arraycopy(iArr, iA4, iArr5, i27, i28);
                    iArr3 = iArr7;
                    System.arraycopy(iArr2, iA4, iArr3, i27, i28);
                } else {
                    iArr3 = iArr7;
                    jArr4 = jArr11;
                }
                int i29 = i25;
                while (iA4 < iA5) {
                    boolean z6 = z3;
                    int i30 = iA5;
                    long j8 = j6;
                    jArr3[i27] = t.a(j2, 1000000L, iVar2.d) + t.a(jArr2[iA4] - j6, 1000000L, iVar2.c);
                    if (z5 && iArr5[i27] > i29) {
                        i29 = iArr[iA4];
                    }
                    i27++;
                    iA4++;
                    iA5 = i30;
                    z3 = z6;
                    j6 = j8;
                }
                z2 = z3;
                i25 = i29;
            } else {
                z2 = z3;
                jArr3 = jArr10;
                iArr3 = iArr6;
                jArr4 = jArr;
            }
            j2 += j7;
            i26++;
            jArr10 = jArr3;
            jArr = jArr4;
            iArr6 = iArr3;
            z3 = z2;
        }
        long[] jArr12 = jArr10;
        int[] iArr8 = iArr6;
        boolean z7 = false;
        for (int i31 = 0; i31 < iArr8.length && !z7; i31++) {
            z7 |= (iArr8[i31] & 1) != 0;
        }
        if (!z7) {
            throw new com.fyber.inneractive.sdk.player.c.l("The edited sample sequence does not contain a sync sample.");
        }
        return new l(jArr9, iArr5, i25, jArr12, iArr8);
    }

    public static com.fyber.inneractive.sdk.player.c.f.a a(com.fyber.inneractive.sdk.player.c.d.d.a.b bVar, boolean z) {
        if (z) {
            return null;
        }
        com.fyber.inneractive.sdk.player.c.k.k kVar = bVar.aQ;
        kVar.c(8);
        while (kVar.b() >= 8) {
            int i = kVar.b;
            int iJ = kVar.j();
            if (kVar.j() == com.fyber.inneractive.sdk.player.c.d.d.a.aB) {
                kVar.c(i);
                int i2 = i + iJ;
                kVar.d(12);
                while (kVar.b < i2) {
                    int i3 = kVar.b;
                    int iJ2 = kVar.j();
                    if (kVar.j() == com.fyber.inneractive.sdk.player.c.d.d.a.aC) {
                        kVar.c(i3);
                        int i4 = i3 + iJ2;
                        kVar.d(8);
                        ArrayList arrayList = new ArrayList();
                        while (kVar.b < i4) {
                            com.fyber.inneractive.sdk.player.c.f.a.InterfaceC0107a interfaceC0107aA = com.fyber.inneractive.sdk.player.c.d.d.f.a(kVar);
                            if (interfaceC0107aA != null) {
                                arrayList.add(interfaceC0107aA);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            break;
                        }
                        return new com.fyber.inneractive.sdk.player.c.f.a(arrayList);
                    }
                    kVar.d(iJ2 - 8);
                }
                return null;
            }
            kVar.d(iJ - 8);
        }
        return null;
    }

    private static c a(com.fyber.inneractive.sdk.player.c.k.k kVar, int i, int i2, String str, com.fyber.inneractive.sdk.player.c.c.a aVar, boolean z) throws com.fyber.inneractive.sdk.player.c.l {
        int i3;
        int i4;
        int i5;
        int i6;
        c cVar;
        int i7;
        int i8;
        int i9;
        int i10;
        List<byte[]> list;
        int i11;
        int iE;
        int iRound;
        int iN;
        String str2;
        int i12;
        int i13;
        String str3;
        int i14;
        String str4;
        int i15;
        int i16;
        String str5;
        String str6;
        String str7;
        long j;
        String str8;
        kVar.c(12);
        int iJ = kVar.j();
        c cVar2 = new c(iJ);
        int i17 = 0;
        int i18 = 0;
        while (i18 < iJ) {
            int i19 = kVar.b;
            int iJ2 = kVar.j();
            String str9 = "childAtomSize should be positive";
            com.fyber.inneractive.sdk.player.c.k.a.a(iJ2 > 0, "childAtomSize should be positive");
            int iJ3 = kVar.j();
            List listSingletonList = null;
            if (iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.b && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.c && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.Z && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.al && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.d && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.e && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.f && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.aK && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.aL) {
                if (iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.i && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.aa && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.n && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.p && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.r && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.u && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.s && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.t && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.ay && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.az && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.l && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.m && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.j && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.aO) {
                    if (iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.aj && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.au && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.av && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.aw && iJ3 != com.fyber.inneractive.sdk.player.c.d.d.a.ax) {
                        if (iJ3 == com.fyber.inneractive.sdk.player.c.d.d.a.aN) {
                            cVar2.b = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i), MimeTypes.APPLICATION_CAMERA_MOTION, aVar);
                        }
                        i3 = iJ2;
                        i7 = i19;
                        i9 = i18;
                        cVar = cVar2;
                        i8 = iJ;
                    } else {
                        kVar.c(i19 + 8 + 8);
                        if (iJ3 == com.fyber.inneractive.sdk.player.c.d.d.a.aj) {
                            j = Long.MAX_VALUE;
                        } else {
                            if (iJ3 == com.fyber.inneractive.sdk.player.c.d.d.a.au) {
                                int i20 = (iJ2 - 8) - 8;
                                byte[] bArr = new byte[i20];
                                kVar.a(bArr, i17, i20);
                                listSingletonList = Collections.singletonList(bArr);
                                j = Long.MAX_VALUE;
                                str8 = MimeTypes.APPLICATION_TX3G;
                            } else {
                                if (iJ3 == com.fyber.inneractive.sdk.player.c.d.d.a.av) {
                                    str7 = MimeTypes.APPLICATION_MP4VTT;
                                } else if (iJ3 == com.fyber.inneractive.sdk.player.c.d.d.a.aw) {
                                    j = 0;
                                } else if (iJ3 == com.fyber.inneractive.sdk.player.c.d.d.a.ax) {
                                    cVar2.d = 1;
                                    str7 = MimeTypes.APPLICATION_MP4CEA608;
                                } else {
                                    throw new IllegalStateException();
                                }
                                listSingletonList = null;
                                j = Long.MAX_VALUE;
                                str8 = str7;
                            }
                            i11 = iJ2;
                            i5 = iJ;
                            i6 = i19;
                            cVar2.b = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i), str8, 0, str, -1, aVar, j, listSingletonList);
                        }
                        str8 = MimeTypes.APPLICATION_TTML;
                        i11 = iJ2;
                        i5 = iJ;
                        i6 = i19;
                        cVar2.b = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i), str8, 0, str, -1, aVar, j, listSingletonList);
                    }
                } else {
                    i11 = iJ2;
                    i5 = iJ;
                    i6 = i19;
                    kVar.c(i6 + 8 + 8);
                    if (z) {
                        iE = kVar.e();
                        kVar.d(6);
                    } else {
                        kVar.d(8);
                        iE = 0;
                    }
                    if (iE == 0 || iE == 1) {
                        int iE2 = kVar.e();
                        kVar.d(6);
                        byte[] bArr2 = kVar.a;
                        int i21 = kVar.b;
                        kVar.b = i21 + 1;
                        int i22 = (bArr2[i21] & 255) << 8;
                        byte[] bArr3 = kVar.a;
                        int i23 = kVar.b;
                        kVar.b = i23 + 1;
                        iRound = (bArr3[i23] & 255) | i22;
                        kVar.b += 2;
                        if (iE == 1) {
                            kVar.d(16);
                        }
                        iN = iE2;
                    } else if (iE == 2) {
                        kVar.d(16);
                        iRound = (int) Math.round(Double.longBitsToDouble(kVar.l()));
                        iN = kVar.n();
                        kVar.d(20);
                    }
                    int i24 = kVar.b;
                    if (iJ3 == com.fyber.inneractive.sdk.player.c.d.d.a.aa) {
                        iJ3 = a(kVar, i6, i11, cVar2, i18);
                        kVar.c(i24);
                    }
                    int i25 = com.fyber.inneractive.sdk.player.c.d.d.a.n;
                    String str10 = MimeTypes.AUDIO_RAW;
                    if (iJ3 == i25) {
                        str2 = MimeTypes.AUDIO_AC3;
                    } else if (iJ3 == com.fyber.inneractive.sdk.player.c.d.d.a.p) {
                        str2 = MimeTypes.AUDIO_E_AC3;
                    } else if (iJ3 == com.fyber.inneractive.sdk.player.c.d.d.a.r) {
                        str2 = MimeTypes.AUDIO_DTS;
                    } else if (iJ3 == com.fyber.inneractive.sdk.player.c.d.d.a.s || iJ3 == com.fyber.inneractive.sdk.player.c.d.d.a.t) {
                        str2 = MimeTypes.AUDIO_DTS_HD;
                    } else if (iJ3 == com.fyber.inneractive.sdk.player.c.d.d.a.u) {
                        str2 = MimeTypes.AUDIO_DTS_EXPRESS;
                    } else if (iJ3 == com.fyber.inneractive.sdk.player.c.d.d.a.ay) {
                        str2 = MimeTypes.AUDIO_AMR_NB;
                    } else if (iJ3 == com.fyber.inneractive.sdk.player.c.d.d.a.az) {
                        str2 = MimeTypes.AUDIO_AMR_WB;
                    } else if (iJ3 == com.fyber.inneractive.sdk.player.c.d.d.a.l || iJ3 == com.fyber.inneractive.sdk.player.c.d.d.a.m) {
                        str2 = MimeTypes.AUDIO_RAW;
                    } else if (iJ3 == com.fyber.inneractive.sdk.player.c.d.d.a.j) {
                        str2 = MimeTypes.AUDIO_MPEG;
                    } else {
                        str2 = iJ3 == com.fyber.inneractive.sdk.player.c.d.d.a.aO ? MimeTypes.AUDIO_ALAC : null;
                    }
                    String str11 = str2;
                    int iIntValue = iN;
                    int i26 = iRound;
                    byte[] bArr4 = null;
                    while (i24 - i6 < i11) {
                        kVar.c(i24);
                        int iJ4 = kVar.j();
                        com.fyber.inneractive.sdk.player.c.k.a.a(iJ4 > 0, str9);
                        int iJ5 = kVar.j();
                        if (iJ5 == com.fyber.inneractive.sdk.player.c.d.d.a.J || (z && iJ5 == com.fyber.inneractive.sdk.player.c.d.d.a.k)) {
                            i12 = iJ4;
                            String str12 = str9;
                            String str13 = str11;
                            i13 = i18;
                            str3 = str10;
                            if (iJ5 != com.fyber.inneractive.sdk.player.c.d.d.a.J) {
                                i14 = kVar.b;
                                while (true) {
                                    if (i14 - i24 >= i12) {
                                        str4 = str12;
                                        i14 = -1;
                                        break;
                                    }
                                    kVar.c(i14);
                                    int iJ6 = kVar.j();
                                    str4 = str12;
                                    com.fyber.inneractive.sdk.player.c.k.a.a(iJ6 > 0, str4);
                                    if (kVar.j() == com.fyber.inneractive.sdk.player.c.d.d.a.J) {
                                        break;
                                    }
                                    i14 += iJ6;
                                    str12 = str4;
                                }
                            } else {
                                i14 = i24;
                                str4 = str12;
                            }
                            if (i14 != -1) {
                                Pair<String, byte[]> pairA = a(kVar, i14);
                                String str14 = (String) pairA.first;
                                bArr4 = (byte[]) pairA.second;
                                if (MimeTypes.AUDIO_AAC.equals(str14)) {
                                    Pair<Integer, Integer> pairA2 = com.fyber.inneractive.sdk.player.c.k.c.a(bArr4);
                                    int iIntValue2 = ((Integer) pairA2.first).intValue();
                                    iIntValue = ((Integer) pairA2.second).intValue();
                                    i26 = iIntValue2;
                                }
                                str11 = str14;
                            } else {
                                str11 = str13;
                            }
                        } else {
                            if (iJ5 == com.fyber.inneractive.sdk.player.c.d.d.a.o) {
                                kVar.c(i24 + 8);
                                cVar2.b = com.fyber.inneractive.sdk.player.c.a.a.a(kVar, Integer.toString(i), str, aVar);
                            } else {
                                if (iJ5 == com.fyber.inneractive.sdk.player.c.d.d.a.q) {
                                    kVar.c(i24 + 8);
                                    cVar2.b = com.fyber.inneractive.sdk.player.c.a.a.b(kVar, Integer.toString(i), str, aVar);
                                } else {
                                    if (iJ5 == com.fyber.inneractive.sdk.player.c.d.d.a.v) {
                                        i15 = iJ4;
                                        i16 = i24;
                                        str5 = str9;
                                        str6 = str11;
                                        i13 = i18;
                                        str3 = str10;
                                        cVar2.b = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i), str11, -1, -1, iIntValue, i26, null, aVar, str);
                                    } else {
                                        i15 = iJ4;
                                        i16 = i24;
                                        str5 = str9;
                                        str6 = str11;
                                        i13 = i18;
                                        str3 = str10;
                                        if (iJ5 == com.fyber.inneractive.sdk.player.c.d.d.a.aO) {
                                            i12 = i15;
                                            byte[] bArr5 = new byte[i12];
                                            i24 = i16;
                                            kVar.c(i24);
                                            kVar.a(bArr5, 0, i12);
                                            bArr4 = bArr5;
                                        }
                                    }
                                    i12 = i15;
                                    i24 = i16;
                                }
                                str4 = str5;
                                str11 = str6;
                            }
                            i12 = iJ4;
                            str5 = str9;
                            str6 = str11;
                            i13 = i18;
                            str3 = str10;
                            str4 = str5;
                            str11 = str6;
                        }
                        i24 += i12;
                        str9 = str4;
                        str10 = str3;
                        i18 = i13;
                    }
                    String str15 = str11;
                    int i27 = i18;
                    String str16 = str10;
                    if (cVar2.b != null || str15 == null) {
                        i3 = i11;
                        i4 = i27;
                    } else {
                        i4 = i27;
                        i3 = i11;
                        cVar2.b = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i), str15, -1, -1, iIntValue, i26, str16.equals(str15) ? 2 : -1, bArr4 == null ? null : Collections.singletonList(bArr4), aVar, 0, str);
                    }
                    cVar = cVar2;
                    i7 = i6;
                    i9 = i4;
                    i8 = i5;
                }
                i3 = i11;
                cVar = cVar2;
                i7 = i6;
                i8 = i5;
                i9 = i18;
            } else {
                Object obj = "childAtomSize should be positive";
                i3 = iJ2;
                i4 = i18;
                i5 = iJ;
                i6 = i19;
                kVar.c(i6 + 8 + 8);
                kVar.d(16);
                int iE3 = kVar.e();
                int iE4 = kVar.e();
                float fN = 1.0f;
                kVar.d(50);
                int i28 = kVar.b;
                if (iJ3 == com.fyber.inneractive.sdk.player.c.d.d.a.Z) {
                    iJ3 = a(kVar, i6, i3, cVar2, i4);
                    kVar.c(i28);
                }
                String str17 = null;
                List<byte[]> listSingletonList2 = null;
                byte[] bArrCopyOfRange = null;
                boolean z2 = false;
                int i29 = -1;
                while (i28 - i6 < i3) {
                    kVar.c(i28);
                    int i30 = kVar.b;
                    int iJ7 = kVar.j();
                    if (iJ7 == 0 && kVar.b - i6 == i3) {
                        break;
                    }
                    com.fyber.inneractive.sdk.player.c.k.a.a(iJ7 > 0, obj);
                    int iJ8 = kVar.j();
                    Object obj2 = obj;
                    if (iJ8 == com.fyber.inneractive.sdk.player.c.d.d.a.H) {
                        com.fyber.inneractive.sdk.player.c.k.a.b(str17 == null);
                        kVar.c(i30 + 8);
                        com.fyber.inneractive.sdk.player.c.l.a aVarA = com.fyber.inneractive.sdk.player.c.l.a.a(kVar);
                        list = aVarA.a;
                        cVar2.c = aVarA.b;
                        if (!z2) {
                            fN = aVarA.e;
                        }
                        str17 = MimeTypes.VIDEO_H264;
                    } else {
                        if (iJ8 == com.fyber.inneractive.sdk.player.c.d.d.a.I) {
                            com.fyber.inneractive.sdk.player.c.k.a.b(str17 == null);
                            kVar.c(i30 + 8);
                            com.fyber.inneractive.sdk.player.c.l.c cVarA = com.fyber.inneractive.sdk.player.c.l.c.a(kVar);
                            list = cVarA.a;
                            cVar2.c = cVarA.b;
                            str17 = MimeTypes.VIDEO_H265;
                        } else {
                            if (iJ8 == com.fyber.inneractive.sdk.player.c.d.d.a.aM) {
                                com.fyber.inneractive.sdk.player.c.k.a.b(str17 == null);
                                str17 = iJ3 == com.fyber.inneractive.sdk.player.c.d.d.a.aK ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                            } else if (iJ8 == com.fyber.inneractive.sdk.player.c.d.d.a.g) {
                                com.fyber.inneractive.sdk.player.c.k.a.b(str17 == null);
                                str17 = MimeTypes.VIDEO_H263;
                            } else if (iJ8 == com.fyber.inneractive.sdk.player.c.d.d.a.J) {
                                com.fyber.inneractive.sdk.player.c.k.a.b(str17 == null);
                                Pair<String, byte[]> pairA3 = a(kVar, i30);
                                String str18 = (String) pairA3.first;
                                listSingletonList2 = Collections.singletonList(pairA3.second);
                                i10 = iJ3;
                                str17 = str18;
                            } else if (iJ8 != com.fyber.inneractive.sdk.player.c.d.d.a.ai) {
                                if (iJ8 == com.fyber.inneractive.sdk.player.c.d.d.a.aI) {
                                    int i31 = i30 + 8;
                                    while (true) {
                                        if (i31 - i30 >= iJ7) {
                                            i10 = iJ3;
                                            bArrCopyOfRange = null;
                                            break;
                                        }
                                        kVar.c(i31);
                                        int iJ9 = kVar.j();
                                        i10 = iJ3;
                                        if (kVar.j() == com.fyber.inneractive.sdk.player.c.d.d.a.aJ) {
                                            bArrCopyOfRange = Arrays.copyOfRange(kVar.a, i31, iJ9 + i31);
                                            break;
                                        }
                                        i31 += iJ9;
                                        iJ3 = i10;
                                    }
                                } else {
                                    i10 = iJ3;
                                    if (iJ8 == com.fyber.inneractive.sdk.player.c.d.d.a.aH) {
                                        int iD = kVar.d();
                                        kVar.d(3);
                                        if (iD == 0) {
                                            int iD2 = kVar.d();
                                            if (iD2 == 0) {
                                                i29 = 0;
                                            } else if (iD2 == 1) {
                                                i29 = 1;
                                            } else if (iD2 == 2) {
                                                i29 = 2;
                                            } else if (iD2 == 3) {
                                                i29 = 3;
                                            }
                                        }
                                    }
                                }
                            } else {
                                kVar.c(i30 + 8);
                                fN = kVar.n() / kVar.n();
                                i10 = iJ3;
                                z2 = true;
                            }
                            i10 = iJ3;
                        }
                        i28 += iJ7;
                        iJ3 = i10;
                        obj = obj2;
                    }
                    i10 = iJ3;
                    listSingletonList2 = list;
                    i28 += iJ7;
                    iJ3 = i10;
                    obj = obj2;
                }
                if (str17 != null) {
                    cVar = cVar2;
                    i7 = i6;
                    i8 = i5;
                    i9 = i4;
                    cVar.b = com.fyber.inneractive.sdk.player.c.h.a(Integer.toString(i), str17, -1, iE3, iE4, listSingletonList2, i2, fN, bArrCopyOfRange, i29, null, aVar);
                } else {
                    cVar = cVar2;
                    i7 = i6;
                    i9 = i4;
                    i8 = i5;
                }
            }
            kVar.c(i7 + i3);
            i18 = i9 + 1;
            iJ = i8;
            cVar2 = cVar;
            i17 = 0;
        }
        return cVar2;
    }

    private static Pair<long[], long[]> a(com.fyber.inneractive.sdk.player.c.d.d.a.C0102a c0102a) {
        com.fyber.inneractive.sdk.player.c.d.d.a.b bVarD;
        if (c0102a == null || (bVarD = c0102a.d(com.fyber.inneractive.sdk.player.c.d.d.a.Q)) == null) {
            return Pair.create(null, null);
        }
        com.fyber.inneractive.sdk.player.c.k.k kVar = bVarD.aQ;
        kVar.c(8);
        int iA = com.fyber.inneractive.sdk.player.c.d.d.a.a(kVar.j());
        int iN = kVar.n();
        long[] jArr = new long[iN];
        long[] jArr2 = new long[iN];
        for (int i = 0; i < iN; i++) {
            jArr[i] = iA == 1 ? kVar.p() : kVar.h();
            jArr2[i] = iA == 1 ? kVar.l() : kVar.j();
            byte[] bArr = kVar.a;
            int i2 = kVar.b;
            kVar.b = i2 + 1;
            int i3 = (bArr[i2] & 255) << 8;
            byte[] bArr2 = kVar.a;
            int i4 = kVar.b;
            kVar.b = i4 + 1;
            if (((short) (i3 | (bArr2[i4] & 255))) != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            kVar.d(2);
        }
        return Pair.create(jArr, jArr2);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0077  */
    private static Pair<String, byte[]> a(com.fyber.inneractive.sdk.player.c.k.k kVar, int i) {
        kVar.c(i + 8 + 4);
        kVar.d(1);
        a(kVar);
        kVar.d(2);
        int iD = kVar.d();
        if ((iD & 128) != 0) {
            kVar.d(2);
        }
        if ((iD & 64) != 0) {
            kVar.d(kVar.e());
        }
        if ((iD & 32) != 0) {
            kVar.d(2);
        }
        kVar.d(1);
        a(kVar);
        int iD2 = kVar.d();
        String str = null;
        if (iD2 == 32) {
            str = MimeTypes.VIDEO_MP4V;
        } else if (iD2 == 33) {
            str = MimeTypes.VIDEO_H264;
        } else if (iD2 == 35) {
            str = MimeTypes.VIDEO_H265;
        } else if (iD2 == 64) {
            str = MimeTypes.AUDIO_AAC;
        } else {
            if (iD2 == 107) {
                return Pair.create(MimeTypes.AUDIO_MPEG, null);
            }
            if (iD2 == 165) {
                str = MimeTypes.AUDIO_AC3;
            } else if (iD2 != 166) {
                switch (iD2) {
                    case 102:
                    case 103:
                    case 104:
                        str = MimeTypes.AUDIO_AAC;
                        break;
                    default:
                        switch (iD2) {
                            case 169:
                            case TsExtractor.TS_STREAM_TYPE_AC4 /* 172 */:
                                return Pair.create(MimeTypes.AUDIO_DTS, null);
                            case 170:
                            case 171:
                                return Pair.create(MimeTypes.AUDIO_DTS_HD, null);
                        }
                }
            } else {
                str = MimeTypes.AUDIO_E_AC3;
            }
        }
        kVar.d(12);
        kVar.d(1);
        int iA = a(kVar);
        byte[] bArr = new byte[iA];
        kVar.a(bArr, 0, iA);
        return Pair.create(str, bArr);
    }

    private static int a(com.fyber.inneractive.sdk.player.c.k.k kVar) {
        int iD = kVar.d();
        int i = iD & 127;
        while ((iD & 128) == 128) {
            iD = kVar.d();
            i = (i << 7) | (iD & 127);
        }
        return i;
    }

    private static final class a {
        public final int a;
        public int b;
        public int c;
        public long d;
        private final boolean e;
        private final com.fyber.inneractive.sdk.player.c.k.k f;
        private final com.fyber.inneractive.sdk.player.c.k.k g;
        private int h;
        private int i;

        public a(com.fyber.inneractive.sdk.player.c.k.k kVar, com.fyber.inneractive.sdk.player.c.k.k kVar2, boolean z) {
            this.g = kVar;
            this.f = kVar2;
            this.e = z;
            kVar2.c(12);
            this.a = kVar2.n();
            kVar.c(12);
            this.i = kVar.n();
            com.fyber.inneractive.sdk.player.c.k.a.b(kVar.j() == 1, "first_chunk must be 1");
            this.b = -1;
        }

        public final boolean a() {
            int i = this.b + 1;
            this.b = i;
            if (i == this.a) {
                return false;
            }
            this.d = this.e ? this.f.p() : this.f.h();
            if (this.b == this.h) {
                this.c = this.g.n();
                this.g.d(4);
                int i2 = this.i - 1;
                this.i = i2;
                this.h = i2 > 0 ? this.g.n() - 1 : -1;
            }
            return true;
        }
    }

    private static final class f {
        final int a;
        final long b;
        final int c;

        public f(int i, long j, int i2) {
            this.a = i;
            this.b = j;
            this.c = i2;
        }
    }

    private static final class c {
        public final j[] a;
        public com.fyber.inneractive.sdk.player.c.h b;
        public int c;
        public int d = 0;

        public c(int i) {
            this.a = new j[i];
        }
    }

    static final class d implements InterfaceC0103b {
        private final int a;
        private final int b;
        private final com.fyber.inneractive.sdk.player.c.k.k c;

        public d(com.fyber.inneractive.sdk.player.c.d.d.a.b bVar) {
            com.fyber.inneractive.sdk.player.c.k.k kVar = bVar.aQ;
            this.c = kVar;
            kVar.c(12);
            this.a = this.c.n();
            this.b = this.c.n();
        }

        @Override // com.fyber.inneractive.sdk.player.c.d.d.b.InterfaceC0103b
        public final int a() {
            return this.b;
        }

        @Override // com.fyber.inneractive.sdk.player.c.d.d.b.InterfaceC0103b
        public final int b() {
            int i = this.a;
            return i == 0 ? this.c.n() : i;
        }

        @Override // com.fyber.inneractive.sdk.player.c.d.d.b.InterfaceC0103b
        public final boolean c() {
            return this.a != 0;
        }
    }

    static final class e implements InterfaceC0103b {
        private final com.fyber.inneractive.sdk.player.c.k.k a;
        private final int b;
        private final int c;
        private int d;
        private int e;

        @Override // com.fyber.inneractive.sdk.player.c.d.d.b.InterfaceC0103b
        public final boolean c() {
            return false;
        }

        public e(com.fyber.inneractive.sdk.player.c.d.d.a.b bVar) {
            com.fyber.inneractive.sdk.player.c.k.k kVar = bVar.aQ;
            this.a = kVar;
            kVar.c(12);
            this.c = this.a.n() & 255;
            this.b = this.a.n();
        }

        @Override // com.fyber.inneractive.sdk.player.c.d.d.b.InterfaceC0103b
        public final int a() {
            return this.b;
        }

        @Override // com.fyber.inneractive.sdk.player.c.d.d.b.InterfaceC0103b
        public final int b() {
            int i = this.c;
            if (i == 8) {
                return this.a.d();
            }
            if (i == 16) {
                return this.a.e();
            }
            int i2 = this.d;
            this.d = i2 + 1;
            if (i2 % 2 == 0) {
                int iD = this.a.d();
                this.e = iD;
                return (iD & PsExtractor.VIDEO_STREAM_MASK) >> 4;
            }
            return this.e & 15;
        }
    }

    private static int a(com.fyber.inneractive.sdk.player.c.k.k kVar, int i, int i2, c cVar, int i3) {
        int i4 = kVar.b;
        while (true) {
            if (i4 - i >= i2) {
                return 0;
            }
            kVar.c(i4);
            int iJ = kVar.j();
            com.fyber.inneractive.sdk.player.c.k.a.a(iJ > 0, "childAtomSize should be positive");
            if (kVar.j() == com.fyber.inneractive.sdk.player.c.d.d.a.V) {
                int i5 = i4 + 8;
                Pair pairCreate = null;
                Integer numValueOf = null;
                j jVar = null;
                boolean z = false;
                while (i5 - i4 < iJ) {
                    kVar.c(i5);
                    int iJ2 = kVar.j();
                    int iJ3 = kVar.j();
                    if (iJ3 == com.fyber.inneractive.sdk.player.c.d.d.a.ab) {
                        numValueOf = Integer.valueOf(kVar.j());
                    } else if (iJ3 == com.fyber.inneractive.sdk.player.c.d.d.a.W) {
                        kVar.d(4);
                        z = kVar.j() == g;
                    } else if (iJ3 == com.fyber.inneractive.sdk.player.c.d.d.a.X) {
                        int i6 = i5 + 8;
                        while (true) {
                            if (i6 - i5 >= iJ2) {
                                jVar = null;
                                break;
                            }
                            kVar.c(i6);
                            int iJ4 = kVar.j();
                            if (kVar.j() == com.fyber.inneractive.sdk.player.c.d.d.a.Y) {
                                kVar.d(6);
                                boolean z2 = kVar.d() == 1;
                                int iD = kVar.d();
                                byte[] bArr = new byte[16];
                                kVar.a(bArr, 0, 16);
                                jVar = new j(z2, iD, bArr);
                                break;
                            }
                            i6 += iJ4;
                        }
                    }
                    i5 += iJ2;
                }
                if (z) {
                    com.fyber.inneractive.sdk.player.c.k.a.a(numValueOf != null, "frma atom is mandatory");
                    com.fyber.inneractive.sdk.player.c.k.a.a(jVar != null, "schi->tenc atom is mandatory");
                    pairCreate = Pair.create(numValueOf, jVar);
                }
                if (pairCreate != null) {
                    cVar.a[i3] = (j) pairCreate.second;
                    return ((Integer) pairCreate.first).intValue();
                }
            }
            i4 += iJ;
        }
    }
}
