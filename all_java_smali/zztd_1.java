package com.google.android.gms.internal.ads;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zztd implements zzpr {
    public static final zzpx zza = zzta.zza;
    private static final byte[] zzb = {-94, 57, 79, 82, 90, -101, 79, Ascii.DC4, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final zzjq zzc;
    private int zzA;
    private int zzB;
    private boolean zzC;
    private zzpu zzD;
    private zzqq[] zzE;
    private zzqq[] zzF;
    private boolean zzG;
    private final List<zzjq> zzd;
    private final SparseArray<zztc> zze;
    private final zzahd zzf;
    private final zzahd zzg;
    private final zzahd zzh;
    private final byte[] zzi;
    private final zzahd zzj;
    private final zzxy zzk;
    private final zzahd zzl;
    private final ArrayDeque<zzso> zzm;
    private final ArrayDeque<zztb> zzn;
    private int zzo;
    private int zzp;
    private long zzq;
    private int zzr;
    private zzahd zzs;
    private long zzt;
    private int zzu;
    private long zzv;
    private long zzw;
    private long zzx;
    private zztc zzy;
    private int zzz;

    static {
        zzjp zzjpVar = new zzjp();
        zzjpVar.zzj(MimeTypes.APPLICATION_EMSG);
        zzc = zzjpVar.zzD();
    }

    public zztd() {
        this(0, null);
    }

    private final void zza() {
        this.zzo = 0;
        this.zzr = 0;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0351 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0353  */
    /* JADX WARN: Code duplicated, block: B:120:0x0358  */
    /* JADX WARN: Code duplicated, block: B:123:0x035f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0368  */
    /* JADX WARN: Code duplicated, block: B:127:0x0371  */
    /* JADX WARN: Code duplicated, block: B:128:0x037a  */
    /* JADX WARN: Code duplicated, block: B:130:0x037e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x0380  */
    /* JADX WARN: Code duplicated, block: B:132:0x0384  */
    /* JADX WARN: Code duplicated, block: B:133:0x0385 A[PHI: r8
      0x0385: PHI (r8v29 int) = (r8v27 int), (r8v30 int) binds: [B:129:0x037c, B:132:0x0384] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:135:0x0389  */
    /* JADX WARN: Code duplicated, block: B:136:0x039e  */
    /* JADX WARN: Code duplicated, block: B:139:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:140:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:143:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:144:0x03d4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r39v0 */
    /* JADX WARN: Type inference failed for: r39v1 */
    /* JADX WARN: Type inference failed for: r39v2 */
    /* JADX WARN: Type inference failed for: r4v25, types: [com.google.android.gms.internal.ads.zztc] */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v55, types: [com.google.android.gms.internal.ads.zztc] */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r5v15, types: [com.google.android.gms.internal.ads.zztc] */
    /* JADX WARN: Type inference failed for: r5v16, types: [com.google.android.gms.internal.ads.zztc] */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    private final void zzb(long j) throws zzkr {
        zztd zztdVar;
        SparseArray<zztc> sparseArray;
        zzso zzsoVar;
        int i;
        String str;
        int i2;
        byte[] bArr;
        ?? r5;
        int i3;
        byte[] bArr2;
        byte[] bArr3;
        int i4;
        boolean z;
        zzto zztoVar;
        ?? r4;
        int i5;
        long jZzG;
        int[] iArr;
        int[] iArr2;
        long[] jArr;
        boolean[] zArr;
        int i6;
        ?? r39;
        long j2;
        long j3;
        int iZzv;
        int iZzv2;
        int i7;
        int iZzv3;
        long jZzG2;
        ?? r6;
        boolean z2;
        final zztd zztdVar2 = this;
        while (!zztdVar2.zzm.isEmpty() && zztdVar2.zzm.peek().zza == j) {
            zzso zzsoVarPop = zztdVar2.zzm.pop();
            int i8 = zzsoVarPop.zzd;
            int i9 = 12;
            String str2 = null;
            int i10 = 8;
            if (i8 == 1836019574) {
                zzor zzorVarZzi = zzi(zzsoVarPop.zzb);
                zzso zzsoVarZzd = zzsoVarPop.zzd(Atom.TYPE_mvex);
                if (zzsoVarZzd == null) {
                    throw null;
                }
                SparseArray sparseArray2 = new SparseArray();
                int size = zzsoVarZzd.zzb.size();
                long jZzt = C.TIME_UNSET;
                int i11 = 0;
                while (i11 < size) {
                    zzsp zzspVar = zzsoVarZzd.zzb.get(i11);
                    int i12 = zzspVar.zzd;
                    if (i12 == 1953654136) {
                        zzahd zzahdVar = zzspVar.zza;
                        zzahdVar.zzh(i9);
                        Pair pairCreate = Pair.create(Integer.valueOf(zzahdVar.zzv()), new zzsy(zzahdVar.zzv() - 1, zzahdVar.zzv(), zzahdVar.zzv(), zzahdVar.zzv()));
                        sparseArray2.put(((Integer) pairCreate.first).intValue(), (zzsy) pairCreate.second);
                    } else if (i12 == 1835362404) {
                        zzahd zzahdVar2 = zzspVar.zza;
                        zzahdVar2.zzh(8);
                        jZzt = zzsq.zze(zzahdVar2.zzv()) == 0 ? zzahdVar2.zzt() : zzahdVar2.zzD();
                    }
                    i11++;
                    i9 = 12;
                }
                List<zztp> listZza = zzsx.zza(zzsoVarPop, new zzqg(), jZzt, zzorVarZzi, false, false, new zzfei(zztdVar2) { // from class: com.google.android.gms.internal.ads.zzsz
                    private final zztd zza;

                    {
                        this.zza = zztdVar2;
                    }

                    @Override // com.google.android.gms.internal.ads.zzfei
                    public final Object apply(Object obj) {
                        return (zztm) obj;
                    }
                });
                int size2 = listZza.size();
                if (zztdVar2.zze.size() == 0) {
                    for (int i13 = 0; i13 < size2; i13++) {
                        zztp zztpVar = listZza.get(i13);
                        zztm zztmVar = zztpVar.zza;
                        zztdVar2.zze.put(zztmVar.zza, new zztc(zztdVar2.zzD.zzbi(i13, zztmVar.zzb), zztpVar, zzj(sparseArray2, zztmVar.zza)));
                        zztdVar2.zzw = Math.max(zztdVar2.zzw, zztmVar.zze);
                    }
                    zztdVar2.zzD.zzbj();
                } else {
                    zzafs.zzd(zztdVar2.zze.size() == size2);
                    for (int i14 = 0; i14 < size2; i14++) {
                        zztp zztpVar2 = listZza.get(i14);
                        zztm zztmVar2 = zztpVar2.zza;
                        zztdVar2.zze.get(zztmVar2.zza).zza(zztpVar2, zzj(sparseArray2, zztmVar2.zza));
                    }
                }
            } else {
                if (i8 == 1836019558) {
                    SparseArray<zztc> sparseArray3 = zztdVar2.zze;
                    byte[] bArr4 = zztdVar2.zzi;
                    int size3 = zzsoVarPop.zzc.size();
                    int i15 = 0;
                    while (i15 < size3) {
                        zzso zzsoVar2 = zzsoVarPop.zzc.get(i15);
                        if (zzsoVar2.zzd == 1953653094) {
                            zzsp zzspVarZzc = zzsoVar2.zzc(Atom.TYPE_tfhd);
                            if (zzspVarZzc == null) {
                                throw str2;
                            }
                            zzahd zzahdVar3 = zzspVarZzc.zza;
                            zzahdVar3.zzh(i10);
                            int iZzv4 = zzahdVar3.zzv() & ViewCompat.MEASURED_SIZE_MASK;
                            zztc zztcVarValueAt = sparseArray3.size() == 1 ? sparseArray3.valueAt(0) : sparseArray3.get(zzahdVar3.zzv());
                            if (zztcVarValueAt == null) {
                                r5 = str2;
                            } else {
                                if ((iZzv4 & 1) != 0) {
                                    long jZzD = zzahdVar3.zzD();
                                    zzto zztoVar2 = zztcVarValueAt.zzb;
                                    zztoVar2.zzb = jZzD;
                                    zztoVar2.zzc = jZzD;
                                }
                                zzsy zzsyVar = zztcVarValueAt.zze;
                                zztcVarValueAt.zzb.zza = new zzsy((iZzv4 & 2) != 0 ? zzahdVar3.zzv() - 1 : zzsyVar.zza, (iZzv4 & 8) != 0 ? zzahdVar3.zzv() : zzsyVar.zzb, (iZzv4 & 16) != 0 ? zzahdVar3.zzv() : zzsyVar.zzc, (iZzv4 & 32) != 0 ? zzahdVar3.zzv() : zzsyVar.zzd);
                                r5 = zztcVarValueAt;
                            }
                            if (r5 == 0) {
                                sparseArray = sparseArray3;
                                zzsoVar = zzsoVarPop;
                                bArr = bArr4;
                                i = size3;
                                i2 = i15;
                                str = null;
                            } else {
                                zzto zztoVar3 = r5.zzb;
                                long j4 = zztoVar3.zzq;
                                boolean z3 = zztoVar3.zzr;
                                r5.zzb();
                                zztc.zzj(r5, true);
                                zzsp zzspVarZzc2 = zzsoVar2.zzc(Atom.TYPE_tfdt);
                                if (zzspVarZzc2 != null) {
                                    zzahd zzahdVar4 = zzspVarZzc2.zza;
                                    zzahdVar4.zzh(i10);
                                    zztoVar3.zzq = zzsq.zze(zzahdVar4.zzv()) == 1 ? zzahdVar4.zzD() : zzahdVar4.zzt();
                                    zztoVar3.zzr = true;
                                } else {
                                    zztoVar3.zzq = j4;
                                    zztoVar3.zzr = z3;
                                }
                                List<zzsp> list = zzsoVar2.zzb;
                                int size4 = list.size();
                                int i16 = 0;
                                int i17 = 0;
                                int i18 = 0;
                                while (true) {
                                    i3 = Atom.TYPE_trun;
                                    if (i16 >= size4) {
                                        break;
                                    }
                                    zzsp zzspVar2 = list.get(i16);
                                    SparseArray<zztc> sparseArray4 = sparseArray3;
                                    if (zzspVar2.zzd == 1953658222) {
                                        zzahd zzahdVar5 = zzspVar2.zza;
                                        zzahdVar5.zzh(12);
                                        int iZzB = zzahdVar5.zzB();
                                        if (iZzB > 0) {
                                            i18 += iZzB;
                                            i17++;
                                        }
                                    }
                                    i16++;
                                    sparseArray3 = sparseArray4;
                                }
                                sparseArray = sparseArray3;
                                r5.zzh = 0;
                                r5.zzg = 0;
                                r5.zzf = 0;
                                zzto zztoVar4 = r5.zzb;
                                zztoVar4.zzd = i17;
                                zztoVar4.zze = i18;
                                if (zztoVar4.zzg.length < i17) {
                                    zztoVar4.zzf = new long[i17];
                                    zztoVar4.zzg = new int[i17];
                                }
                                if (zztoVar4.zzh.length < i18) {
                                    int i19 = (i18 * 125) / 100;
                                    zztoVar4.zzh = new int[i19];
                                    zztoVar4.zzi = new int[i19];
                                    zztoVar4.zzj = new long[i19];
                                    zztoVar4.zzk = new boolean[i19];
                                    zztoVar4.zzm = new boolean[i19];
                                }
                                int i20 = 0;
                                int i21 = 0;
                                int i22 = 0;
                                ?? r7 = r5;
                                while (i20 < size4) {
                                    zzsp zzspVar3 = list.get(i20);
                                    if (zzspVar3.zzd == i3) {
                                        int i23 = i22 + 1;
                                        zzahd zzahdVar6 = zzspVar3.zza;
                                        zzahdVar6.zzh(8);
                                        int iZzv5 = zzahdVar6.zzv() & ViewCompat.MEASURED_SIZE_MASK;
                                        zztm zztmVar3 = r7.zzd.zza;
                                        zzto zztoVar5 = r7.zzb;
                                        zzsy zzsyVar2 = zztoVar5.zza;
                                        int i24 = zzaht.zza;
                                        zztoVar5.zzg[i22] = zzahdVar6.zzB();
                                        long[] jArr2 = zztoVar5.zzf;
                                        long j5 = zztoVar5.zzb;
                                        jArr2[i22] = j5;
                                        if ((iZzv5 & 1) != 0) {
                                            jArr2[i22] = j5 + ((long) zzahdVar6.zzv());
                                        }
                                        int i25 = iZzv5 & 4;
                                        int iZzv6 = zzsyVar2.zzd;
                                        if (i25 != 0) {
                                            iZzv6 = zzahdVar6.zzv();
                                        }
                                        int i26 = iZzv5 & 256;
                                        int i27 = iZzv5 & 512;
                                        int i28 = iZzv5 & 1024;
                                        int i29 = iZzv5 & 2048;
                                        long[] jArr3 = zztmVar3.zzh;
                                        if (jArr3 != null) {
                                            i5 = iZzv6;
                                            zztoVar = zztoVar3;
                                            if (jArr3.length == 1 && jArr3[0] == 0) {
                                                jZzG = zzaht.zzG(((long[]) zzaht.zzd(zztmVar3.zzi))[0], 1000000L, zztmVar3.zzc);
                                            }
                                            iArr = zztoVar5.zzh;
                                            iArr2 = zztoVar5.zzi;
                                            jArr = zztoVar5.zzj;
                                            zArr = zztoVar5.zzk;
                                            i6 = zztoVar5.zzg[i22] + i21;
                                            r39 = r7;
                                            j2 = zztmVar3.zzc;
                                            j3 = zztoVar5.zzq;
                                            while (i21 < i6) {
                                                if (i26 != 0) {
                                                    iZzv = zzahdVar6.zzv();
                                                } else {
                                                    iZzv = zzsyVar2.zzb;
                                                }
                                                zzc(iZzv);
                                                if (i27 != 0) {
                                                    iZzv2 = zzahdVar6.zzv();
                                                } else {
                                                    iZzv2 = zzsyVar2.zzc;
                                                }
                                                zzc(iZzv2);
                                                if (i28 != 0) {
                                                    i7 = i25;
                                                    iZzv3 = zzahdVar6.zzv();
                                                } else {
                                                    i7 = i25;
                                                    if (i21 != 0) {
                                                        iZzv3 = zzsyVar2.zzd;
                                                    } else if (i25 != 0) {
                                                        iZzv3 = i5;
                                                        i21 = 0;
                                                    } else {
                                                        i21 = 0;
                                                        iZzv3 = zzsyVar2.zzd;
                                                    }
                                                }
                                                if (i29 != 0) {
                                                    iArr2[i21] = (int) ((((long) zzahdVar6.zzv()) * 1000000) / j2);
                                                } else {
                                                    iArr2[i21] = 0;
                                                }
                                                jZzG2 = zzaht.zzG(j3, 1000000L, j2) - jZzG;
                                                jArr[i21] = jZzG2;
                                                long j6 = j2;
                                                if (zztoVar5.zzr) {
                                                    r6 = r39;
                                                } else {
                                                    ?? r8 = r39;
                                                    jArr[i21] = jZzG2 + r8.zzd.zzh;
                                                    r6 = r8;
                                                }
                                                iArr[i21] = iZzv2;
                                                if (1 != (((iZzv3 >> 16) & 1) ^ 1)) {
                                                    z2 = false;
                                                } else {
                                                    z2 = true;
                                                }
                                                zArr[i21] = z2;
                                                j3 += (long) iZzv;
                                                i21++;
                                                r39 = r6;
                                                j2 = j6;
                                                i26 = i26;
                                                i25 = i7;
                                                i6 = i6;
                                                i27 = i27;
                                                i28 = i28;
                                            }
                                            int i30 = i6;
                                            r4 = r39;
                                            zztoVar5.zzq = j3;
                                            i22 = i23;
                                            i21 = i30;
                                        } else {
                                            i5 = iZzv6;
                                            zztoVar = zztoVar3;
                                        }
                                        jZzG = 0;
                                        iArr = zztoVar5.zzh;
                                        iArr2 = zztoVar5.zzi;
                                        jArr = zztoVar5.zzj;
                                        zArr = zztoVar5.zzk;
                                        i6 = zztoVar5.zzg[i22] + i21;
                                        r39 = r7;
                                        j2 = zztmVar3.zzc;
                                        j3 = zztoVar5.zzq;
                                        while (i21 < i6) {
                                            if (i26 != 0) {
                                                iZzv = zzahdVar6.zzv();
                                            } else {
                                                iZzv = zzsyVar2.zzb;
                                            }
                                            zzc(iZzv);
                                            if (i27 != 0) {
                                                iZzv2 = zzahdVar6.zzv();
                                            } else {
                                                iZzv2 = zzsyVar2.zzc;
                                            }
                                            zzc(iZzv2);
                                            if (i28 != 0) {
                                                i7 = i25;
                                                iZzv3 = zzahdVar6.zzv();
                                            } else {
                                                i7 = i25;
                                                if (i21 != 0) {
                                                    iZzv3 = zzsyVar2.zzd;
                                                } else if (i25 != 0) {
                                                    iZzv3 = i5;
                                                    i21 = 0;
                                                } else {
                                                    i21 = 0;
                                                    iZzv3 = zzsyVar2.zzd;
                                                }
                                            }
                                            if (i29 != 0) {
                                                iArr2[i21] = (int) ((((long) zzahdVar6.zzv()) * 1000000) / j2);
                                            } else {
                                                iArr2[i21] = 0;
                                            }
                                            jZzG2 = zzaht.zzG(j3, 1000000L, j2) - jZzG;
                                            jArr[i21] = jZzG2;
                                            long j7 = j2;
                                            if (zztoVar5.zzr) {
                                                ?? r9 = r39;
                                                jArr[i21] = jZzG2 + r9.zzd.zzh;
                                                r6 = r9;
                                            } else {
                                                r6 = r39;
                                            }
                                            iArr[i21] = iZzv2;
                                            if (1 != (((iZzv3 >> 16) & 1) ^ 1)) {
                                                z2 = false;
                                            } else {
                                                z2 = true;
                                            }
                                            zArr[i21] = z2;
                                            j3 += (long) iZzv;
                                            i21++;
                                            r39 = r6;
                                            j2 = j7;
                                            i26 = i26;
                                            i25 = i7;
                                            i6 = i6;
                                            i27 = i27;
                                            i28 = i28;
                                        }
                                        int i31 = i6;
                                        r4 = r39;
                                        zztoVar5.zzq = j3;
                                        i22 = i23;
                                        i21 = i31;
                                    } else {
                                        zztoVar = zztoVar3;
                                        r4 = r7;
                                        i15 = i15;
                                        zzsoVar2 = zzsoVar2;
                                    }
                                    i20++;
                                    r7 = r4;
                                    size3 = size3;
                                    list = list;
                                    size4 = size4;
                                    zzsoVarPop = zzsoVarPop;
                                    bArr4 = bArr4;
                                    i15 = i15;
                                    zzsoVar2 = zzsoVar2;
                                    zztoVar3 = zztoVar;
                                    i3 = Atom.TYPE_trun;
                                }
                                zzsoVar = zzsoVarPop;
                                byte[] bArr5 = bArr4;
                                zzto zztoVar6 = zztoVar3;
                                i = size3;
                                i2 = i15;
                                zzso zzsoVar3 = zzsoVar2;
                                zztm zztmVar4 = r7.zzd.zza;
                                zzsy zzsyVar3 = zztoVar6.zza;
                                if (zzsyVar3 == null) {
                                    throw null;
                                }
                                zztn zztnVarZza = zztmVar4.zza(zzsyVar3.zza);
                                zzsp zzspVarZzc3 = zzsoVar3.zzc(Atom.TYPE_saiz);
                                if (zzspVarZzc3 != null) {
                                    if (zztnVarZza == null) {
                                        throw null;
                                    }
                                    zzahd zzahdVar7 = zzspVarZzc3.zza;
                                    int i32 = zztnVarZza.zzd;
                                    zzahdVar7.zzh(8);
                                    if ((zzahdVar7.zzv() & 1) == 1) {
                                        zzahdVar7.zzk(8);
                                    }
                                    int iZzn = zzahdVar7.zzn();
                                    int iZzB2 = zzahdVar7.zzB();
                                    int i33 = zztoVar6.zze;
                                    if (iZzB2 > i33) {
                                        StringBuilder sb = new StringBuilder(78);
                                        sb.append("Saiz sample count ");
                                        sb.append(iZzB2);
                                        sb.append(" is greater than fragment sample count");
                                        sb.append(i33);
                                        throw new zzkr(sb.toString());
                                    }
                                    if (iZzn == 0) {
                                        boolean[] zArr2 = zztoVar6.zzm;
                                        i4 = 0;
                                        for (int i34 = 0; i34 < iZzB2; i34++) {
                                            int iZzn2 = zzahdVar7.zzn();
                                            i4 += iZzn2;
                                            zArr2[i34] = iZzn2 > i32;
                                        }
                                        z = false;
                                    } else {
                                        boolean z4 = iZzn > i32;
                                        i4 = iZzn * iZzB2;
                                        z = false;
                                        Arrays.fill(zztoVar6.zzm, 0, iZzB2, z4);
                                    }
                                    Arrays.fill(zztoVar6.zzm, iZzB2, zztoVar6.zze, z);
                                    if (i4 > 0) {
                                        zztoVar6.zza(i4);
                                    }
                                }
                                zzsp zzspVarZzc4 = zzsoVar3.zzc(Atom.TYPE_saio);
                                if (zzspVarZzc4 != null) {
                                    zzahd zzahdVar8 = zzspVarZzc4.zza;
                                    zzahdVar8.zzh(8);
                                    int iZzv7 = zzahdVar8.zzv();
                                    if ((iZzv7 & 1) == 1) {
                                        zzahdVar8.zzk(8);
                                    }
                                    int iZzB3 = zzahdVar8.zzB();
                                    if (iZzB3 != 1) {
                                        StringBuilder sb2 = new StringBuilder(40);
                                        sb2.append("Unexpected saio entry count: ");
                                        sb2.append(iZzB3);
                                        throw new zzkr(sb2.toString());
                                    }
                                    zztoVar6.zzc += zzsq.zze(iZzv7) == 0 ? zzahdVar8.zzt() : zzahdVar8.zzD();
                                }
                                zzsp zzspVarZzc5 = zzsoVar3.zzc(Atom.TYPE_senc);
                                if (zzspVarZzc5 != null) {
                                    zzh(zzspVarZzc5.zza, 0, zztoVar6);
                                }
                                String str3 = zztnVarZza != null ? zztnVarZza.zzb : null;
                                zzahd zzahdVar9 = null;
                                zzahd zzahdVar10 = null;
                                for (int i35 = 0; i35 < zzsoVar3.zzb.size(); i35++) {
                                    zzsp zzspVar4 = zzsoVar3.zzb.get(i35);
                                    zzahd zzahdVar11 = zzspVar4.zza;
                                    int i36 = zzspVar4.zzd;
                                    if (i36 == 1935828848) {
                                        zzahdVar11.zzh(12);
                                        if (zzahdVar11.zzv() == 1936025959) {
                                            zzahdVar9 = zzahdVar11;
                                        }
                                    } else if (i36 == 1936158820) {
                                        zzahdVar11.zzh(12);
                                        if (zzahdVar11.zzv() == 1936025959) {
                                            zzahdVar10 = zzahdVar11;
                                        }
                                    }
                                }
                                if (zzahdVar9 != null && zzahdVar10 != null) {
                                    zzahdVar9.zzh(8);
                                    int iZzv8 = zzahdVar9.zzv();
                                    zzahdVar9.zzk(4);
                                    if (zzsq.zze(iZzv8) == 1) {
                                        zzahdVar9.zzk(4);
                                    }
                                    if (zzahdVar9.zzv() != 1) {
                                        throw new zzkr("Entry count in sbgp != 1 (unsupported).");
                                    }
                                    zzahdVar10.zzh(8);
                                    int iZze = zzsq.zze(zzahdVar10.zzv());
                                    zzahdVar10.zzk(4);
                                    if (iZze == 1) {
                                        if (zzahdVar10.zzt() == 0) {
                                            throw new zzkr("Variable length description in sgpd found (unsupported)");
                                        }
                                    } else if (iZze >= 2) {
                                        zzahdVar10.zzk(4);
                                    }
                                    if (zzahdVar10.zzt() != 1) {
                                        throw new zzkr("Entry count in sgpd != 1 (unsupported).");
                                    }
                                    zzahdVar10.zzk(1);
                                    int iZzn3 = zzahdVar10.zzn();
                                    int i37 = (iZzn3 & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                                    int i38 = iZzn3 & 15;
                                    if (zzahdVar10.zzn() == 1) {
                                        int iZzn4 = zzahdVar10.zzn();
                                        byte[] bArr6 = new byte[16];
                                        zzahdVar10.zzm(bArr6, 0, 16);
                                        if (iZzn4 == 0) {
                                            int iZzn5 = zzahdVar10.zzn();
                                            byte[] bArr7 = new byte[iZzn5];
                                            zzahdVar10.zzm(bArr7, 0, iZzn5);
                                            bArr3 = bArr7;
                                        } else {
                                            bArr3 = null;
                                        }
                                        zztoVar6.zzl = true;
                                        zztoVar6.zzn = new zztn(true, str3, iZzn4, bArr6, i37, i38, bArr3);
                                    }
                                }
                                int size5 = zzsoVar3.zzb.size();
                                int i39 = 0;
                                while (i39 < size5) {
                                    zzsp zzspVar5 = zzsoVar3.zzb.get(i39);
                                    if (zzspVar5.zzd == 1970628964) {
                                        zzahd zzahdVar12 = zzspVar5.zza;
                                        zzahdVar12.zzh(8);
                                        bArr2 = bArr5;
                                        zzahdVar12.zzm(bArr2, 0, 16);
                                        if (Arrays.equals(bArr2, zzb)) {
                                            zzh(zzahdVar12, 16, zztoVar6);
                                        }
                                    } else {
                                        bArr2 = bArr5;
                                    }
                                    i39++;
                                    bArr5 = bArr2;
                                }
                                bArr = bArr5;
                                str = null;
                            }
                        } else {
                            sparseArray = sparseArray3;
                            zzsoVar = zzsoVarPop;
                            i = size3;
                            str = str2;
                            i2 = i15;
                            bArr = bArr4;
                        }
                        i15 = i2 + 1;
                        i10 = 8;
                        bArr4 = bArr;
                        size3 = i;
                        zzsoVarPop = zzsoVar;
                        str2 = str;
                        sparseArray3 = sparseArray;
                    }
                    String str4 = str2;
                    zzor zzorVarZzi2 = zzi(zzsoVarPop.zzb);
                    zztdVar = this;
                    if (zzorVarZzi2 != null) {
                        int size6 = zztdVar.zze.size();
                        for (int i40 = 0; i40 < size6; i40++) {
                            zztc zztcVarValueAt2 = zztdVar.zze.valueAt(i40);
                            zztm zztmVar5 = zztcVarValueAt2.zzd.zza;
                            zzsy zzsyVar4 = zztcVarValueAt2.zzb.zza;
                            int i41 = zzaht.zza;
                            zztn zztnVarZza2 = zztmVar5.zza(zzsyVar4.zza);
                            zzor zzorVarZza = zzorVarZzi2.zza(zztnVarZza2 != null ? zztnVarZza2.zzb : str4);
                            zzjp zzjpVarZza = zztcVarValueAt2.zzd.zza.zzf.zza();
                            zzjpVarZza.zzm(zzorVarZza);
                            zztcVarValueAt2.zza.zza(zzjpVarZza.zzD());
                        }
                    }
                    if (zztdVar.zzv != C.TIME_UNSET) {
                        int size7 = zztdVar.zze.size();
                        for (int i42 = 0; i42 < size7; i42++) {
                            zztc zztcVarValueAt3 = zztdVar.zze.valueAt(i42);
                            long j8 = zztdVar.zzv;
                            int i43 = zztcVarValueAt3.zzf;
                            while (true) {
                                zzto zztoVar7 = zztcVarValueAt3.zzb;
                                if (i43 >= zztoVar7.zze || zztoVar7.zzb(i43) >= j8) {
                                    break;
                                }
                                if (zztcVarValueAt3.zzb.zzk[i43]) {
                                    zztcVarValueAt3.zzi = i43;
                                }
                                i43++;
                            }
                        }
                        zztdVar.zzv = C.TIME_UNSET;
                    }
                } else {
                    zztdVar = zztdVar2;
                    if (!zztdVar.zzm.isEmpty()) {
                        zztdVar.zzm.peek().zzb(zzsoVarPop);
                    }
                }
                zztdVar2 = zztdVar;
            }
        }
        zza();
    }

    private static int zzc(int i) throws zzkr {
        if (i >= 0) {
            return i;
        }
        StringBuilder sb = new StringBuilder(38);
        sb.append("Unexpected negative value: ");
        sb.append(i);
        throw new zzkr(sb.toString());
    }

    private static void zzh(zzahd zzahdVar, int i, zzto zztoVar) throws zzkr {
        zzahdVar.zzh(i + 8);
        int iZzv = zzahdVar.zzv() & ViewCompat.MEASURED_SIZE_MASK;
        if ((iZzv & 1) != 0) {
            throw new zzkr("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iZzv & 2) != 0;
        int iZzB = zzahdVar.zzB();
        if (iZzB == 0) {
            Arrays.fill(zztoVar.zzm, 0, zztoVar.zze, false);
            return;
        }
        int i2 = zztoVar.zze;
        if (iZzB == i2) {
            Arrays.fill(zztoVar.zzm, 0, iZzB, z);
            zztoVar.zza(zzahdVar.zzd());
            zzahdVar.zzm(zztoVar.zzo.zzi(), 0, zztoVar.zzo.zze());
            zztoVar.zzo.zzh(0);
            zztoVar.zzp = false;
            return;
        }
        StringBuilder sb = new StringBuilder(80);
        sb.append("Senc sample count ");
        sb.append(iZzB);
        sb.append(" is different from fragment sample count");
        sb.append(i2);
        throw new zzkr(sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0031  */
    private static zzor zzi(List<zzsp> list) {
        zztj zztjVar;
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            zzsp zzspVar = list.get(i);
            if (zzspVar.zzd == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrZzi = zzspVar.zza.zzi();
                zzahd zzahdVar = new zzahd(bArrZzi);
                if (zzahdVar.zze() < 32) {
                    zztjVar = null;
                } else {
                    zzahdVar.zzh(0);
                    if (zzahdVar.zzv() == zzahdVar.zzd() + 4 && zzahdVar.zzv() == 1886614376) {
                        int iZze = zzsq.zze(zzahdVar.zzv());
                        if (iZze > 1) {
                            StringBuilder sb = new StringBuilder(37);
                            sb.append("Unsupported pssh version: ");
                            sb.append(iZze);
                            Log.w("PsshAtomUtil", sb.toString());
                        } else {
                            UUID uuid = new UUID(zzahdVar.zzx(), zzahdVar.zzx());
                            if (iZze == 1) {
                                zzahdVar.zzk(zzahdVar.zzB() * 16);
                            }
                            int iZzB = zzahdVar.zzB();
                            if (iZzB == zzahdVar.zzd()) {
                                byte[] bArr = new byte[iZzB];
                                zzahdVar.zzm(bArr, 0, iZzB);
                                zztjVar = new zztj(uuid, iZze, bArr);
                            }
                        }
                        zztjVar = null;
                    } else {
                        zztjVar = null;
                    }
                }
                UUID uuid2 = zztjVar == null ? null : zztjVar.zza;
                if (uuid2 == null) {
                    Log.w("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new zzoq(uuid2, null, MimeTypes.VIDEO_MP4, bArrZzi));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new zzor(arrayList);
    }

    private static final zzsy zzj(SparseArray<zzsy> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        zzsy zzsyVar = sparseArray.get(i);
        if (zzsyVar != null) {
            return zzsyVar;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final boolean zzd(zzps zzpsVar) throws IOException {
        return zztl.zza(zzpsVar);
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zze(zzpu zzpuVar) {
        this.zzD = zzpuVar;
        zza();
        zzqq[] zzqqVarArr = new zzqq[2];
        this.zzE = zzqqVarArr;
        int i = 0;
        zzqq[] zzqqVarArr2 = (zzqq[]) zzaht.zzf(zzqqVarArr, 0);
        this.zzE = zzqqVarArr2;
        for (zzqq zzqqVar : zzqqVarArr2) {
            zzqqVar.zza(zzc);
        }
        this.zzF = new zzqq[this.zzd.size()];
        int i2 = 100;
        while (i < this.zzF.length) {
            int i3 = i2 + 1;
            zzqq zzqqVarZzbi = this.zzD.zzbi(i2, 3);
            zzqqVarZzbi.zza(this.zzd.get(i));
            this.zzF[i] = zzqqVarZzbi;
            i++;
            i2 = i3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0260  */
    /* JADX WARN: Code duplicated, block: B:105:0x0278  */
    /* JADX WARN: Code duplicated, block: B:108:0x0292  */
    /* JADX WARN: Code duplicated, block: B:357:0x023a A[EDGE_INSN: B:357:0x023a->B:96:0x023a BREAK  A[LOOP:6: B:63:0x0142->B:65:0x0148], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:363:0x01d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0142 A[LOOP:6: B:63:0x0142->B:65:0x0148, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:65:0x0148 A[LOOP:6: B:63:0x0142->B:65:0x0148, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x0153  */
    /* JADX WARN: Code duplicated, block: B:69:0x016d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0173  */
    /* JADX WARN: Code duplicated, block: B:73:0x0186  */
    /* JADX WARN: Code duplicated, block: B:75:0x019f  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:90:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:93:0x0226  */
    /* JADX WARN: Code duplicated, block: B:98:0x0244  */
    /* JADX WARN: Code duplicated, block: B:99:0x0249  */
    /* JADX WARN: Instruction removed from duplicated block: B:103:0x0260, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzpr
    public final int zzf(zzps zzpsVar, zzqj zzqjVar) throws IOException {
        int i;
        zztd zztdVar;
        zzps zzpsVar2;
        zztc zztcVar;
        zztm zztmVar;
        zzqq zzqqVar;
        long jZzc;
        byte[] bArrZzi;
        int i2;
        int i3;
        int i4;
        int iZza;
        int iZzv;
        boolean z;
        String str;
        zztn zztnVarZzi;
        zzqp zzqpVar;
        zztb zztbVarRemoveFirst;
        long j;
        int i5;
        int i6;
        int i7;
        int iZzh;
        String str2;
        String str3;
        long jZzG;
        long jZzt;
        long j2;
        long jZzG2;
        long jZzD;
        long jZzD2;
        zztd zztdVar2 = this;
        zzps zzpsVar3 = zzpsVar;
        while (true) {
            int i8 = zztdVar2.zzo;
            i = 1;
            int i9 = 0;
            if (i8 == 0) {
                zztdVar = zztdVar2;
                zzpsVar2 = zzpsVar3;
                if (zztdVar.zzr == 0) {
                    if (!zzpsVar2.zzb(zztdVar.zzl.zzi(), 0, 8, true)) {
                        return -1;
                    }
                    zztdVar.zzr = 8;
                    zztdVar.zzl.zzh(0);
                    zztdVar.zzq = zztdVar.zzl.zzt();
                    zztdVar.zzp = zztdVar.zzl.zzv();
                }
                long j3 = zztdVar.zzq;
                if (j3 == 1) {
                    ((zzpo) zzpsVar2).zzb(zztdVar.zzl.zzi(), 8, 8, false);
                    zztdVar.zzr += 8;
                    zztdVar.zzq = zztdVar.zzl.zzD();
                } else if (j3 == 0) {
                    long jZzo = zzpsVar.zzo();
                    if (jZzo == -1 && !zztdVar.zzm.isEmpty()) {
                        jZzo = zztdVar.zzm.peek().zza;
                    }
                    if (jZzo != -1) {
                        zztdVar.zzq = (jZzo - zzpsVar.zzn()) + ((long) zztdVar.zzr);
                    }
                }
                if (zztdVar.zzq < zztdVar.zzr) {
                    throw new zzkr("Atom size less than header length (unsupported).");
                }
                long jZzn = zzpsVar.zzn() - ((long) zztdVar.zzr);
                int i10 = zztdVar.zzp;
                if ((i10 == 1836019558 || i10 == 1835295092) && !zztdVar.zzG) {
                    zztdVar.zzD.zzbk(new zzql(zztdVar.zzw, jZzn));
                    zztdVar.zzG = true;
                }
                if (zztdVar.zzp == 1836019558) {
                    int size = zztdVar.zze.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        zzto zztoVar = zztdVar.zze.valueAt(i11).zzb;
                        zztoVar.zzc = jZzn;
                        zztoVar.zzb = jZzn;
                    }
                }
                int i12 = zztdVar.zzp;
                if (i12 == 1835295092) {
                    zztdVar.zzy = null;
                    zztdVar.zzt = jZzn + zztdVar.zzq;
                    zztdVar.zzo = 2;
                } else if (i12 == 1836019574 || i12 == 1953653099 || i12 == 1835297121 || i12 == 1835626086 || i12 == 1937007212 || i12 == 1836019558 || i12 == 1953653094 || i12 == 1836475768 || i12 == 1701082227) {
                    long jZzn2 = (zzpsVar.zzn() + zztdVar.zzq) - 8;
                    zztdVar.zzm.push(new zzso(zztdVar.zzp, jZzn2));
                    if (zztdVar.zzq == zztdVar.zzr) {
                        zztdVar.zzb(jZzn2);
                    } else {
                        zza();
                    }
                } else if (i12 == 1751411826 || i12 == 1835296868 || i12 == 1836476516 || i12 == 1936286840 || i12 == 1937011556 || i12 == 1937011827 || i12 == 1668576371 || i12 == 1937011555 || i12 == 1937011578 || i12 == 1937013298 || i12 == 1937007471 || i12 == 1668232756 || i12 == 1937011571 || i12 == 1952867444 || i12 == 1952868452 || i12 == 1953196132 || i12 == 1953654136 || i12 == 1953658222 || i12 == 1886614376 || i12 == 1935763834 || i12 == 1935763823 || i12 == 1936027235 || i12 == 1970628964 || i12 == 1935828848 || i12 == 1936158820 || i12 == 1701606260 || i12 == 1835362404 || i12 == 1701671783) {
                    if (zztdVar.zzr != 8) {
                        throw new zzkr("Leaf atom defines extended atom size (unsupported).");
                    }
                    long j4 = zztdVar.zzq;
                    if (j4 > 2147483647L) {
                        throw new zzkr("Leaf atom with length > 2147483647 (unsupported).");
                    }
                    zzahd zzahdVar = new zzahd((int) j4);
                    System.arraycopy(zztdVar.zzl.zzi(), 0, zzahdVar.zzi(), 0, 8);
                    zztdVar.zzs = zzahdVar;
                    zztdVar.zzo = 1;
                } else {
                    if (zztdVar.zzq > 2147483647L) {
                        throw new zzkr("Skipping atom with length > 2147483647 (unsupported).");
                    }
                    zztdVar.zzs = null;
                    zztdVar.zzo = 1;
                }
            } else if (i8 != 1) {
                long j5 = Long.MAX_VALUE;
                if (i8 != 2) {
                    zztcVar = zztdVar2.zzy;
                    if (zztcVar != null) {
                        break;
                    }
                    SparseArray<zztc> sparseArray = zztdVar2.zze;
                    int size2 = sparseArray.size();
                    long j6 = Long.MAX_VALUE;
                    zztc zztcVar2 = null;
                    for (int i13 = 0; i13 < size2; i13++) {
                        zztc zztcVarValueAt = sparseArray.valueAt(i13);
                        if ((zztcVarValueAt.zzl || zztcVarValueAt.zzf != zztcVarValueAt.zzd.zzb) && (!zztcVarValueAt.zzl || zztcVarValueAt.zzh != zztcVarValueAt.zzb.zzd)) {
                            long jZzd = zztcVarValueAt.zzd();
                            if (jZzd < j6) {
                                zztcVar2 = zztcVarValueAt;
                                j6 = jZzd;
                            }
                        }
                    }
                    if (zztcVar2 != null) {
                        int iZzd = (int) (zztcVar2.zzd() - zzpsVar.zzn());
                        if (iZzd < 0) {
                            Log.w("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                            iZzd = 0;
                        }
                        ((zzpo) zzpsVar3).zze(iZzd, false);
                        zztdVar2.zzy = zztcVar2;
                        zztcVar = zztcVar2;
                        break;
                    }
                    int iZzn = (int) (zztdVar2.zzt - zzpsVar.zzn());
                    if (iZzn < 0) {
                        throw new zzkr("Offset to end of mdat was negative.");
                    }
                    ((zzpo) zzpsVar3).zze(iZzn, false);
                    zza();
                } else {
                    int size3 = zztdVar2.zze.size();
                    zztc zztcVarValueAt2 = null;
                    for (int i14 = 0; i14 < size3; i14++) {
                        zzto zztoVar2 = zztdVar2.zze.valueAt(i14).zzb;
                        if (zztoVar2.zzp) {
                            long j7 = zztoVar2.zzc;
                            if (j7 < j5) {
                                zztcVarValueAt2 = zztdVar2.zze.valueAt(i14);
                                j5 = j7;
                            }
                        }
                    }
                    if (zztcVarValueAt2 == null) {
                        zztdVar2.zzo = 3;
                    } else {
                        int iZzn2 = (int) (j5 - zzpsVar.zzn());
                        if (iZzn2 < 0) {
                            throw new zzkr("Offset to encryption data was negative.");
                        }
                        zzpo zzpoVar = (zzpo) zzpsVar3;
                        zzpoVar.zze(iZzn2, false);
                        zzto zztoVar3 = zztcVarValueAt2.zzb;
                        zzpoVar.zzb(zztoVar3.zzo.zzi(), 0, zztoVar3.zzo.zze(), false);
                        zztoVar3.zzo.zzh(0);
                        zztoVar3.zzp = false;
                    }
                }
            } else {
                int i15 = ((int) zztdVar2.zzq) - zztdVar2.zzr;
                zzahd zzahdVar2 = zztdVar2.zzs;
                if (zzahdVar2 != null) {
                    ((zzpo) zzpsVar3).zzb(zzahdVar2.zzi(), 8, i15, false);
                    zzsp zzspVar = new zzsp(zztdVar2.zzp, zzahdVar2);
                    long jZzn3 = zzpsVar.zzn();
                    if (zztdVar2.zzm.isEmpty()) {
                        int i16 = zzspVar.zzd;
                        if (i16 == 1936286840) {
                            zzahd zzahdVar3 = zzspVar.zza;
                            zzahdVar3.zzh(8);
                            int iZzv2 = zzahdVar3.zzv();
                            zzahdVar3.zzk(4);
                            long jZzt2 = zzahdVar3.zzt();
                            if (zzsq.zze(iZzv2) == 0) {
                                jZzD = zzahdVar3.zzt();
                                jZzD2 = zzahdVar3.zzt();
                            } else {
                                jZzD = zzahdVar3.zzD();
                                jZzD2 = zzahdVar3.zzD();
                            }
                            long j8 = jZzn3 + jZzD2;
                            long jZzG3 = zzaht.zzG(jZzD, 1000000L, jZzt2);
                            zzahdVar3.zzk(2);
                            int iZzo = zzahdVar3.zzo();
                            int[] iArr = new int[iZzo];
                            long[] jArr = new long[iZzo];
                            long[] jArr2 = new long[iZzo];
                            long[] jArr3 = new long[iZzo];
                            long jZzG4 = jZzG3;
                            while (i9 < iZzo) {
                                int iZzv3 = zzahdVar3.zzv();
                                if ((iZzv3 & Integer.MIN_VALUE) != 0) {
                                    throw new zzkr("Unhandled indirect reference");
                                }
                                long jZzt3 = zzahdVar3.zzt();
                                iArr[i9] = iZzv3 & Integer.MAX_VALUE;
                                jArr[i9] = j8;
                                jArr3[i9] = jZzG4;
                                long j9 = jZzD + jZzt3;
                                long[] jArr4 = jArr3;
                                long[] jArr5 = jArr2;
                                int[] iArr2 = iArr;
                                jZzG4 = zzaht.zzG(j9, 1000000L, jZzt2);
                                jArr5[i9] = jZzG4 - jArr4[i9];
                                zzahdVar3.zzk(4);
                                j8 += (long) iArr2[i9];
                                i9++;
                                iArr = iArr2;
                                jArr3 = jArr4;
                                jArr = jArr;
                                jArr2 = jArr5;
                                iZzo = iZzo;
                                jZzD = j9;
                            }
                            Pair pairCreate = Pair.create(Long.valueOf(jZzG3), new zzpm(iArr, jArr, jArr2, jArr3));
                            zztdVar = this;
                            zztdVar.zzx = ((Long) pairCreate.first).longValue();
                            zztdVar.zzD.zzbk((zzqm) pairCreate.second);
                            zztdVar.zzG = true;
                        } else {
                            zztdVar = zztdVar2;
                            if (i16 == 1701671783) {
                                zzahd zzahdVar4 = zzspVar.zza;
                                if (zztdVar.zzE.length != 0) {
                                    zzahdVar4.zzh(8);
                                    int iZze = zzsq.zze(zzahdVar4.zzv());
                                    if (iZze == 0) {
                                        String strZzG = zzahdVar4.zzG((char) 0);
                                        if (strZzG == null) {
                                            throw null;
                                        }
                                        String strZzG2 = zzahdVar4.zzG((char) 0);
                                        if (strZzG2 == null) {
                                            throw null;
                                        }
                                        long jZzt4 = zzahdVar4.zzt();
                                        long jZzG5 = zzaht.zzG(zzahdVar4.zzt(), 1000000L, jZzt4);
                                        long j10 = zztdVar.zzx;
                                        long j11 = j10 != C.TIME_UNSET ? j10 + jZzG5 : -9223372036854775807L;
                                        str2 = strZzG;
                                        str3 = strZzG2;
                                        jZzG = zzaht.zzG(zzahdVar4.zzt(), 1000L, jZzt4);
                                        jZzt = zzahdVar4.zzt();
                                        j2 = jZzG5;
                                        jZzG2 = j11;
                                    } else if (iZze != 1) {
                                        StringBuilder sb = new StringBuilder(46);
                                        sb.append("Skipping unsupported emsg version: ");
                                        sb.append(iZze);
                                        Log.w("FragmentedMp4Extractor", sb.toString());
                                    } else {
                                        long jZzt5 = zzahdVar4.zzt();
                                        jZzG2 = zzaht.zzG(zzahdVar4.zzD(), 1000000L, jZzt5);
                                        long jZzG6 = zzaht.zzG(zzahdVar4.zzt(), 1000L, jZzt5);
                                        long jZzt6 = zzahdVar4.zzt();
                                        String strZzG3 = zzahdVar4.zzG((char) 0);
                                        if (strZzG3 == null) {
                                            throw null;
                                        }
                                        String strZzG4 = zzahdVar4.zzG((char) 0);
                                        if (strZzG4 == null) {
                                            throw null;
                                        }
                                        str2 = strZzG3;
                                        str3 = strZzG4;
                                        jZzG = jZzG6;
                                        jZzt = jZzt6;
                                        j2 = -9223372036854775807L;
                                    }
                                    byte[] bArr = new byte[zzahdVar4.zzd()];
                                    zzahdVar4.zzm(bArr, 0, zzahdVar4.zzd());
                                    zzahd zzahdVar5 = new zzahd(zztdVar.zzk.zza(new zzxx(str2, str3, jZzG, jZzt, bArr)));
                                    int iZzd2 = zzahdVar5.zzd();
                                    for (zzqq zzqqVar2 : zztdVar.zzE) {
                                        zzahdVar5.zzh(0);
                                        zzqqVar2.zzf(zzahdVar5, iZzd2);
                                    }
                                    if (jZzG2 == C.TIME_UNSET) {
                                        zztdVar.zzn.addLast(new zztb(j2, iZzd2));
                                        zztdVar.zzu += iZzd2;
                                    } else {
                                        zzqq[] zzqqVarArr = zztdVar.zzE;
                                        int length = zzqqVarArr.length;
                                        while (i9 < length) {
                                            zzqqVarArr[i9].zzd(jZzG2, 1, iZzd2, 0, null);
                                            i9++;
                                        }
                                    }
                                }
                            }
                        }
                        zzpsVar2 = zzpsVar;
                    } else {
                        zztdVar2.zzm.peek().zza(zzspVar);
                        zztdVar = zztdVar2;
                        zzpsVar2 = zzpsVar3;
                    }
                } else {
                    zztdVar = zztdVar2;
                    zzpsVar2 = zzpsVar3;
                    ((zzpo) zzpsVar2).zze(i15, false);
                }
                zztdVar.zzb(zzpsVar.zzn());
            }
            zzpsVar3 = zzpsVar2;
            zztdVar2 = zztdVar;
        }
        char c = 6;
        if (zztdVar2.zzo == 3) {
            int iZze2 = zztcVar.zze();
            zztdVar2.zzz = iZze2;
            if (zztcVar.zzf < zztcVar.zzi) {
                ((zzpo) zzpsVar3).zze(iZze2, false);
                zztn zztnVarZzi2 = zztcVar.zzi();
                if (zztnVarZzi2 != null) {
                    zzahd zzahdVar6 = zztcVar.zzb.zzo;
                    int i17 = zztnVarZzi2.zzd;
                    if (i17 != 0) {
                        zzahdVar6.zzk(i17);
                    }
                    if (zztcVar.zzb.zzc(zztcVar.zzf)) {
                        zzahdVar6.zzk(zzahdVar6.zzo() * 6);
                    }
                }
                if (!zztcVar.zzg()) {
                    zztdVar2.zzy = null;
                }
                zztdVar2.zzo = 3;
            } else {
                if (zztcVar.zzd.zza.zzg == 1) {
                    zztdVar2.zzz = iZze2 - 8;
                    ((zzpo) zzpsVar3).zze(8, false);
                }
                if (MimeTypes.AUDIO_AC4.equals(zztcVar.zzd.zza.zzf.zzl)) {
                    zztdVar2.zzA = zztcVar.zzh(zztdVar2.zzz, 7);
                    zzma.zzb(zztdVar2.zzz, zztdVar2.zzj);
                    zzqo.zzb(zztcVar.zza, zztdVar2.zzj, 7);
                    iZzh = zztdVar2.zzA + 7;
                    zztdVar2.zzA = iZzh;
                } else {
                    iZzh = zztcVar.zzh(zztdVar2.zzz, 0);
                    zztdVar2.zzA = iZzh;
                }
                zztdVar2.zzz += iZzh;
                zztdVar2.zzo = 4;
                zztdVar2.zzB = 0;
                zztmVar = zztcVar.zzd.zza;
                zzqqVar = zztcVar.zza;
                jZzc = zztcVar.zzc();
                if (zztmVar.zzj == 0) {
                    while (true) {
                        i6 = zztdVar2.zzA;
                        i7 = zztdVar2.zzz;
                        if (i6 < i7) {
                            break;
                        }
                        zztdVar2.zzA += zzqo.zza(zzqqVar, zzpsVar3, i7 - i6, false);
                    }
                } else {
                    bArrZzi = zztdVar2.zzg.zzi();
                    bArrZzi[0] = 0;
                    bArrZzi[1] = 0;
                    bArrZzi[2] = 0;
                    int i18 = zztmVar.zzj;
                    i2 = i18 + 1;
                    i3 = 4 - i18;
                    while (zztdVar2.zzA < zztdVar2.zzz) {
                        i4 = zztdVar2.zzB;
                        if (i4 == 0) {
                            ((zzpo) zzpsVar3).zzb(bArrZzi, i3, i2, false);
                            zztdVar2.zzg.zzh(0);
                            iZzv = zztdVar2.zzg.zzv();
                            if (iZzv > 0) {
                                throw new zzkr("Invalid NAL length");
                            }
                            zztdVar2.zzB = iZzv - 1;
                            zztdVar2.zzf.zzh(0);
                            zzqo.zzb(zzqqVar, zztdVar2.zzf, 4);
                            zzqo.zzb(zzqqVar, zztdVar2.zzg, i);
                            if (zztdVar2.zzF.length > 0) {
                                str = zztmVar.zzf.zzl;
                                byte b = bArrZzi[4];
                                byte[] bArr2 = zzagv.zza;
                                if ((MimeTypes.VIDEO_H264.equals(str) || (b & Ascii.US) != c) && !(MimeTypes.VIDEO_H265.equals(str) && ((b & 126) >> i) == 39)) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                            } else {
                                z = false;
                            }
                            zztdVar2.zzC = z;
                            zztdVar2.zzA += 5;
                            zztdVar2.zzz += i3;
                        } else {
                            if (zztdVar2.zzC) {
                                zztdVar2.zzh.zza(i4);
                                ((zzpo) zzpsVar3).zzb(zztdVar2.zzh.zzi(), 0, zztdVar2.zzB, false);
                                zzqo.zzb(zzqqVar, zztdVar2.zzh, zztdVar2.zzB);
                                iZza = zztdVar2.zzB;
                                int iZza2 = zzagv.zza(zztdVar2.zzh.zzi(), zztdVar2.zzh.zze());
                                zztdVar2.zzh.zzh(MimeTypes.VIDEO_H265.equals(zztmVar.zzf.zzl) ? 1 : 0);
                                zztdVar2.zzh.zzf(iZza2);
                                zzpl.zza(jZzc, zztdVar2.zzh, zztdVar2.zzF);
                            } else {
                                iZza = zzqo.zza(zzqqVar, zzpsVar3, i4, false);
                            }
                            zztdVar2.zzA += iZza;
                            zztdVar2.zzB -= iZza;
                            c = 6;
                            i = 1;
                        }
                    }
                }
                int iZzf = zztcVar.zzf();
                zztnVarZzi = zztcVar.zzi();
                if (zztnVarZzi != null) {
                    zzqpVar = zztnVarZzi.zzc;
                } else {
                    zzqpVar = null;
                }
                zzqqVar.zzd(jZzc, iZzf, zztdVar2.zzz, 0, zzqpVar);
                while (!zztdVar2.zzn.isEmpty()) {
                    zztbVarRemoveFirst = zztdVar2.zzn.removeFirst();
                    zztdVar2.zzu -= zztbVarRemoveFirst.zzb;
                    j = zztbVarRemoveFirst.zza + jZzc;
                    for (zzqq zzqqVar3 : zztdVar2.zzE) {
                        zzqqVar3.zzd(j, 1, zztbVarRemoveFirst.zzb, zztdVar2.zzu, null);
                    }
                }
                if (!zztcVar.zzg()) {
                    zztdVar2.zzy = null;
                }
                zztdVar2.zzo = 3;
            }
        } else {
            zztmVar = zztcVar.zzd.zza;
            zzqqVar = zztcVar.zza;
            jZzc = zztcVar.zzc();
            if (zztmVar.zzj == 0) {
                while (true) {
                    i6 = zztdVar2.zzA;
                    i7 = zztdVar2.zzz;
                    if (i6 < i7) {
                        break;
                        break;
                    }
                    zztdVar2.zzA += zzqo.zza(zzqqVar, zzpsVar3, i7 - i6, false);
                }
            } else {
                bArrZzi = zztdVar2.zzg.zzi();
                bArrZzi[0] = 0;
                bArrZzi[1] = 0;
                bArrZzi[2] = 0;
                int i19 = zztmVar.zzj;
                i2 = i19 + 1;
                i3 = 4 - i19;
                while (zztdVar2.zzA < zztdVar2.zzz) {
                    i4 = zztdVar2.zzB;
                    if (i4 == 0) {
                        ((zzpo) zzpsVar3).zzb(bArrZzi, i3, i2, false);
                        zztdVar2.zzg.zzh(0);
                        iZzv = zztdVar2.zzg.zzv();
                        if (iZzv > 0) {
                            throw new zzkr("Invalid NAL length");
                        }
                        zztdVar2.zzB = iZzv - 1;
                        zztdVar2.zzf.zzh(0);
                        zzqo.zzb(zzqqVar, zztdVar2.zzf, 4);
                        zzqo.zzb(zzqqVar, zztdVar2.zzg, i);
                        if (zztdVar2.zzF.length > 0) {
                            str = zztmVar.zzf.zzl;
                            byte b2 = bArrZzi[4];
                            byte[] bArr3 = zzagv.zza;
                            if (MimeTypes.VIDEO_H264.equals(str)) {
                                z = false;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        zztdVar2.zzC = z;
                        zztdVar2.zzA += 5;
                        zztdVar2.zzz += i3;
                    } else {
                        if (zztdVar2.zzC) {
                            zztdVar2.zzh.zza(i4);
                            ((zzpo) zzpsVar3).zzb(zztdVar2.zzh.zzi(), 0, zztdVar2.zzB, false);
                            zzqo.zzb(zzqqVar, zztdVar2.zzh, zztdVar2.zzB);
                            iZza = zztdVar2.zzB;
                            int iZza3 = zzagv.zza(zztdVar2.zzh.zzi(), zztdVar2.zzh.zze());
                            zztdVar2.zzh.zzh(MimeTypes.VIDEO_H265.equals(zztmVar.zzf.zzl) ? 1 : 0);
                            zztdVar2.zzh.zzf(iZza3);
                            zzpl.zza(jZzc, zztdVar2.zzh, zztdVar2.zzF);
                        } else {
                            iZza = zzqo.zza(zzqqVar, zzpsVar3, i4, false);
                        }
                        zztdVar2.zzA += iZza;
                        zztdVar2.zzB -= iZza;
                        c = 6;
                        i = 1;
                    }
                }
            }
            int iZzf2 = zztcVar.zzf();
            zztnVarZzi = zztcVar.zzi();
            if (zztnVarZzi != null) {
                zzqpVar = zztnVarZzi.zzc;
            } else {
                zzqpVar = null;
            }
            zzqqVar.zzd(jZzc, iZzf2, zztdVar2.zzz, 0, zzqpVar);
            while (!zztdVar2.zzn.isEmpty()) {
                zztbVarRemoveFirst = zztdVar2.zzn.removeFirst();
                zztdVar2.zzu -= zztbVarRemoveFirst.zzb;
                j = zztbVarRemoveFirst.zza + jZzc;
                while (i5 < r6) {
                    zzqqVar3.zzd(j, 1, zztbVarRemoveFirst.zzb, zztdVar2.zzu, null);
                }
            }
            if (!zztcVar.zzg()) {
                zztdVar2.zzy = null;
            }
            zztdVar2.zzo = 3;
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zzg(long j, long j2) {
        int size = this.zze.size();
        for (int i = 0; i < size; i++) {
            this.zze.valueAt(i).zzb();
        }
        this.zzn.clear();
        this.zzu = 0;
        this.zzv = j2;
        this.zzm.clear();
        zza();
    }

    public zztd(int i, zzahq zzahqVar) {
        this.zzd = Collections.unmodifiableList(Collections.emptyList());
        this.zzk = new zzxy();
        this.zzl = new zzahd(16);
        this.zzf = new zzahd(zzagv.zza);
        this.zzg = new zzahd(5);
        this.zzh = new zzahd();
        byte[] bArr = new byte[16];
        this.zzi = bArr;
        this.zzj = new zzahd(bArr);
        this.zzm = new ArrayDeque<>();
        this.zzn = new ArrayDeque<>();
        this.zze = new SparseArray<>();
        this.zzw = C.TIME_UNSET;
        this.zzv = C.TIME_UNSET;
        this.zzx = C.TIME_UNSET;
        this.zzD = zzpu.zza;
        this.zzE = new zzqq[0];
        this.zzF = new zzqq[0];
    }
}
