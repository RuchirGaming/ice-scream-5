package com.google.android.gms.internal.ads;

import android.util.Log;
import android.util.Pair;
import androidx.core.internal.view.SupportMenu;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzsx {
    private static final byte[] zza = zzaht.zzr("OpusHead");

    /* JADX WARN: Code duplicated, block: B:379:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:458:0x08d5 A[PHI: r6
      0x08d5: PHI (r6v36 int) = (r6v35 int), (r6v35 int), (r6v68 int), (r6v35 int) binds: [B:433:0x082e, B:440:0x0848, B:457:0x08d4, B:439:0x0846] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:460:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:462:0x0901  */
    /* JADX WARN: Code duplicated, block: B:464:0x0907 A[LOOP:11: B:461:0x08ff->B:464:0x0907, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:469:0x0948 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:470:0x094a A[ADDED_TO_REGION, LOOP:12: B:470:0x094a->B:472:0x094e, LOOP_START, PHI: r17 r21 r25
      0x094a: PHI (r17v16 int) = (r17v9 int), (r17v17 int) binds: [B:469:0x0948, B:472:0x094e] A[DONT_GENERATE, DONT_INLINE]
      0x094a: PHI (r21v16 int) = (r21v13 int), (r21v20 int) binds: [B:469:0x0948, B:472:0x094e] A[DONT_GENERATE, DONT_INLINE]
      0x094a: PHI (r25v4 int) = (r25v1 int), (r25v5 int) binds: [B:469:0x0948, B:472:0x094e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:471:0x094c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:472:0x094e A[LOOP:12: B:470:0x094a->B:472:0x094e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:478:0x096c  */
    /* JADX WARN: Code duplicated, block: B:479:0x0970  */
    /* JADX WARN: Code duplicated, block: B:482:0x0979  */
    /* JADX WARN: Code duplicated, block: B:483:0x097b  */
    /* JADX WARN: Code duplicated, block: B:486:0x0980  */
    /* JADX WARN: Code duplicated, block: B:488:0x0987 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:489:0x0989  */
    /* JADX WARN: Code duplicated, block: B:493:0x0998 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:494:0x099a  */
    /* JADX WARN: Code duplicated, block: B:495:0x09a8  */
    /* JADX WARN: Code duplicated, block: B:496:0x09ab  */
    /* JADX WARN: Code duplicated, block: B:501:0x09d4 A[DONT_INVERT, LOOP:13: B:501:0x09d4->B:505:0x09de, LOOP_START, PHI: r17
      0x09d4: PHI (r17v13 int) = (r17v9 int), (r17v14 int) binds: [B:500:0x09d2, B:505:0x09de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:502:0x09d6  */
    /* JADX WARN: Code duplicated, block: B:505:0x09de A[LOOP:13: B:501:0x09d4->B:505:0x09de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:506:0x09e4 A[EDGE_INSN: B:506:0x09e4->B:507:0x09e5 BREAK  A[LOOP:13: B:501:0x09d4->B:505:0x09de]] */
    /* JADX WARN: Code duplicated, block: B:508:0x09e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:509:0x09e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:510:0x09eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:511:0x09ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:512:0x09ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:513:0x09f1  */
    /* JADX WARN: Code duplicated, block: B:514:0x09fa  */
    /* JADX WARN: Code duplicated, block: B:515:0x0a02  */
    /* JADX WARN: Code duplicated, block: B:516:0x0a0b  */
    /* JADX WARN: Code duplicated, block: B:517:0x0a15  */
    /* JADX WARN: Code duplicated, block: B:518:0x0a20  */
    /* JADX WARN: Code duplicated, block: B:519:0x0a2c  */
    /* JADX WARN: Code duplicated, block: B:522:0x0a3f  */
    /* JADX WARN: Code duplicated, block: B:523:0x0a42  */
    /* JADX WARN: Code duplicated, block: B:528:0x0aa3  */
    /* JADX WARN: Code duplicated, block: B:530:0x0abf  */
    /* JADX WARN: Code duplicated, block: B:557:0x0b80  */
    /* JADX WARN: Code duplicated, block: B:561:0x0b8b  */
    /* JADX WARN: Code duplicated, block: B:563:0x0b92  */
    /* JADX WARN: Code duplicated, block: B:565:0x0b96  */
    /* JADX WARN: Code duplicated, block: B:568:0x0b9e A[LOOP:5: B:566:0x0b9b->B:568:0x0b9e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:571:0x0bd3  */
    /* JADX WARN: Code duplicated, block: B:572:0x0bd4 A[PHI: r6
      0x0bd4: PHI (r6v53 int A[IMMUTABLE_TYPE]) = (r6v52 int), (r6v61 int) binds: [B:560:0x0b89, B:571:0x0bd3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:574:0x0bd9  */
    /* JADX WARN: Code duplicated, block: B:575:0x0bdb  */
    /* JADX WARN: Code duplicated, block: B:578:0x0be4  */
    /* JADX WARN: Code duplicated, block: B:581:0x0bf0  */
    /* JADX WARN: Code duplicated, block: B:583:0x0bfa  */
    /* JADX WARN: Code duplicated, block: B:586:0x0c21  */
    /* JADX WARN: Code duplicated, block: B:591:0x0c31  */
    /* JADX WARN: Code duplicated, block: B:592:0x0c33  */
    /* JADX WARN: Code duplicated, block: B:594:0x0c3a  */
    /* JADX WARN: Code duplicated, block: B:598:0x0c53  */
    /* JADX WARN: Code duplicated, block: B:599:0x0c55  */
    /* JADX WARN: Code duplicated, block: B:602:0x0c5a  */
    /* JADX WARN: Code duplicated, block: B:603:0x0c5d  */
    /* JADX WARN: Code duplicated, block: B:605:0x0c61  */
    /* JADX WARN: Code duplicated, block: B:606:0x0c64  */
    /* JADX WARN: Code duplicated, block: B:609:0x0c69  */
    /* JADX WARN: Code duplicated, block: B:611:0x0c6d  */
    /* JADX WARN: Code duplicated, block: B:612:0x0c70  */
    /* JADX WARN: Code duplicated, block: B:616:0x0c7f  */
    /* JADX WARN: Code duplicated, block: B:618:0x0c89  */
    /* JADX WARN: Code duplicated, block: B:619:0x0ca1  */
    /* JADX WARN: Code duplicated, block: B:622:0x0caf  */
    /* JADX WARN: Code duplicated, block: B:624:0x0ce0  */
    /* JADX WARN: Code duplicated, block: B:668:0x0991 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:670:0x0bd2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:671:0x0d3f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:680:0x0c4a A[EDGE_INSN: B:680:0x0c4a->B:596:0x0c4a BREAK  A[LOOP:6: B:579:0x0beb->B:595:0x0c3f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:683:0x0c2c A[ADDED_TO_REGION, EDGE_INSN: B:683:0x0c2c->B:589:0x0c2c BREAK  A[LOOP:7: B:584:0x0c1b->B:588:0x0c26], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:688:0x0ce6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:690:0x09c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:691:0x092e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:695:0x0924 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:696:0x091c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:698:0x0959 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:699:0x09e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:700:0x09dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0120 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x0122 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0124  */
    /* JADX WARN: Code duplicated, block: B:75:0x0127  */
    /* JADX WARN: Code duplicated, block: B:77:0x012b  */
    /* JADX WARN: Code duplicated, block: B:79:0x012e  */
    /* JADX WARN: Code duplicated, block: B:85:0x013a  */
    public static List<zztp> zza(zzso zzsoVar, zzqg zzqgVar, long j, zzor zzorVar, boolean z, boolean z2, zzfei<zztm, zztm> zzfeiVar) throws zzkr {
        int i;
        long jZzG;
        long j2;
        long jZzt;
        int i2;
        int i3;
        ArrayList arrayList;
        zzso zzsoVar2;
        long[] jArr;
        long[] jArr2;
        zztm zztmVar;
        Pair pairCreate;
        String str;
        zzor zzorVarZza;
        List<byte[]> listZzj;
        int i4;
        int i5;
        int i6;
        int i7;
        String str2;
        List<byte[]> list;
        String str3;
        String str4;
        zzfgz zzfgzVarZzj;
        long j3;
        ArrayList arrayList2;
        zzss zzsvVar;
        boolean z3;
        int iZzB;
        int iZzB2;
        int iZzB3;
        int iZzb;
        long[] jArrCopyOf;
        int[] iArrCopyOf;
        long[] jArrCopyOf2;
        int[] iArrCopyOf2;
        int i8;
        zztm zztmVar2;
        int i9;
        int iZzB4;
        int iZzv;
        int i10;
        int iZzB5;
        int i11;
        int i12;
        long j4;
        long j5;
        int i13;
        int iZzB6;
        int iZzv2;
        int i14;
        boolean z4;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        long[] jArr3;
        int[] iArr;
        long[] jArr4;
        long j6;
        int i20;
        int[] iArr2;
        String str5;
        long j7;
        boolean zZza;
        int i21;
        int iZzc;
        int i22;
        int i23;
        int i24;
        long jZzG2;
        long[] jArr5;
        int i25;
        long j8;
        long[] jArr6;
        int length;
        boolean z5;
        int[] iArr3;
        int[] iArr4;
        long[] jArr7;
        long[] jArr8;
        int i26;
        int i27;
        int i28;
        boolean z6;
        long[] jArr9;
        long[] jArr10;
        int[] iArr5;
        int[] iArr6;
        boolean z7;
        boolean z8;
        long[] jArr11;
        int[] iArr7;
        int[] iArr8;
        long[] jArr12;
        int i29;
        int i30;
        int i31;
        long j9;
        zztp zztpVar;
        long j10;
        int i32;
        int i33;
        int[] iArr9;
        int[] iArr10;
        long j11;
        int[] iArr11;
        int i34;
        int i35;
        int i36;
        boolean z9;
        long[] jArr13;
        long j12;
        int i37;
        int length2;
        zztp zztpVar2;
        ArrayList arrayList3 = new ArrayList();
        int i38 = 0;
        while (i38 < zzsoVar.zzc.size()) {
            zzso zzsoVar3 = zzsoVar.zzc.get(i38);
            if (zzsoVar3.zzd != 1953653099) {
                arrayList2 = arrayList3;
                i3 = i38;
            } else {
                zzsp zzspVarZzc = zzsoVar.zzc(Atom.TYPE_mvhd);
                if (zzspVarZzc == null) {
                    throw null;
                }
                zzso zzsoVarZzd = zzsoVar3.zzd(Atom.TYPE_mdia);
                if (zzsoVarZzd == null) {
                    throw null;
                }
                zzsp zzspVarZzc2 = zzsoVarZzd.zzc(Atom.TYPE_hdlr);
                if (zzspVarZzc2 == null) {
                    throw null;
                }
                int iZze = zze(zzspVarZzc2.zza);
                if (iZze == 1936684398) {
                    i = 1;
                } else if (iZze == 1986618469) {
                    i = 2;
                } else if (iZze == 1952807028 || iZze == 1935832172 || iZze == 1937072756 || iZze == 1668047728) {
                    i = 3;
                } else {
                    i = iZze == 1835365473 ? 5 : -1;
                }
                if (i == -1) {
                    zzsoVar2 = zzsoVar3;
                    arrayList = arrayList3;
                    i3 = i38;
                    zztmVar = null;
                } else {
                    zzsp zzspVarZzc3 = zzsoVar3.zzc(Atom.TYPE_tkhd);
                    if (zzspVarZzc3 == null) {
                        throw null;
                    }
                    zzahd zzahdVar = zzspVarZzc3.zza;
                    zzahdVar.zzh(8);
                    int iZze2 = zzsq.zze(zzahdVar.zzv());
                    zzahdVar.zzk(iZze2 != 0 ? 16 : 8);
                    int iZzv3 = zzahdVar.zzv();
                    zzahdVar.zzk(4);
                    int iZzg = zzahdVar.zzg();
                    int i39 = iZze2 != 0 ? 8 : 4;
                    int i40 = 0;
                    while (true) {
                        jZzG = C.TIME_UNSET;
                        if (i40 >= i39) {
                            j2 = 0;
                            zzahdVar.zzk(i39);
                        } else {
                            if (zzahdVar.zzi()[iZzg + i40] != -1) {
                                jZzt = iZze2 == 0 ? zzahdVar.zzt() : zzahdVar.zzD();
                                j2 = 0;
                                if (jZzt != 0) {
                                    break;
                                }
                                break;
                            }
                            i40++;
                        }
                        jZzt = -9223372036854775807L;
                        break;
                    }
                    zzahdVar.zzk(16);
                    int iZzv4 = zzahdVar.zzv();
                    int iZzv5 = zzahdVar.zzv();
                    zzahdVar.zzk(4);
                    int iZzv6 = zzahdVar.zzv();
                    int iZzv7 = zzahdVar.zzv();
                    int i41 = 65536;
                    int i42 = i;
                    if (iZzv4 != 0) {
                        if (iZzv4 == 0) {
                            if (iZzv5 == -65536) {
                                if (iZzv6 == 65536) {
                                    i41 = iZzv6;
                                } else if (iZzv7 == 0) {
                                    i2 = 270;
                                }
                                iZzv5 = SupportMenu.CATEGORY_MASK;
                            } else {
                                i41 = iZzv6;
                            }
                            iZzv4 = 0;
                        } else {
                            i41 = iZzv6;
                        }
                        if (iZzv4 != -65536 && iZzv5 == 0 && i41 == 0 && iZzv7 == -65536) {
                            i2 = 180;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        if (iZzv5 == 65536) {
                            if (iZzv6 != -65536) {
                                iZzv5 = 65536;
                            } else if (iZzv7 == 0) {
                                i2 = 90;
                            } else {
                                iZzv5 = 65536;
                                iZzv6 = SupportMenu.CATEGORY_MASK;
                            }
                        }
                        iZzv4 = 0;
                        if (iZzv4 == 0) {
                            if (iZzv5 == -65536) {
                                if (iZzv6 == 65536) {
                                    i41 = iZzv6;
                                } else if (iZzv7 == 0) {
                                    i2 = 270;
                                }
                                iZzv5 = SupportMenu.CATEGORY_MASK;
                            } else {
                                i41 = iZzv6;
                            }
                            iZzv4 = 0;
                        } else {
                            i41 = iZzv6;
                        }
                        if (iZzv4 != -65536) {
                            i2 = 0;
                        } else {
                            i2 = 0;
                        }
                    }
                    zzsw zzswVar = new zzsw(iZzv3, jZzt, i2);
                    long j13 = j == C.TIME_UNSET ? zzswVar.zzb : j;
                    zzahd zzahdVar2 = zzspVarZzc.zza;
                    zzahdVar2.zzh(8);
                    zzahdVar2.zzk(zzsq.zze(zzahdVar2.zzv()) == 0 ? 8 : 16);
                    long jZzt2 = zzahdVar2.zzt();
                    if (j13 != C.TIME_UNSET) {
                        jZzG = zzaht.zzG(j13, 1000000L, jZzt2);
                    }
                    zzso zzsoVarZzd2 = zzsoVarZzd.zzd(Atom.TYPE_minf);
                    if (zzsoVarZzd2 == null) {
                        throw null;
                    }
                    zzso zzsoVarZzd3 = zzsoVarZzd2.zzd(Atom.TYPE_stbl);
                    if (zzsoVarZzd3 == null) {
                        throw null;
                    }
                    zzsp zzspVarZzc4 = zzsoVarZzd.zzc(Atom.TYPE_mdhd);
                    if (zzspVarZzc4 == null) {
                        throw null;
                    }
                    zzahd zzahdVar3 = zzspVarZzc4.zza;
                    zzahdVar3.zzh(8);
                    int iZze3 = zzsq.zze(zzahdVar3.zzv());
                    zzahdVar3.zzk(iZze3 == 0 ? 8 : 16);
                    long jZzt3 = zzahdVar3.zzt();
                    zzahdVar3.zzk(iZze3 == 0 ? 4 : 8);
                    int iZzo = zzahdVar3.zzo();
                    StringBuilder sb = new StringBuilder(3);
                    sb.append((char) (((iZzo >> 10) & 31) + 96));
                    sb.append((char) (((iZzo >> 5) & 31) + 96));
                    sb.append((char) ((iZzo & 31) + 96));
                    Pair pairCreate2 = Pair.create(Long.valueOf(jZzt3), sb.toString());
                    zzsp zzspVarZzc5 = zzsoVarZzd3.zzc(Atom.TYPE_stsd);
                    if (zzspVarZzc5 == null) {
                        throw null;
                    }
                    zzahd zzahdVar4 = zzspVarZzc5.zza;
                    int i43 = zzswVar.zza;
                    int i44 = zzswVar.zzc;
                    String str6 = (String) pairCreate2.second;
                    zzahdVar4.zzh(12);
                    int iZzv8 = zzahdVar4.zzv();
                    zzst zzstVar = new zzst(iZzv8);
                    i3 = i38;
                    int i45 = 0;
                    while (i45 < iZzv8) {
                        ArrayList arrayList4 = arrayList3;
                        int iZzg2 = zzahdVar4.zzg();
                        int iZzv9 = zzahdVar4.zzv();
                        zzafs.zze(iZzv9 > 0, "childAtomSize should be positive");
                        int iZzv10 = zzahdVar4.zzv();
                        if (iZzv10 == 1635148593 || iZzv10 == 1635148595 || iZzv10 == 1701733238 || iZzv10 == 1831958048 || iZzv10 == 1836070006 || iZzv10 == 1752589105 || iZzv10 == 1751479857 || iZzv10 == 1932670515 || iZzv10 == 1987063864 || iZzv10 == 1987063865 || iZzv10 == 1635135537 || iZzv10 == 1685479798 || iZzv10 == 1685479729 || iZzv10 == 1685481573 || iZzv10 == 1685481521) {
                            iZzv8 = iZzv8;
                            str = str6;
                            int i46 = i44;
                            int i47 = i43;
                            pairCreate2 = pairCreate2;
                            zzsoVar3 = zzsoVar3;
                            zzswVar = zzswVar;
                            i42 = i42;
                            zzahdVar4 = zzahdVar4;
                            zzahdVar4.zzh(iZzg2 + 16);
                            zzahdVar4.zzk(16);
                            int iZzo2 = zzahdVar4.zzo();
                            int iZzo3 = zzahdVar4.zzo();
                            zzahdVar4.zzk(50);
                            int iZzg3 = zzahdVar4.zzg();
                            if (iZzv10 == 1701733238) {
                                Pair<Integer, zztn> pairZzh = zzh(zzahdVar4, iZzg2, iZzv9);
                                if (pairZzh != null) {
                                    int iIntValue = ((Integer) pairZzh.first).intValue();
                                    zzorVarZza = zzorVar == null ? null : zzorVar.zza(((zztn) pairZzh.second).zzb);
                                    zzstVar.zza[i45] = (zztn) pairZzh.second;
                                    iZzv10 = iIntValue;
                                } else {
                                    zzorVarZza = zzorVar;
                                    iZzv10 = Atom.TYPE_encv;
                                }
                                zzahdVar4.zzh(iZzg3);
                            } else {
                                zzorVarZza = zzorVar;
                            }
                            String str7 = iZzv10 == 1831958048 ? MimeTypes.VIDEO_MPEG : null;
                            zzor zzorVar2 = zzorVarZza;
                            i45 = i45;
                            List<byte[]> list2 = null;
                            String str8 = null;
                            byte[] bArrCopyOfRange = null;
                            boolean z10 = false;
                            int i48 = -1;
                            float fZzB = 1.0f;
                            while (true) {
                                if (iZzg3 - iZzg2 >= iZzv9) {
                                    listZzj = list2;
                                    break;
                                }
                                zzahdVar4.zzh(iZzg3);
                                int iZzg4 = zzahdVar4.zzg();
                                int iZzv11 = zzahdVar4.zzv();
                                if (iZzv11 == 0) {
                                    listZzj = list2;
                                    if (zzahdVar4.zzg() - iZzg2 == iZzv9) {
                                        break;
                                    }
                                    i6 = 0;
                                } else {
                                    listZzj = list2;
                                    i6 = iZzv11;
                                }
                                zzafs.zze(i6 > 0, "childAtomSize should be positive");
                                int iZzv12 = zzahdVar4.zzv();
                                if (iZzv12 == 1635148611) {
                                    zzafs.zzd(str7 == null);
                                    zzahdVar4.zzh(iZzg4 + 8);
                                    zzahv zzahvVarZza = zzahv.zza(zzahdVar4);
                                    list = zzahvVarZza.zza;
                                    zzstVar.zzc = zzahvVarZza.zzb;
                                    if (!z10) {
                                        fZzB = zzahvVarZza.zze;
                                    }
                                    str8 = zzahvVarZza.zzf;
                                    str3 = MimeTypes.VIDEO_H264;
                                } else {
                                    if (iZzv12 == 1752589123) {
                                        zzafs.zzd(str7 == null);
                                        zzahdVar4.zzh(iZzg4 + 8);
                                        zzaie zzaieVarZza = zzaie.zza(zzahdVar4);
                                        list = zzaieVarZza.zza;
                                        zzstVar.zzc = zzaieVarZza.zzb;
                                        str8 = zzaieVarZza.zzc;
                                        str3 = MimeTypes.VIDEO_H265;
                                    } else if (iZzv12 == 1685480259 || iZzv12 == 1685485123) {
                                        i7 = iZzv10;
                                        zzahy zzahyVarZza = zzahy.zza(zzahdVar4);
                                        if (zzahyVarZza != null) {
                                            str8 = zzahyVarZza.zza;
                                            str7 = MimeTypes.VIDEO_DOLBY_VISION;
                                        }
                                    } else {
                                        if (iZzv12 == 1987076931) {
                                            zzafs.zzd(str7 == null);
                                            str2 = iZzv10 == 1987063864 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                                        } else if (iZzv12 == 1635135811) {
                                            zzafs.zzd(str7 == null);
                                            str2 = MimeTypes.VIDEO_AV1;
                                        } else if (iZzv12 == 1681012275) {
                                            zzafs.zzd(str7 == null);
                                            str2 = MimeTypes.VIDEO_H263;
                                        } else if (iZzv12 == 1702061171) {
                                            zzafs.zzd(str7 == null);
                                            Pair<String, byte[]> pairZzg = zzg(zzahdVar4, iZzg4);
                                            String str9 = (String) pairZzg.first;
                                            byte[] bArr = (byte[]) pairZzg.second;
                                            listZzj = bArr != null ? zzfgz.zzj(bArr) : listZzj;
                                            i7 = iZzv10;
                                            str7 = str9;
                                        } else if (iZzv12 == 1885434736) {
                                            zzahdVar4.zzh(iZzg4 + 8);
                                            fZzB = zzahdVar4.zzB() / zzahdVar4.zzB();
                                            i7 = iZzv10;
                                            z10 = true;
                                        } else if (iZzv12 == 1937126244) {
                                            int i49 = iZzg4 + 8;
                                            while (true) {
                                                if (i49 - iZzg4 >= i6) {
                                                    i7 = iZzv10;
                                                    bArrCopyOfRange = null;
                                                    break;
                                                }
                                                zzahdVar4.zzh(i49);
                                                int iZzv13 = zzahdVar4.zzv();
                                                i7 = iZzv10;
                                                if (zzahdVar4.zzv() == 1886547818) {
                                                    bArrCopyOfRange = Arrays.copyOfRange(zzahdVar4.zzi(), i49, iZzv13 + i49);
                                                    break;
                                                }
                                                i49 += iZzv13;
                                                iZzv10 = i7;
                                            }
                                        } else {
                                            i7 = iZzv10;
                                            if (iZzv12 == 1936995172) {
                                                int iZzn = zzahdVar4.zzn();
                                                zzahdVar4.zzk(3);
                                                if (iZzn == 0) {
                                                    int iZzn2 = zzahdVar4.zzn();
                                                    if (iZzn2 == 0) {
                                                        i48 = 0;
                                                    } else if (iZzn2 == 1) {
                                                        i48 = 1;
                                                    } else if (iZzn2 == 2) {
                                                        i48 = 2;
                                                    } else if (iZzn2 == 3) {
                                                        i48 = 3;
                                                    }
                                                }
                                            }
                                        }
                                        str7 = str2;
                                        i7 = iZzv10;
                                    }
                                    iZzg3 += i6;
                                    iZzv9 = iZzv9;
                                    list2 = listZzj;
                                    iZzg2 = iZzg2;
                                    iZzv10 = i7;
                                }
                                str7 = str3;
                                i7 = iZzv10;
                                listZzj = list;
                                iZzg3 += i6;
                                iZzv9 = iZzv9;
                                list2 = listZzj;
                                iZzg2 = iZzg2;
                                iZzv10 = i7;
                            }
                            iZzg2 = iZzg2;
                            if (str7 != null) {
                                zzjp zzjpVar = new zzjp();
                                i4 = i47;
                                zzjpVar.zzb(i4);
                                zzjpVar.zzj(str7);
                                zzjpVar.zzh(str8);
                                zzjpVar.zzo(iZzo2);
                                zzjpVar.zzp(iZzo3);
                                zzjpVar.zzs(fZzB);
                                i5 = i46;
                                zzjpVar.zzr(i5);
                                zzjpVar.zzt(bArrCopyOfRange);
                                zzjpVar.zzu(i48);
                                zzjpVar.zzl(listZzj);
                                zzjpVar.zzm(zzorVar2);
                                zzstVar.zzb = zzjpVar.zzD();
                            } else {
                                i4 = i47;
                                i5 = i46;
                            }
                        } else if (iZzv10 == 1836069985 || iZzv10 == 1701733217 || iZzv10 == 1633889587 || iZzv10 == 1700998451 || iZzv10 == 1633889588 || iZzv10 == 1685353315 || iZzv10 == 1685353317 || iZzv10 == 1685353320 || iZzv10 == 1685353324 || iZzv10 == 1935764850 || iZzv10 == 1935767394 || iZzv10 == 1819304813 || iZzv10 == 1936684916 || iZzv10 == 1953984371 || iZzv10 == 778924082 || iZzv10 == 778924083 || iZzv10 == 1634492771 || iZzv10 == 1634492791 || iZzv10 == 1970037111 || iZzv10 == 1332770163 || iZzv10 == 1716281667) {
                            str = str6;
                            zzf(zzahdVar4, iZzv10, iZzg2, iZzv9, i43, str, z2, zzorVar, zzstVar, i45);
                            i4 = i43;
                            i5 = i44;
                        } else if (iZzv10 == 1414810956 || iZzv10 == 1954034535 || iZzv10 == 2004251764 || iZzv10 == 1937010800 || iZzv10 == 1664495672) {
                            zzahdVar4.zzh(iZzg2 + 16);
                            if (iZzv10 == 1414810956) {
                                str4 = MimeTypes.APPLICATION_TTML;
                            } else {
                                if (iZzv10 == 1954034535) {
                                    int i50 = iZzv9 - 16;
                                    byte[] bArr2 = new byte[i50];
                                    zzahdVar4.zzm(bArr2, 0, i50);
                                    zzfgzVarZzj = zzfgz.zzj(bArr2);
                                    str4 = MimeTypes.APPLICATION_TX3G;
                                    j3 = Long.MAX_VALUE;
                                } else if (iZzv10 == 2004251764) {
                                    str4 = MimeTypes.APPLICATION_MP4VTT;
                                } else if (iZzv10 == 1937010800) {
                                    str4 = MimeTypes.APPLICATION_TTML;
                                    zzfgzVarZzj = null;
                                    j3 = j2;
                                } else {
                                    zzstVar.zzd = 1;
                                    str4 = MimeTypes.APPLICATION_MP4CEA608;
                                }
                                zzjp zzjpVar2 = new zzjp();
                                zzjpVar2.zzb(i43);
                                zzjpVar2.zzj(str4);
                                zzjpVar2.zzd(str6);
                                zzjpVar2.zzn(j3);
                                zzjpVar2.zzl(zzfgzVarZzj);
                                zzstVar.zzb = zzjpVar2.zzD();
                                str = str6;
                                i5 = i44;
                                i4 = i43;
                            }
                            zzfgzVarZzj = null;
                            j3 = Long.MAX_VALUE;
                            zzjp zzjpVar3 = new zzjp();
                            zzjpVar3.zzb(i43);
                            zzjpVar3.zzj(str4);
                            zzjpVar3.zzd(str6);
                            zzjpVar3.zzn(j3);
                            zzjpVar3.zzl(zzfgzVarZzj);
                            zzstVar.zzb = zzjpVar3.zzD();
                            str = str6;
                            i5 = i44;
                            i4 = i43;
                        } else {
                            if (iZzv10 == 1835365492) {
                                zzahdVar4.zzh(iZzg2 + 16);
                                zzahdVar4.zzG((char) 0);
                                String strZzG = zzahdVar4.zzG((char) 0);
                                if (strZzG != null) {
                                    zzjp zzjpVar4 = new zzjp();
                                    zzjpVar4.zzb(i43);
                                    zzjpVar4.zzj(strZzG);
                                    zzstVar.zzb = zzjpVar4.zzD();
                                }
                            } else if (iZzv10 == 1667329389) {
                                zzjp zzjpVar5 = new zzjp();
                                zzjpVar5.zzb(i43);
                                zzjpVar5.zzj(MimeTypes.APPLICATION_CAMERA_MOTION);
                                zzstVar.zzb = zzjpVar5.zzD();
                            }
                            iZzv9 = iZzv9;
                            iZzv8 = iZzv8;
                            str = str6;
                            i5 = i44;
                            i4 = i43;
                            pairCreate2 = pairCreate2;
                            zzsoVar3 = zzsoVar3;
                            iZzg2 = iZzg2;
                            zzswVar = zzswVar;
                            i45 = i45;
                            i42 = i42;
                            zzahdVar4 = zzahdVar4;
                        }
                        zzahdVar4.zzh(iZzg2 + iZzv9);
                        i45++;
                        zzorVar = zzorVar;
                        i43 = i4;
                        i44 = i5;
                        zzahdVar4 = zzahdVar4;
                        i42 = i42;
                        zzswVar = zzswVar;
                        arrayList3 = arrayList4;
                        iZzv8 = iZzv8;
                        str6 = str;
                        pairCreate2 = pairCreate2;
                        zzsoVar3 = zzsoVar3;
                        j2 = 0;
                    }
                    Pair pair = pairCreate2;
                    arrayList = arrayList3;
                    zzsw zzswVar2 = zzswVar;
                    int i51 = i42;
                    zzsoVar2 = zzsoVar3;
                    zzso zzsoVarZzd4 = zzsoVar2.zzd(Atom.TYPE_edts);
                    if (zzsoVarZzd4 == null) {
                        jArr = null;
                        jArr2 = null;
                    } else {
                        zzsp zzspVarZzc6 = zzsoVarZzd4.zzc(Atom.TYPE_elst);
                        if (zzspVarZzc6 == null) {
                            pairCreate = null;
                        } else {
                            zzahd zzahdVar5 = zzspVarZzc6.zza;
                            zzahdVar5.zzh(8);
                            int iZze4 = zzsq.zze(zzahdVar5.zzv());
                            int iZzB7 = zzahdVar5.zzB();
                            long[] jArr14 = new long[iZzB7];
                            long[] jArr15 = new long[iZzB7];
                            for (int i52 = 0; i52 < iZzB7; i52++) {
                                jArr14[i52] = iZze4 == 1 ? zzahdVar5.zzD() : zzahdVar5.zzt();
                                jArr15[i52] = iZze4 == 1 ? zzahdVar5.zzx() : zzahdVar5.zzv();
                                if (zzahdVar5.zzq() != 1) {
                                    throw new IllegalArgumentException("Unsupported media rate.");
                                }
                                zzahdVar5.zzk(2);
                            }
                            pairCreate = Pair.create(jArr14, jArr15);
                        }
                        if (pairCreate != null) {
                            jArr2 = (long[]) pairCreate.first;
                            jArr = (long[]) pairCreate.second;
                        } else {
                            jArr = null;
                            jArr2 = null;
                        }
                    }
                    zztmVar = zzstVar.zzb == null ? null : new zztm(zzswVar2.zza, i51, ((Long) pair.first).longValue(), jZzt2, jZzG, zzstVar.zzb, zzstVar.zzd, zzstVar.zza, zzstVar.zzc, jArr2, jArr);
                }
                zztm zztmVarApply = zzfeiVar.apply(zztmVar);
                if (zztmVarApply != null) {
                    zzso zzsoVarZzd5 = zzsoVar2.zzd(Atom.TYPE_mdia);
                    if (zzsoVarZzd5 == null) {
                        throw null;
                    }
                    zzso zzsoVarZzd6 = zzsoVarZzd5.zzd(Atom.TYPE_minf);
                    if (zzsoVarZzd6 == null) {
                        throw null;
                    }
                    zzso zzsoVarZzd7 = zzsoVarZzd6.zzd(Atom.TYPE_stbl);
                    if (zzsoVarZzd7 == null) {
                        throw null;
                    }
                    zzsp zzspVarZzc7 = zzsoVarZzd7.zzc(Atom.TYPE_stsz);
                    if (zzspVarZzc7 != null) {
                        zzsvVar = new zzsu(zzspVarZzc7, zztmVarApply.zzf);
                    } else {
                        zzsp zzspVarZzc8 = zzsoVarZzd7.zzc(Atom.TYPE_stz2);
                        if (zzspVarZzc8 == null) {
                            throw new zzkr("Track has no sample table size information");
                        }
                        zzsvVar = new zzsv(zzspVarZzc8);
                    }
                    int iZza = zzsvVar.zza();
                    if (iZza == 0) {
                        zztpVar2 = new zztp(zztmVarApply, new long[0], new int[0], 0, new long[0], new int[0], 0L);
                    } else {
                        zzsp zzspVarZzc9 = zzsoVarZzd7.zzc(Atom.TYPE_stco);
                        if (zzspVarZzc9 == null) {
                            zzspVarZzc9 = zzsoVarZzd7.zzc(Atom.TYPE_co64);
                            if (zzspVarZzc9 == null) {
                                throw null;
                            }
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        zzahd zzahdVar6 = zzspVarZzc9.zza;
                        zzsp zzspVarZzc10 = zzsoVarZzd7.zzc(Atom.TYPE_stsc);
                        if (zzspVarZzc10 == null) {
                            throw null;
                        }
                        zzahd zzahdVar7 = zzspVarZzc10.zza;
                        zzsp zzspVarZzc11 = zzsoVarZzd7.zzc(Atom.TYPE_stts);
                        if (zzspVarZzc11 == null) {
                            throw null;
                        }
                        zzahd zzahdVar8 = zzspVarZzc11.zza;
                        zzsp zzspVarZzc12 = zzsoVarZzd7.zzc(Atom.TYPE_stss);
                        zzahd zzahdVar9 = zzspVarZzc12 != null ? zzspVarZzc12.zza : null;
                        zzsp zzspVarZzc13 = zzsoVarZzd7.zzc(Atom.TYPE_ctts);
                        zzahd zzahdVar10 = zzspVarZzc13 != null ? zzspVarZzc13.zza : null;
                        zzsr zzsrVar = new zzsr(zzahdVar7, zzahdVar6, z3);
                        zzahdVar8.zzh(12);
                        int iZzB8 = zzahdVar8.zzB() - 1;
                        int iZzB9 = zzahdVar8.zzB();
                        int iZzB10 = zzahdVar8.zzB();
                        if (zzahdVar10 != null) {
                            zzahdVar10.zzh(12);
                            iZzB = zzahdVar10.zzB();
                        } else {
                            iZzB = 0;
                        }
                        if (zzahdVar9 != null) {
                            zzahdVar9.zzh(12);
                            iZzB2 = zzahdVar9.zzB();
                            if (iZzB2 > 0) {
                                iZzB3 = zzahdVar9.zzB() - 1;
                            } else {
                                zzahdVar9 = null;
                            }
                            iZzb = zzsvVar.zzb();
                            String str10 = zztmVarApply.zzf.zzl;
                            if (iZzb != -1 || ((!MimeTypes.AUDIO_RAW.equals(str10) && !MimeTypes.AUDIO_MLAW.equals(str10) && !MimeTypes.AUDIO_ALAW.equals(str10)) || iZzB8 != 0)) {
                                jArrCopyOf = new long[iZza];
                                iArrCopyOf = new int[iZza];
                                jArrCopyOf2 = new long[iZza];
                                int i53 = iZzB2;
                                iArrCopyOf2 = new int[iZza];
                                i8 = i53;
                                zztmVar2 = zztmVarApply;
                                i9 = iZzB8;
                                iZzB4 = iZzB9;
                                iZzv = iZzB10;
                                i10 = iZzB;
                                iZzB5 = iZzB3;
                                i11 = 0;
                                i12 = 0;
                                j4 = 0;
                                j5 = 0;
                                i13 = 0;
                                iZzB6 = 0;
                                iZzv2 = 0;
                                while (true) {
                                    if (i12 < iZza) {
                                        i14 = i13;
                                        break;
                                    }
                                    i14 = i13;
                                    j7 = j5;
                                    zZza = true;
                                    while (true) {
                                        if (i14 != 0) {
                                            i21 = i14;
                                            break;
                                        }
                                        zZza = zzsrVar.zza();
                                        if (zZza) {
                                            i21 = 0;
                                            break;
                                        }
                                        zzahd zzahdVar11 = zzahdVar8;
                                        long j14 = zzsrVar.zzd;
                                        i14 = zzsrVar.zzc;
                                        j7 = j14;
                                        zzahdVar8 = zzahdVar11;
                                        zzahdVar9 = zzahdVar9;
                                        iZza = iZza;
                                    }
                                    if (!zZza) {
                                        Log.w("AtomParsers", "Unexpected end of chunk data");
                                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i12);
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i12);
                                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i12);
                                        iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i12);
                                        iZza = i12;
                                        break;
                                    }
                                    if (zzahdVar10 != null) {
                                        while (iZzB6 == 0) {
                                            if (i10 > 0) {
                                                iZzB6 = 0;
                                                break;
                                            }
                                            iZzB6 = zzahdVar10.zzB();
                                            iZzv2 = zzahdVar10.zzv();
                                            i10--;
                                        }
                                        iZzB6--;
                                    }
                                    int i54 = iZzv2;
                                    jArrCopyOf[i12] = j7;
                                    iZzc = zzsvVar.zzc();
                                    iArrCopyOf[i12] = iZzc;
                                    if (iZzc > i11) {
                                        i22 = iZzc;
                                    } else {
                                        i22 = i11;
                                    }
                                    jArrCopyOf2[i12] = ((long) i54) + j4;
                                    if (zzahdVar9 == 0) {
                                        i23 = 1;
                                    } else {
                                        i23 = 0;
                                    }
                                    iArrCopyOf2[i12] = i23;
                                    if (i12 == iZzB5) {
                                        iArrCopyOf2[i12] = 1;
                                        i8--;
                                        if (i8 > 0) {
                                            if (zzahdVar9 != 0) {
                                                throw null;
                                            }
                                            iZzB5 = zzahdVar9.zzB() - 1;
                                        }
                                    }
                                    j4 += (long) iZzv;
                                    i24 = iZzB4 - 1;
                                    if (i24 == 0) {
                                        iZzB4 = i24;
                                    } else if (i9 > 0) {
                                        i9--;
                                        iZzB4 = zzahdVar8.zzB();
                                        iZzv = zzahdVar8.zzv();
                                    } else {
                                        iZzB4 = 0;
                                    }
                                    long j15 = j7 + ((long) iArrCopyOf[i12]);
                                    i13 = i21 - 1;
                                    i12++;
                                    iZzv2 = i54;
                                    zzahdVar8 = zzahdVar8;
                                    iZza = iZza;
                                    jArrCopyOf = jArrCopyOf;
                                    i11 = i22;
                                    zzahdVar9 = zzahdVar9;
                                    j5 = j15;
                                }
                                long j16 = ((long) iZzv2) + j4;
                                if (zzahdVar10 != null) {
                                    z4 = true;
                                    break;
                                }
                                while (true) {
                                    if (i10 > 0) {
                                        z4 = true;
                                        break;
                                    }
                                    if (zzahdVar10.zzB() != 0) {
                                        z4 = false;
                                        break;
                                    }
                                    zzahdVar10.zzv();
                                    i10--;
                                }
                                if (i8 == 0) {
                                    i15 = iZzB6;
                                    i16 = i8;
                                    i17 = i9;
                                    i18 = iZzB4;
                                    i19 = i14;
                                } else if (iZzB4 == 0) {
                                    i15 = iZzB6;
                                    i17 = i9;
                                    i18 = iZzB4;
                                    i19 = i14;
                                    i16 = 0;
                                } else if (i14 == 0) {
                                    i15 = iZzB6;
                                    i17 = i9;
                                    i19 = i14;
                                    i16 = 0;
                                    i18 = 0;
                                } else if (i9 == 0) {
                                    i15 = iZzB6;
                                    i17 = i9;
                                    i16 = 0;
                                    i18 = 0;
                                    i19 = 0;
                                } else if (iZzB6 == 0) {
                                    if (z4) {
                                        zztmVar2 = zztmVar2;
                                    } else {
                                        i16 = 0;
                                        i18 = 0;
                                        z4 = false;
                                        i19 = 0;
                                        i17 = 0;
                                        i15 = 0;
                                    }
                                    jArr3 = jArrCopyOf;
                                    iArr = iArrCopyOf;
                                    jArr4 = jArrCopyOf2;
                                    j6 = j16;
                                    i20 = i11;
                                    iArr2 = iArrCopyOf2;
                                } else {
                                    i15 = iZzB6;
                                    i16 = 0;
                                    i18 = 0;
                                    i19 = 0;
                                    i17 = 0;
                                }
                                int i55 = zztmVar2.zza;
                                if (true != z4) {
                                    str5 = ", ctts invalid";
                                } else {
                                    str5 = "";
                                }
                                StringBuilder sb2 = new StringBuilder(str5.length() + 262);
                                sb2.append("Inconsistent stbl box for track ");
                                sb2.append(i55);
                                sb2.append(": remainingSynchronizationSamples ");
                                sb2.append(i16);
                                sb2.append(", remainingSamplesAtTimestampDelta ");
                                sb2.append(i18);
                                sb2.append(", remainingSamplesInChunk ");
                                sb2.append(i19);
                                sb2.append(", remainingTimestampDeltaChanges ");
                                sb2.append(i17);
                                sb2.append(", remainingSamplesAtTimestampOffset ");
                                sb2.append(i15);
                                sb2.append(str5);
                                Log.w("AtomParsers", sb2.toString());
                                jArr3 = jArrCopyOf;
                                iArr = iArrCopyOf;
                                jArr4 = jArrCopyOf2;
                                j6 = j16;
                                i20 = i11;
                                iArr2 = iArrCopyOf2;
                            } else if (iZzB == 0 && iZzB2 == 0) {
                                int i56 = zzsrVar.zza;
                                long[] jArr16 = new long[i56];
                                int[] iArr12 = new int[i56];
                                while (zzsrVar.zza()) {
                                    int i57 = zzsrVar.zzb;
                                    jArr16[i57] = zzsrVar.zzd;
                                    iArr12[i57] = zzsrVar.zzc;
                                }
                                long j17 = iZzB10;
                                int i58 = 8192 / iZzb;
                                int iZzx = 0;
                                for (int i59 = 0; i59 < i56; i59++) {
                                    iZzx += zzaht.zzx(iArr12[i59], i58);
                                }
                                long[] jArr17 = new long[iZzx];
                                iArr = new int[iZzx];
                                jArr4 = new long[iZzx];
                                iArr2 = new int[iZzx];
                                int i60 = 0;
                                int i61 = 0;
                                int iMax = 0;
                                int i62 = 0;
                                while (i60 < i56) {
                                    int i63 = iArr12[i60];
                                    long j18 = jArr16[i60];
                                    int i64 = i56;
                                    int i65 = i63;
                                    while (i65 > 0) {
                                        int iMin = Math.min(i58, i65);
                                        jArr17[i62] = j18;
                                        long[] jArr18 = jArr16;
                                        int i66 = iZzb * iMin;
                                        iArr[i62] = i66;
                                        iMax = Math.max(iMax, i66);
                                        jArr4[i62] = ((long) i61) * j17;
                                        iArr2[i62] = 1;
                                        j18 += (long) iArr[i62];
                                        i61 += iMin;
                                        i65 -= iMin;
                                        i62++;
                                        iZzb = iZzb;
                                        i58 = i58;
                                        jArr16 = jArr18;
                                    }
                                    i60++;
                                    i56 = i64;
                                    jArr16 = jArr16;
                                }
                                long j19 = j17 * ((long) i61);
                                zztmVar2 = zztmVarApply;
                                j6 = j19;
                                jArr3 = jArr17;
                                i20 = iMax;
                            } else {
                                iZzB8 = 0;
                                jArrCopyOf = new long[iZza];
                                iArrCopyOf = new int[iZza];
                                jArrCopyOf2 = new long[iZza];
                                int i510 = iZzB2;
                                iArrCopyOf2 = new int[iZza];
                                i8 = i510;
                                zztmVar2 = zztmVarApply;
                                i9 = iZzB8;
                                iZzB4 = iZzB9;
                                iZzv = iZzB10;
                                i10 = iZzB;
                                iZzB5 = iZzB3;
                                i11 = 0;
                                i12 = 0;
                                j4 = 0;
                                j5 = 0;
                                i13 = 0;
                                iZzB6 = 0;
                                iZzv2 = 0;
                                while (true) {
                                    if (i12 < iZza) {
                                        i14 = i13;
                                        break;
                                    }
                                    i14 = i13;
                                    j7 = j5;
                                    zZza = true;
                                    while (true) {
                                        if (i14 != 0) {
                                            i21 = i14;
                                            break;
                                        }
                                        zZza = zzsrVar.zza();
                                        if (zZza) {
                                            i21 = 0;
                                            break;
                                        }
                                        zzahd zzahdVar12 = zzahdVar8;
                                        long j110 = zzsrVar.zzd;
                                        i14 = zzsrVar.zzc;
                                        j7 = j110;
                                        zzahdVar8 = zzahdVar12;
                                        zzahdVar9 = zzahdVar9;
                                        iZza = iZza;
                                    }
                                    if (!zZza) {
                                        Log.w("AtomParsers", "Unexpected end of chunk data");
                                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i12);
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i12);
                                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i12);
                                        iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i12);
                                        iZza = i12;
                                        break;
                                    }
                                    if (zzahdVar10 != null) {
                                        while (iZzB6 == 0) {
                                            if (i10 > 0) {
                                                iZzB6 = 0;
                                                break;
                                            }
                                            iZzB6 = zzahdVar10.zzB();
                                            iZzv2 = zzahdVar10.zzv();
                                            i10--;
                                        }
                                        iZzB6--;
                                    }
                                    int i511 = iZzv2;
                                    jArrCopyOf[i12] = j7;
                                    iZzc = zzsvVar.zzc();
                                    iArrCopyOf[i12] = iZzc;
                                    if (iZzc > i11) {
                                        i22 = iZzc;
                                    } else {
                                        i22 = i11;
                                    }
                                    jArrCopyOf2[i12] = ((long) i511) + j4;
                                    if (zzahdVar9 == 0) {
                                        i23 = 1;
                                    } else {
                                        i23 = 0;
                                    }
                                    iArrCopyOf2[i12] = i23;
                                    if (i12 == iZzB5) {
                                        iArrCopyOf2[i12] = 1;
                                        i8--;
                                        if (i8 > 0) {
                                            if (zzahdVar9 != 0) {
                                                throw null;
                                            }
                                            iZzB5 = zzahdVar9.zzB() - 1;
                                        }
                                    }
                                    j4 += (long) iZzv;
                                    i24 = iZzB4 - 1;
                                    if (i24 == 0) {
                                        iZzB4 = i24;
                                    } else if (i9 > 0) {
                                        i9--;
                                        iZzB4 = zzahdVar8.zzB();
                                        iZzv = zzahdVar8.zzv();
                                    } else {
                                        iZzB4 = 0;
                                    }
                                    long j111 = j7 + ((long) iArrCopyOf[i12]);
                                    i13 = i21 - 1;
                                    i12++;
                                    iZzv2 = i511;
                                    zzahdVar8 = zzahdVar8;
                                    iZza = iZza;
                                    jArrCopyOf = jArrCopyOf;
                                    i11 = i22;
                                    zzahdVar9 = zzahdVar9;
                                    j5 = j111;
                                }
                                long j112 = ((long) iZzv2) + j4;
                                if (zzahdVar10 != null) {
                                    z4 = true;
                                    break;
                                }
                                while (true) {
                                    if (i10 > 0) {
                                        z4 = true;
                                        break;
                                    }
                                    if (zzahdVar10.zzB() != 0) {
                                        z4 = false;
                                        break;
                                    }
                                    zzahdVar10.zzv();
                                    i10--;
                                }
                                if (i8 == 0) {
                                    i15 = iZzB6;
                                    i16 = i8;
                                    i17 = i9;
                                    i18 = iZzB4;
                                    i19 = i14;
                                } else if (iZzB4 == 0) {
                                    i15 = iZzB6;
                                    i17 = i9;
                                    i18 = iZzB4;
                                    i19 = i14;
                                    i16 = 0;
                                } else if (i14 == 0) {
                                    i15 = iZzB6;
                                    i17 = i9;
                                    i19 = i14;
                                    i16 = 0;
                                    i18 = 0;
                                } else if (i9 == 0) {
                                    i15 = iZzB6;
                                    i17 = i9;
                                    i16 = 0;
                                    i18 = 0;
                                    i19 = 0;
                                } else if (iZzB6 == 0) {
                                    if (z4) {
                                        i16 = 0;
                                        i18 = 0;
                                        z4 = false;
                                        i19 = 0;
                                        i17 = 0;
                                        i15 = 0;
                                    } else {
                                        zztmVar2 = zztmVar2;
                                    }
                                    jArr3 = jArrCopyOf;
                                    iArr = iArrCopyOf;
                                    jArr4 = jArrCopyOf2;
                                    j6 = j112;
                                    i20 = i11;
                                    iArr2 = iArrCopyOf2;
                                } else {
                                    i15 = iZzB6;
                                    i16 = 0;
                                    i18 = 0;
                                    i19 = 0;
                                    i17 = 0;
                                }
                                int i512 = zztmVar2.zza;
                                if (true != z4) {
                                    str5 = ", ctts invalid";
                                } else {
                                    str5 = "";
                                }
                                StringBuilder sb3 = new StringBuilder(str5.length() + 262);
                                sb3.append("Inconsistent stbl box for track ");
                                sb3.append(i512);
                                sb3.append(": remainingSynchronizationSamples ");
                                sb3.append(i16);
                                sb3.append(", remainingSamplesAtTimestampDelta ");
                                sb3.append(i18);
                                sb3.append(", remainingSamplesInChunk ");
                                sb3.append(i19);
                                sb3.append(", remainingTimestampDeltaChanges ");
                                sb3.append(i17);
                                sb3.append(", remainingSamplesAtTimestampOffset ");
                                sb3.append(i15);
                                sb3.append(str5);
                                Log.w("AtomParsers", sb3.toString());
                                jArr3 = jArrCopyOf;
                                iArr = iArrCopyOf;
                                jArr4 = jArrCopyOf2;
                                j6 = j112;
                                i20 = i11;
                                iArr2 = iArrCopyOf2;
                            }
                            jZzG2 = zzaht.zzG(j6, 1000000L, zztmVar2.zzc);
                            jArr5 = zztmVar2.zzh;
                            if (jArr5 == null) {
                                zzaht.zzH(jArr4, 1000000L, zztmVar2.zzc);
                                zztpVar = new zztp(zztmVar2, jArr3, iArr, i20, jArr4, iArr2, jZzG2);
                            } else {
                                if (jArr5.length == 1 || zztmVar2.zzb != 1 || (length2 = jArr4.length) < 2) {
                                    i25 = iZza;
                                    j8 = 0;
                                } else {
                                    long[] jArr19 = zztmVar2.zzi;
                                    if (jArr19 == null) {
                                        throw null;
                                    }
                                    long j20 = jArr19[0];
                                    int i67 = iZza;
                                    long jZzG3 = j20 + zzaht.zzG(jArr5[0], zztmVar2.zzc, zztmVar2.zzd);
                                    int i68 = length2 - 1;
                                    int iZzy = zzaht.zzy(4, 0, i68);
                                    int iZzy2 = zzaht.zzy(length2 - 4, 0, i68);
                                    if (jArr4[0] > j20 || j20 >= jArr4[iZzy] || jArr4[iZzy2] >= jZzG3 || jZzG3 > j6) {
                                        i25 = i67;
                                        j8 = 0;
                                        jArr6 = zztmVar2.zzh;
                                        length = jArr6.length;
                                        if (length != 1) {
                                            if (zztmVar2.zzb == 1) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            iArr3 = new int[length];
                                            iArr4 = new int[length];
                                            jArr7 = zztmVar2.zzi;
                                            if (jArr7 != null) {
                                                throw null;
                                            }
                                            jArr8 = jArr7;
                                            i26 = 0;
                                            i27 = 0;
                                            i28 = 0;
                                            z6 = false;
                                            while (true) {
                                                jArr9 = zztmVar2.zzh;
                                                if (i26 < jArr9.length) {
                                                    break;
                                                }
                                                long[] jArr20 = jArr3;
                                                j11 = jArr8[i26];
                                                if (j11 != -1) {
                                                    iArr11 = iArr2;
                                                    long jZzG4 = zzaht.zzG(jArr9[i26], zztmVar2.zzc, zztmVar2.zzd);
                                                    i34 = 1;
                                                    iArr3[i26] = zzaht.zzE(jArr4, j11, true, true);
                                                    iArr4[i26] = zzaht.zzF(jArr4, j11 + jZzG4, z5, false);
                                                    while (true) {
                                                        i35 = iArr3[i26];
                                                        i36 = iArr4[i26];
                                                        if (i35 >= i36 || (iArr11[i35] & i34) != 0) {
                                                            break;
                                                        }
                                                        iArr3[i26] = i35 + 1;
                                                        i34 = 1;
                                                    }
                                                    i27 += i36 - i35;
                                                    if (i28 != i35) {
                                                        z9 = true;
                                                    } else {
                                                        z9 = false;
                                                    }
                                                    z6 |= z9;
                                                    i28 = i36;
                                                } else {
                                                    iArr11 = iArr2;
                                                }
                                                i26++;
                                                jArr3 = jArr20;
                                                iArr = iArr;
                                                iArr2 = iArr11;
                                            }
                                            jArr10 = jArr3;
                                            iArr5 = iArr2;
                                            iArr6 = iArr;
                                            if (i27 != i25) {
                                                z7 = true;
                                            } else {
                                                z7 = false;
                                            }
                                            z8 = z6 | z7;
                                            if (z8) {
                                                jArr11 = new long[i27];
                                            } else {
                                                jArr11 = jArr10;
                                            }
                                            if (z8) {
                                                iArr7 = new int[i27];
                                            } else {
                                                iArr7 = iArr6;
                                            }
                                            if (true == z8) {
                                                i20 = 0;
                                            }
                                            if (z8) {
                                                iArr8 = new int[i27];
                                            } else {
                                                iArr8 = iArr5;
                                            }
                                            jArr12 = new long[i27];
                                            i29 = i20;
                                            i30 = 0;
                                            i31 = 0;
                                            j9 = 0;
                                            while (i30 < zztmVar2.zzh.length) {
                                                j10 = zztmVar2.zzi[i30];
                                                i32 = iArr3[i30];
                                                i33 = iArr4[i30];
                                                if (z8) {
                                                    int i69 = i33 - i32;
                                                    System.arraycopy(jArr10, i32, jArr11, i31, i69);
                                                    iArr9 = iArr6;
                                                    System.arraycopy(iArr9, i32, iArr7, i31, i69);
                                                    iArr10 = iArr5;
                                                    System.arraycopy(iArr10, i32, iArr8, i31, i69);
                                                } else {
                                                    iArr9 = iArr6;
                                                    iArr10 = iArr5;
                                                }
                                                int i70 = i29;
                                                while (i32 < i33) {
                                                    int i71 = i30;
                                                    int i72 = i33;
                                                    long[] jArr21 = jArr4;
                                                    int[] iArr13 = iArr10;
                                                    long j21 = j9;
                                                    jArr12[i31] = zzaht.zzG(j9, 1000000L, zztmVar2.zzd) + zzaht.zzG(Math.max(0L, jArr4[i32] - j10), 1000000L, zztmVar2.zzc);
                                                    if (!z8 && iArr7[i31] > i70) {
                                                        i70 = iArr9[i32];
                                                    }
                                                    i31++;
                                                    i32++;
                                                    i30 = i71;
                                                    i33 = i72;
                                                    j9 = j21;
                                                    jArr4 = jArr21;
                                                    iArr10 = iArr13;
                                                }
                                                int i73 = i30;
                                                long[] jArr22 = jArr4;
                                                int[] iArr14 = iArr10;
                                                long j22 = j9 + zztmVar2.zzh[i73];
                                                int i74 = i73 + 1;
                                                i29 = i70;
                                                iArr6 = iArr9;
                                                j9 = j22;
                                                i30 = i74;
                                                jArr4 = jArr22;
                                                iArr5 = iArr14;
                                                iArr3 = iArr3;
                                                iArr4 = iArr4;
                                            }
                                            zztpVar = new zztp(zztmVar2, jArr11, iArr7, i29, jArr12, iArr8, zzaht.zzG(j9, 1000000L, zztmVar2.zzd));
                                        } else if (jArr6[0] == j8) {
                                            jArr13 = zztmVar2.zzi;
                                            if (jArr13 != null) {
                                                throw null;
                                            }
                                            j12 = jArr13[0];
                                            for (i37 = 0; i37 < jArr4.length; i37++) {
                                                jArr4[i37] = zzaht.zzG(jArr4[i37] - j12, 1000000L, zztmVar2.zzc);
                                            }
                                            zztpVar = new zztp(zztmVar2, jArr3, iArr, i20, jArr4, iArr2, zzaht.zzG(j6 - j12, 1000000L, zztmVar2.zzc));
                                        } else {
                                            length = 1;
                                            if (zztmVar2.zzb == 1) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            iArr3 = new int[length];
                                            iArr4 = new int[length];
                                            jArr7 = zztmVar2.zzi;
                                            if (jArr7 != null) {
                                                throw null;
                                            }
                                            jArr8 = jArr7;
                                            i26 = 0;
                                            i27 = 0;
                                            i28 = 0;
                                            z6 = false;
                                            while (true) {
                                                jArr9 = zztmVar2.zzh;
                                                if (i26 < jArr9.length) {
                                                    break;
                                                    break;
                                                }
                                                long[] jArr23 = jArr3;
                                                j11 = jArr8[i26];
                                                if (j11 != -1) {
                                                    iArr11 = iArr2;
                                                    long jZzG5 = zzaht.zzG(jArr9[i26], zztmVar2.zzc, zztmVar2.zzd);
                                                    i34 = 1;
                                                    iArr3[i26] = zzaht.zzE(jArr4, j11, true, true);
                                                    iArr4[i26] = zzaht.zzF(jArr4, j11 + jZzG5, z5, false);
                                                    while (true) {
                                                        i35 = iArr3[i26];
                                                        i36 = iArr4[i26];
                                                        if (i35 >= i36) {
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                        iArr3[i26] = i35 + 1;
                                                        i34 = 1;
                                                    }
                                                    i27 += i36 - i35;
                                                    if (i28 != i35) {
                                                        z9 = true;
                                                    } else {
                                                        z9 = false;
                                                    }
                                                    z6 |= z9;
                                                    i28 = i36;
                                                } else {
                                                    iArr11 = iArr2;
                                                }
                                                i26++;
                                                jArr3 = jArr23;
                                                iArr = iArr;
                                                iArr2 = iArr11;
                                            }
                                            jArr10 = jArr3;
                                            iArr5 = iArr2;
                                            iArr6 = iArr;
                                            if (i27 != i25) {
                                                z7 = true;
                                            } else {
                                                z7 = false;
                                            }
                                            z8 = z6 | z7;
                                            if (z8) {
                                                jArr11 = new long[i27];
                                            } else {
                                                jArr11 = jArr10;
                                            }
                                            if (z8) {
                                                iArr7 = new int[i27];
                                            } else {
                                                iArr7 = iArr6;
                                            }
                                            if (true == z8) {
                                                i20 = 0;
                                            }
                                            if (z8) {
                                                iArr8 = new int[i27];
                                            } else {
                                                iArr8 = iArr5;
                                            }
                                            jArr12 = new long[i27];
                                            i29 = i20;
                                            i30 = 0;
                                            i31 = 0;
                                            j9 = 0;
                                            while (i30 < zztmVar2.zzh.length) {
                                                j10 = zztmVar2.zzi[i30];
                                                i32 = iArr3[i30];
                                                i33 = iArr4[i30];
                                                if (z8) {
                                                    int i610 = i33 - i32;
                                                    System.arraycopy(jArr10, i32, jArr11, i31, i610);
                                                    iArr9 = iArr6;
                                                    System.arraycopy(iArr9, i32, iArr7, i31, i610);
                                                    iArr10 = iArr5;
                                                    System.arraycopy(iArr10, i32, iArr8, i31, i610);
                                                } else {
                                                    iArr9 = iArr6;
                                                    iArr10 = iArr5;
                                                }
                                                int i75 = i29;
                                                while (i32 < i33) {
                                                    int i76 = i30;
                                                    int i77 = i33;
                                                    long[] jArr24 = jArr4;
                                                    int[] iArr15 = iArr10;
                                                    long j23 = j9;
                                                    jArr12[i31] = zzaht.zzG(j9, 1000000L, zztmVar2.zzd) + zzaht.zzG(Math.max(0L, jArr4[i32] - j10), 1000000L, zztmVar2.zzc);
                                                    if (!z8) {
                                                    }
                                                    i31++;
                                                    i32++;
                                                    i30 = i76;
                                                    i33 = i77;
                                                    j9 = j23;
                                                    jArr4 = jArr24;
                                                    iArr10 = iArr15;
                                                }
                                                int i78 = i30;
                                                long[] jArr25 = jArr4;
                                                int[] iArr16 = iArr10;
                                                long j24 = j9 + zztmVar2.zzh[i78];
                                                int i79 = i78 + 1;
                                                i29 = i75;
                                                iArr6 = iArr9;
                                                j9 = j24;
                                                i30 = i79;
                                                jArr4 = jArr25;
                                                iArr5 = iArr16;
                                                iArr3 = iArr3;
                                                iArr4 = iArr4;
                                            }
                                            zztpVar = new zztp(zztmVar2, jArr11, iArr7, i29, jArr12, iArr8, zzaht.zzG(j9, 1000000L, zztmVar2.zzd));
                                        }
                                    } else {
                                        i25 = i67;
                                        long jZzG6 = zzaht.zzG(j20 - jArr4[0], zztmVar2.zzf.zzz, zztmVar2.zzc);
                                        long jZzG7 = zzaht.zzG(j6 - jZzG3, zztmVar2.zzf.zzz, zztmVar2.zzc);
                                        j8 = 0;
                                        if ((jZzG6 != 0 || jZzG7 != 0) && jZzG6 <= 2147483647L && jZzG7 <= 2147483647L) {
                                            zzqgVar.zza = (int) jZzG6;
                                            zzqgVar.zzb = (int) jZzG7;
                                            zzaht.zzH(jArr4, 1000000L, zztmVar2.zzc);
                                            zztpVar = new zztp(zztmVar2, jArr3, iArr, i20, jArr4, iArr2, zzaht.zzG(zztmVar2.zzh[0], 1000000L, zztmVar2.zzd));
                                        }
                                    }
                                }
                                jArr6 = zztmVar2.zzh;
                                length = jArr6.length;
                                if (length != 1) {
                                    if (zztmVar2.zzb == 1) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    iArr3 = new int[length];
                                    iArr4 = new int[length];
                                    jArr7 = zztmVar2.zzi;
                                    if (jArr7 != null) {
                                        throw null;
                                    }
                                    jArr8 = jArr7;
                                    i26 = 0;
                                    i27 = 0;
                                    i28 = 0;
                                    z6 = false;
                                    while (true) {
                                        jArr9 = zztmVar2.zzh;
                                        if (i26 < jArr9.length) {
                                            break;
                                            break;
                                        }
                                        long[] jArr26 = jArr3;
                                        j11 = jArr8[i26];
                                        if (j11 != -1) {
                                            iArr11 = iArr2;
                                            long jZzG8 = zzaht.zzG(jArr9[i26], zztmVar2.zzc, zztmVar2.zzd);
                                            i34 = 1;
                                            iArr3[i26] = zzaht.zzE(jArr4, j11, true, true);
                                            iArr4[i26] = zzaht.zzF(jArr4, j11 + jZzG8, z5, false);
                                            while (true) {
                                                i35 = iArr3[i26];
                                                i36 = iArr4[i26];
                                                if (i35 >= i36) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr3[i26] = i35 + 1;
                                                i34 = 1;
                                            }
                                            i27 += i36 - i35;
                                            if (i28 != i35) {
                                                z9 = true;
                                            } else {
                                                z9 = false;
                                            }
                                            z6 |= z9;
                                            i28 = i36;
                                        } else {
                                            iArr11 = iArr2;
                                        }
                                        i26++;
                                        jArr3 = jArr26;
                                        iArr = iArr;
                                        iArr2 = iArr11;
                                    }
                                    jArr10 = jArr3;
                                    iArr5 = iArr2;
                                    iArr6 = iArr;
                                    if (i27 != i25) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    z8 = z6 | z7;
                                    if (z8) {
                                        jArr11 = new long[i27];
                                    } else {
                                        jArr11 = jArr10;
                                    }
                                    if (z8) {
                                        iArr7 = new int[i27];
                                    } else {
                                        iArr7 = iArr6;
                                    }
                                    if (true == z8) {
                                        i20 = 0;
                                    }
                                    if (z8) {
                                        iArr8 = new int[i27];
                                    } else {
                                        iArr8 = iArr5;
                                    }
                                    jArr12 = new long[i27];
                                    i29 = i20;
                                    i30 = 0;
                                    i31 = 0;
                                    j9 = 0;
                                    while (i30 < zztmVar2.zzh.length) {
                                        j10 = zztmVar2.zzi[i30];
                                        i32 = iArr3[i30];
                                        i33 = iArr4[i30];
                                        if (z8) {
                                            int i611 = i33 - i32;
                                            System.arraycopy(jArr10, i32, jArr11, i31, i611);
                                            iArr9 = iArr6;
                                            System.arraycopy(iArr9, i32, iArr7, i31, i611);
                                            iArr10 = iArr5;
                                            System.arraycopy(iArr10, i32, iArr8, i31, i611);
                                        } else {
                                            iArr9 = iArr6;
                                            iArr10 = iArr5;
                                        }
                                        int i710 = i29;
                                        while (i32 < i33) {
                                            int i711 = i30;
                                            int i712 = i33;
                                            long[] jArr27 = jArr4;
                                            int[] iArr17 = iArr10;
                                            long j25 = j9;
                                            jArr12[i31] = zzaht.zzG(j9, 1000000L, zztmVar2.zzd) + zzaht.zzG(Math.max(0L, jArr4[i32] - j10), 1000000L, zztmVar2.zzc);
                                            if (!z8) {
                                            }
                                            i31++;
                                            i32++;
                                            i30 = i711;
                                            i33 = i712;
                                            j9 = j25;
                                            jArr4 = jArr27;
                                            iArr10 = iArr17;
                                        }
                                        int i713 = i30;
                                        long[] jArr28 = jArr4;
                                        int[] iArr18 = iArr10;
                                        long j26 = j9 + zztmVar2.zzh[i713];
                                        int i714 = i713 + 1;
                                        i29 = i710;
                                        iArr6 = iArr9;
                                        j9 = j26;
                                        i30 = i714;
                                        jArr4 = jArr28;
                                        iArr5 = iArr18;
                                        iArr3 = iArr3;
                                        iArr4 = iArr4;
                                    }
                                    zztpVar = new zztp(zztmVar2, jArr11, iArr7, i29, jArr12, iArr8, zzaht.zzG(j9, 1000000L, zztmVar2.zzd));
                                } else if (jArr6[0] == j8) {
                                    jArr13 = zztmVar2.zzi;
                                    if (jArr13 != null) {
                                        throw null;
                                    }
                                    j12 = jArr13[0];
                                    while (i37 < jArr4.length) {
                                        jArr4[i37] = zzaht.zzG(jArr4[i37] - j12, 1000000L, zztmVar2.zzc);
                                    }
                                    zztpVar = new zztp(zztmVar2, jArr3, iArr, i20, jArr4, iArr2, zzaht.zzG(j6 - j12, 1000000L, zztmVar2.zzc));
                                } else {
                                    length = 1;
                                    if (zztmVar2.zzb == 1) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    iArr3 = new int[length];
                                    iArr4 = new int[length];
                                    jArr7 = zztmVar2.zzi;
                                    if (jArr7 != null) {
                                        throw null;
                                    }
                                    jArr8 = jArr7;
                                    i26 = 0;
                                    i27 = 0;
                                    i28 = 0;
                                    z6 = false;
                                    while (true) {
                                        jArr9 = zztmVar2.zzh;
                                        if (i26 < jArr9.length) {
                                            break;
                                            break;
                                        }
                                        long[] jArr29 = jArr3;
                                        j11 = jArr8[i26];
                                        if (j11 != -1) {
                                            iArr11 = iArr2;
                                            long jZzG9 = zzaht.zzG(jArr9[i26], zztmVar2.zzc, zztmVar2.zzd);
                                            i34 = 1;
                                            iArr3[i26] = zzaht.zzE(jArr4, j11, true, true);
                                            iArr4[i26] = zzaht.zzF(jArr4, j11 + jZzG9, z5, false);
                                            while (true) {
                                                i35 = iArr3[i26];
                                                i36 = iArr4[i26];
                                                if (i35 >= i36) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr3[i26] = i35 + 1;
                                                i34 = 1;
                                            }
                                            i27 += i36 - i35;
                                            if (i28 != i35) {
                                                z9 = true;
                                            } else {
                                                z9 = false;
                                            }
                                            z6 |= z9;
                                            i28 = i36;
                                        } else {
                                            iArr11 = iArr2;
                                        }
                                        i26++;
                                        jArr3 = jArr29;
                                        iArr = iArr;
                                        iArr2 = iArr11;
                                    }
                                    jArr10 = jArr3;
                                    iArr5 = iArr2;
                                    iArr6 = iArr;
                                    if (i27 != i25) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    z8 = z6 | z7;
                                    if (z8) {
                                        jArr11 = new long[i27];
                                    } else {
                                        jArr11 = jArr10;
                                    }
                                    if (z8) {
                                        iArr7 = new int[i27];
                                    } else {
                                        iArr7 = iArr6;
                                    }
                                    if (true == z8) {
                                        i20 = 0;
                                    }
                                    if (z8) {
                                        iArr8 = new int[i27];
                                    } else {
                                        iArr8 = iArr5;
                                    }
                                    jArr12 = new long[i27];
                                    i29 = i20;
                                    i30 = 0;
                                    i31 = 0;
                                    j9 = 0;
                                    while (i30 < zztmVar2.zzh.length) {
                                        j10 = zztmVar2.zzi[i30];
                                        i32 = iArr3[i30];
                                        i33 = iArr4[i30];
                                        if (z8) {
                                            int i612 = i33 - i32;
                                            System.arraycopy(jArr10, i32, jArr11, i31, i612);
                                            iArr9 = iArr6;
                                            System.arraycopy(iArr9, i32, iArr7, i31, i612);
                                            iArr10 = iArr5;
                                            System.arraycopy(iArr10, i32, iArr8, i31, i612);
                                        } else {
                                            iArr9 = iArr6;
                                            iArr10 = iArr5;
                                        }
                                        int i715 = i29;
                                        while (i32 < i33) {
                                            int i716 = i30;
                                            int i717 = i33;
                                            long[] jArr210 = jArr4;
                                            int[] iArr19 = iArr10;
                                            long j27 = j9;
                                            jArr12[i31] = zzaht.zzG(j9, 1000000L, zztmVar2.zzd) + zzaht.zzG(Math.max(0L, jArr4[i32] - j10), 1000000L, zztmVar2.zzc);
                                            if (!z8) {
                                            }
                                            i31++;
                                            i32++;
                                            i30 = i716;
                                            i33 = i717;
                                            j9 = j27;
                                            jArr4 = jArr210;
                                            iArr10 = iArr19;
                                        }
                                        int i718 = i30;
                                        long[] jArr211 = jArr4;
                                        int[] iArr110 = iArr10;
                                        long j28 = j9 + zztmVar2.zzh[i718];
                                        int i719 = i718 + 1;
                                        i29 = i715;
                                        iArr6 = iArr9;
                                        j9 = j28;
                                        i30 = i719;
                                        jArr4 = jArr211;
                                        iArr5 = iArr110;
                                        iArr3 = iArr3;
                                        iArr4 = iArr4;
                                    }
                                    zztpVar = new zztp(zztmVar2, jArr11, iArr7, i29, jArr12, iArr8, zzaht.zzG(j9, 1000000L, zztmVar2.zzd));
                                }
                            }
                            zztpVar2 = zztpVar;
                        } else {
                            iZzB2 = 0;
                        }
                        iZzB3 = -1;
                        iZzb = zzsvVar.zzb();
                        String str11 = zztmVarApply.zzf.zzl;
                        if (iZzb != -1) {
                            jArrCopyOf = new long[iZza];
                            iArrCopyOf = new int[iZza];
                            jArrCopyOf2 = new long[iZza];
                            int i513 = iZzB2;
                            iArrCopyOf2 = new int[iZza];
                            i8 = i513;
                            zztmVar2 = zztmVarApply;
                            i9 = iZzB8;
                            iZzB4 = iZzB9;
                            iZzv = iZzB10;
                            i10 = iZzB;
                            iZzB5 = iZzB3;
                            i11 = 0;
                            i12 = 0;
                            j4 = 0;
                            j5 = 0;
                            i13 = 0;
                            iZzB6 = 0;
                            iZzv2 = 0;
                            while (true) {
                                if (i12 < iZza) {
                                    i14 = i13;
                                    break;
                                }
                                i14 = i13;
                                j7 = j5;
                                zZza = true;
                                while (true) {
                                    if (i14 != 0) {
                                        i21 = i14;
                                        break;
                                    }
                                    zZza = zzsrVar.zza();
                                    if (zZza) {
                                        i21 = 0;
                                        break;
                                    }
                                    zzahd zzahdVar13 = zzahdVar8;
                                    long j113 = zzsrVar.zzd;
                                    i14 = zzsrVar.zzc;
                                    j7 = j113;
                                    zzahdVar8 = zzahdVar13;
                                    zzahdVar9 = zzahdVar9;
                                    iZza = iZza;
                                }
                                if (!zZza) {
                                    Log.w("AtomParsers", "Unexpected end of chunk data");
                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i12);
                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i12);
                                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i12);
                                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i12);
                                    iZza = i12;
                                    break;
                                }
                                if (zzahdVar10 != null) {
                                    while (iZzB6 == 0) {
                                        if (i10 > 0) {
                                            iZzB6 = 0;
                                            break;
                                        }
                                        iZzB6 = zzahdVar10.zzB();
                                        iZzv2 = zzahdVar10.zzv();
                                        i10--;
                                    }
                                    iZzB6--;
                                }
                                int i514 = iZzv2;
                                jArrCopyOf[i12] = j7;
                                iZzc = zzsvVar.zzc();
                                iArrCopyOf[i12] = iZzc;
                                if (iZzc > i11) {
                                    i22 = iZzc;
                                } else {
                                    i22 = i11;
                                }
                                jArrCopyOf2[i12] = ((long) i514) + j4;
                                if (zzahdVar9 == 0) {
                                    i23 = 1;
                                } else {
                                    i23 = 0;
                                }
                                iArrCopyOf2[i12] = i23;
                                if (i12 == iZzB5) {
                                    iArrCopyOf2[i12] = 1;
                                    i8--;
                                    if (i8 > 0) {
                                        if (zzahdVar9 != 0) {
                                            throw null;
                                        }
                                        iZzB5 = zzahdVar9.zzB() - 1;
                                    }
                                }
                                j4 += (long) iZzv;
                                i24 = iZzB4 - 1;
                                if (i24 == 0) {
                                    iZzB4 = i24;
                                } else if (i9 > 0) {
                                    i9--;
                                    iZzB4 = zzahdVar8.zzB();
                                    iZzv = zzahdVar8.zzv();
                                } else {
                                    iZzB4 = 0;
                                }
                                long j114 = j7 + ((long) iArrCopyOf[i12]);
                                i13 = i21 - 1;
                                i12++;
                                iZzv2 = i514;
                                zzahdVar8 = zzahdVar8;
                                iZza = iZza;
                                jArrCopyOf = jArrCopyOf;
                                i11 = i22;
                                zzahdVar9 = zzahdVar9;
                                j5 = j114;
                            }
                            long j115 = ((long) iZzv2) + j4;
                            if (zzahdVar10 != null) {
                                z4 = true;
                                break;
                            }
                            while (true) {
                                if (i10 > 0) {
                                    z4 = true;
                                    break;
                                }
                                if (zzahdVar10.zzB() != 0) {
                                    z4 = false;
                                    break;
                                }
                                zzahdVar10.zzv();
                                i10--;
                            }
                            if (i8 == 0) {
                                i15 = iZzB6;
                                i16 = i8;
                                i17 = i9;
                                i18 = iZzB4;
                                i19 = i14;
                            } else if (iZzB4 == 0) {
                                i15 = iZzB6;
                                i17 = i9;
                                i18 = iZzB4;
                                i19 = i14;
                                i16 = 0;
                            } else if (i14 == 0) {
                                i15 = iZzB6;
                                i17 = i9;
                                i19 = i14;
                                i16 = 0;
                                i18 = 0;
                            } else if (i9 == 0) {
                                i15 = iZzB6;
                                i17 = i9;
                                i16 = 0;
                                i18 = 0;
                                i19 = 0;
                            } else if (iZzB6 == 0) {
                                if (z4) {
                                    i16 = 0;
                                    i18 = 0;
                                    z4 = false;
                                    i19 = 0;
                                    i17 = 0;
                                    i15 = 0;
                                } else {
                                    zztmVar2 = zztmVar2;
                                }
                                jArr3 = jArrCopyOf;
                                iArr = iArrCopyOf;
                                jArr4 = jArrCopyOf2;
                                j6 = j115;
                                i20 = i11;
                                iArr2 = iArrCopyOf2;
                            } else {
                                i15 = iZzB6;
                                i16 = 0;
                                i18 = 0;
                                i19 = 0;
                                i17 = 0;
                            }
                            int i515 = zztmVar2.zza;
                            if (true != z4) {
                                str5 = ", ctts invalid";
                            } else {
                                str5 = "";
                            }
                            StringBuilder sb4 = new StringBuilder(str5.length() + 262);
                            sb4.append("Inconsistent stbl box for track ");
                            sb4.append(i515);
                            sb4.append(": remainingSynchronizationSamples ");
                            sb4.append(i16);
                            sb4.append(", remainingSamplesAtTimestampDelta ");
                            sb4.append(i18);
                            sb4.append(", remainingSamplesInChunk ");
                            sb4.append(i19);
                            sb4.append(", remainingTimestampDeltaChanges ");
                            sb4.append(i17);
                            sb4.append(", remainingSamplesAtTimestampOffset ");
                            sb4.append(i15);
                            sb4.append(str5);
                            Log.w("AtomParsers", sb4.toString());
                            jArr3 = jArrCopyOf;
                            iArr = iArrCopyOf;
                            jArr4 = jArrCopyOf2;
                            j6 = j115;
                            i20 = i11;
                            iArr2 = iArrCopyOf2;
                        } else {
                            jArrCopyOf = new long[iZza];
                            iArrCopyOf = new int[iZza];
                            jArrCopyOf2 = new long[iZza];
                            int i516 = iZzB2;
                            iArrCopyOf2 = new int[iZza];
                            i8 = i516;
                            zztmVar2 = zztmVarApply;
                            i9 = iZzB8;
                            iZzB4 = iZzB9;
                            iZzv = iZzB10;
                            i10 = iZzB;
                            iZzB5 = iZzB3;
                            i11 = 0;
                            i12 = 0;
                            j4 = 0;
                            j5 = 0;
                            i13 = 0;
                            iZzB6 = 0;
                            iZzv2 = 0;
                            while (true) {
                                if (i12 < iZza) {
                                    i14 = i13;
                                    break;
                                }
                                i14 = i13;
                                j7 = j5;
                                zZza = true;
                                while (true) {
                                    if (i14 != 0) {
                                        i21 = i14;
                                        break;
                                    }
                                    zZza = zzsrVar.zza();
                                    if (zZza) {
                                        i21 = 0;
                                        break;
                                    }
                                    zzahd zzahdVar14 = zzahdVar8;
                                    long j116 = zzsrVar.zzd;
                                    i14 = zzsrVar.zzc;
                                    j7 = j116;
                                    zzahdVar8 = zzahdVar14;
                                    zzahdVar9 = zzahdVar9;
                                    iZza = iZza;
                                }
                                if (!zZza) {
                                    Log.w("AtomParsers", "Unexpected end of chunk data");
                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i12);
                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i12);
                                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i12);
                                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i12);
                                    iZza = i12;
                                    break;
                                }
                                if (zzahdVar10 != null) {
                                    while (iZzB6 == 0) {
                                        if (i10 > 0) {
                                            iZzB6 = 0;
                                            break;
                                        }
                                        iZzB6 = zzahdVar10.zzB();
                                        iZzv2 = zzahdVar10.zzv();
                                        i10--;
                                    }
                                    iZzB6--;
                                }
                                int i517 = iZzv2;
                                jArrCopyOf[i12] = j7;
                                iZzc = zzsvVar.zzc();
                                iArrCopyOf[i12] = iZzc;
                                if (iZzc > i11) {
                                    i22 = iZzc;
                                } else {
                                    i22 = i11;
                                }
                                jArrCopyOf2[i12] = ((long) i517) + j4;
                                if (zzahdVar9 == 0) {
                                    i23 = 1;
                                } else {
                                    i23 = 0;
                                }
                                iArrCopyOf2[i12] = i23;
                                if (i12 == iZzB5) {
                                    iArrCopyOf2[i12] = 1;
                                    i8--;
                                    if (i8 > 0) {
                                        if (zzahdVar9 != 0) {
                                            throw null;
                                        }
                                        iZzB5 = zzahdVar9.zzB() - 1;
                                    }
                                }
                                j4 += (long) iZzv;
                                i24 = iZzB4 - 1;
                                if (i24 == 0) {
                                    iZzB4 = i24;
                                } else if (i9 > 0) {
                                    i9--;
                                    iZzB4 = zzahdVar8.zzB();
                                    iZzv = zzahdVar8.zzv();
                                } else {
                                    iZzB4 = 0;
                                }
                                long j117 = j7 + ((long) iArrCopyOf[i12]);
                                i13 = i21 - 1;
                                i12++;
                                iZzv2 = i517;
                                zzahdVar8 = zzahdVar8;
                                iZza = iZza;
                                jArrCopyOf = jArrCopyOf;
                                i11 = i22;
                                zzahdVar9 = zzahdVar9;
                                j5 = j117;
                            }
                            long j118 = ((long) iZzv2) + j4;
                            if (zzahdVar10 != null) {
                                z4 = true;
                                break;
                            }
                            while (true) {
                                if (i10 > 0) {
                                    z4 = true;
                                    break;
                                }
                                if (zzahdVar10.zzB() != 0) {
                                    z4 = false;
                                    break;
                                }
                                zzahdVar10.zzv();
                                i10--;
                            }
                            if (i8 == 0) {
                                i15 = iZzB6;
                                i16 = i8;
                                i17 = i9;
                                i18 = iZzB4;
                                i19 = i14;
                            } else if (iZzB4 == 0) {
                                i15 = iZzB6;
                                i17 = i9;
                                i18 = iZzB4;
                                i19 = i14;
                                i16 = 0;
                            } else if (i14 == 0) {
                                i15 = iZzB6;
                                i17 = i9;
                                i19 = i14;
                                i16 = 0;
                                i18 = 0;
                            } else if (i9 == 0) {
                                i15 = iZzB6;
                                i17 = i9;
                                i16 = 0;
                                i18 = 0;
                                i19 = 0;
                            } else if (iZzB6 == 0) {
                                if (z4) {
                                    i16 = 0;
                                    i18 = 0;
                                    z4 = false;
                                    i19 = 0;
                                    i17 = 0;
                                    i15 = 0;
                                } else {
                                    zztmVar2 = zztmVar2;
                                }
                                jArr3 = jArrCopyOf;
                                iArr = iArrCopyOf;
                                jArr4 = jArrCopyOf2;
                                j6 = j118;
                                i20 = i11;
                                iArr2 = iArrCopyOf2;
                            } else {
                                i15 = iZzB6;
                                i16 = 0;
                                i18 = 0;
                                i19 = 0;
                                i17 = 0;
                            }
                            int i518 = zztmVar2.zza;
                            if (true != z4) {
                                str5 = ", ctts invalid";
                            } else {
                                str5 = "";
                            }
                            StringBuilder sb5 = new StringBuilder(str5.length() + 262);
                            sb5.append("Inconsistent stbl box for track ");
                            sb5.append(i518);
                            sb5.append(": remainingSynchronizationSamples ");
                            sb5.append(i16);
                            sb5.append(", remainingSamplesAtTimestampDelta ");
                            sb5.append(i18);
                            sb5.append(", remainingSamplesInChunk ");
                            sb5.append(i19);
                            sb5.append(", remainingTimestampDeltaChanges ");
                            sb5.append(i17);
                            sb5.append(", remainingSamplesAtTimestampOffset ");
                            sb5.append(i15);
                            sb5.append(str5);
                            Log.w("AtomParsers", sb5.toString());
                            jArr3 = jArrCopyOf;
                            iArr = iArrCopyOf;
                            jArr4 = jArrCopyOf2;
                            j6 = j118;
                            i20 = i11;
                            iArr2 = iArrCopyOf2;
                        }
                        jZzG2 = zzaht.zzG(j6, 1000000L, zztmVar2.zzc);
                        jArr5 = zztmVar2.zzh;
                        if (jArr5 == null) {
                            zzaht.zzH(jArr4, 1000000L, zztmVar2.zzc);
                            zztpVar = new zztp(zztmVar2, jArr3, iArr, i20, jArr4, iArr2, jZzG2);
                        } else if (jArr5.length == 1) {
                            i25 = iZza;
                            j8 = 0;
                            jArr6 = zztmVar2.zzh;
                            length = jArr6.length;
                            if (length != 1) {
                                if (zztmVar2.zzb == 1) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                iArr3 = new int[length];
                                iArr4 = new int[length];
                                jArr7 = zztmVar2.zzi;
                                if (jArr7 != null) {
                                    throw null;
                                }
                                jArr8 = jArr7;
                                i26 = 0;
                                i27 = 0;
                                i28 = 0;
                                z6 = false;
                                while (true) {
                                    jArr9 = zztmVar2.zzh;
                                    if (i26 < jArr9.length) {
                                        break;
                                        break;
                                    }
                                    long[] jArr212 = jArr3;
                                    j11 = jArr8[i26];
                                    if (j11 != -1) {
                                        iArr11 = iArr2;
                                        long jZzG10 = zzaht.zzG(jArr9[i26], zztmVar2.zzc, zztmVar2.zzd);
                                        i34 = 1;
                                        iArr3[i26] = zzaht.zzE(jArr4, j11, true, true);
                                        iArr4[i26] = zzaht.zzF(jArr4, j11 + jZzG10, z5, false);
                                        while (true) {
                                            i35 = iArr3[i26];
                                            i36 = iArr4[i26];
                                            if (i35 >= i36) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                            iArr3[i26] = i35 + 1;
                                            i34 = 1;
                                        }
                                        i27 += i36 - i35;
                                        if (i28 != i35) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        z6 |= z9;
                                        i28 = i36;
                                    } else {
                                        iArr11 = iArr2;
                                    }
                                    i26++;
                                    jArr3 = jArr212;
                                    iArr = iArr;
                                    iArr2 = iArr11;
                                }
                                jArr10 = jArr3;
                                iArr5 = iArr2;
                                iArr6 = iArr;
                                if (i27 != i25) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                z8 = z6 | z7;
                                if (z8) {
                                    jArr11 = new long[i27];
                                } else {
                                    jArr11 = jArr10;
                                }
                                if (z8) {
                                    iArr7 = new int[i27];
                                } else {
                                    iArr7 = iArr6;
                                }
                                if (true == z8) {
                                    i20 = 0;
                                }
                                if (z8) {
                                    iArr8 = new int[i27];
                                } else {
                                    iArr8 = iArr5;
                                }
                                jArr12 = new long[i27];
                                i29 = i20;
                                i30 = 0;
                                i31 = 0;
                                j9 = 0;
                                while (i30 < zztmVar2.zzh.length) {
                                    j10 = zztmVar2.zzi[i30];
                                    i32 = iArr3[i30];
                                    i33 = iArr4[i30];
                                    if (z8) {
                                        int i613 = i33 - i32;
                                        System.arraycopy(jArr10, i32, jArr11, i31, i613);
                                        iArr9 = iArr6;
                                        System.arraycopy(iArr9, i32, iArr7, i31, i613);
                                        iArr10 = iArr5;
                                        System.arraycopy(iArr10, i32, iArr8, i31, i613);
                                    } else {
                                        iArr9 = iArr6;
                                        iArr10 = iArr5;
                                    }
                                    int i7110 = i29;
                                    while (i32 < i33) {
                                        int i7111 = i30;
                                        int i7112 = i33;
                                        long[] jArr213 = jArr4;
                                        int[] iArr111 = iArr10;
                                        long j29 = j9;
                                        jArr12[i31] = zzaht.zzG(j9, 1000000L, zztmVar2.zzd) + zzaht.zzG(Math.max(0L, jArr4[i32] - j10), 1000000L, zztmVar2.zzc);
                                        if (!z8) {
                                        }
                                        i31++;
                                        i32++;
                                        i30 = i7111;
                                        i33 = i7112;
                                        j9 = j29;
                                        jArr4 = jArr213;
                                        iArr10 = iArr111;
                                    }
                                    int i7113 = i30;
                                    long[] jArr214 = jArr4;
                                    int[] iArr112 = iArr10;
                                    long j210 = j9 + zztmVar2.zzh[i7113];
                                    int i7114 = i7113 + 1;
                                    i29 = i7110;
                                    iArr6 = iArr9;
                                    j9 = j210;
                                    i30 = i7114;
                                    jArr4 = jArr214;
                                    iArr5 = iArr112;
                                    iArr3 = iArr3;
                                    iArr4 = iArr4;
                                }
                                zztpVar = new zztp(zztmVar2, jArr11, iArr7, i29, jArr12, iArr8, zzaht.zzG(j9, 1000000L, zztmVar2.zzd));
                            } else if (jArr6[0] == j8) {
                                jArr13 = zztmVar2.zzi;
                                if (jArr13 != null) {
                                    throw null;
                                }
                                j12 = jArr13[0];
                                while (i37 < jArr4.length) {
                                    jArr4[i37] = zzaht.zzG(jArr4[i37] - j12, 1000000L, zztmVar2.zzc);
                                }
                                zztpVar = new zztp(zztmVar2, jArr3, iArr, i20, jArr4, iArr2, zzaht.zzG(j6 - j12, 1000000L, zztmVar2.zzc));
                            } else {
                                length = 1;
                                if (zztmVar2.zzb == 1) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                iArr3 = new int[length];
                                iArr4 = new int[length];
                                jArr7 = zztmVar2.zzi;
                                if (jArr7 != null) {
                                    throw null;
                                }
                                jArr8 = jArr7;
                                i26 = 0;
                                i27 = 0;
                                i28 = 0;
                                z6 = false;
                                while (true) {
                                    jArr9 = zztmVar2.zzh;
                                    if (i26 < jArr9.length) {
                                        break;
                                        break;
                                    }
                                    long[] jArr215 = jArr3;
                                    j11 = jArr8[i26];
                                    if (j11 != -1) {
                                        iArr11 = iArr2;
                                        long jZzG11 = zzaht.zzG(jArr9[i26], zztmVar2.zzc, zztmVar2.zzd);
                                        i34 = 1;
                                        iArr3[i26] = zzaht.zzE(jArr4, j11, true, true);
                                        iArr4[i26] = zzaht.zzF(jArr4, j11 + jZzG11, z5, false);
                                        while (true) {
                                            i35 = iArr3[i26];
                                            i36 = iArr4[i26];
                                            if (i35 >= i36) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                            iArr3[i26] = i35 + 1;
                                            i34 = 1;
                                        }
                                        i27 += i36 - i35;
                                        if (i28 != i35) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        z6 |= z9;
                                        i28 = i36;
                                    } else {
                                        iArr11 = iArr2;
                                    }
                                    i26++;
                                    jArr3 = jArr215;
                                    iArr = iArr;
                                    iArr2 = iArr11;
                                }
                                jArr10 = jArr3;
                                iArr5 = iArr2;
                                iArr6 = iArr;
                                if (i27 != i25) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                z8 = z6 | z7;
                                if (z8) {
                                    jArr11 = new long[i27];
                                } else {
                                    jArr11 = jArr10;
                                }
                                if (z8) {
                                    iArr7 = new int[i27];
                                } else {
                                    iArr7 = iArr6;
                                }
                                if (true == z8) {
                                    i20 = 0;
                                }
                                if (z8) {
                                    iArr8 = new int[i27];
                                } else {
                                    iArr8 = iArr5;
                                }
                                jArr12 = new long[i27];
                                i29 = i20;
                                i30 = 0;
                                i31 = 0;
                                j9 = 0;
                                while (i30 < zztmVar2.zzh.length) {
                                    j10 = zztmVar2.zzi[i30];
                                    i32 = iArr3[i30];
                                    i33 = iArr4[i30];
                                    if (z8) {
                                        int i614 = i33 - i32;
                                        System.arraycopy(jArr10, i32, jArr11, i31, i614);
                                        iArr9 = iArr6;
                                        System.arraycopy(iArr9, i32, iArr7, i31, i614);
                                        iArr10 = iArr5;
                                        System.arraycopy(iArr10, i32, iArr8, i31, i614);
                                    } else {
                                        iArr9 = iArr6;
                                        iArr10 = iArr5;
                                    }
                                    int i7115 = i29;
                                    while (i32 < i33) {
                                        int i7116 = i30;
                                        int i7117 = i33;
                                        long[] jArr216 = jArr4;
                                        int[] iArr113 = iArr10;
                                        long j211 = j9;
                                        jArr12[i31] = zzaht.zzG(j9, 1000000L, zztmVar2.zzd) + zzaht.zzG(Math.max(0L, jArr4[i32] - j10), 1000000L, zztmVar2.zzc);
                                        if (!z8) {
                                        }
                                        i31++;
                                        i32++;
                                        i30 = i7116;
                                        i33 = i7117;
                                        j9 = j211;
                                        jArr4 = jArr216;
                                        iArr10 = iArr113;
                                    }
                                    int i7118 = i30;
                                    long[] jArr217 = jArr4;
                                    int[] iArr114 = iArr10;
                                    long j212 = j9 + zztmVar2.zzh[i7118];
                                    int i7119 = i7118 + 1;
                                    i29 = i7115;
                                    iArr6 = iArr9;
                                    j9 = j212;
                                    i30 = i7119;
                                    jArr4 = jArr217;
                                    iArr5 = iArr114;
                                    iArr3 = iArr3;
                                    iArr4 = iArr4;
                                }
                                zztpVar = new zztp(zztmVar2, jArr11, iArr7, i29, jArr12, iArr8, zzaht.zzG(j9, 1000000L, zztmVar2.zzd));
                            }
                        } else {
                            i25 = iZza;
                            j8 = 0;
                            jArr6 = zztmVar2.zzh;
                            length = jArr6.length;
                            if (length != 1) {
                                if (zztmVar2.zzb == 1) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                iArr3 = new int[length];
                                iArr4 = new int[length];
                                jArr7 = zztmVar2.zzi;
                                if (jArr7 != null) {
                                    throw null;
                                }
                                jArr8 = jArr7;
                                i26 = 0;
                                i27 = 0;
                                i28 = 0;
                                z6 = false;
                                while (true) {
                                    jArr9 = zztmVar2.zzh;
                                    if (i26 < jArr9.length) {
                                        break;
                                        break;
                                    }
                                    long[] jArr218 = jArr3;
                                    j11 = jArr8[i26];
                                    if (j11 != -1) {
                                        iArr11 = iArr2;
                                        long jZzG12 = zzaht.zzG(jArr9[i26], zztmVar2.zzc, zztmVar2.zzd);
                                        i34 = 1;
                                        iArr3[i26] = zzaht.zzE(jArr4, j11, true, true);
                                        iArr4[i26] = zzaht.zzF(jArr4, j11 + jZzG12, z5, false);
                                        while (true) {
                                            i35 = iArr3[i26];
                                            i36 = iArr4[i26];
                                            if (i35 >= i36) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                            iArr3[i26] = i35 + 1;
                                            i34 = 1;
                                        }
                                        i27 += i36 - i35;
                                        if (i28 != i35) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        z6 |= z9;
                                        i28 = i36;
                                    } else {
                                        iArr11 = iArr2;
                                    }
                                    i26++;
                                    jArr3 = jArr218;
                                    iArr = iArr;
                                    iArr2 = iArr11;
                                }
                                jArr10 = jArr3;
                                iArr5 = iArr2;
                                iArr6 = iArr;
                                if (i27 != i25) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                z8 = z6 | z7;
                                if (z8) {
                                    jArr11 = new long[i27];
                                } else {
                                    jArr11 = jArr10;
                                }
                                if (z8) {
                                    iArr7 = new int[i27];
                                } else {
                                    iArr7 = iArr6;
                                }
                                if (true == z8) {
                                    i20 = 0;
                                }
                                if (z8) {
                                    iArr8 = new int[i27];
                                } else {
                                    iArr8 = iArr5;
                                }
                                jArr12 = new long[i27];
                                i29 = i20;
                                i30 = 0;
                                i31 = 0;
                                j9 = 0;
                                while (i30 < zztmVar2.zzh.length) {
                                    j10 = zztmVar2.zzi[i30];
                                    i32 = iArr3[i30];
                                    i33 = iArr4[i30];
                                    if (z8) {
                                        int i615 = i33 - i32;
                                        System.arraycopy(jArr10, i32, jArr11, i31, i615);
                                        iArr9 = iArr6;
                                        System.arraycopy(iArr9, i32, iArr7, i31, i615);
                                        iArr10 = iArr5;
                                        System.arraycopy(iArr10, i32, iArr8, i31, i615);
                                    } else {
                                        iArr9 = iArr6;
                                        iArr10 = iArr5;
                                    }
                                    int i71110 = i29;
                                    while (i32 < i33) {
                                        int i71111 = i30;
                                        int i71112 = i33;
                                        long[] jArr219 = jArr4;
                                        int[] iArr115 = iArr10;
                                        long j213 = j9;
                                        jArr12[i31] = zzaht.zzG(j9, 1000000L, zztmVar2.zzd) + zzaht.zzG(Math.max(0L, jArr4[i32] - j10), 1000000L, zztmVar2.zzc);
                                        if (!z8) {
                                        }
                                        i31++;
                                        i32++;
                                        i30 = i71111;
                                        i33 = i71112;
                                        j9 = j213;
                                        jArr4 = jArr219;
                                        iArr10 = iArr115;
                                    }
                                    int i71113 = i30;
                                    long[] jArr2110 = jArr4;
                                    int[] iArr116 = iArr10;
                                    long j214 = j9 + zztmVar2.zzh[i71113];
                                    int i71114 = i71113 + 1;
                                    i29 = i71110;
                                    iArr6 = iArr9;
                                    j9 = j214;
                                    i30 = i71114;
                                    jArr4 = jArr2110;
                                    iArr5 = iArr116;
                                    iArr3 = iArr3;
                                    iArr4 = iArr4;
                                }
                                zztpVar = new zztp(zztmVar2, jArr11, iArr7, i29, jArr12, iArr8, zzaht.zzG(j9, 1000000L, zztmVar2.zzd));
                            } else if (jArr6[0] == j8) {
                                jArr13 = zztmVar2.zzi;
                                if (jArr13 != null) {
                                    throw null;
                                }
                                j12 = jArr13[0];
                                while (i37 < jArr4.length) {
                                    jArr4[i37] = zzaht.zzG(jArr4[i37] - j12, 1000000L, zztmVar2.zzc);
                                }
                                zztpVar = new zztp(zztmVar2, jArr3, iArr, i20, jArr4, iArr2, zzaht.zzG(j6 - j12, 1000000L, zztmVar2.zzc));
                            } else {
                                length = 1;
                                if (zztmVar2.zzb == 1) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                iArr3 = new int[length];
                                iArr4 = new int[length];
                                jArr7 = zztmVar2.zzi;
                                if (jArr7 != null) {
                                    throw null;
                                }
                                jArr8 = jArr7;
                                i26 = 0;
                                i27 = 0;
                                i28 = 0;
                                z6 = false;
                                while (true) {
                                    jArr9 = zztmVar2.zzh;
                                    if (i26 < jArr9.length) {
                                        break;
                                        break;
                                    }
                                    long[] jArr2111 = jArr3;
                                    j11 = jArr8[i26];
                                    if (j11 != -1) {
                                        iArr11 = iArr2;
                                        long jZzG13 = zzaht.zzG(jArr9[i26], zztmVar2.zzc, zztmVar2.zzd);
                                        i34 = 1;
                                        iArr3[i26] = zzaht.zzE(jArr4, j11, true, true);
                                        iArr4[i26] = zzaht.zzF(jArr4, j11 + jZzG13, z5, false);
                                        while (true) {
                                            i35 = iArr3[i26];
                                            i36 = iArr4[i26];
                                            if (i35 >= i36) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                            iArr3[i26] = i35 + 1;
                                            i34 = 1;
                                        }
                                        i27 += i36 - i35;
                                        if (i28 != i35) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        z6 |= z9;
                                        i28 = i36;
                                    } else {
                                        iArr11 = iArr2;
                                    }
                                    i26++;
                                    jArr3 = jArr2111;
                                    iArr = iArr;
                                    iArr2 = iArr11;
                                }
                                jArr10 = jArr3;
                                iArr5 = iArr2;
                                iArr6 = iArr;
                                if (i27 != i25) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                z8 = z6 | z7;
                                if (z8) {
                                    jArr11 = new long[i27];
                                } else {
                                    jArr11 = jArr10;
                                }
                                if (z8) {
                                    iArr7 = new int[i27];
                                } else {
                                    iArr7 = iArr6;
                                }
                                if (true == z8) {
                                    i20 = 0;
                                }
                                if (z8) {
                                    iArr8 = new int[i27];
                                } else {
                                    iArr8 = iArr5;
                                }
                                jArr12 = new long[i27];
                                i29 = i20;
                                i30 = 0;
                                i31 = 0;
                                j9 = 0;
                                while (i30 < zztmVar2.zzh.length) {
                                    j10 = zztmVar2.zzi[i30];
                                    i32 = iArr3[i30];
                                    i33 = iArr4[i30];
                                    if (z8) {
                                        int i616 = i33 - i32;
                                        System.arraycopy(jArr10, i32, jArr11, i31, i616);
                                        iArr9 = iArr6;
                                        System.arraycopy(iArr9, i32, iArr7, i31, i616);
                                        iArr10 = iArr5;
                                        System.arraycopy(iArr10, i32, iArr8, i31, i616);
                                    } else {
                                        iArr9 = iArr6;
                                        iArr10 = iArr5;
                                    }
                                    int i71115 = i29;
                                    while (i32 < i33) {
                                        int i71116 = i30;
                                        int i71117 = i33;
                                        long[] jArr2112 = jArr4;
                                        int[] iArr117 = iArr10;
                                        long j215 = j9;
                                        jArr12[i31] = zzaht.zzG(j9, 1000000L, zztmVar2.zzd) + zzaht.zzG(Math.max(0L, jArr4[i32] - j10), 1000000L, zztmVar2.zzc);
                                        if (!z8) {
                                        }
                                        i31++;
                                        i32++;
                                        i30 = i71116;
                                        i33 = i71117;
                                        j9 = j215;
                                        jArr4 = jArr2112;
                                        iArr10 = iArr117;
                                    }
                                    int i71118 = i30;
                                    long[] jArr2113 = jArr4;
                                    int[] iArr118 = iArr10;
                                    long j216 = j9 + zztmVar2.zzh[i71118];
                                    int i71119 = i71118 + 1;
                                    i29 = i71115;
                                    iArr6 = iArr9;
                                    j9 = j216;
                                    i30 = i71119;
                                    jArr4 = jArr2113;
                                    iArr5 = iArr118;
                                    iArr3 = iArr3;
                                    iArr4 = iArr4;
                                }
                                zztpVar = new zztp(zztmVar2, jArr11, iArr7, i29, jArr12, iArr8, zzaht.zzG(j9, 1000000L, zztmVar2.zzd));
                            }
                        }
                        zztpVar2 = zztpVar;
                    }
                    arrayList2 = arrayList;
                    arrayList2.add(zztpVar2);
                } else {
                    arrayList2 = arrayList;
                }
            }
            i38 = i3 + 1;
            arrayList3 = arrayList2;
        }
        return arrayList3;
    }

    public static Pair<zzxu, zzxu> zzb(zzsp zzspVar) {
        zzahd zzahdVar = zzspVar.zza;
        zzahdVar.zzh(8);
        zzxu zzxuVar = null;
        zzxu zzxuVar2 = null;
        while (zzahdVar.zzd() >= 8) {
            int iZzg = zzahdVar.zzg();
            int iZzv = zzahdVar.zzv();
            int iZzv2 = zzahdVar.zzv();
            if (iZzv2 == 1835365473) {
                zzahdVar.zzh(iZzg);
                int i = iZzg + iZzv;
                zzahdVar.zzk(8);
                zzd(zzahdVar);
                while (true) {
                    if (zzahdVar.zzg() < i) {
                        int iZzg2 = zzahdVar.zzg();
                        int iZzv3 = zzahdVar.zzv();
                        if (zzahdVar.zzv() == 1768715124) {
                            zzahdVar.zzh(iZzg2);
                            int i2 = iZzg2 + iZzv3;
                            zzahdVar.zzk(8);
                            ArrayList arrayList = new ArrayList();
                            while (zzahdVar.zzg() < i2) {
                                zzxt zzxtVarZza = zzte.zza(zzahdVar);
                                if (zzxtVarZza != null) {
                                    arrayList.add(zzxtVarZza);
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                zzxuVar = new zzxu(arrayList);
                                break;
                            }
                        } else {
                            zzahdVar.zzh(iZzg2 + iZzv3);
                        }
                    }
                    zzxuVar = null;
                    break;
                }
            }
            if (iZzv2 == 1936553057) {
                zzahdVar.zzh(iZzg);
                int i3 = iZzg + iZzv;
                zzahdVar.zzk(12);
                while (true) {
                    if (zzahdVar.zzg() < i3) {
                        int iZzg3 = zzahdVar.zzg();
                        int iZzv4 = zzahdVar.zzv();
                        if (zzahdVar.zzv() != 1935766900) {
                            zzahdVar.zzh(iZzg3 + iZzv4);
                        } else if (iZzv4 >= 14) {
                            zzahdVar.zzk(5);
                            int iZzn = zzahdVar.zzn();
                            float f = 120.0f;
                            if (iZzn != 12) {
                                if (iZzn != 13) {
                                }
                            } else if (iZzn == 12) {
                                f = 240.0f;
                            }
                            zzahdVar.zzk(1);
                            zzxuVar2 = new zzxu(new zzzl(f, zzahdVar.zzn()));
                            break;
                        }
                    }
                    zzxuVar2 = null;
                    break;
                }
            }
            zzahdVar.zzh(iZzg + iZzv);
        }
        return Pair.create(zzxuVar, zzxuVar2);
    }

    public static zzxu zzc(zzso zzsoVar) {
        zzzh zzzhVar;
        zzsp zzspVarZzc = zzsoVar.zzc(Atom.TYPE_hdlr);
        zzsp zzspVarZzc2 = zzsoVar.zzc(Atom.TYPE_keys);
        zzsp zzspVarZzc3 = zzsoVar.zzc(Atom.TYPE_ilst);
        if (zzspVarZzc == null || zzspVarZzc2 == null || zzspVarZzc3 == null || zze(zzspVarZzc.zza) != 1835299937) {
            return null;
        }
        zzahd zzahdVar = zzspVarZzc2.zza;
        zzahdVar.zzh(12);
        int iZzv = zzahdVar.zzv();
        String[] strArr = new String[iZzv];
        for (int i = 0; i < iZzv; i++) {
            int iZzv2 = zzahdVar.zzv();
            zzahdVar.zzk(4);
            strArr[i] = zzahdVar.zzE(iZzv2 - 8, zzfeg.zzc);
        }
        zzahd zzahdVar2 = zzspVarZzc3.zza;
        zzahdVar2.zzh(8);
        ArrayList arrayList = new ArrayList();
        while (zzahdVar2.zzd() > 8) {
            int iZzg = zzahdVar2.zzg();
            int iZzv3 = zzahdVar2.zzv();
            int iZzv4 = zzahdVar2.zzv() - 1;
            if (iZzv4 < 0 || iZzv4 >= iZzv) {
                StringBuilder sb = new StringBuilder(52);
                sb.append("Skipped metadata with unknown key index: ");
                sb.append(iZzv4);
                Log.w("AtomParsers", sb.toString());
            } else {
                String str = strArr[iZzv4];
                int i2 = iZzg + iZzv3;
                int i3 = zzte.zzb;
                while (true) {
                    int iZzg2 = zzahdVar2.zzg();
                    if (iZzg2 >= i2) {
                        zzzhVar = null;
                        break;
                    }
                    int iZzv5 = zzahdVar2.zzv();
                    if (zzahdVar2.zzv() == 1684108385) {
                        int iZzv6 = zzahdVar2.zzv();
                        int iZzv7 = zzahdVar2.zzv();
                        int i4 = iZzv5 - 16;
                        byte[] bArr = new byte[i4];
                        zzahdVar2.zzm(bArr, 0, i4);
                        zzzhVar = new zzzh(str, bArr, iZzv7, iZzv6);
                        break;
                    }
                    zzahdVar2.zzh(iZzg2 + iZzv5);
                }
                if (zzzhVar != null) {
                    arrayList.add(zzzhVar);
                }
            }
            zzahdVar2.zzh(iZzg + iZzv3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new zzxu(arrayList);
    }

    public static void zzd(zzahd zzahdVar) {
        int iZzg = zzahdVar.zzg();
        zzahdVar.zzk(4);
        if (zzahdVar.zzv() != 1751411826) {
            iZzg += 4;
        }
        zzahdVar.zzh(iZzg);
    }

    private static int zze(zzahd zzahdVar) {
        zzahdVar.zzh(16);
        return zzahdVar.zzv();
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0199  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:118:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:122:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:123:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:125:0x0206  */
    /* JADX WARN: Code duplicated, block: B:127:0x020b  */
    /* JADX WARN: Code duplicated, block: B:128:0x022a  */
    /* JADX WARN: Code duplicated, block: B:130:0x022f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0253  */
    /* JADX WARN: Code duplicated, block: B:134:0x0258  */
    /* JADX WARN: Code duplicated, block: B:136:0x0288  */
    /* JADX WARN: Code duplicated, block: B:138:0x0291  */
    /* JADX WARN: Code duplicated, block: B:139:0x02da  */
    /* JADX WARN: Code duplicated, block: B:141:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:143:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:145:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:158:0x030b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x030b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0137  */
    /* JADX WARN: Code duplicated, block: B:92:0x0141  */
    /* JADX WARN: Code duplicated, block: B:95:0x0150  */
    private static void zzf(zzahd zzahdVar, int i, int i2, int i3, int i4, String str, boolean z, zzor zzorVar, zzst zzstVar, int i5) throws zzkr {
        int iZzo;
        int iZzz;
        int iZzB;
        int i6;
        String str2;
        String str3;
        List<byte[]> listZzj;
        int iZzv;
        int iZzv2;
        int iZzg;
        int i7;
        byte[] bArr;
        int i8;
        int i9 = i2;
        int i10 = i3;
        zzor zzorVarZza = zzorVar;
        zzahdVar.zzh(i9 + 16);
        if (z) {
            iZzo = zzahdVar.zzo();
            zzahdVar.zzk(6);
        } else {
            zzahdVar.zzk(8);
            iZzo = 0;
        }
        boolean z2 = true;
        if (iZzo == 0 || iZzo == 1) {
            int iZzo2 = zzahdVar.zzo();
            zzahdVar.zzk(6);
            iZzz = zzahdVar.zzz();
            if (iZzo == 1) {
                zzahdVar.zzk(16);
            }
            iZzB = iZzo2;
        } else {
            if (iZzo != 2) {
                return;
            }
            zzahdVar.zzk(16);
            iZzz = (int) Math.round(Double.longBitsToDouble(zzahdVar.zzx()));
            iZzB = zzahdVar.zzB();
            zzahdVar.zzk(20);
        }
        int iZzg2 = zzahdVar.zzg();
        int iIntValue = Atom.TYPE_enca;
        if (i == 1701733217) {
            Pair<Integer, zztn> pairZzh = zzh(zzahdVar, i9, i10);
            if (pairZzh != null) {
                iIntValue = ((Integer) pairZzh.first).intValue();
                zzorVarZza = zzorVarZza == null ? null : zzorVarZza.zza(((zztn) pairZzh.second).zzb);
                zzstVar.zza[i5] = (zztn) pairZzh.second;
            }
            zzahdVar.zzh(iZzg2);
        } else {
            iIntValue = i;
        }
        String str4 = MimeTypes.AUDIO_RAW;
        if (iIntValue == 1633889587) {
            str4 = MimeTypes.AUDIO_AC3;
        } else if (iIntValue == 1700998451) {
            str4 = MimeTypes.AUDIO_E_AC3;
        } else if (iIntValue == 1633889588) {
            str4 = MimeTypes.AUDIO_AC4;
        } else if (iIntValue == 1685353315) {
            str4 = MimeTypes.AUDIO_DTS;
        } else if (iIntValue == 1685353320 || iIntValue == 1685353324) {
            str4 = MimeTypes.AUDIO_DTS_HD;
        } else if (iIntValue == 1685353317) {
            str4 = MimeTypes.AUDIO_DTS_EXPRESS;
        } else if (iIntValue == 1935764850) {
            str4 = MimeTypes.AUDIO_AMR_NB;
        } else {
            if (iIntValue != 1935767394) {
                if (iIntValue == 1819304813 || iIntValue == 1936684916) {
                    i6 = 2;
                } else if (iIntValue == 1953984371) {
                    i6 = 268435456;
                } else if (iIntValue == 778924082 || iIntValue == 778924083) {
                    str4 = MimeTypes.AUDIO_MPEG;
                } else if (iIntValue == 1634492771) {
                    str4 = MimeTypes.AUDIO_ALAC;
                } else if (iIntValue == 1634492791) {
                    str4 = MimeTypes.AUDIO_ALAW;
                } else if (iIntValue == 1970037111) {
                    str4 = MimeTypes.AUDIO_MLAW;
                } else if (iIntValue == 1332770163) {
                    str4 = MimeTypes.AUDIO_OPUS;
                } else if (iIntValue == 1716281667) {
                    str4 = MimeTypes.AUDIO_FLAC;
                } else {
                    i6 = -1;
                    str4 = null;
                }
                str2 = str4;
                str3 = null;
                listZzj = null;
                while (iZzg2 - i9 < i10) {
                    zzahdVar.zzh(iZzg2);
                    iZzv = zzahdVar.zzv();
                    if (iZzv <= 0) {
                        z2 = false;
                    }
                    String str5 = "childAtomSize should be positive";
                    zzafs.zze(z2, "childAtomSize should be positive");
                    iZzv2 = zzahdVar.zzv();
                    if (iZzv2 != 1702061171) {
                        if (!z && iZzv2 == 2002876005) {
                            iZzg = zzahdVar.zzg();
                            while (true) {
                                if (iZzg - iZzg2 >= iZzv) {
                                    i6 = i6;
                                    i7 = -1;
                                    iZzg = -1;
                                    break;
                                }
                                zzahdVar.zzh(iZzg);
                                int iZzv3 = zzahdVar.zzv();
                                zzafs.zze(iZzv3 > 0, str5);
                                String str6 = str5;
                                if (zzahdVar.zzv() == 1702061171) {
                                    i7 = -1;
                                    break;
                                } else {
                                    iZzg += iZzv3;
                                    i6 = i6;
                                    str5 = str6;
                                }
                            }
                        } else {
                            i6 = i6;
                            if (iZzv2 == 1684103987) {
                                zzahdVar.zzh(iZzg2 + 8);
                                zzstVar.zzb = zzlx.zza(zzahdVar, Integer.toString(i4), str, zzorVarZza);
                            } else if (iZzv2 == 1684366131) {
                                zzahdVar.zzh(iZzg2 + 8);
                                zzstVar.zzb = zzlx.zzb(zzahdVar, Integer.toString(i4), str, zzorVarZza);
                            } else if (iZzv2 == 1684103988) {
                                zzahdVar.zzh(iZzg2 + 8);
                                String string = Integer.toString(i4);
                                int i11 = zzma.zza;
                                zzahdVar.zzk(1);
                                if (1 != ((zzahdVar.zzn() & 32) >> 5)) {
                                    i8 = 44100;
                                } else {
                                    i8 = OpusUtil.SAMPLE_RATE;
                                }
                                zzjp zzjpVar = new zzjp();
                                zzjpVar.zza(string);
                                zzjpVar.zzj(MimeTypes.AUDIO_AC4);
                                zzjpVar.zzw(2);
                                zzjpVar.zzx(i8);
                                zzjpVar.zzm(zzorVarZza);
                                zzjpVar.zzd(str);
                                zzstVar.zzb = zzjpVar.zzD();
                            } else if (iZzv2 == 1684305011) {
                                zzjp zzjpVar2 = new zzjp();
                                zzjpVar2.zzb(i4);
                                zzjpVar2.zzj(str2);
                                zzjpVar2.zzw(iZzB);
                                zzjpVar2.zzx(iZzz);
                                zzjpVar2.zzm(zzorVarZza);
                                zzjpVar2.zzd(str);
                                zzstVar.zzb = zzjpVar2.zzD();
                            } else if (iZzv2 == 1682927731) {
                                int i12 = iZzv - 8;
                                byte[] bArr2 = zza;
                                byte[] bArrCopyOf = Arrays.copyOf(bArr2, bArr2.length + i12);
                                zzahdVar.zzh(iZzg2 + 8);
                                zzahdVar.zzm(bArrCopyOf, zza.length, i12);
                                listZzj = zzny.zza(bArrCopyOf);
                            } else if (iZzv2 == 1684425825) {
                                int i13 = iZzv - 12;
                                byte[] bArr3 = new byte[i13 + 4];
                                bArr3[0] = 102;
                                bArr3[1] = 76;
                                bArr3[2] = 97;
                                bArr3[3] = 67;
                                zzahdVar.zzh(iZzg2 + 12);
                                zzahdVar.zzm(bArr3, 4, i13);
                                listZzj = zzfgz.zzj(bArr3);
                            } else if (iZzv2 == 1634492771) {
                                int i14 = iZzv - 12;
                                byte[] bArr4 = new byte[i14];
                                zzahdVar.zzh(iZzg2 + 12);
                                zzahdVar.zzm(bArr4, 0, i14);
                                zzahd zzahdVar2 = new zzahd(bArr4);
                                zzahdVar2.zzh(9);
                                int iZzn = zzahdVar2.zzn();
                                zzahdVar2.zzh(20);
                                Pair pairCreate = Pair.create(Integer.valueOf(zzahdVar2.zzB()), Integer.valueOf(iZzn));
                                int iIntValue2 = ((Integer) pairCreate.first).intValue();
                                int iIntValue3 = ((Integer) pairCreate.second).intValue();
                                listZzj = zzfgz.zzj(bArr4);
                                iZzz = iIntValue2;
                                iZzB = iIntValue3;
                            }
                        }
                        iZzg2 += iZzv;
                        i9 = i2;
                        i10 = i3;
                        i6 = i6;
                        z2 = true;
                    } else {
                        i6 = i6;
                        iZzg = iZzg2;
                        i7 = -1;
                    }
                    if (iZzg != i7) {
                        Pair<String, byte[]> pairZzg = zzg(zzahdVar, iZzg);
                        str2 = (String) pairZzg.first;
                        bArr = (byte[]) pairZzg.second;
                        if (bArr == null) {
                            if (MimeTypes.AUDIO_AAC.equals(str2)) {
                                zzlt zzltVarZza = zzlu.zza(bArr);
                                iZzz = zzltVarZza.zza;
                                iZzB = zzltVarZza.zzb;
                                str3 = zzltVarZza.zzc;
                            }
                            listZzj = zzfgz.zzj(bArr);
                        }
                    }
                    iZzg2 += iZzv;
                    i9 = i2;
                    i10 = i3;
                    i6 = i6;
                    z2 = true;
                }
                int i15 = i6;
                if (zzstVar.zzb == null || str2 == null) {
                }
                zzjp zzjpVar3 = new zzjp();
                zzjpVar3.zzb(i4);
                zzjpVar3.zzj(str2);
                zzjpVar3.zzh(str3);
                zzjpVar3.zzw(iZzB);
                zzjpVar3.zzx(iZzz);
                zzjpVar3.zzy(i15);
                zzjpVar3.zzl(listZzj);
                zzjpVar3.zzm(zzorVarZza);
                zzjpVar3.zzd(str);
                zzstVar.zzb = zzjpVar3.zzD();
                return;
            }
            str4 = MimeTypes.AUDIO_AMR_WB;
        }
        i6 = -1;
        str2 = str4;
        str3 = null;
        listZzj = null;
        while (iZzg2 - i9 < i10) {
            zzahdVar.zzh(iZzg2);
            iZzv = zzahdVar.zzv();
            if (iZzv <= 0) {
                z2 = false;
            }
            String str7 = "childAtomSize should be positive";
            zzafs.zze(z2, "childAtomSize should be positive");
            iZzv2 = zzahdVar.zzv();
            if (iZzv2 != 1702061171) {
                if (!z) {
                }
                i6 = i6;
                if (iZzv2 == 1684103987) {
                    zzahdVar.zzh(iZzg2 + 8);
                    zzstVar.zzb = zzlx.zza(zzahdVar, Integer.toString(i4), str, zzorVarZza);
                } else if (iZzv2 == 1684366131) {
                    zzahdVar.zzh(iZzg2 + 8);
                    zzstVar.zzb = zzlx.zzb(zzahdVar, Integer.toString(i4), str, zzorVarZza);
                } else if (iZzv2 == 1684103988) {
                    zzahdVar.zzh(iZzg2 + 8);
                    String string2 = Integer.toString(i4);
                    int i16 = zzma.zza;
                    zzahdVar.zzk(1);
                    if (1 != ((zzahdVar.zzn() & 32) >> 5)) {
                        i8 = 44100;
                    } else {
                        i8 = OpusUtil.SAMPLE_RATE;
                    }
                    zzjp zzjpVar4 = new zzjp();
                    zzjpVar4.zza(string2);
                    zzjpVar4.zzj(MimeTypes.AUDIO_AC4);
                    zzjpVar4.zzw(2);
                    zzjpVar4.zzx(i8);
                    zzjpVar4.zzm(zzorVarZza);
                    zzjpVar4.zzd(str);
                    zzstVar.zzb = zzjpVar4.zzD();
                } else {
                    if (iZzv2 == 1684305011) {
                        zzjp zzjpVar5 = new zzjp();
                        zzjpVar5.zzb(i4);
                        zzjpVar5.zzj(str2);
                        zzjpVar5.zzw(iZzB);
                        zzjpVar5.zzx(iZzz);
                        zzjpVar5.zzm(zzorVarZza);
                        zzjpVar5.zzd(str);
                        zzstVar.zzb = zzjpVar5.zzD();
                    } else if (iZzv2 == 1682927731) {
                        int i17 = iZzv - 8;
                        byte[] bArr5 = zza;
                        byte[] bArrCopyOf2 = Arrays.copyOf(bArr5, bArr5.length + i17);
                        zzahdVar.zzh(iZzg2 + 8);
                        zzahdVar.zzm(bArrCopyOf2, zza.length, i17);
                        listZzj = zzny.zza(bArrCopyOf2);
                    } else if (iZzv2 == 1684425825) {
                        int i18 = iZzv - 12;
                        byte[] bArr6 = new byte[i18 + 4];
                        bArr6[0] = 102;
                        bArr6[1] = 76;
                        bArr6[2] = 97;
                        bArr6[3] = 67;
                        zzahdVar.zzh(iZzg2 + 12);
                        zzahdVar.zzm(bArr6, 4, i18);
                        listZzj = zzfgz.zzj(bArr6);
                    } else if (iZzv2 == 1634492771) {
                        int i19 = iZzv - 12;
                        byte[] bArr7 = new byte[i19];
                        zzahdVar.zzh(iZzg2 + 12);
                        zzahdVar.zzm(bArr7, 0, i19);
                        zzahd zzahdVar3 = new zzahd(bArr7);
                        zzahdVar3.zzh(9);
                        int iZzn2 = zzahdVar3.zzn();
                        zzahdVar3.zzh(20);
                        Pair pairCreate2 = Pair.create(Integer.valueOf(zzahdVar3.zzB()), Integer.valueOf(iZzn2));
                        int iIntValue4 = ((Integer) pairCreate2.first).intValue();
                        int iIntValue5 = ((Integer) pairCreate2.second).intValue();
                        listZzj = zzfgz.zzj(bArr7);
                        iZzz = iIntValue4;
                        iZzB = iIntValue5;
                    }
                    iZzg2 += iZzv;
                    i9 = i2;
                    i10 = i3;
                    i6 = i6;
                    z2 = true;
                }
                iZzg2 += iZzv;
                i9 = i2;
                i10 = i3;
                i6 = i6;
                z2 = true;
            } else {
                i6 = i6;
                iZzg = iZzg2;
                i7 = -1;
            }
            if (iZzg != i7) {
                Pair<String, byte[]> pairZzg2 = zzg(zzahdVar, iZzg);
                str2 = (String) pairZzg2.first;
                bArr = (byte[]) pairZzg2.second;
                if (bArr == null) {
                    if (MimeTypes.AUDIO_AAC.equals(str2)) {
                        zzlt zzltVarZza2 = zzlu.zza(bArr);
                        iZzz = zzltVarZza2.zza;
                        iZzB = zzltVarZza2.zzb;
                        str3 = zzltVarZza2.zzc;
                    }
                    listZzj = zzfgz.zzj(bArr);
                }
            }
            iZzg2 += iZzv;
            i9 = i2;
            i10 = i3;
            i6 = i6;
            z2 = true;
        }
        int i110 = i6;
        if (zzstVar.zzb == null) {
        }
    }

    private static Pair<String, byte[]> zzg(zzahd zzahdVar, int i) {
        zzahdVar.zzh(i + 12);
        zzahdVar.zzk(1);
        zzi(zzahdVar);
        zzahdVar.zzk(2);
        int iZzn = zzahdVar.zzn();
        if ((iZzn & 128) != 0) {
            zzahdVar.zzk(2);
        }
        if ((iZzn & 64) != 0) {
            zzahdVar.zzk(zzahdVar.zzo());
        }
        if ((iZzn & 32) != 0) {
            zzahdVar.zzk(2);
        }
        zzahdVar.zzk(1);
        zzi(zzahdVar);
        String strZze = zzags.zze(zzahdVar.zzn());
        if (MimeTypes.AUDIO_MPEG.equals(strZze) || MimeTypes.AUDIO_DTS.equals(strZze) || MimeTypes.AUDIO_DTS_HD.equals(strZze)) {
            return Pair.create(strZze, null);
        }
        zzahdVar.zzk(12);
        zzahdVar.zzk(1);
        int iZzi = zzi(zzahdVar);
        byte[] bArr = new byte[iZzi];
        zzahdVar.zzm(bArr, 0, iZzi);
        return Pair.create(strZze, bArr);
    }

    private static Pair<Integer, zztn> zzh(zzahd zzahdVar, int i, int i2) {
        zztn zztnVar;
        Pair<Integer, zztn> pairCreate;
        int i3;
        int i4;
        byte[] bArr;
        int iZzg = zzahdVar.zzg();
        while (iZzg - i < i2) {
            zzahdVar.zzh(iZzg);
            int iZzv = zzahdVar.zzv();
            zzafs.zze(iZzv > 0, "childAtomSize should be positive");
            if (zzahdVar.zzv() == 1936289382) {
                int i5 = iZzg + 8;
                int i6 = -1;
                int i7 = 0;
                String strZzE = null;
                Integer numValueOf = null;
                while (i5 - iZzg < iZzv) {
                    zzahdVar.zzh(i5);
                    int iZzv2 = zzahdVar.zzv();
                    int iZzv3 = zzahdVar.zzv();
                    if (iZzv3 == 1718775137) {
                        numValueOf = Integer.valueOf(zzahdVar.zzv());
                    } else if (iZzv3 == 1935894637) {
                        zzahdVar.zzk(4);
                        strZzE = zzahdVar.zzE(4, zzfeg.zzc);
                    } else if (iZzv3 == 1935894633) {
                        i6 = i5;
                        i7 = iZzv2;
                    }
                    i5 += iZzv2;
                }
                if (C.CENC_TYPE_cenc.equals(strZzE) || C.CENC_TYPE_cbc1.equals(strZzE) || C.CENC_TYPE_cens.equals(strZzE) || C.CENC_TYPE_cbcs.equals(strZzE)) {
                    zzafs.zzg(numValueOf, "frma atom is mandatory");
                    zzafs.zze(i6 != -1, "schi atom is mandatory");
                    int i8 = i6 + 8;
                    while (true) {
                        if (i8 - i6 >= i7) {
                            zztnVar = null;
                            break;
                        }
                        zzahdVar.zzh(i8);
                        int iZzv4 = zzahdVar.zzv();
                        if (zzahdVar.zzv() == 1952804451) {
                            int iZzv5 = zzahdVar.zzv();
                            zzahdVar.zzk(1);
                            if (zzsq.zze(iZzv5) == 0) {
                                zzahdVar.zzk(1);
                                i3 = 0;
                                i4 = 0;
                            } else {
                                int iZzn = zzahdVar.zzn();
                                int i9 = (iZzn & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                                i3 = iZzn & 15;
                                i4 = i9;
                            }
                            boolean z = zzahdVar.zzn() == 1;
                            int iZzn2 = zzahdVar.zzn();
                            byte[] bArr2 = new byte[16];
                            zzahdVar.zzm(bArr2, 0, 16);
                            if (z && iZzn2 == 0) {
                                int iZzn3 = zzahdVar.zzn();
                                byte[] bArr3 = new byte[iZzn3];
                                zzahdVar.zzm(bArr3, 0, iZzn3);
                                bArr = bArr3;
                            } else {
                                bArr = null;
                            }
                            zztnVar = new zztn(z, strZzE, iZzn2, bArr2, i4, i3, bArr);
                            break;
                        }
                        i8 += iZzv4;
                    }
                    zzafs.zzg(zztnVar, "tenc atom is mandatory");
                    pairCreate = Pair.create(numValueOf, zztnVar);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            iZzg += iZzv;
        }
        return null;
    }

    private static int zzi(zzahd zzahdVar) {
        int iZzn = zzahdVar.zzn();
        int i = iZzn & 127;
        while ((iZzn & 128) == 128) {
            iZzn = zzahdVar.zzn();
            i = (i << 7) | (iZzn & 127);
        }
        return i;
    }
}
