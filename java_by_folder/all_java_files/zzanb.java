package com.google.android.gms.internal.ads;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import java.util.UUID;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzanb implements zzalu {
    public static final zzalw zza = new zzamy();
    private static final int zzb = zzarj.zzl("seig");
    private static final byte[] zzc = {-94, 57, 79, 82, 90, -101, 79, Ascii.DC4, -94, 68, 108, 66, 124, 100, -115, -12};
    private final SparseArray<zzana> zzd;
    private final zzarc zze;
    private final zzarc zzf;
    private final zzarc zzg;
    private final zzarc zzh;
    private final zzarc zzi;
    private final byte[] zzj;
    private final Stack<zzamn> zzk;
    private final LinkedList<zzamz> zzl;
    private int zzm;
    private int zzn;
    private long zzo;
    private int zzp;
    private zzarc zzq;
    private long zzr;
    private long zzs;
    private zzana zzt;
    private int zzu;
    private int zzv;
    private int zzw;
    private zzalv zzx;
    private boolean zzy;

    public zzanb() {
        this(0, null, null);
    }

    private final void zza() {
        this.zzm = 0;
        this.zzp = 0;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0349  */
    /* JADX WARN: Code duplicated, block: B:122:0x0350  */
    /* JADX WARN: Code duplicated, block: B:124:0x0358 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x035a  */
    /* JADX WARN: Code duplicated, block: B:126:0x035f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0363  */
    /* JADX WARN: Code duplicated, block: B:129:0x036c  */
    /* JADX WARN: Code duplicated, block: B:131:0x0372 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x0374  */
    /* JADX WARN: Code duplicated, block: B:133:0x037a  */
    /* JADX WARN: Code duplicated, block: B:134:0x037b A[DONT_INVERT, PHI: r5
      0x037b: PHI (r5v39 int) = (r5v37 int), (r5v42 int) binds: [B:130:0x0370, B:133:0x037a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:135:0x037d  */
    /* JADX WARN: Code duplicated, block: B:136:0x0386  */
    /* JADX WARN: Code duplicated, block: B:138:0x038c  */
    /* JADX WARN: Code duplicated, block: B:139:0x039e  */
    /* JADX WARN: Code duplicated, block: B:142:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:143:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:219:0x0599  */
    /* JADX WARN: Code duplicated, block: B:230:0x05de  */
    private final void zzb(long j) throws zzajw {
        zzanh zzanhVarZza;
        zzanb zzanbVar;
        zzamn zzamnVar;
        SparseArray<zzana> sparseArray;
        int i;
        int i2;
        byte[] bArr;
        zzanj zzanjVar;
        byte[] bArr2;
        int i3;
        byte[] bArr3;
        int i4;
        long jZzj;
        int[] iArr;
        int[] iArr2;
        long[] jArr;
        boolean[] zArr;
        int i5;
        long j2;
        long j3;
        int iZzu;
        int iZzu2;
        int iZzr;
        boolean z;
        loop0: while (true) {
            zzanb zzanbVar2 = this;
            while (true) {
                if (zzanbVar2.zzk.isEmpty() || zzanbVar2.zzk.peek().zza != j) {
                    break loop0;
                }
                zzamn zzamnVarPop = zzanbVar2.zzk.pop();
                int i6 = 12;
                int i7 = 8;
                boolean z2 = true;
                if (zzamnVarPop.zzaR == zzamp.zzE) {
                    zzalq zzalqVarZzh = zzh(zzamnVarPop.zzb);
                    zzamn zzamnVarZzd = zzamnVarPop.zzd(zzamp.zzP);
                    SparseArray sparseArray2 = new SparseArray();
                    int size = zzamnVarZzd.zzb.size();
                    long jZzp = -9223372036854775807L;
                    int i8 = 0;
                    while (i8 < size) {
                        zzamo zzamoVar = zzamnVarZzd.zzb.get(i8);
                        if (zzamoVar.zzaR == zzamp.zzB) {
                            zzarc zzarcVar = zzamoVar.zza;
                            zzarcVar.zzi(i6);
                            Pair pairCreate = Pair.create(Integer.valueOf(zzarcVar.zzr()), new zzamx(zzarcVar.zzu() - 1, zzarcVar.zzu(), zzarcVar.zzu(), zzarcVar.zzr()));
                            sparseArray2.put(((Integer) pairCreate.first).intValue(), (zzamx) pairCreate.second);
                        } else if (zzamoVar.zzaR == zzamp.zzQ) {
                            zzarc zzarcVar2 = zzamoVar.zza;
                            zzarcVar2.zzi(8);
                            jZzp = zzamp.zze(zzarcVar2.zzr()) == 0 ? zzarcVar2.zzp() : zzarcVar2.zzv();
                        }
                        i8++;
                        i6 = 12;
                    }
                    SparseArray sparseArray3 = new SparseArray();
                    int size2 = zzamnVarPop.zzc.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        zzamn zzamnVar2 = zzamnVarPop.zzc.get(i9);
                        if (zzamnVar2.zzaR == zzamp.zzG && (zzanhVarZza = zzamw.zza(zzamnVar2, zzamnVarPop.zzc(zzamp.zzF), jZzp, zzalqVarZzh, false)) != null) {
                            sparseArray3.put(zzanhVarZza.zza, zzanhVarZza);
                        }
                    }
                    int size3 = sparseArray3.size();
                    if (zzanbVar2.zzd.size() == 0) {
                        for (int i10 = 0; i10 < size3; i10++) {
                            zzanh zzanhVar = (zzanh) sparseArray3.valueAt(i10);
                            zzana zzanaVar = new zzana(zzanbVar2.zzx.zzbl(i10, zzanhVar.zzb));
                            zzanaVar.zza(zzanhVar, (zzamx) sparseArray2.get(zzanhVar.zza));
                            zzanbVar2.zzd.put(zzanhVar.zza, zzanaVar);
                            zzanbVar2.zzs = Math.max(zzanbVar2.zzs, zzanhVar.zze);
                        }
                        zzanbVar2.zzx.zzbm();
                    } else {
                        zzaqu.zzd(zzanbVar2.zzd.size() == size3);
                        for (int i11 = 0; i11 < size3; i11++) {
                            zzanh zzanhVar2 = (zzanh) sparseArray3.valueAt(i11);
                            zzanbVar2.zzd.get(zzanhVar2.zza).zza(zzanhVar2, (zzamx) sparseArray2.get(zzanhVar2.zza));
                        }
                    }
                } else {
                    if (zzamnVarPop.zzaR == zzamp.zzN) {
                        SparseArray<zzana> sparseArray4 = zzanbVar2.zzd;
                        byte[] bArr4 = zzanbVar2.zzj;
                        int size4 = zzamnVarPop.zzc.size();
                        int i12 = 0;
                        while (i12 < size4) {
                            zzamn zzamnVar3 = zzamnVarPop.zzc.get(i12);
                            if (zzamnVar3.zzaR == zzamp.zzO) {
                                zzarc zzarcVar3 = zzamnVar3.zzc(zzamp.zzA).zza;
                                zzarcVar3.zzi(i7);
                                int iZzf = zzamp.zzf(zzarcVar3.zzr());
                                zzana zzanaVar2 = sparseArray4.get(zzarcVar3.zzr());
                                if (zzanaVar2 == null) {
                                    zzanaVar2 = null;
                                } else {
                                    if ((iZzf & 1) != 0) {
                                        long jZzv = zzarcVar3.zzv();
                                        zzanj zzanjVar2 = zzanaVar2.zza;
                                        zzanjVar2.zzb = jZzv;
                                        zzanjVar2.zzc = jZzv;
                                    }
                                    zzamx zzamxVar = zzanaVar2.zzd;
                                    zzanaVar2.zza.zza = new zzamx((iZzf & 2) != 0 ? zzarcVar3.zzu() - 1 : zzamxVar.zza, (iZzf & 8) != 0 ? zzarcVar3.zzu() : zzamxVar.zzb, (iZzf & 16) != 0 ? zzarcVar3.zzu() : zzamxVar.zzc, (iZzf & 32) != 0 ? zzarcVar3.zzu() : zzamxVar.zzd);
                                }
                                if (zzanaVar2 == null) {
                                    zzamnVar = zzamnVarPop;
                                    sparseArray = sparseArray4;
                                    i = size4;
                                    i2 = i12;
                                    bArr = bArr4;
                                } else {
                                    zzanj zzanjVar3 = zzanaVar2.zza;
                                    long jZzv2 = zzanjVar3.zzr;
                                    zzanaVar2.zzb();
                                    if (zzamnVar3.zzc(zzamp.zzz) != null) {
                                        zzarc zzarcVar4 = zzamnVar3.zzc(zzamp.zzz).zza;
                                        zzarcVar4.zzi(i7);
                                        jZzv2 = zzamp.zze(zzarcVar4.zzr()) == z2 ? zzarcVar4.zzv() : zzarcVar4.zzp();
                                    }
                                    List<zzamo> list = zzamnVar3.zzb;
                                    int size5 = list.size();
                                    int i13 = 0;
                                    int i14 = 0;
                                    int i15 = 0;
                                    while (i15 < size5) {
                                        SparseArray<zzana> sparseArray5 = sparseArray4;
                                        zzamo zzamoVar2 = list.get(i15);
                                        int i16 = size4;
                                        long j4 = jZzv2;
                                        if (zzamoVar2.zzaR == zzamp.zzC) {
                                            zzarc zzarcVar5 = zzamoVar2.zza;
                                            zzarcVar5.zzi(12);
                                            int iZzu3 = zzarcVar5.zzu();
                                            if (iZzu3 > 0) {
                                                i13 += iZzu3;
                                                i14++;
                                            }
                                        }
                                        i15++;
                                        size4 = i16;
                                        sparseArray4 = sparseArray5;
                                        jZzv2 = j4;
                                    }
                                    sparseArray = sparseArray4;
                                    i = size4;
                                    long j5 = jZzv2;
                                    zzanaVar2.zzg = 0;
                                    zzanaVar2.zzf = 0;
                                    zzanaVar2.zze = 0;
                                    zzanj zzanjVar4 = zzanaVar2.zza;
                                    zzanjVar4.zzd = i14;
                                    zzanjVar4.zze = i13;
                                    int[] iArr3 = zzanjVar4.zzg;
                                    if (iArr3 == null || iArr3.length < i14) {
                                        zzanjVar4.zzf = new long[i14];
                                        zzanjVar4.zzg = new int[i14];
                                    }
                                    int[] iArr4 = zzanjVar4.zzh;
                                    if (iArr4 == null || iArr4.length < i13) {
                                        int i17 = (i13 * 125) / 100;
                                        zzanjVar4.zzh = new int[i17];
                                        zzanjVar4.zzi = new int[i17];
                                        zzanjVar4.zzj = new long[i17];
                                        zzanjVar4.zzk = new boolean[i17];
                                        zzanjVar4.zzm = new boolean[i17];
                                    }
                                    int i18 = 0;
                                    int i19 = 0;
                                    int i20 = 0;
                                    while (i18 < size5) {
                                        zzamo zzamoVar3 = list.get(i18);
                                        if (zzamoVar3.zzaR == zzamp.zzC) {
                                            int i21 = i20 + 1;
                                            zzarc zzarcVar6 = zzamoVar3.zza;
                                            zzarcVar6.zzi(8);
                                            int iZzf2 = zzamp.zzf(zzarcVar6.zzr());
                                            zzanh zzanhVar3 = zzanaVar2.zzc;
                                            zzanj zzanjVar5 = zzanaVar2.zza;
                                            zzamx zzamxVar2 = zzanjVar5.zza;
                                            zzanjVar5.zzg[i20] = zzarcVar6.zzu();
                                            long[] jArr2 = zzanjVar5.zzf;
                                            long j6 = zzanjVar5.zzb;
                                            jArr2[i20] = j6;
                                            if ((iZzf2 & 1) != 0) {
                                                jArr2[i20] = j6 + ((long) zzarcVar6.zzr());
                                            }
                                            int i22 = iZzf2 & 4;
                                            int iZzu4 = zzamxVar2.zzd;
                                            if (i22 != 0) {
                                                iZzu4 = zzarcVar6.zzu();
                                            }
                                            int i23 = iZzf2 & 256;
                                            int i24 = iZzf2 & 512;
                                            int i25 = iZzf2 & 1024;
                                            int i26 = iZzf2 & 2048;
                                            long[] jArr3 = zzanhVar3.zzi;
                                            if (jArr3 != null) {
                                                i4 = iZzu4;
                                                bArr3 = bArr4;
                                                if (jArr3.length == 1 && jArr3[0] == 0) {
                                                    jZzj = zzarj.zzj(zzanhVar3.zzj[0], 1000L, zzanhVar3.zzc);
                                                }
                                                iArr = zzanjVar5.zzh;
                                                iArr2 = zzanjVar5.zzi;
                                                jArr = zzanjVar5.zzj;
                                                zArr = zzanjVar5.zzk;
                                                int i27 = zzanhVar3.zzb;
                                                i5 = zzanjVar5.zzg[i20] + i19;
                                                j2 = zzanhVar3.zzc;
                                                if (i20 > 0) {
                                                    j3 = zzanjVar5.zzr;
                                                } else {
                                                    j3 = j5;
                                                }
                                                while (i19 < i5) {
                                                    if (i23 != 0) {
                                                        iZzu = zzarcVar6.zzu();
                                                    } else {
                                                        iZzu = zzamxVar2.zzb;
                                                    }
                                                    if (i24 != 0) {
                                                        iZzu2 = zzarcVar6.zzu();
                                                    } else {
                                                        iZzu2 = zzamxVar2.zzc;
                                                    }
                                                    if (i19 != 0) {
                                                        if (i25 != 0) {
                                                            iZzr = zzarcVar6.zzr();
                                                        } else {
                                                            iZzr = zzamxVar2.zzd;
                                                        }
                                                    } else if (i22 != 0) {
                                                        iZzr = i4;
                                                        i19 = 0;
                                                    } else {
                                                        i19 = 0;
                                                        if (i25 != 0) {
                                                            iZzr = zzarcVar6.zzr();
                                                        } else {
                                                            iZzr = zzamxVar2.zzd;
                                                        }
                                                    }
                                                    if (i26 != 0) {
                                                        iArr2[i19] = (int) (((long) (zzarcVar6.zzr() * 1000)) / j2);
                                                    } else {
                                                        iArr2[i19] = 0;
                                                    }
                                                    jArr[i19] = zzarj.zzj(j3, 1000L, j2) - jZzj;
                                                    iArr[i19] = iZzu2;
                                                    if (1 != (((iZzr >> 16) & 1) ^ 1)) {
                                                        z = false;
                                                    } else {
                                                        z = true;
                                                    }
                                                    zArr[i19] = z;
                                                    j3 += (long) iZzu;
                                                    i19++;
                                                    i5 = i5;
                                                    i22 = i22;
                                                    i23 = i23;
                                                    i24 = i24;
                                                    i25 = i25;
                                                }
                                                zzanjVar5.zzr = j3;
                                                i20 = i21;
                                                i19 = i5;
                                            } else {
                                                i4 = iZzu4;
                                                bArr3 = bArr4;
                                            }
                                            jZzj = 0;
                                            iArr = zzanjVar5.zzh;
                                            iArr2 = zzanjVar5.zzi;
                                            jArr = zzanjVar5.zzj;
                                            zArr = zzanjVar5.zzk;
                                            int i28 = zzanhVar3.zzb;
                                            i5 = zzanjVar5.zzg[i20] + i19;
                                            j2 = zzanhVar3.zzc;
                                            if (i20 > 0) {
                                                j3 = zzanjVar5.zzr;
                                            } else {
                                                j3 = j5;
                                            }
                                            while (i19 < i5) {
                                                if (i23 != 0) {
                                                    iZzu = zzarcVar6.zzu();
                                                } else {
                                                    iZzu = zzamxVar2.zzb;
                                                }
                                                if (i24 != 0) {
                                                    iZzu2 = zzarcVar6.zzu();
                                                } else {
                                                    iZzu2 = zzamxVar2.zzc;
                                                }
                                                if (i19 != 0) {
                                                    if (i25 != 0) {
                                                        iZzr = zzarcVar6.zzr();
                                                    } else {
                                                        iZzr = zzamxVar2.zzd;
                                                    }
                                                } else if (i22 != 0) {
                                                    iZzr = i4;
                                                    i19 = 0;
                                                } else {
                                                    i19 = 0;
                                                    if (i25 != 0) {
                                                        iZzr = zzarcVar6.zzr();
                                                    } else {
                                                        iZzr = zzamxVar2.zzd;
                                                    }
                                                }
                                                if (i26 != 0) {
                                                    iArr2[i19] = (int) (((long) (zzarcVar6.zzr() * 1000)) / j2);
                                                } else {
                                                    iArr2[i19] = 0;
                                                }
                                                jArr[i19] = zzarj.zzj(j3, 1000L, j2) - jZzj;
                                                iArr[i19] = iZzu2;
                                                if (1 != (((iZzr >> 16) & 1) ^ 1)) {
                                                    z = false;
                                                } else {
                                                    z = true;
                                                }
                                                zArr[i19] = z;
                                                j3 += (long) iZzu;
                                                i19++;
                                                i5 = i5;
                                                i22 = i22;
                                                i23 = i23;
                                                i24 = i24;
                                                i25 = i25;
                                            }
                                            zzanjVar5.zzr = j3;
                                            i20 = i21;
                                            i19 = i5;
                                        } else {
                                            bArr3 = bArr4;
                                            i12 = i12;
                                            zzamnVar3 = zzamnVar3;
                                            zzanjVar3 = zzanjVar3;
                                        }
                                        i18++;
                                        list = list;
                                        size5 = size5;
                                        zzamnVarPop = zzamnVarPop;
                                        i12 = i12;
                                        zzamnVar3 = zzamnVar3;
                                        zzanjVar3 = zzanjVar3;
                                        bArr4 = bArr3;
                                        zzanaVar2 = zzanaVar2;
                                    }
                                    zzamnVar = zzamnVarPop;
                                    byte[] bArr5 = bArr4;
                                    i2 = i12;
                                    zzanj zzanjVar6 = zzanjVar3;
                                    zzana zzanaVar3 = zzanaVar2;
                                    zzamo zzamoVarZzc = zzamnVar3.zzc(zzamp.zzaf);
                                    if (zzamoVarZzc != null) {
                                        zzanjVar = zzanjVar6;
                                        zzani zzaniVar = zzanaVar3.zzc.zzh[zzanjVar.zza.zza];
                                        zzarc zzarcVar7 = zzamoVarZzc.zza;
                                        int i29 = zzaniVar.zza;
                                        zzarcVar7.zzi(8);
                                        if ((zzamp.zzf(zzarcVar7.zzr()) & 1) == 1) {
                                            zzarcVar7.zzj(8);
                                        }
                                        int iZzl = zzarcVar7.zzl();
                                        int iZzu5 = zzarcVar7.zzu();
                                        int i30 = zzanjVar.zze;
                                        if (iZzu5 != i30) {
                                            StringBuilder sb = new StringBuilder(41);
                                            sb.append("Length mismatch: ");
                                            sb.append(iZzu5);
                                            sb.append(", ");
                                            sb.append(i30);
                                            throw new zzajw(sb.toString());
                                        }
                                        if (iZzl == 0) {
                                            boolean[] zArr2 = zzanjVar.zzm;
                                            i3 = 0;
                                            for (int i31 = 0; i31 < iZzu5; i31++) {
                                                int iZzl2 = zzarcVar7.zzl();
                                                i3 += iZzl2;
                                                zArr2[i31] = iZzl2 > i29;
                                            }
                                        } else {
                                            i3 = iZzl * iZzu5;
                                            Arrays.fill(zzanjVar.zzm, 0, iZzu5, iZzl > i29);
                                        }
                                        zzanjVar.zza(i3);
                                    } else {
                                        zzanjVar = zzanjVar6;
                                    }
                                    zzamo zzamoVarZzc2 = zzamnVar3.zzc(zzamp.zzag);
                                    if (zzamoVarZzc2 != null) {
                                        zzarc zzarcVar8 = zzamoVarZzc2.zza;
                                        zzarcVar8.zzi(8);
                                        int iZzr2 = zzarcVar8.zzr();
                                        if ((zzamp.zzf(iZzr2) & 1) == 1) {
                                            zzarcVar8.zzj(8);
                                        }
                                        int iZzu6 = zzarcVar8.zzu();
                                        if (iZzu6 != 1) {
                                            StringBuilder sb2 = new StringBuilder(40);
                                            sb2.append("Unexpected saio entry count: ");
                                            sb2.append(iZzu6);
                                            throw new zzajw(sb2.toString());
                                        }
                                        zzanjVar.zzc += zzamp.zze(iZzr2) == 0 ? zzarcVar8.zzp() : zzarcVar8.zzv();
                                    }
                                    zzamo zzamoVarZzc3 = zzamnVar3.zzc(zzamp.zzak);
                                    if (zzamoVarZzc3 != null) {
                                        zzc(zzamoVarZzc3.zza, 0, zzanjVar);
                                    }
                                    zzamo zzamoVarZzc4 = zzamnVar3.zzc(zzamp.zzah);
                                    zzamo zzamoVarZzc5 = zzamnVar3.zzc(zzamp.zzai);
                                    if (zzamoVarZzc4 != null && zzamoVarZzc5 != null) {
                                        zzarc zzarcVar9 = zzamoVarZzc4.zza;
                                        zzarc zzarcVar10 = zzamoVarZzc5.zza;
                                        zzarcVar9.zzi(8);
                                        int iZzr3 = zzarcVar9.zzr();
                                        if (zzarcVar9.zzr() == zzb) {
                                            if (zzamp.zze(iZzr3) == 1) {
                                                zzarcVar9.zzj(4);
                                            }
                                            if (zzarcVar9.zzr() != 1) {
                                                throw new zzajw("Entry count in sbgp != 1 (unsupported).");
                                            }
                                            zzarcVar10.zzi(8);
                                            int iZzr4 = zzarcVar10.zzr();
                                            if (zzarcVar10.zzr() == zzb) {
                                                int iZze = zzamp.zze(iZzr4);
                                                if (iZze == 1) {
                                                    if (zzarcVar10.zzp() == 0) {
                                                        throw new zzajw("Variable length decription in sgpd found (unsupported)");
                                                    }
                                                } else if (iZze >= 2) {
                                                    zzarcVar10.zzj(4);
                                                }
                                                if (zzarcVar10.zzp() != 1) {
                                                    throw new zzajw("Entry count in sgpd != 1 (unsupported).");
                                                }
                                                zzarcVar10.zzj(2);
                                                if (zzarcVar10.zzl() == 1) {
                                                    int iZzl3 = zzarcVar10.zzl();
                                                    byte[] bArr6 = new byte[16];
                                                    zzarcVar10.zzk(bArr6, 0, 16);
                                                    zzanjVar.zzl = true;
                                                    zzanjVar.zzn = new zzani(true, iZzl3, bArr6);
                                                }
                                            }
                                        }
                                    }
                                    int size6 = zzamnVar3.zzb.size();
                                    int i32 = 0;
                                    while (i32 < size6) {
                                        zzamo zzamoVar4 = zzamnVar3.zzb.get(i32);
                                        if (zzamoVar4.zzaR == zzamp.zzaj) {
                                            zzarc zzarcVar11 = zzamoVar4.zza;
                                            zzarcVar11.zzi(8);
                                            bArr2 = bArr5;
                                            zzarcVar11.zzk(bArr2, 0, 16);
                                            if (Arrays.equals(bArr2, zzc)) {
                                                zzc(zzarcVar11, 16, zzanjVar);
                                            }
                                        } else {
                                            bArr2 = bArr5;
                                        }
                                        i32++;
                                        bArr5 = bArr2;
                                    }
                                    bArr = bArr5;
                                    i7 = 8;
                                }
                            } else {
                                zzamnVar = zzamnVarPop;
                                sparseArray = sparseArray4;
                                i = size4;
                                i2 = i12;
                                bArr = bArr4;
                            }
                            z2 = true;
                            bArr4 = bArr;
                            size4 = i;
                            sparseArray4 = sparseArray;
                            zzamnVarPop = zzamnVar;
                            i12 = i2 + 1;
                        }
                        zzalq zzalqVarZzh2 = zzh(zzamnVarPop.zzb);
                        if (zzalqVarZzh2 != null) {
                            zzanbVar = this;
                            int size7 = zzanbVar.zzd.size();
                            for (int i33 = 0; i33 < size7; i33++) {
                                zzana zzanaVarValueAt = zzanbVar.zzd.valueAt(i33);
                                zzanaVarValueAt.zzb.zza(zzanaVarValueAt.zzc.zzf.zzi(zzalqVarZzh2));
                            }
                        }
                    } else {
                        zzanbVar = zzanbVar2;
                        if (!zzanbVar.zzk.isEmpty()) {
                            zzanbVar.zzk.peek().zzb(zzamnVarPop);
                        }
                    }
                    zzanbVar2 = zzanbVar;
                }
            }
        }
        zza();
    }

    private static void zzc(zzarc zzarcVar, int i, zzanj zzanjVar) throws zzajw {
        zzarcVar.zzi(i + 8);
        int iZzf = zzamp.zzf(zzarcVar.zzr());
        if ((iZzf & 1) != 0) {
            throw new zzajw("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iZzf & 2) != 0;
        int iZzu = zzarcVar.zzu();
        int i2 = zzanjVar.zze;
        if (iZzu == i2) {
            Arrays.fill(zzanjVar.zzm, 0, iZzu, z);
            zzanjVar.zza(zzarcVar.zzd());
            zzarcVar.zzk(zzanjVar.zzp.zza, 0, zzanjVar.zzo);
            zzanjVar.zzp.zzi(0);
            zzanjVar.zzq = false;
            return;
        }
        StringBuilder sb = new StringBuilder(41);
        sb.append("Length mismatch: ");
        sb.append(iZzu);
        sb.append(", ");
        sb.append(i2);
        throw new zzajw(sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    private static zzalq zzh(List<zzamo> list) {
        Pair pairCreate;
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            zzamo zzamoVar = list.get(i);
            if (zzamoVar.zzaR == zzamp.zzX) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = zzamoVar.zza.zza;
                zzarc zzarcVar = new zzarc(bArr);
                if (zzarcVar.zze() < 32) {
                    pairCreate = null;
                } else {
                    zzarcVar.zzi(0);
                    if (zzarcVar.zzr() == zzarcVar.zzd() + 4 && zzarcVar.zzr() == zzamp.zzX) {
                        int iZze = zzamp.zze(zzarcVar.zzr());
                        if (iZze > 1) {
                            StringBuilder sb = new StringBuilder(37);
                            sb.append("Unsupported pssh version: ");
                            sb.append(iZze);
                            Log.w("PsshAtomUtil", sb.toString());
                        } else {
                            UUID uuid = new UUID(zzarcVar.zzs(), zzarcVar.zzs());
                            if (iZze == 1) {
                                zzarcVar.zzj(zzarcVar.zzu() * 16);
                            }
                            int iZzu = zzarcVar.zzu();
                            if (iZzu == zzarcVar.zzd()) {
                                byte[] bArr2 = new byte[iZzu];
                                zzarcVar.zzk(bArr2, 0, iZzu);
                                pairCreate = Pair.create(uuid, bArr2);
                            }
                        }
                        pairCreate = null;
                    } else {
                        pairCreate = null;
                    }
                }
                UUID uuid2 = pairCreate == null ? null : (UUID) pairCreate.first;
                if (uuid2 == null) {
                    Log.w("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new zzalp(uuid2, MimeTypes.VIDEO_MP4, bArr, false));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new zzalq(arrayList);
    }

    @Override // com.google.android.gms.internal.ads.zzalu
    public final void zzd(zzalv zzalvVar) {
        this.zzx = zzalvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzalu
    public final void zze(long j, long j2) {
        int size = this.zzd.size();
        for (int i = 0; i < size; i++) {
            this.zzd.valueAt(i).zzb();
        }
        this.zzl.clear();
        this.zzk.clear();
        zza();
    }

    @Override // com.google.android.gms.internal.ads.zzalu
    public final boolean zzf(zzalt zzaltVar) throws InterruptedException, IOException {
        return zzang.zza(zzaltVar);
    }

    @Override // com.google.android.gms.internal.ads.zzalu
    public final int zzg(zzalt zzaltVar, zzalz zzalzVar) throws InterruptedException, IOException {
        zzani zzaniVar;
        zzamc zzamcVar;
        int i;
        long jZzv;
        long jZzv2;
        zzalt zzaltVar2 = zzaltVar;
        while (true) {
            int i2 = this.zzm;
            int i3 = 0;
            if (i2 == 0) {
                if (this.zzp == 0) {
                    if (!zzaltVar2.zzb(this.zzi.zza, 0, 8, true)) {
                        return -1;
                    }
                    this.zzp = 8;
                    this.zzi.zzi(0);
                    this.zzo = this.zzi.zzp();
                    this.zzn = this.zzi.zzr();
                }
                long jZzv3 = this.zzo;
                if (jZzv3 == 1) {
                    zzaltVar2.zzb(this.zzi.zza, 8, 8, false);
                    this.zzp += 8;
                    jZzv3 = this.zzi.zzv();
                    this.zzo = jZzv3;
                }
                if (jZzv3 < this.zzp) {
                    throw new zzajw("Atom size less than header length (unsupported).");
                }
                long jZzh = zzaltVar.zzh() - ((long) this.zzp);
                if (this.zzn == zzamp.zzN) {
                    int size = this.zzd.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        zzanj zzanjVar = this.zzd.valueAt(i4).zza;
                        zzanjVar.zzc = jZzh;
                        zzanjVar.zzb = jZzh;
                    }
                }
                if (this.zzn == zzamp.zzk) {
                    this.zzt = null;
                    this.zzr = jZzh + this.zzo;
                    if (!this.zzy) {
                        this.zzx.zzc(new zzama(this.zzs));
                        this.zzy = true;
                    }
                    this.zzm = 2;
                } else {
                    int i5 = this.zzn;
                    if (i5 == zzamp.zzE || i5 == zzamp.zzG || i5 == zzamp.zzH || i5 == zzamp.zzI || i5 == zzamp.zzJ || i5 == zzamp.zzN || i5 == zzamp.zzO || i5 == zzamp.zzP || i5 == zzamp.zzS) {
                        long jZzh2 = (zzaltVar.zzh() + this.zzo) - 8;
                        this.zzk.add(new zzamn(this.zzn, jZzh2));
                        if (this.zzo == this.zzp) {
                            zzb(jZzh2);
                        } else {
                            zza();
                        }
                    } else {
                        int i6 = this.zzn;
                        if (i6 == zzamp.zzV || i6 == zzamp.zzU || i6 == zzamp.zzF || i6 == zzamp.zzD || i6 == zzamp.zzW || i6 == zzamp.zzz || i6 == zzamp.zzA || i6 == zzamp.zzR || i6 == zzamp.zzB || i6 == zzamp.zzC || i6 == zzamp.zzX || i6 == zzamp.zzaf || i6 == zzamp.zzag || i6 == zzamp.zzak || i6 == zzamp.zzaj || i6 == zzamp.zzah || i6 == zzamp.zzai || i6 == zzamp.zzT || i6 == zzamp.zzQ || i6 == zzamp.zzaI) {
                            if (this.zzp != 8) {
                                throw new zzajw("Leaf atom defines extended atom size (unsupported).");
                            }
                            long j = this.zzo;
                            if (j > 2147483647L) {
                                throw new zzajw("Leaf atom with length > 2147483647 (unsupported).");
                            }
                            this.zzq = new zzarc((int) j);
                            System.arraycopy(this.zzi.zza, 0, this.zzq.zza, 0, 8);
                            this.zzm = 1;
                        } else {
                            if (this.zzo > 2147483647L) {
                                throw new zzajw("Skipping atom with length > 2147483647 (unsupported).");
                            }
                            this.zzq = null;
                            this.zzm = 1;
                        }
                    }
                }
            } else if (i2 != 1) {
                long j2 = Long.MAX_VALUE;
                if (i2 != 2) {
                    if (i2 == 3) {
                        if (this.zzt == null) {
                            SparseArray<zzana> sparseArray = this.zzd;
                            int size2 = sparseArray.size();
                            zzana zzanaVar = null;
                            for (int i7 = 0; i7 < size2; i7++) {
                                zzana zzanaVarValueAt = sparseArray.valueAt(i7);
                                int i8 = zzanaVarValueAt.zzg;
                                zzanj zzanjVar2 = zzanaVarValueAt.zza;
                                if (i8 != zzanjVar2.zzd) {
                                    long j3 = zzanjVar2.zzf[i8];
                                    if (j3 < j2) {
                                        zzanaVar = zzanaVarValueAt;
                                        j2 = j3;
                                    }
                                }
                            }
                            if (zzanaVar == null) {
                                int iZzh = (int) (this.zzr - zzaltVar.zzh());
                                if (iZzh < 0) {
                                    throw new zzajw("Offset to end of mdat was negative.");
                                }
                                zzaltVar2.zzd(iZzh, false);
                                zza();
                            } else {
                                int iZzh2 = (int) (zzanaVar.zza.zzf[zzanaVar.zzg] - zzaltVar.zzh());
                                if (iZzh2 < 0) {
                                    Log.w("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                                    iZzh2 = 0;
                                }
                                zzaltVar2.zzd(iZzh2, false);
                                this.zzt = zzanaVar;
                            }
                        }
                        zzana zzanaVar2 = this.zzt;
                        zzanj zzanjVar3 = zzanaVar2.zza;
                        int[] iArr = zzanjVar3.zzh;
                        int i9 = zzanaVar2.zze;
                        int i10 = iArr[i9];
                        this.zzu = i10;
                        if (zzanjVar3.zzl) {
                            zzarc zzarcVar = zzanjVar3.zzp;
                            int i11 = zzanjVar3.zza.zza;
                            zzani zzaniVar2 = zzanjVar3.zzn;
                            if (zzaniVar2 == null) {
                                zzaniVar2 = zzanaVar2.zzc.zzh[i11];
                            }
                            int i12 = zzaniVar2.zza;
                            boolean z = zzanjVar3.zzm[i9];
                            zzarc zzarcVar2 = this.zzh;
                            zzarcVar2.zza[0] = (byte) ((true != z ? 0 : 128) | i12);
                            zzarcVar2.zzi(0);
                            zzamd zzamdVar = zzanaVar2.zzb;
                            zzamdVar.zzb(this.zzh, 1);
                            zzamdVar.zzb(zzarcVar, i12);
                            if (z) {
                                int iZzm = zzarcVar.zzm();
                                zzarcVar.zzj(-2);
                                int i13 = (iZzm * 6) + 2;
                                zzamdVar.zzb(zzarcVar, i13);
                                i = i12 + 1 + i13;
                            } else {
                                i = i12 + 1;
                            }
                            this.zzv = i;
                            i10 = this.zzu + i;
                            this.zzu = i10;
                        } else {
                            this.zzv = 0;
                        }
                        if (this.zzt.zzc.zzg == 1) {
                            this.zzu = i10 - 8;
                            zzaltVar2.zzd(8, false);
                        }
                        this.zzm = 4;
                        this.zzw = 0;
                    }
                    zzana zzanaVar3 = this.zzt;
                    zzanj zzanjVar4 = zzanaVar3.zza;
                    zzanh zzanhVar = zzanaVar3.zzc;
                    zzamd zzamdVar2 = zzanaVar3.zzb;
                    int i14 = zzanaVar3.zze;
                    int i15 = zzanhVar.zzk;
                    if (i15 == 0) {
                        while (true) {
                            int i16 = this.zzv;
                            int i17 = this.zzu;
                            if (i16 >= i17) {
                                break;
                            }
                            this.zzv += zzamdVar2.zzd(zzaltVar2, i17 - i16, false);
                        }
                    } else {
                        byte[] bArr = this.zzf.zza;
                        bArr[0] = 0;
                        bArr[1] = 0;
                        bArr[2] = 0;
                        int i18 = i15 + 1;
                        int i19 = 4 - i15;
                        while (this.zzv < this.zzu) {
                            int i20 = this.zzw;
                            if (i20 == 0) {
                                zzaltVar2.zzb(bArr, i19, i18, false);
                                this.zzf.zzi(0);
                                this.zzw = this.zzf.zzu() - 1;
                                this.zze.zzi(0);
                                zzamdVar2.zzb(this.zze, 4);
                                zzamdVar2.zzb(this.zzf, 1);
                                this.zzv += 5;
                                this.zzu += i19;
                            } else {
                                int iZzd = zzamdVar2.zzd(zzaltVar2, i20, false);
                                this.zzv += iZzd;
                                this.zzw -= iZzd;
                            }
                        }
                    }
                    long j4 = (zzanjVar4.zzj[i14] + ((long) zzanjVar4.zzi[i14])) * 1000;
                    boolean z2 = zzanjVar4.zzl;
                    int i21 = (true != z2 ? 0 : 1073741824) | (zzanjVar4.zzk[i14] ? 1 : 0);
                    if (z2) {
                        zzaniVar = zzanjVar4.zzn;
                        if (zzaniVar == null) {
                            zzaniVar = zzanhVar.zzh[zzanjVar4.zza.zza];
                        }
                        zzana zzanaVar4 = this.zzt;
                        zzamcVar = zzaniVar != zzanaVar4.zzi ? new zzamc(1, zzaniVar.zzb) : zzanaVar4.zzh;
                    } else {
                        zzaniVar = null;
                        zzamcVar = null;
                    }
                    zzana zzanaVar5 = this.zzt;
                    zzanaVar5.zzh = zzamcVar;
                    zzanaVar5.zzi = zzaniVar;
                    zzamdVar2.zzc(j4, i21, this.zzu, 0, zzamcVar);
                    if (!this.zzl.isEmpty()) {
                        zzamz zzamzVarRemoveFirst = this.zzl.removeFirst();
                        int i22 = zzamzVarRemoveFirst.zzb;
                        long j5 = zzamzVarRemoveFirst.zza;
                        throw null;
                    }
                    zzana zzanaVar6 = this.zzt;
                    zzanaVar6.zze++;
                    int i23 = zzanaVar6.zzf + 1;
                    zzanaVar6.zzf = i23;
                    int[] iArr2 = zzanjVar4.zzg;
                    int i24 = zzanaVar6.zzg;
                    if (i23 == iArr2[i24]) {
                        zzanaVar6.zzg = i24 + 1;
                        zzanaVar6.zzf = 0;
                        this.zzt = null;
                    }
                    this.zzm = 3;
                    return 0;
                }
                int size3 = this.zzd.size();
                zzana zzanaVarValueAt2 = null;
                for (int i25 = 0; i25 < size3; i25++) {
                    zzanj zzanjVar5 = this.zzd.valueAt(i25).zza;
                    if (zzanjVar5.zzq) {
                        long j6 = zzanjVar5.zzc;
                        if (j6 < j2) {
                            zzanaVarValueAt2 = this.zzd.valueAt(i25);
                            j2 = j6;
                        }
                    }
                }
                if (zzanaVarValueAt2 == null) {
                    this.zzm = 3;
                } else {
                    int iZzh3 = (int) (j2 - zzaltVar.zzh());
                    if (iZzh3 < 0) {
                        throw new zzajw("Offset to encryption data was negative.");
                    }
                    zzaltVar2.zzd(iZzh3, false);
                    zzanj zzanjVar6 = zzanaVarValueAt2.zza;
                    zzaltVar2.zzb(zzanjVar6.zzp.zza, 0, zzanjVar6.zzo, false);
                    zzanjVar6.zzp.zzi(0);
                    zzanjVar6.zzq = false;
                }
            } else {
                int i26 = ((int) this.zzo) - this.zzp;
                zzarc zzarcVar3 = this.zzq;
                if (zzarcVar3 != null) {
                    zzaltVar2.zzb(zzarcVar3.zza, 8, i26, false);
                    zzamo zzamoVar = new zzamo(this.zzn, this.zzq);
                    long jZzh3 = zzaltVar.zzh();
                    if (this.zzk.isEmpty()) {
                        if (zzamoVar.zzaR == zzamp.zzD) {
                            zzarc zzarcVar4 = zzamoVar.zza;
                            zzarcVar4.zzi(8);
                            int iZzr = zzarcVar4.zzr();
                            zzarcVar4.zzj(4);
                            long jZzp = zzarcVar4.zzp();
                            if (zzamp.zze(iZzr) == 0) {
                                jZzv = zzarcVar4.zzp();
                                jZzv2 = zzarcVar4.zzp();
                            } else {
                                jZzv = zzarcVar4.zzv();
                                jZzv2 = zzarcVar4.zzv();
                            }
                            long j7 = jZzh3 + jZzv2;
                            long j8 = jZzv;
                            long jZzj = zzarj.zzj(j8, 1000000L, jZzp);
                            zzarcVar4.zzj(2);
                            int iZzm2 = zzarcVar4.zzm();
                            int[] iArr3 = new int[iZzm2];
                            long[] jArr = new long[iZzm2];
                            long[] jArr2 = new long[iZzm2];
                            long[] jArr3 = new long[iZzm2];
                            long jZzj2 = jZzj;
                            while (i3 < iZzm2) {
                                int iZzr2 = zzarcVar4.zzr();
                                if ((iZzr2 & Integer.MIN_VALUE) != 0) {
                                    throw new zzajw("Unhandled indirect reference");
                                }
                                long jZzp2 = zzarcVar4.zzp();
                                iArr3[i3] = iZzr2 & Integer.MAX_VALUE;
                                jArr[i3] = j7;
                                jArr3[i3] = jZzj2;
                                j8 += jZzp2;
                                int i27 = iZzm2;
                                long[] jArr4 = jArr2;
                                long[] jArr5 = jArr3;
                                jZzj2 = zzarj.zzj(j8, 1000000L, jZzp);
                                jArr4[i3] = jZzj2 - jArr5[i3];
                                zzarcVar4.zzj(4);
                                j7 += (long) iArr3[i3];
                                i3++;
                                jArr = jArr;
                                jArr3 = jArr5;
                                jArr2 = jArr4;
                                iZzm2 = i27;
                            }
                            Pair pairCreate = Pair.create(Long.valueOf(jZzj), new zzals(iArr3, jArr, jArr2, jArr3));
                            ((Long) pairCreate.first).longValue();
                            this.zzx.zzc((zzamb) pairCreate.second);
                            this.zzy = true;
                        }
                        zzaltVar2 = zzaltVar;
                    } else {
                        this.zzk.peek().zza(zzamoVar);
                    }
                } else {
                    zzaltVar2.zzd(i26, false);
                }
                zzb(zzaltVar.zzh());
            }
        }
    }

    public zzanb(int i, zzarg zzargVar, zzanh zzanhVar) {
        this.zzi = new zzarc(16);
        this.zze = new zzarc(zzara.zza);
        this.zzf = new zzarc(5);
        this.zzg = new zzarc();
        this.zzh = new zzarc(1);
        this.zzj = new byte[16];
        this.zzk = new Stack<>();
        this.zzl = new LinkedList<>();
        this.zzd = new SparseArray<>();
        this.zzs = C.TIME_UNSET;
        zza();
    }
}
