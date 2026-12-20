package com.yandex.mobile.ads.impl;

import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class pn {
    private static final byte[] a = yw.c("OpusHead");

    private interface b {
        int a();

        int b();

        boolean c();
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:68:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:72:0x010c  */
    /* JADX WARN: Code duplicated, block: B:73:0x010f  */
    /* JADX WARN: Code duplicated, block: B:76:0x011c  */
    /* JADX WARN: Code duplicated, block: B:77:0x011e  */
    /* JADX WARN: Code duplicated, block: B:80:0x014b  */
    /* JADX WARN: Code duplicated, block: B:81:0x014e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0159  */
    /* JADX WARN: Code duplicated, block: B:87:0x01af  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:91:0x01cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x01d0  */
    public static pw a(pm.a aVar, pm.b bVar, long j, nk nkVar, boolean z, boolean z2) throws lk {
        int i;
        boolean z3;
        long jM;
        int iO;
        f fVar;
        long j2;
        yk ykVar;
        int i2;
        long jM2;
        long jB;
        int iA;
        int i3;
        Pair pairCreate;
        c cVarA;
        long[] jArr;
        long[] jArr2;
        pm.a aVarD = aVar.d(Atom.TYPE_mdia);
        int iA2 = a(aVarD.c(Atom.TYPE_hdlr).b);
        if (iA2 == 1936684398) {
            i = 1;
        } else if (iA2 == 1986618469) {
            i = 2;
        } else if (iA2 == 1952807028 || iA2 == 1935832172 || iA2 == 1937072756 || iA2 == 1668047728) {
            i = 3;
        } else {
            i = iA2 == 1835365473 ? 4 : -1;
        }
        if (i == -1) {
            return null;
        }
        yk ykVar2 = aVar.c(Atom.TYPE_tkhd).b;
        ykVar2.c(8);
        int iA3 = pm.a(ykVar2.o());
        ykVar2.d(iA3 == 0 ? 8 : 16);
        int iO2 = ykVar2.o();
        ykVar2.d(4);
        int iD = ykVar2.d();
        int i4 = iA3 == 0 ? 4 : 8;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i6 >= i4) {
                z3 = true;
                break;
            }
            if (ykVar2.a[iD + i6] != -1) {
                z3 = false;
                break;
            }
            i6++;
        }
        if (z3) {
            ykVar2.d(i4);
        } else {
            jM = iA3 == 0 ? ykVar2.m() : ykVar2.w();
            if (jM == 0) {
            }
            ykVar2.d(16);
            iO = ykVar2.o();
            int iO3 = ykVar2.o();
            ykVar2.d(4);
            int iO4 = ykVar2.o();
            int iO5 = ykVar2.o();
            if (iO != 0 && iO3 == 65536 && iO4 == -65536 && iO5 == 0) {
                i5 = 90;
            } else if (iO != 0 && iO3 == -65536 && iO4 == 65536 && iO5 == 0) {
                i5 = 270;
            } else if (iO == -65536 && iO3 == 0 && iO4 == 0 && iO5 == -65536) {
                i5 = 180;
            }
            fVar = new f(iO2, jM, i5);
            if (j == C.TIME_UNSET) {
                j2 = fVar.b;
            } else {
                j2 = j;
            }
            ykVar = bVar.b;
            ykVar.c(8);
            if (pm.a(ykVar.o()) == 0) {
                i2 = 8;
            } else {
                i2 = 16;
            }
            ykVar.d(i2);
            jM2 = ykVar.m();
            if (j2 == C.TIME_UNSET) {
                jB = -9223372036854775807L;
            } else {
                jB = yw.b(j2, 1000000L, jM2);
            }
            pm.a aVarD2 = aVarD.d(Atom.TYPE_minf).d(Atom.TYPE_stbl);
            yk ykVar3 = aVarD.c(Atom.TYPE_mdhd).b;
            ykVar3.c(8);
            iA = pm.a(ykVar3.o());
            if (iA == 0) {
                i3 = 8;
            } else {
                i3 = 16;
            }
            ykVar3.d(i3);
            long jM3 = ykVar3.m();
            ykVar3.d(iA == 0 ? 4 : 8);
            int iH = ykVar3.h();
            StringBuilder sb = new StringBuilder();
            sb.append((char) (((iH >> 10) & 31) + 96));
            sb.append((char) (((iH >> 5) & 31) + 96));
            sb.append((char) ((iH & 31) + 96));
            pairCreate = Pair.create(Long.valueOf(jM3), sb.toString());
            cVarA = a(aVarD2.c(Atom.TYPE_stsd).b, fVar.a, fVar.c, (String) pairCreate.second, nkVar, z2);
            if (z) {
                jArr = null;
                jArr2 = null;
            } else {
                Pair<long[], long[]> pairB = b(aVar.d(Atom.TYPE_edts));
                long[] jArr3 = (long[]) pairB.first;
                jArr2 = (long[]) pairB.second;
                jArr = jArr3;
            }
            if (cVarA.b == null) {
                return null;
            }
            return new pw(fVar.a, i, ((Long) pairCreate.first).longValue(), jM2, jB, cVarA.b, cVarA.d, cVarA.a, cVarA.c, jArr, jArr2);
        }
        jM = -9223372036854775807L;
        ykVar2.d(16);
        iO = ykVar2.o();
        int iO6 = ykVar2.o();
        ykVar2.d(4);
        int iO7 = ykVar2.o();
        int iO8 = ykVar2.o();
        if (iO != 0) {
            if (iO != 0) {
                if (iO == -65536) {
                    i5 = 180;
                }
            } else if (iO == -65536) {
                i5 = 180;
            }
        } else if (iO != 0) {
            if (iO == -65536) {
                i5 = 180;
            }
        } else if (iO == -65536) {
            i5 = 180;
        }
        fVar = new f(iO2, jM, i5);
        if (j == C.TIME_UNSET) {
            j2 = fVar.b;
        } else {
            j2 = j;
        }
        ykVar = bVar.b;
        ykVar.c(8);
        if (pm.a(ykVar.o()) == 0) {
            i2 = 8;
        } else {
            i2 = 16;
        }
        ykVar.d(i2);
        jM2 = ykVar.m();
        if (j2 == C.TIME_UNSET) {
            jB = -9223372036854775807L;
        } else {
            jB = yw.b(j2, 1000000L, jM2);
        }
        pm.a aVarD3 = aVarD.d(Atom.TYPE_minf).d(Atom.TYPE_stbl);
        yk ykVar4 = aVarD.c(Atom.TYPE_mdhd).b;
        ykVar4.c(8);
        iA = pm.a(ykVar4.o());
        if (iA == 0) {
            i3 = 8;
        } else {
            i3 = 16;
        }
        ykVar4.d(i3);
        long jM4 = ykVar4.m();
        ykVar4.d(iA == 0 ? 4 : 8);
        int iH2 = ykVar4.h();
        StringBuilder sb2 = new StringBuilder();
        sb2.append((char) (((iH2 >> 10) & 31) + 96));
        sb2.append((char) (((iH2 >> 5) & 31) + 96));
        sb2.append((char) ((iH2 & 31) + 96));
        pairCreate = Pair.create(Long.valueOf(jM4), sb2.toString());
        cVarA = a(aVarD3.c(Atom.TYPE_stsd).b, fVar.a, fVar.c, (String) pairCreate.second, nkVar, z2);
        if (z) {
            Pair<long[], long[]> pairB2 = b(aVar.d(Atom.TYPE_edts));
            long[] jArr4 = (long[]) pairB2.first;
            jArr2 = (long[]) pairB2.second;
            jArr = jArr4;
        } else {
            jArr = null;
            jArr2 = null;
        }
        if (cVarA.b == null) {
            return null;
        }
        return new pw(fVar.a, i, ((Long) pairCreate.first).longValue(), jM2, jB, cVarA.b, cVarA.d, cVarA.a, cVarA.c, jArr, jArr2);
    }

    public static pz a(pw pwVar, pm.a aVar, oj ojVar) throws lk {
        b eVar;
        boolean z;
        int iU;
        int iU2;
        pw pwVar2;
        long j;
        int i;
        int[] iArr;
        long[] jArr;
        int i2;
        int[] iArr2;
        long[] jArr2;
        int i3;
        int[] iArr3;
        pw pwVar3;
        int[] iArr4;
        int i4;
        int i5;
        boolean z2;
        int i6;
        int iO;
        int i7;
        pm.b bVarC = aVar.c(Atom.TYPE_stsz);
        if (bVarC != null) {
            eVar = new d(bVarC);
        } else {
            pm.b bVarC2 = aVar.c(Atom.TYPE_stz2);
            if (bVarC2 == null) {
                throw new lk("Track has no sample table size information");
            }
            eVar = new e(bVarC2);
        }
        int iA = eVar.a();
        if (iA == 0) {
            return new pz(pwVar, new long[0], new int[0], 0, new long[0], new int[0], C.TIME_UNSET);
        }
        pm.b bVarC3 = aVar.c(Atom.TYPE_stco);
        if (bVarC3 == null) {
            bVarC3 = aVar.c(Atom.TYPE_co64);
            z = true;
        } else {
            z = false;
        }
        yk ykVar = bVarC3.b;
        yk ykVar2 = aVar.c(Atom.TYPE_stsc).b;
        yk ykVar3 = aVar.c(Atom.TYPE_stts).b;
        pm.b bVarC4 = aVar.c(Atom.TYPE_stss);
        yk ykVar4 = null;
        yk ykVar5 = bVarC4 != null ? bVarC4.b : null;
        pm.b bVarC5 = aVar.c(Atom.TYPE_ctts);
        yk ykVar6 = bVarC5 != null ? bVarC5.b : null;
        a aVar2 = new a(ykVar2, ykVar, z);
        ykVar3.c(12);
        int iU3 = ykVar3.u() - 1;
        int iU4 = ykVar3.u();
        int iU5 = ykVar3.u();
        if (ykVar6 != null) {
            ykVar6.c(12);
            iU = ykVar6.u();
        } else {
            iU = 0;
        }
        int iU6 = -1;
        if (ykVar5 != null) {
            ykVar5.c(12);
            iU2 = ykVar5.u();
            if (iU2 > 0) {
                iU6 = ykVar5.u() - 1;
                ykVar4 = ykVar5;
            }
        } else {
            ykVar4 = ykVar5;
            iU2 = 0;
        }
        if (!(eVar.c() && MimeTypes.AUDIO_RAW.equals(pwVar.f.i) && iU3 == 0 && iU == 0 && iU2 == 0)) {
            long[] jArrCopyOf = new long[iA];
            int[] iArrCopyOf = new int[iA];
            long[] jArrCopyOf2 = new long[iA];
            int[] iArrCopyOf2 = new int[iA];
            int iU7 = iU6;
            int i8 = 0;
            int i9 = 0;
            int iO2 = 0;
            int i10 = 0;
            int iU8 = 0;
            long j2 = 0;
            long j3 = 0;
            int i11 = iU;
            int i12 = iU5;
            int i13 = iU4;
            while (true) {
                if (i8 >= iA) {
                    i4 = i13;
                    i5 = i10;
                    break;
                }
                long j4 = j3;
                int i14 = i10;
                boolean zA = true;
                while (i14 == 0) {
                    zA = aVar2.a();
                    if (!zA) {
                        break;
                    }
                    int i15 = i13;
                    long j5 = aVar2.d;
                    i14 = aVar2.c;
                    j4 = j5;
                    i13 = i15;
                    i12 = i12;
                    iA = iA;
                }
                int i16 = iA;
                i4 = i13;
                int i17 = i12;
                if (!zA) {
                    ye.c("AtomParsers", "Unexpected end of chunk data");
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i8);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i8);
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i8);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i8);
                    iA = i8;
                    i5 = i14;
                    break;
                }
                if (ykVar6 != null) {
                    while (iU8 == 0 && i11 > 0) {
                        iU8 = ykVar6.u();
                        iO2 = ykVar6.o();
                        i11--;
                    }
                    iU8--;
                }
                int i18 = iO2;
                jArrCopyOf[i8] = j4;
                iArrCopyOf[i8] = eVar.b();
                if (iArrCopyOf[i8] > i9) {
                    i9 = iArrCopyOf[i8];
                }
                jArrCopyOf2[i8] = j2 + ((long) i18);
                iArrCopyOf2[i8] = ykVar4 == null ? 1 : 0;
                if (i8 == iU7) {
                    iArrCopyOf2[i8] = 1;
                    iU2--;
                    if (iU2 > 0) {
                        iU7 = ykVar4.u() - 1;
                    }
                }
                int i19 = iU7;
                j2 += (long) i17;
                int iU9 = i4 - 1;
                if (iU9 != 0 || iU3 <= 0) {
                    iO = i17;
                    i7 = iU3;
                } else {
                    iU9 = ykVar3.u();
                    iO = ykVar3.o();
                    i7 = iU3 - 1;
                }
                int i20 = iU9;
                long j6 = j4 + ((long) iArrCopyOf[i8]);
                i10 = i14 - 1;
                i8++;
                j3 = j6;
                iU7 = i19;
                i12 = iO;
                iA = i16;
                iO2 = i18;
                int i21 = i7;
                i13 = i20;
                iU3 = i21;
            }
            long j7 = j2 + ((long) iO2);
            while (true) {
                if (i11 <= 0) {
                    z2 = true;
                    break;
                }
                if (ykVar6.u() != 0) {
                    z2 = false;
                    break;
                }
                ykVar6.o();
                i11--;
            }
            if (iU2 == 0 && i4 == 0 && i5 == 0 && iU3 == 0) {
                i6 = iU8;
                if (i6 == 0 && z2) {
                    pwVar2 = pwVar;
                }
                i = iA;
                jArr2 = jArrCopyOf;
                jArr = jArrCopyOf2;
                iArr = iArrCopyOf2;
                i2 = i9;
                iArr2 = iArrCopyOf;
                j = j7;
            } else {
                i6 = iU8;
            }
            StringBuilder sb = new StringBuilder("Inconsistent stbl box for track ");
            pwVar2 = pwVar;
            sb.append(pwVar2.a);
            sb.append(": remainingSynchronizationSamples ");
            sb.append(iU2);
            sb.append(", remainingSamplesAtTimestampDelta ");
            sb.append(i4);
            sb.append(", remainingSamplesInChunk ");
            sb.append(i5);
            sb.append(", remainingTimestampDeltaChanges ");
            sb.append(iU3);
            sb.append(", remainingSamplesAtTimestampOffset ");
            sb.append(i6);
            sb.append(!z2 ? ", ctts invalid" : "");
            ye.c("AtomParsers", sb.toString());
            i = iA;
            jArr2 = jArrCopyOf;
            jArr = jArrCopyOf2;
            iArr = iArrCopyOf2;
            i2 = i9;
            iArr2 = iArrCopyOf;
            j = j7;
        } else {
            pwVar2 = pwVar;
            long[] jArr3 = new long[aVar2.a];
            int[] iArr5 = new int[aVar2.a];
            while (aVar2.a()) {
                jArr3[aVar2.b] = aVar2.d;
                iArr5[aVar2.b] = aVar2.c;
            }
            pp.a aVarA = pp.a(yw.c(pwVar2.f.x, pwVar2.f.v), jArr3, iArr5, iU5);
            long[] jArr4 = aVarA.a;
            int[] iArr6 = aVarA.b;
            int i22 = aVarA.c;
            long[] jArr5 = aVarA.d;
            int[] iArr7 = aVarA.e;
            j = aVarA.f;
            i = iA;
            iArr = iArr7;
            jArr = jArr5;
            i2 = i22;
            iArr2 = iArr6;
            jArr2 = jArr4;
        }
        long jB = yw.b(j, 1000000L, pwVar2.c);
        if (pwVar2.h == null) {
            yw.a(jArr, pwVar2.c);
            return new pz(pwVar, jArr2, iArr2, i2, jArr, iArr, jB);
        }
        if (pwVar2.h.length == 1 && pwVar2.b == 1 && jArr.length >= 2) {
            long j8 = pwVar2.i[0];
            int i23 = i;
            long jB2 = yw.b(pwVar2.h[0], pwVar2.c, pwVar2.d) + j8;
            int length = jArr.length - 1;
            i3 = i23;
            if (jArr[0] <= j8 && j8 < jArr[yw.a(4, 0, length)] && jArr[yw.a(jArr.length - 4, 0, length)] < jB2 && jB2 <= j) {
                long j9 = j - jB2;
                long jB3 = yw.b(j8 - jArr[0], pwVar2.f.w, pwVar2.c);
                long jB4 = yw.b(j9, pwVar2.f.w, pwVar2.c);
                if ((jB3 != 0 || jB4 != 0) && jB3 <= 2147483647L && jB4 <= 2147483647L) {
                    ojVar.a = (int) jB3;
                    ojVar.b = (int) jB4;
                    yw.a(jArr, pwVar2.c);
                    return new pz(pwVar, jArr2, iArr2, i2, jArr, iArr, yw.b(pwVar2.h[0], 1000000L, pwVar2.d));
                }
            }
        } else {
            i3 = i;
        }
        if (pwVar2.h.length == 1 && pwVar2.h[0] == 0) {
            long j10 = pwVar2.i[0];
            for (int i24 = 0; i24 < jArr.length; i24++) {
                jArr[i24] = yw.b(jArr[i24] - j10, 1000000L, pwVar2.c);
            }
            return new pz(pwVar, jArr2, iArr2, i2, jArr, iArr, yw.b(j - j10, 1000000L, pwVar2.c));
        }
        boolean z3 = pwVar2.b == 1;
        int[] iArr8 = new int[pwVar2.h.length];
        int[] iArr9 = new int[pwVar2.h.length];
        boolean z4 = false;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        while (i25 < pwVar2.h.length) {
            long j11 = pwVar2.i[i25];
            if (j11 != -1) {
                pwVar3 = pwVar;
                iArr4 = iArr2;
                int i28 = i27;
                long jB5 = yw.b(pwVar3.h[i25], pwVar3.c, pwVar3.d);
                iArr8[i25] = yw.a(jArr, j11, true);
                iArr9[i25] = yw.b(jArr, jB5 + j11, z3);
                while (iArr8[i25] < iArr9[i25] && (iArr[iArr8[i25]] & 1) == 0) {
                    iArr8[i25] = iArr8[i25] + 1;
                }
                i26 += iArr9[i25] - iArr8[i25];
                z4 = (i28 != iArr8[i25]) | z4;
                i27 = iArr9[i25];
            } else {
                pwVar3 = pwVar;
                iArr4 = iArr2;
            }
            i25++;
            pwVar2 = pwVar3;
            i2 = i2;
            iArr2 = iArr4;
        }
        int[] iArr10 = iArr2;
        int i29 = i2;
        pw pwVar4 = pwVar2;
        boolean z5 = z4 | (i26 != i3);
        long[] jArr6 = z5 ? new long[i26] : jArr2;
        int[] iArr11 = z5 ? new int[i26] : iArr10;
        if (z5) {
            i29 = 0;
        }
        int[] iArr12 = z5 ? new int[i26] : iArr;
        long[] jArr7 = new long[i26];
        int i30 = 0;
        int i31 = 0;
        long j12 = 0;
        while (i30 < pwVar4.h.length) {
            long j13 = pwVar4.i[i30];
            int i32 = iArr8[i30];
            int[] iArr13 = iArr8;
            int i33 = iArr9[i30];
            if (z5) {
                int i34 = i33 - i32;
                System.arraycopy(jArr2, i32, jArr6, i31, i34);
                iArr3 = iArr10;
                System.arraycopy(iArr3, i32, iArr11, i31, i34);
                System.arraycopy(iArr, i32, iArr12, i31, i34);
            } else {
                iArr3 = iArr10;
            }
            int i35 = i29;
            while (i32 < i33) {
                int i36 = i33;
                int[] iArr14 = iArr3;
                long[] jArr8 = jArr;
                int[] iArr15 = iArr;
                long j14 = j12;
                jArr7[i31] = yw.b(j12, 1000000L, pwVar4.d) + yw.b(Math.max(0L, jArr[i32] - j13), 1000000L, pwVar4.c);
                if (z5 && iArr11[i31] > i35) {
                    i35 = iArr14[i32];
                }
                i31++;
                i32++;
                i33 = i36;
                j12 = j14;
                jArr = jArr8;
                iArr = iArr15;
                iArr3 = iArr14;
            }
            iArr10 = iArr3;
            long j15 = j12 + pwVar4.h[i30];
            i30++;
            j12 = j15;
            i29 = i35;
            jArr = jArr;
            iArr = iArr;
            iArr8 = iArr13;
            iArr9 = iArr9;
            jArr2 = jArr2;
        }
        return new pz(pwVar, jArr6, iArr11, i29, jArr7, iArr12, yw.b(j12, 1000000L, pwVar4.d));
    }

    public static rx a(pm.b bVar, boolean z) {
        if (z) {
            return null;
        }
        yk ykVar = bVar.b;
        ykVar.c(8);
        while (ykVar.b() >= 8) {
            int iD = ykVar.d();
            int iO = ykVar.o();
            if (ykVar.o() == 1835365473) {
                ykVar.c(iD);
                int i = iD + iO;
                ykVar.d(12);
                while (ykVar.d() < i) {
                    int iD2 = ykVar.d();
                    int iO2 = ykVar.o();
                    if (ykVar.o() == 1768715124) {
                        ykVar.c(iD2);
                        int i2 = iD2 + iO2;
                        ykVar.d(8);
                        ArrayList arrayList = new ArrayList();
                        while (ykVar.d() < i2) {
                            rx.a aVarA = ps.a(ykVar);
                            if (aVarA != null) {
                                arrayList.add(aVarA);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            break;
                        }
                        return new rx(arrayList);
                    }
                    ykVar.c(iD2 + iO2);
                }
                return null;
            }
            ykVar.c(iD + iO);
        }
        return null;
    }

    public static rx a(pm.a aVar) {
        pm.b bVarC = aVar.c(Atom.TYPE_hdlr);
        pm.b bVarC2 = aVar.c(Atom.TYPE_keys);
        pm.b bVarC3 = aVar.c(Atom.TYPE_ilst);
        if (bVarC == null || bVarC2 == null || bVarC3 == null || a(bVarC.b) != 1835299937) {
            return null;
        }
        yk ykVar = bVarC2.b;
        ykVar.c(12);
        int iO = ykVar.o();
        String[] strArr = new String[iO];
        for (int i = 0; i < iO; i++) {
            int iO2 = ykVar.o();
            ykVar.d(4);
            strArr[i] = ykVar.e(iO2 - 8);
        }
        yk ykVar2 = bVarC3.b;
        ykVar2.c(8);
        ArrayList arrayList = new ArrayList();
        while (ykVar2.b() > 8) {
            int iD = ykVar2.d();
            int iO3 = ykVar2.o();
            int iO4 = ykVar2.o() - 1;
            if (iO4 >= 0 && iO4 < iO) {
                pr prVarA = ps.a(ykVar2, iD + iO3, strArr[iO4]);
                if (prVarA != null) {
                    arrayList.add(prVarA);
                }
            } else {
                ye.c("AtomParsers", "Skipped metadata with unknown key index: ".concat(String.valueOf(iO4)));
            }
            ykVar2.c(iD + iO3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new rx(arrayList);
    }

    private static int a(yk ykVar) {
        ykVar.c(16);
        return ykVar.o();
    }

    /* JADX WARN: Code duplicated, block: B:194:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:196:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:197:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:200:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:201:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:206:0x0303  */
    /* JADX WARN: Code duplicated, block: B:209:0x0320 A[PHI: r2 r17 r20 r29 r34
      0x0320: PHI (r2v74 int) = (r2v68 int), (r2v75 int) binds: [B:226:0x03f1, B:208:0x031b] A[DONT_GENERATE, DONT_INLINE]
      0x0320: PHI (r17v12 int) = (r17v7 int), (r8v13 int) binds: [B:226:0x03f1, B:208:0x031b] A[DONT_GENERATE, DONT_INLINE]
      0x0320: PHI (r20v8 com.yandex.mobile.ads.impl.nk) = (r20v4 com.yandex.mobile.ads.impl.nk), (r20v9 com.yandex.mobile.ads.impl.nk) binds: [B:226:0x03f1, B:208:0x031b] A[DONT_GENERATE, DONT_INLINE]
      0x0320: PHI (r29v16 java.lang.String) = (r29v13 java.lang.String), (r6v22 java.lang.String) binds: [B:226:0x03f1, B:208:0x031b] A[DONT_GENERATE, DONT_INLINE]
      0x0320: PHI (r34v9 int) = (r34v5 int), (r9v4 int) binds: [B:226:0x03f1, B:208:0x031b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:210:0x0323  */
    /* JADX WARN: Code duplicated, block: B:212:0x0328  */
    /* JADX WARN: Code duplicated, block: B:213:0x0338  */
    /* JADX WARN: Code duplicated, block: B:215:0x033d  */
    /* JADX WARN: Code duplicated, block: B:216:0x034d  */
    /* JADX WARN: Code duplicated, block: B:218:0x0352  */
    /* JADX WARN: Code duplicated, block: B:219:0x0387  */
    /* JADX WARN: Code duplicated, block: B:221:0x0396  */
    /* JADX WARN: Code duplicated, block: B:222:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:224:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:225:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:227:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:230:0x041d  */
    /* JADX WARN: Code duplicated, block: B:232:0x0431  */
    /* JADX WARN: Code duplicated, block: B:234:0x0437  */
    /* JADX WARN: Code duplicated, block: B:237:0x0440  */
    /* JADX WARN: Code duplicated, block: B:239:0x044b  */
    /* JADX WARN: Code duplicated, block: B:240:0x044d  */
    /* JADX WARN: Code duplicated, block: B:244:0x0458 A[LOOP:2: B:235:0x043c->B:244:0x0458, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:247:0x0463  */
    /* JADX WARN: Code duplicated, block: B:249:0x0479  */
    /* JADX WARN: Code duplicated, block: B:254:0x04a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:260:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:380:0x048f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:381:0x0435 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:382:0x045d A[SYNTHETIC] */
    private static c a(yk ykVar, int i, int i2, String str, nk nkVar, boolean z) throws lk {
        int i3;
        int i4;
        nk nkVar2;
        List<byte[]> list;
        nk nkVarA;
        int iH;
        int i5;
        int iRound;
        nk nkVarA2;
        String str2;
        int i6;
        String str3;
        int iIntValue;
        int iIntValue2;
        byte[] bArr;
        int i7;
        int iO;
        boolean z2;
        int iO2;
        int i8;
        String str4;
        int iD;
        int i9;
        int iO3;
        boolean z3;
        String str5;
        String str6;
        long j;
        String str7;
        ykVar.c(12);
        int iO4 = ykVar.o();
        c cVar = new c(iO4);
        int i10 = 0;
        while (i10 < iO4) {
            int iD2 = ykVar.d();
            int iO5 = ykVar.o();
            String str8 = "childAtomSize should be positive";
            xu.a(iO5 > 0, "childAtomSize should be positive");
            int iO6 = ykVar.o();
            int i11 = Atom.TYPE_vp08;
            List list2 = null;
            if (iO6 == 1635148593 || iO6 == 1635148595 || iO6 == 1701733238 || iO6 == 1836070006 || iO6 == 1752589105 || iO6 == 1751479857 || iO6 == 1932670515 || iO6 == 1987063864 || iO6 == 1987063865 || iO6 == 1635135537 || iO6 == 1685479798 || iO6 == 1685479729 || iO6 == 1685481573 || iO6 == 1685481521) {
                i3 = iD2;
                i10 = i10;
                int i12 = Atom.TYPE_esds;
                ykVar.c(i3 + 8 + 8);
                ykVar.d(16);
                int iH2 = ykVar.h();
                int iH3 = ykVar.h();
                ykVar.d(50);
                int iD3 = ykVar.d();
                if (iO6 == 1701733238) {
                    i4 = iO5;
                    Pair<Integer, px> pairA = a(ykVar, i3, i4);
                    if (pairA != null) {
                        iO6 = ((Integer) pairA.first).intValue();
                        nkVarA = nkVar == null ? null : nkVar.a(((px) pairA.second).b);
                        cVar.a[i10] = (px) pairA.second;
                    } else {
                        nkVarA = nkVar;
                    }
                    ykVar.c(iD3);
                    nkVar2 = nkVarA;
                } else {
                    i4 = iO5;
                    nkVar2 = nkVar;
                }
                String str9 = null;
                String str10 = null;
                List<byte[]> listSingletonList = null;
                byte[] bArrCopyOfRange = null;
                boolean z4 = false;
                float fU = 1.0f;
                int i13 = -1;
                while (iD3 - i3 < i4) {
                    ykVar.c(iD3);
                    int iD4 = ykVar.d();
                    int iO7 = ykVar.o();
                    if (iO7 == 0 && ykVar.d() - i3 == i4) {
                        break;
                    }
                    xu.a(iO7 > 0, "childAtomSize should be positive");
                    int iO8 = ykVar.o();
                    if (iO8 == 1635148611) {
                        xu.b(str9 == null);
                        ykVar.c(iD4 + 8);
                        yy yyVarA = yy.a(ykVar);
                        list = yyVarA.a;
                        cVar.c = yyVarA.b;
                        if (!z4) {
                            fU = yyVarA.e;
                        }
                        str9 = MimeTypes.VIDEO_H264;
                    } else {
                        if (iO8 == 1752589123) {
                            xu.b(str9 == null);
                            ykVar.c(iD4 + 8);
                            zc zcVarA = zc.a(ykVar);
                            list = zcVarA.a;
                            cVar.c = zcVarA.b;
                            str9 = MimeTypes.VIDEO_H265;
                        } else if (iO8 == 1685480259 || iO8 == 1685485123) {
                            za zaVarA = za.a(ykVar);
                            if (zaVarA != null) {
                                String str11 = zaVarA.c;
                                str9 = MimeTypes.VIDEO_DOLBY_VISION;
                                str10 = str11;
                            }
                        } else if (iO8 == 1987076931) {
                            xu.b(str9 == null);
                            str9 = iO6 == i11 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                        } else if (iO8 == 1635135811) {
                            xu.b(str9 == null);
                            str9 = MimeTypes.VIDEO_AV1;
                        } else if (iO8 == 1681012275) {
                            xu.b(str9 == null);
                            str9 = MimeTypes.VIDEO_H263;
                        } else if (iO8 == i12) {
                            xu.b(str9 == null);
                            Pair<String, byte[]> pairA2 = a(ykVar, iD4);
                            str9 = (String) pairA2.first;
                            listSingletonList = Collections.singletonList(pairA2.second);
                        } else if (iO8 == 1885434736) {
                            ykVar.c(iD4 + 8);
                            fU = ykVar.u() / ykVar.u();
                            z4 = true;
                        } else if (iO8 == 1937126244) {
                            int i14 = iD4 + 8;
                            while (true) {
                                if (i14 - iD4 >= iO7) {
                                    bArrCopyOfRange = null;
                                    break;
                                }
                                ykVar.c(i14);
                                int iO9 = ykVar.o();
                                if (ykVar.o() == 1886547818) {
                                    bArrCopyOfRange = Arrays.copyOfRange(ykVar.a, i14, iO9 + i14);
                                    break;
                                }
                                i14 += iO9;
                            }
                        } else if (iO8 == 1936995172) {
                            int iG = ykVar.g();
                            ykVar.d(3);
                            if (iG == 0) {
                                int iG2 = ykVar.g();
                                if (iG2 == 0) {
                                    i13 = 0;
                                } else if (iG2 == 1) {
                                    i13 = 1;
                                } else if (iG2 == 2) {
                                    i13 = 2;
                                } else if (iG2 == 3) {
                                    i13 = 3;
                                }
                            }
                        }
                        iD3 += iO7;
                        i11 = Atom.TYPE_vp08;
                        i12 = Atom.TYPE_esds;
                    }
                    listSingletonList = list;
                    iD3 += iO7;
                    i11 = Atom.TYPE_vp08;
                    i12 = Atom.TYPE_esds;
                }
                if (str9 != null) {
                    cVar.b = le.a(Integer.toString(i), str9, str10, -1, iH2, iH3, listSingletonList, i2, fU, bArrCopyOfRange, i13, null, nkVar2);
                }
            } else {
                int i15 = Atom.TYPE_ac_3;
                if (iO6 == 1836069985 || iO6 == 1701733217 || iO6 == 1633889587 || iO6 == 1700998451 || iO6 == 1633889588 || iO6 == 1685353315 || iO6 == 1685353317 || iO6 == 1685353320 || iO6 == 1685353324 || iO6 == 1935764850 || iO6 == 1935767394 || iO6 == 1819304813 || iO6 == 1936684916 || iO6 == 1953984371 || iO6 == 778924083 || iO6 == 1634492771 || iO6 == 1634492791 || iO6 == 1970037111 || iO6 == 1332770163 || iO6 == 1716281667) {
                    i3 = iD2;
                    int i16 = iO5;
                    ykVar.c(i3 + 8 + 8);
                    if (z) {
                        iH = ykVar.h();
                        ykVar.d(6);
                    } else {
                        ykVar.d(8);
                        iH = 0;
                    }
                    if (iH == 0 || iH == 1) {
                        int iH4 = ykVar.h();
                        ykVar.d(6);
                        int iS = ykVar.s();
                        if (iH == 1) {
                            ykVar.d(16);
                        }
                        i5 = iH4;
                        iRound = iS;
                    } else if (iH == 2) {
                        ykVar.d(16);
                        iRound = (int) Math.round(Double.longBitsToDouble(ykVar.q()));
                        int iU = ykVar.u();
                        ykVar.d(20);
                        i5 = iU;
                    } else {
                        i4 = i16;
                        i3 = i3;
                    }
                    int iD5 = ykVar.d();
                    if (iO6 == 1701733217) {
                        Pair<Integer, px> pairA3 = a(ykVar, i3, i16);
                        if (pairA3 != null) {
                            iO6 = ((Integer) pairA3.first).intValue();
                            nkVarA2 = nkVar == null ? null : nkVar.a(((px) pairA3.second).b);
                            cVar.a[i10] = (px) pairA3.second;
                        } else {
                            nkVarA2 = nkVar;
                        }
                        ykVar.c(iD5);
                        i15 = Atom.TYPE_ac_3;
                    } else {
                        nkVarA2 = nkVar;
                    }
                    if (iO6 == i15) {
                        str2 = MimeTypes.AUDIO_AC3;
                    } else if (iO6 == 1700998451) {
                        str2 = MimeTypes.AUDIO_E_AC3;
                    } else if (iO6 == 1633889588) {
                        str2 = MimeTypes.AUDIO_AC4;
                    } else if (iO6 == 1685353315) {
                        str2 = MimeTypes.AUDIO_DTS;
                    } else {
                        if (iO6 == 1685353320 || iO6 == 1685353324) {
                            str2 = MimeTypes.AUDIO_DTS_HD;
                        } else if (iO6 == 1685353317) {
                            str2 = MimeTypes.AUDIO_DTS_EXPRESS;
                        } else if (iO6 == 1935764850) {
                            str2 = MimeTypes.AUDIO_AMR_NB;
                        } else if (iO6 == 1935767394) {
                            str2 = MimeTypes.AUDIO_AMR_WB;
                        } else {
                            if (iO6 == 1819304813 || iO6 == 1936684916) {
                                str2 = MimeTypes.AUDIO_RAW;
                                i6 = 2;
                            } else if (iO6 == 1953984371) {
                                str2 = MimeTypes.AUDIO_RAW;
                                i6 = 268435456;
                            } else if (iO6 == 778924083) {
                                str2 = MimeTypes.AUDIO_MPEG;
                            } else if (iO6 == 1634492771) {
                                str2 = MimeTypes.AUDIO_ALAC;
                            } else if (iO6 == 1634492791) {
                                str2 = MimeTypes.AUDIO_ALAW;
                            } else if (iO6 == 1970037111) {
                                str2 = MimeTypes.AUDIO_MLAW;
                            } else if (iO6 == 1332770163) {
                                str2 = MimeTypes.AUDIO_OPUS;
                            } else {
                                str2 = iO6 == 1716281667 ? MimeTypes.AUDIO_FLAC : null;
                            }
                            str3 = str2;
                            iIntValue = iRound;
                            iIntValue2 = i5;
                            bArr = null;
                            i7 = iD5;
                            while (i7 - i3 < i16) {
                                ykVar.c(i7);
                                iO = ykVar.o();
                                if (iO > 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                xu.a(z2, str8);
                                iO2 = ykVar.o();
                                if (iO2 != 1702061171) {
                                    if (z || iO2 != 2002876005) {
                                        if (iO2 == 1684103987) {
                                            ykVar.c(i7 + 8);
                                            cVar.b = ma.a(ykVar, Integer.toString(i), str, nkVarA2);
                                        } else if (iO2 == 1684366131) {
                                            ykVar.c(i7 + 8);
                                            cVar.b = ma.b(ykVar, Integer.toString(i), str, nkVarA2);
                                        } else if (iO2 == 1684103988) {
                                            ykVar.c(i7 + 8);
                                            cVar.b = mb.a(ykVar, Integer.toString(i), str, nkVarA2);
                                        } else if (iO2 == 1684305011) {
                                            nkVarA2 = nkVarA2;
                                            cVar.b = le.a(Integer.toString(i), str3, -1, -1, iIntValue2, iIntValue, null, nkVarA2, str);
                                            iO = iO;
                                            str4 = str8;
                                        } else {
                                            nkVarA2 = nkVarA2;
                                            str8 = str8;
                                            i7 = i7;
                                            i16 = i16;
                                            if (iO2 == 1682927731) {
                                                iO = iO;
                                                int i17 = iO - 8;
                                                byte[] bArr2 = a;
                                                byte[] bArr3 = new byte[bArr2.length + i17];
                                                System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
                                                ykVar.c(i7 + 8);
                                                ykVar.a(bArr3, a.length, i17);
                                                bArr = bArr3;
                                                str4 = str8;
                                            } else {
                                                iO = iO;
                                                if (iO2 == 1684425825) {
                                                    int i18 = iO - 12;
                                                    byte[] bArr4 = new byte[i18 + 4];
                                                    bArr4[0] = 102;
                                                    bArr4[1] = 76;
                                                    bArr4[2] = 97;
                                                    bArr4[3] = 67;
                                                    ykVar.c(i7 + 12);
                                                    ykVar.a(bArr4, 4, i18);
                                                    bArr = bArr4;
                                                    str4 = str8;
                                                } else {
                                                    if (iO2 == 1634492771) {
                                                        int i19 = iO - 12;
                                                        byte[] bArr5 = new byte[i19];
                                                        ykVar.c(i7 + 12);
                                                        ykVar.a(bArr5, 0, i19);
                                                        Pair<Integer, Integer> pairB = xx.b(bArr5);
                                                        iIntValue = ((Integer) pairB.first).intValue();
                                                        iIntValue2 = ((Integer) pairB.second).intValue();
                                                        bArr = bArr5;
                                                    }
                                                    str4 = str8;
                                                }
                                            }
                                        }
                                        nkVarA2 = nkVarA2;
                                        iO = iO;
                                        str4 = str8;
                                    } else {
                                        i8 = Atom.TYPE_esds;
                                    }
                                    i7 += iO;
                                    str8 = str4;
                                    nkVarA2 = nkVarA2;
                                    i16 = i16;
                                } else {
                                    i8 = Atom.TYPE_esds;
                                }
                                if (iO2 == i8) {
                                    iD = i7;
                                    str4 = str8;
                                } else {
                                    iD = ykVar.d();
                                    while (true) {
                                        if (iD - i7 >= iO) {
                                            str4 = str8;
                                            i9 = -1;
                                            iD = -1;
                                            break;
                                        }
                                        ykVar.c(iD);
                                        iO3 = ykVar.o();
                                        str4 = str8;
                                        if (iO3 > 0) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        xu.a(z3, str4);
                                        if (ykVar.o() != i8) {
                                            iD += iO3;
                                            str8 = str4;
                                        }
                                    }
                                    if (iD != i9) {
                                        Pair<String, byte[]> pairA4 = a(ykVar, iD);
                                        str5 = (String) pairA4.first;
                                        bArr = (byte[]) pairA4.second;
                                        if (MimeTypes.AUDIO_AAC.equals(str5)) {
                                            Pair<Integer, Integer> pairA5 = xx.a(bArr);
                                            iIntValue = ((Integer) pairA5.first).intValue();
                                            iIntValue2 = ((Integer) pairA5.second).intValue();
                                        }
                                        str3 = str5;
                                    }
                                    i7 += iO;
                                    str8 = str4;
                                    nkVarA2 = nkVarA2;
                                    i16 = i16;
                                }
                                i9 = -1;
                                if (iD != i9) {
                                    Pair<String, byte[]> pairA6 = a(ykVar, iD);
                                    str5 = (String) pairA6.first;
                                    bArr = (byte[]) pairA6.second;
                                    if (MimeTypes.AUDIO_AAC.equals(str5)) {
                                        Pair<Integer, Integer> pairA7 = xx.a(bArr);
                                        iIntValue = ((Integer) pairA7.first).intValue();
                                        iIntValue2 = ((Integer) pairA7.second).intValue();
                                    }
                                    str3 = str5;
                                }
                                i7 += iO;
                                str8 = str4;
                                nkVarA2 = nkVarA2;
                                i16 = i16;
                            }
                            nk nkVar3 = nkVarA2;
                            int i20 = i16;
                            if (cVar.b != null && str3 != null) {
                                cVar.b = le.a(Integer.toString(i), str3, -1, -1, iIntValue2, iIntValue, i6, bArr == null ? null : Collections.singletonList(bArr), nkVar3, 0, str);
                            }
                            i4 = i20;
                        }
                        i6 = -1;
                        str3 = str2;
                        iIntValue = iRound;
                        iIntValue2 = i5;
                        bArr = null;
                        i7 = iD5;
                        while (i7 - i3 < i16) {
                            ykVar.c(i7);
                            iO = ykVar.o();
                            if (iO > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            xu.a(z2, str8);
                            iO2 = ykVar.o();
                            if (iO2 != 1702061171) {
                                if (z) {
                                }
                                if (iO2 == 1684103987) {
                                    ykVar.c(i7 + 8);
                                    cVar.b = ma.a(ykVar, Integer.toString(i), str, nkVarA2);
                                } else if (iO2 == 1684366131) {
                                    ykVar.c(i7 + 8);
                                    cVar.b = ma.b(ykVar, Integer.toString(i), str, nkVarA2);
                                } else {
                                    if (iO2 == 1684103988) {
                                        ykVar.c(i7 + 8);
                                        cVar.b = mb.a(ykVar, Integer.toString(i), str, nkVarA2);
                                    } else if (iO2 == 1684305011) {
                                        nkVarA2 = nkVarA2;
                                        cVar.b = le.a(Integer.toString(i), str3, -1, -1, iIntValue2, iIntValue, null, nkVarA2, str);
                                        iO = iO;
                                        str4 = str8;
                                    } else {
                                        nkVarA2 = nkVarA2;
                                        str8 = str8;
                                        i7 = i7;
                                        i16 = i16;
                                        if (iO2 == 1682927731) {
                                            iO = iO;
                                            int i110 = iO - 8;
                                            byte[] bArr6 = a;
                                            byte[] bArr7 = new byte[bArr6.length + i110];
                                            System.arraycopy(bArr6, 0, bArr7, 0, bArr6.length);
                                            ykVar.c(i7 + 8);
                                            ykVar.a(bArr7, a.length, i110);
                                            bArr = bArr7;
                                            str4 = str8;
                                        } else {
                                            iO = iO;
                                            if (iO2 == 1684425825) {
                                                int i111 = iO - 12;
                                                byte[] bArr8 = new byte[i111 + 4];
                                                bArr8[0] = 102;
                                                bArr8[1] = 76;
                                                bArr8[2] = 97;
                                                bArr8[3] = 67;
                                                ykVar.c(i7 + 12);
                                                ykVar.a(bArr8, 4, i111);
                                                bArr = bArr8;
                                                str4 = str8;
                                            } else {
                                                if (iO2 == 1634492771) {
                                                    int i112 = iO - 12;
                                                    byte[] bArr9 = new byte[i112];
                                                    ykVar.c(i7 + 12);
                                                    ykVar.a(bArr9, 0, i112);
                                                    Pair<Integer, Integer> pairB2 = xx.b(bArr9);
                                                    iIntValue = ((Integer) pairB2.first).intValue();
                                                    iIntValue2 = ((Integer) pairB2.second).intValue();
                                                    bArr = bArr9;
                                                }
                                                str4 = str8;
                                            }
                                        }
                                    }
                                    i7 += iO;
                                    str8 = str4;
                                    nkVarA2 = nkVarA2;
                                    i16 = i16;
                                }
                                nkVarA2 = nkVarA2;
                                iO = iO;
                                str4 = str8;
                                i7 += iO;
                                str8 = str4;
                                nkVarA2 = nkVarA2;
                                i16 = i16;
                            } else {
                                i8 = Atom.TYPE_esds;
                            }
                            if (iO2 == i8) {
                                iD = i7;
                                str4 = str8;
                            } else {
                                iD = ykVar.d();
                                while (true) {
                                    if (iD - i7 >= iO) {
                                        str4 = str8;
                                        i9 = -1;
                                        iD = -1;
                                        break;
                                    }
                                    ykVar.c(iD);
                                    iO3 = ykVar.o();
                                    str4 = str8;
                                    if (iO3 > 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    xu.a(z3, str4);
                                    if (ykVar.o() != i8) {
                                        iD += iO3;
                                        str8 = str4;
                                    }
                                }
                                if (iD != i9) {
                                    Pair<String, byte[]> pairA8 = a(ykVar, iD);
                                    str5 = (String) pairA8.first;
                                    bArr = (byte[]) pairA8.second;
                                    if (MimeTypes.AUDIO_AAC.equals(str5)) {
                                        Pair<Integer, Integer> pairA9 = xx.a(bArr);
                                        iIntValue = ((Integer) pairA9.first).intValue();
                                        iIntValue2 = ((Integer) pairA9.second).intValue();
                                    }
                                    str3 = str5;
                                }
                                i7 += iO;
                                str8 = str4;
                                nkVarA2 = nkVarA2;
                                i16 = i16;
                            }
                            i9 = -1;
                            if (iD != i9) {
                                Pair<String, byte[]> pairA10 = a(ykVar, iD);
                                str5 = (String) pairA10.first;
                                bArr = (byte[]) pairA10.second;
                                if (MimeTypes.AUDIO_AAC.equals(str5)) {
                                    Pair<Integer, Integer> pairA11 = xx.a(bArr);
                                    iIntValue = ((Integer) pairA11.first).intValue();
                                    iIntValue2 = ((Integer) pairA11.second).intValue();
                                }
                                str3 = str5;
                            }
                            i7 += iO;
                            str8 = str4;
                            nkVarA2 = nkVarA2;
                            i16 = i16;
                        }
                        nk nkVar4 = nkVarA2;
                        int i21 = i16;
                        if (cVar.b != null) {
                        }
                        i4 = i21;
                    }
                    i6 = -1;
                    str3 = str2;
                    iIntValue = iRound;
                    iIntValue2 = i5;
                    bArr = null;
                    i7 = iD5;
                    while (i7 - i3 < i16) {
                        ykVar.c(i7);
                        iO = ykVar.o();
                        if (iO > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        xu.a(z2, str8);
                        iO2 = ykVar.o();
                        if (iO2 != 1702061171) {
                            if (z) {
                            }
                            if (iO2 == 1684103987) {
                                ykVar.c(i7 + 8);
                                cVar.b = ma.a(ykVar, Integer.toString(i), str, nkVarA2);
                            } else if (iO2 == 1684366131) {
                                ykVar.c(i7 + 8);
                                cVar.b = ma.b(ykVar, Integer.toString(i), str, nkVarA2);
                            } else {
                                if (iO2 == 1684103988) {
                                    ykVar.c(i7 + 8);
                                    cVar.b = mb.a(ykVar, Integer.toString(i), str, nkVarA2);
                                } else if (iO2 == 1684305011) {
                                    nkVarA2 = nkVarA2;
                                    cVar.b = le.a(Integer.toString(i), str3, -1, -1, iIntValue2, iIntValue, null, nkVarA2, str);
                                    iO = iO;
                                    str4 = str8;
                                } else {
                                    nkVarA2 = nkVarA2;
                                    str8 = str8;
                                    i7 = i7;
                                    i16 = i16;
                                    if (iO2 == 1682927731) {
                                        iO = iO;
                                        int i113 = iO - 8;
                                        byte[] bArr10 = a;
                                        byte[] bArr11 = new byte[bArr10.length + i113];
                                        System.arraycopy(bArr10, 0, bArr11, 0, bArr10.length);
                                        ykVar.c(i7 + 8);
                                        ykVar.a(bArr11, a.length, i113);
                                        bArr = bArr11;
                                        str4 = str8;
                                    } else {
                                        iO = iO;
                                        if (iO2 == 1684425825) {
                                            int i114 = iO - 12;
                                            byte[] bArr12 = new byte[i114 + 4];
                                            bArr12[0] = 102;
                                            bArr12[1] = 76;
                                            bArr12[2] = 97;
                                            bArr12[3] = 67;
                                            ykVar.c(i7 + 12);
                                            ykVar.a(bArr12, 4, i114);
                                            bArr = bArr12;
                                            str4 = str8;
                                        } else {
                                            if (iO2 == 1634492771) {
                                                int i115 = iO - 12;
                                                byte[] bArr13 = new byte[i115];
                                                ykVar.c(i7 + 12);
                                                ykVar.a(bArr13, 0, i115);
                                                Pair<Integer, Integer> pairB3 = xx.b(bArr13);
                                                iIntValue = ((Integer) pairB3.first).intValue();
                                                iIntValue2 = ((Integer) pairB3.second).intValue();
                                                bArr = bArr13;
                                            }
                                            str4 = str8;
                                        }
                                    }
                                }
                                i7 += iO;
                                str8 = str4;
                                nkVarA2 = nkVarA2;
                                i16 = i16;
                            }
                            nkVarA2 = nkVarA2;
                            iO = iO;
                            str4 = str8;
                            i7 += iO;
                            str8 = str4;
                            nkVarA2 = nkVarA2;
                            i16 = i16;
                        } else {
                            i8 = Atom.TYPE_esds;
                        }
                        if (iO2 == i8) {
                            iD = i7;
                            str4 = str8;
                        } else {
                            iD = ykVar.d();
                            while (true) {
                                if (iD - i7 >= iO) {
                                    str4 = str8;
                                    i9 = -1;
                                    iD = -1;
                                    break;
                                }
                                ykVar.c(iD);
                                iO3 = ykVar.o();
                                str4 = str8;
                                if (iO3 > 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                xu.a(z3, str4);
                                if (ykVar.o() != i8) {
                                    iD += iO3;
                                    str8 = str4;
                                }
                            }
                            if (iD != i9) {
                                Pair<String, byte[]> pairA12 = a(ykVar, iD);
                                str5 = (String) pairA12.first;
                                bArr = (byte[]) pairA12.second;
                                if (MimeTypes.AUDIO_AAC.equals(str5)) {
                                    Pair<Integer, Integer> pairA13 = xx.a(bArr);
                                    iIntValue = ((Integer) pairA13.first).intValue();
                                    iIntValue2 = ((Integer) pairA13.second).intValue();
                                }
                                str3 = str5;
                            }
                            i7 += iO;
                            str8 = str4;
                            nkVarA2 = nkVarA2;
                            i16 = i16;
                        }
                        i9 = -1;
                        if (iD != i9) {
                            Pair<String, byte[]> pairA14 = a(ykVar, iD);
                            str5 = (String) pairA14.first;
                            bArr = (byte[]) pairA14.second;
                            if (MimeTypes.AUDIO_AAC.equals(str5)) {
                                Pair<Integer, Integer> pairA15 = xx.a(bArr);
                                iIntValue = ((Integer) pairA15.first).intValue();
                                iIntValue2 = ((Integer) pairA15.second).intValue();
                            }
                            str3 = str5;
                        }
                        i7 += iO;
                        str8 = str4;
                        nkVarA2 = nkVarA2;
                        i16 = i16;
                    }
                    nk nkVar5 = nkVarA2;
                    int i22 = i16;
                    if (cVar.b != null) {
                    }
                    i4 = i22;
                } else if (iO6 == 1414810956 || iO6 == 1954034535 || iO6 == 2004251764 || iO6 == 1937010800 || iO6 == 1664495672) {
                    ykVar.c(iD2 + 8 + 8);
                    if (iO6 == 1414810956) {
                        str6 = MimeTypes.APPLICATION_TTML;
                    } else {
                        if (iO6 == 1954034535) {
                            int i23 = (iO5 - 8) - 8;
                            byte[] bArr14 = new byte[i23];
                            ykVar.a(bArr14, 0, i23);
                            List listSingletonList2 = Collections.singletonList(bArr14);
                            str7 = MimeTypes.APPLICATION_TX3G;
                            list2 = listSingletonList2;
                            j = Long.MAX_VALUE;
                        } else if (iO6 == 2004251764) {
                            str6 = MimeTypes.APPLICATION_MP4VTT;
                        } else if (iO6 == 1937010800) {
                            j = 0;
                            str7 = MimeTypes.APPLICATION_TTML;
                        } else if (iO6 == 1664495672) {
                            cVar.d = 1;
                            str6 = MimeTypes.APPLICATION_MP4CEA608;
                        } else {
                            throw new IllegalStateException();
                        }
                        cVar.b = le.a(Integer.toString(i), str7, 0, str, -1, null, j, list2);
                        i3 = iD2;
                        i4 = iO5;
                    }
                    str7 = str6;
                    j = Long.MAX_VALUE;
                    cVar.b = le.a(Integer.toString(i), str7, 0, str, -1, null, j, list2);
                    i3 = iD2;
                    i4 = iO5;
                } else {
                    if (iO6 == 1667329389) {
                        cVar.b = le.a(Integer.toString(i), MimeTypes.APPLICATION_CAMERA_MOTION);
                    }
                    i4 = iO5;
                    i3 = iD2;
                }
            }
            ykVar.c(i3 + i4);
            i10++;
        }
        return cVar;
    }

    private static Pair<long[], long[]> b(pm.a aVar) {
        pm.b bVarC;
        if (aVar == null || (bVarC = aVar.c(Atom.TYPE_elst)) == null) {
            return Pair.create(null, null);
        }
        yk ykVar = bVarC.b;
        ykVar.c(8);
        int iA = pm.a(ykVar.o());
        int iU = ykVar.u();
        long[] jArr = new long[iU];
        long[] jArr2 = new long[iU];
        for (int i = 0; i < iU; i++) {
            jArr[i] = iA == 1 ? ykVar.w() : ykVar.m();
            jArr2[i] = iA == 1 ? ykVar.q() : ykVar.o();
            if (ykVar.j() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            ykVar.d(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static Pair<String, byte[]> a(yk ykVar, int i) {
        ykVar.c(i + 8 + 4);
        ykVar.d(1);
        b(ykVar);
        ykVar.d(2);
        int iG = ykVar.g();
        if ((iG & 128) != 0) {
            ykVar.d(2);
        }
        if ((iG & 64) != 0) {
            ykVar.d(ykVar.h());
        }
        if ((iG & 32) != 0) {
            ykVar.d(2);
        }
        ykVar.d(1);
        b(ykVar);
        String strA = yh.a(ykVar.g());
        if (MimeTypes.AUDIO_MPEG.equals(strA) || MimeTypes.AUDIO_DTS.equals(strA) || MimeTypes.AUDIO_DTS_HD.equals(strA)) {
            return Pair.create(strA, null);
        }
        ykVar.d(12);
        ykVar.d(1);
        int iB = b(ykVar);
        byte[] bArr = new byte[iB];
        ykVar.a(bArr, 0, iB);
        return Pair.create(strA, bArr);
    }

    private static Pair<Integer, px> a(yk ykVar, int i, int i2) {
        Pair<Integer, px> pairB;
        int iD = ykVar.d();
        while (iD - i < i2) {
            ykVar.c(iD);
            int iO = ykVar.o();
            xu.a(iO > 0, "childAtomSize should be positive");
            if (ykVar.o() == 1936289382 && (pairB = b(ykVar, iD, iO)) != null) {
                return pairB;
            }
            iD += iO;
        }
        return null;
    }

    private static Pair<Integer, px> b(yk ykVar, int i, int i2) {
        int i3 = i + 8;
        String strE = null;
        Integer numValueOf = null;
        int i4 = -1;
        int i5 = 0;
        while (i3 - i < i2) {
            ykVar.c(i3);
            int iO = ykVar.o();
            int iO2 = ykVar.o();
            if (iO2 == 1718775137) {
                numValueOf = Integer.valueOf(ykVar.o());
            } else if (iO2 == 1935894637) {
                ykVar.d(4);
                strE = ykVar.e(4);
            } else if (iO2 == 1935894633) {
                i4 = i3;
                i5 = iO;
            }
            i3 += iO;
        }
        if (!C.CENC_TYPE_cenc.equals(strE) && !C.CENC_TYPE_cbc1.equals(strE) && !C.CENC_TYPE_cens.equals(strE) && !C.CENC_TYPE_cbcs.equals(strE)) {
            return null;
        }
        xu.a(numValueOf != null, "frma atom is mandatory");
        xu.a(i4 != -1, "schi atom is mandatory");
        px pxVarA = a(ykVar, i4, i5, strE);
        xu.a(pxVarA != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, pxVarA);
    }

    private static px a(yk ykVar, int i, int i2, String str) {
        int i3;
        int i4;
        int i5 = i + 8;
        while (true) {
            byte[] bArr = null;
            if (i5 - i >= i2) {
                return null;
            }
            ykVar.c(i5);
            int iO = ykVar.o();
            if (ykVar.o() == 1952804451) {
                int iA = pm.a(ykVar.o());
                ykVar.d(1);
                if (iA == 0) {
                    ykVar.d(1);
                    i4 = 0;
                    i3 = 0;
                } else {
                    int iG = ykVar.g();
                    i3 = iG & 15;
                    i4 = (iG & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                }
                boolean z = ykVar.g() == 1;
                int iG2 = ykVar.g();
                byte[] bArr2 = new byte[16];
                ykVar.a(bArr2, 0, 16);
                if (z && iG2 == 0) {
                    int iG3 = ykVar.g();
                    bArr = new byte[iG3];
                    ykVar.a(bArr, 0, iG3);
                }
                return new px(z, str, iG2, bArr2, i4, i3, bArr);
            }
            i5 += iO;
        }
    }

    private static int b(yk ykVar) {
        int iG = ykVar.g();
        int i = iG & 127;
        while ((iG & 128) == 128) {
            iG = ykVar.g();
            i = (i << 7) | (iG & 127);
        }
        return i;
    }

    private static final class a {
        public final int a;
        public int b;
        public int c;
        public long d;
        private final boolean e;
        private final yk f;
        private final yk g;
        private int h;
        private int i;

        public a(yk ykVar, yk ykVar2, boolean z) {
            this.g = ykVar;
            this.f = ykVar2;
            this.e = z;
            ykVar2.c(12);
            this.a = ykVar2.u();
            ykVar.c(12);
            this.i = ykVar.u();
            xu.b(ykVar.o() == 1, "first_chunk must be 1");
            this.b = -1;
        }

        public final boolean a() {
            int i = this.b + 1;
            this.b = i;
            if (i == this.a) {
                return false;
            }
            this.d = this.e ? this.f.w() : this.f.m();
            if (this.b == this.h) {
                this.c = this.g.u();
                this.g.d(4);
                int i2 = this.i - 1;
                this.i = i2;
                this.h = i2 > 0 ? this.g.u() - 1 : -1;
            }
            return true;
        }
    }

    private static final class f {
        private final int a;
        private final long b;
        private final int c;

        public f(int i, long j, int i2) {
            this.a = i;
            this.b = j;
            this.c = i2;
        }
    }

    private static final class c {
        public final px[] a;
        public le b;
        public int c;
        public int d = 0;

        public c(int i) {
            this.a = new px[i];
        }
    }

    static final class d implements b {
        private final int a;
        private final int b;
        private final yk c;

        public d(pm.b bVar) {
            yk ykVar = bVar.b;
            this.c = ykVar;
            ykVar.c(12);
            this.a = this.c.u();
            this.b = this.c.u();
        }

        @Override // com.yandex.mobile.ads.impl.pn.b
        public final int a() {
            return this.b;
        }

        @Override // com.yandex.mobile.ads.impl.pn.b
        public final int b() {
            int i = this.a;
            return i == 0 ? this.c.u() : i;
        }

        @Override // com.yandex.mobile.ads.impl.pn.b
        public final boolean c() {
            return this.a != 0;
        }
    }

    static final class e implements b {
        private final yk a;
        private final int b;
        private final int c;
        private int d;
        private int e;

        @Override // com.yandex.mobile.ads.impl.pn.b
        public final boolean c() {
            return false;
        }

        public e(pm.b bVar) {
            yk ykVar = bVar.b;
            this.a = ykVar;
            ykVar.c(12);
            this.c = this.a.u() & 255;
            this.b = this.a.u();
        }

        @Override // com.yandex.mobile.ads.impl.pn.b
        public final int a() {
            return this.b;
        }

        @Override // com.yandex.mobile.ads.impl.pn.b
        public final int b() {
            int i = this.c;
            if (i == 8) {
                return this.a.g();
            }
            if (i == 16) {
                return this.a.h();
            }
            int i2 = this.d;
            this.d = i2 + 1;
            if (i2 % 2 == 0) {
                int iG = this.a.g();
                this.e = iG;
                return (iG & PsExtractor.VIDEO_STREAM_MASK) >> 4;
            }
            return this.e & 15;
        }
    }
}
