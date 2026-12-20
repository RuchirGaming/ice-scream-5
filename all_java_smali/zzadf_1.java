package com.google.android.gms.internal.ads;

import android.graphics.Point;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzadf extends zzadj {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = new int[0];
    private static final zzfil<Integer> zzc = zzfil.zzc(zzact.zza);
    private static final zzfil<Integer> zzd = zzfil.zzc(zzacu.zza);
    private final AtomicReference<zzacz> zze;
    private final zzacp zzf;

    @Deprecated
    public zzadf() {
        zzacz zzaczVar = zzacz.zza;
        this.zzf = new zzacp();
        this.zze = new AtomicReference<>(zzaczVar);
    }

    protected static boolean zzd(int i, boolean z) {
        int i2 = i & 7;
        return i2 == 4 || (z && i2 == 3);
    }

    protected static String zze(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, C.LANGUAGE_UNDETERMINED)) {
            return null;
        }
        return str;
    }

    protected static int zzf(zzjq zzjqVar, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(zzjqVar.zzc)) {
            return 4;
        }
        String strZze = zze(str);
        String strZze2 = zze(zzjqVar.zzc);
        if (strZze2 == null || strZze == null) {
            return (z && strZze2 == null) ? 1 : 0;
        }
        if (strZze2.startsWith(strZze) || strZze.startsWith(strZze2)) {
            return 3;
        }
        return zzaht.zzt(strZze2, "-")[0].equals(zzaht.zzt(strZze, "-")[0]) ? 2 : 0;
    }

    private static boolean zzn(zzjq zzjqVar, String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        int i11;
        int i12;
        int i13;
        if ((zzjqVar.zze & 16384) == 0 && zzd(i, false) && (i & i2) != 0 && ((str == null || zzaht.zzc(zzjqVar.zzl, str)) && (((i11 = zzjqVar.zzq) == -1 || (i7 <= i11 && i11 <= i3)) && ((i12 = zzjqVar.zzr) == -1 || (i8 <= i12 && i12 <= i4))))) {
            float f = zzjqVar.zzs;
            if ((f == -1.0f || (i9 <= f && f <= i5)) && (i13 = zzjqVar.zzh) != -1 && i10 <= i13 && i13 <= i6) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    private static List<Integer> zzo(zzacf zzacfVar, int i, int i2, boolean z) {
        int i3;
        int i4;
        int i5;
        ArrayList arrayList = new ArrayList(zzacfVar.zza);
        for (int i6 = 0; i6 < zzacfVar.zza; i6++) {
            arrayList.add(Integer.valueOf(i6));
        }
        if (i != Integer.MAX_VALUE && i2 != Integer.MAX_VALUE) {
            int i7 = Integer.MAX_VALUE;
            for (int i8 = 0; i8 < zzacfVar.zza; i8++) {
                zzjq zzjqVarZza = zzacfVar.zza(i8);
                int i9 = zzjqVarZza.zzq;
                if (i9 > 0 && (i3 = zzjqVarZza.zzr) > 0) {
                    if (!z) {
                        i4 = i;
                        i5 = i2;
                    } else if ((i9 > i3) != (i > i2)) {
                        i5 = i;
                        i4 = i2;
                    } else {
                        i4 = i;
                        i5 = i2;
                    }
                    int i10 = i9 * i5;
                    int i11 = i3 * i4;
                    Point point = i10 >= i11 ? new Point(i4, zzaht.zzx(i11, i9)) : new Point(zzaht.zzx(i10, i3), i5);
                    int i12 = zzjqVarZza.zzq;
                    int i13 = zzjqVarZza.zzr * i12;
                    if (i12 >= ((int) (point.x * 0.98f)) && zzjqVarZza.zzr >= ((int) (point.y * 0.98f)) && i13 < i7) {
                        i7 = i13;
                    }
                }
            }
            if (i7 != Integer.MAX_VALUE) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    int iZzc = zzacfVar.zza(((Integer) arrayList.get(size)).intValue()).zzc();
                    if (iZzc == -1 || iZzc > i7) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        return arrayList;
    }

    public final void zza(zzacz zzaczVar) {
        if (this.zze.getAndSet(zzaczVar).equals(zzaczVar)) {
            return;
        }
        zzl();
    }

    public final zzacz zzb() {
        return this.zze.get();
    }

    /* JADX WARN: Code duplicated, block: B:186:0x038a  */
    /* JADX WARN: Code duplicated, block: B:188:0x0395  */
    /* JADX WARN: Code duplicated, block: B:333:0x061c  */
    /* JADX WARN: Code duplicated, block: B:349:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:0x03c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x017a A[LOOP:1: B:23:0x004a->B:72:0x017a, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzadj
    protected final Pair<zzli[], zzacs[]> zzc(zzadi zzadiVar, int[][][] iArr, int[] iArr2, zzaaj zzaajVar, zzlq zzlqVar) throws zzid {
        int i;
        boolean z;
        int[] iArr3;
        int length;
        String str;
        zzacz zzaczVar;
        Pair pairCreate;
        int[][] iArr4;
        zzacf zzacfVar;
        String str2;
        int[][] iArr5;
        int i2;
        String str3;
        zzacz zzaczVar2;
        int i3;
        int i4;
        int i5;
        zzadg zzadgVar;
        Pair pairCreate2;
        int i6;
        int[] iArr6;
        int i7;
        int i8;
        String str4;
        int i9;
        zzacf zzacfVar2;
        int i10;
        int i11;
        zzadg[] zzadgVarArr;
        int i12;
        zzacz zzaczVar3;
        boolean z2;
        zzacz zzaczVar4;
        int i13;
        zzach zzachVar;
        int[][] iArr7;
        zzadg zzadgVar2;
        zzadg zzadgVar3;
        String str5;
        int[] iArr8;
        HashSet hashSet;
        int i14;
        zzadi zzadiVar2 = zzadiVar;
        zzacz zzaczVar5 = this.zze.get();
        int iZza = zzadiVar.zza();
        int iZza2 = zzadiVar.zza();
        zzadg[] zzadgVarArr2 = new zzadg[iZza2];
        int i15 = 0;
        boolean z3 = false;
        boolean z4 = false;
        while (i15 < iZza2) {
            if (zzadiVar2.zzb(i15) == 2) {
                if (z3) {
                    i10 = iZza;
                    i11 = iZza2;
                    zzadgVarArr = zzadgVarArr2;
                    z2 = z4;
                    zzaczVar3 = zzaczVar5;
                    i12 = i15;
                } else {
                    zzach zzachVarZzc = zzadiVar2.zzc(i15);
                    int[][] iArr9 = iArr[i15];
                    int i16 = iArr2[i15];
                    if (zzaczVar5.zzy || zzaczVar5.zzx) {
                        zzaczVar4 = zzaczVar5;
                        i10 = iZza;
                        i11 = iZza2;
                        zzadgVarArr = zzadgVarArr2;
                        i13 = i15;
                        zzachVar = zzachVarZzc;
                        z2 = z4;
                        iArr7 = iArr9;
                        zzadgVar2 = null;
                        break;
                    }
                    int i17 = true != zzaczVar5.zzl ? 16 : 24;
                    boolean z5 = zzaczVar5.zzk && (i16 & i17) != 0;
                    int i18 = 0;
                    while (true) {
                        if (i18 >= zzachVarZzc.zzb) {
                            zzaczVar4 = zzaczVar5;
                            i10 = iZza;
                            i11 = iZza2;
                            zzadgVarArr = zzadgVarArr2;
                            i13 = i15;
                            zzachVar = zzachVarZzc;
                            z2 = z4;
                            iArr7 = iArr9;
                            zzadgVar2 = null;
                            break;
                        }
                        zzacf zzacfVarZza = zzachVarZzc.zza(i18);
                        int[] iArr10 = iArr9[i18];
                        int i19 = zzaczVar5.zzb;
                        int i20 = zzaczVar5.zzc;
                        int i21 = zzaczVar5.zzd;
                        i10 = iZza;
                        int i22 = zzaczVar5.zze;
                        i11 = iZza2;
                        int i23 = zzaczVar5.zzf;
                        z2 = z4;
                        int i24 = zzaczVar5.zzg;
                        int i25 = zzaczVar5.zzh;
                        zzadgVarArr = zzadgVarArr2;
                        int i26 = zzaczVar5.zzi;
                        i13 = i15;
                        int i27 = zzaczVar5.zzm;
                        iArr7 = iArr9;
                        int i28 = zzaczVar5.zzn;
                        zzachVar = zzachVarZzc;
                        boolean z6 = zzaczVar5.zzo;
                        zzaczVar4 = zzaczVar5;
                        int i29 = i18;
                        if (zzacfVarZza.zza < 2) {
                            iArr8 = zzb;
                        } else {
                            List<Integer> listZzo = zzo(zzacfVarZza, i27, i28, z6);
                            if (listZzo.size() < 2) {
                                iArr8 = zzb;
                            } else {
                                if (z5) {
                                    str5 = null;
                                } else {
                                    HashSet hashSet2 = new HashSet();
                                    int i30 = 0;
                                    int i31 = 0;
                                    String str6 = null;
                                    while (i30 < listZzo.size()) {
                                        String str7 = zzacfVarZza.zza(listZzo.get(i30).intValue()).zzl;
                                        if (hashSet2.add(str7)) {
                                            hashSet = hashSet2;
                                            i14 = i30;
                                            int i32 = 0;
                                            for (int i33 = 0; i33 < listZzo.size(); i33++) {
                                                int iIntValue = listZzo.get(i33).intValue();
                                                if (zzn(zzacfVarZza.zza(iIntValue), str7, iArr10[iIntValue], i17, i19, i20, i21, i22, i23, i24, i25, i26)) {
                                                    i32++;
                                                }
                                            }
                                            if (i32 > i31) {
                                                i31 = i32;
                                                str6 = str7;
                                            }
                                            i30 = i14 + 1;
                                            hashSet2 = hashSet;
                                        } else {
                                            hashSet = hashSet2;
                                            i14 = i30;
                                        }
                                        str6 = str6;
                                        i30 = i14 + 1;
                                        hashSet2 = hashSet;
                                    }
                                    str5 = str6;
                                }
                                for (int size = listZzo.size() - 1; size >= 0; size--) {
                                    int iIntValue2 = listZzo.get(size).intValue();
                                    if (!zzn(zzacfVarZza.zza(iIntValue2), str5, iArr10[iIntValue2], i17, i19, i20, i21, i22, i23, i24, i25, i26)) {
                                        listZzo.remove(size);
                                    }
                                }
                                if (listZzo.size() < 2) {
                                    iArr8 = zzb;
                                } else {
                                    Object[] array = listZzo.toArray();
                                    int length2 = array.length;
                                    int[] iArr11 = new int[length2];
                                    for (int i34 = 0; i34 < length2; i34++) {
                                        Object obj = array[i34];
                                        if (obj == null) {
                                            throw null;
                                        }
                                        iArr11[i34] = ((Number) obj).intValue();
                                    }
                                    iArr8 = iArr11;
                                }
                            }
                            if (iArr8.length > 0) {
                                zzadgVar2 = new zzadg(zzacfVarZza, iArr8, 0);
                                break;
                            }
                            i18 = i29 + 1;
                            iZza = i10;
                            iZza2 = i11;
                            z4 = z2;
                            zzadgVarArr2 = zzadgVarArr;
                            i15 = i13;
                            iArr9 = iArr7;
                            zzachVarZzc = zzachVar;
                            zzaczVar5 = zzaczVar4;
                            z5 = z5;
                        }
                        z5 = z5;
                        if (iArr8.length > 0) {
                            zzadgVar2 = new zzadg(zzacfVarZza, iArr8, 0);
                            break;
                        }
                        i18 = i29 + 1;
                        iZza = i10;
                        iZza2 = i11;
                        z4 = z2;
                        zzadgVarArr2 = zzadgVarArr;
                        i15 = i13;
                        iArr9 = iArr7;
                        zzachVarZzc = zzachVar;
                        zzaczVar5 = zzaczVar4;
                        z5 = z5;
                    }
                    if (zzadgVar2 == null) {
                        zzach zzachVar2 = zzachVar;
                        int i35 = 0;
                        zzacf zzacfVar3 = null;
                        zzade zzadeVar = null;
                        int i36 = -1;
                        while (i35 < zzachVar2.zzb) {
                            zzacf zzacfVarZza2 = zzachVar2.zza(i35);
                            zzacz zzaczVar6 = zzaczVar4;
                            List<Integer> listZzo2 = zzo(zzacfVarZza2, zzaczVar6.zzm, zzaczVar6.zzn, zzaczVar6.zzo);
                            int[] iArr12 = iArr7[i35];
                            zzade zzadeVar2 = zzadeVar;
                            zzacf zzacfVar4 = zzacfVar3;
                            for (int i37 = 0; i37 < zzacfVarZza2.zza; i37++) {
                                zzjq zzjqVarZza = zzacfVarZza2.zza(i37);
                                if ((zzjqVarZza.zze & 16384) == 0 && zzd(iArr12[i37], zzaczVar6.zzz)) {
                                    zzade zzadeVar3 = new zzade(zzjqVarZza, zzaczVar6, iArr12[i37], listZzo2.contains(Integer.valueOf(i37)));
                                    if ((zzadeVar3.zza || zzaczVar6.zzj) && (zzadeVar2 == null || zzadeVar3.zza(zzadeVar2) > 0)) {
                                        i36 = i37;
                                        zzacfVar4 = zzacfVarZza2;
                                        zzadeVar2 = zzadeVar3;
                                    }
                                }
                            }
                            i35++;
                            zzacfVar3 = zzacfVar4;
                            zzaczVar4 = zzaczVar6;
                            zzadeVar = zzadeVar2;
                        }
                        zzaczVar3 = zzaczVar4;
                        zzadgVar3 = zzacfVar3 == null ? null : new zzadg(zzacfVar3, new int[]{i36}, 0);
                    } else {
                        zzaczVar3 = zzaczVar4;
                        zzadgVar3 = zzadgVar2;
                    }
                    zzadgVarArr[i13] = zzadgVar3;
                    if (zzadgVar3 != null) {
                        i12 = i13;
                        z3 = true;
                    } else {
                        i12 = i13;
                        z3 = false;
                    }
                }
                z4 = z2 | (zzadiVar.zzc(i12).zzb > 0);
            } else {
                zzadiVar = zzadiVar2;
                i10 = iZza;
                i11 = iZza2;
                zzadgVarArr = zzadgVarArr2;
                i12 = i15;
                zzaczVar3 = zzaczVar5;
            }
            i15 = i12 + 1;
            zzadiVar2 = zzadiVar;
            zzaczVar5 = zzaczVar3;
            iZza = i10;
            iZza2 = i11;
            zzadgVarArr2 = zzadgVarArr;
        }
        zzadi zzadiVar3 = zzadiVar2;
        int i38 = iZza;
        zzadg[] zzadgVarArr3 = zzadgVarArr2;
        boolean z7 = z4;
        zzacz zzaczVar7 = zzaczVar5;
        int i39 = iZza2;
        int i40 = 0;
        zzacw zzacwVar = null;
        String str8 = null;
        int i41 = -1;
        while (i40 < i39) {
            if (zzadiVar3.zzb(i40) == 1) {
                boolean z8 = zzaczVar7.zzB || !z7;
                zzach zzachVarZzc2 = zzadiVar3.zzc(i40);
                int[][] iArr13 = iArr[i40];
                int i42 = iArr2[i40];
                int i43 = 0;
                zzacw zzacwVar2 = null;
                int i44 = -1;
                int i45 = -1;
                while (i43 < zzachVarZzc2.zzb) {
                    zzacf zzacfVarZza3 = zzachVarZzc2.zza(i43);
                    int[] iArr14 = iArr13[i43];
                    int i46 = i44;
                    int i47 = i45;
                    zzacw zzacwVar3 = zzacwVar2;
                    int i48 = 0;
                    while (i48 < zzacfVarZza3.zza) {
                        String str9 = str8;
                        if (zzd(iArr14[i48], zzaczVar7.zzz)) {
                            zzacfVar2 = zzacfVarZza3;
                            zzacw zzacwVar4 = new zzacw(zzacfVarZza3.zza(i48), zzaczVar7, iArr14[i48]);
                            if ((zzacwVar4.zza || zzaczVar7.zzs) && (zzacwVar3 == null || zzacwVar4.zza(zzacwVar3) > 0)) {
                                i46 = i43;
                                i47 = i48;
                                zzacwVar3 = zzacwVar4;
                            }
                        } else {
                            zzacfVar2 = zzacfVarZza3;
                        }
                        i48++;
                        str8 = str9;
                        zzacfVarZza3 = zzacfVar2;
                    }
                    i43++;
                    zzacwVar2 = zzacwVar3;
                    i45 = i47;
                    i44 = i46;
                }
                str3 = str8;
                if (i44 == -1) {
                    i2 = i40;
                    zzaczVar2 = zzaczVar7;
                    i3 = i39;
                    pairCreate2 = null;
                } else {
                    zzacf zzacfVarZza4 = zzachVarZzc2.zza(i44);
                    if (zzaczVar7.zzy || zzaczVar7.zzx || !z8) {
                        i2 = i40;
                        zzaczVar2 = zzaczVar7;
                        i3 = i39;
                        i4 = 1;
                    } else {
                        int[] iArr15 = iArr13[i44];
                        int i49 = zzaczVar7.zzr;
                        boolean z9 = zzaczVar7.zzt;
                        boolean z10 = zzaczVar7.zzu;
                        boolean z11 = zzaczVar7.zzv;
                        zzjq zzjqVarZza2 = zzacfVarZza4.zza(i45);
                        int[] iArr16 = new int[zzacfVarZza4.zza];
                        zzaczVar2 = zzaczVar7;
                        i3 = i39;
                        int i50 = 0;
                        int i51 = 0;
                        while (i51 < zzacfVarZza4.zza) {
                            if (i51 != i45) {
                                zzjq zzjqVarZza3 = zzacfVarZza4.zza(i51);
                                i6 = i40;
                                iArr6 = iArr15;
                                if (!zzd(iArr15[i51], false) || (i7 = zzjqVarZza3.zzh) == -1 || i7 > i49 || ((!z11 && ((i9 = zzjqVarZza3.zzy) == -1 || i9 != zzjqVarZza2.zzy)) || ((!z9 && ((str4 = zzjqVarZza3.zzl) == null || !TextUtils.equals(str4, zzjqVarZza2.zzl))) || (!z10 && ((i8 = zzjqVarZza3.zzz) == -1 || i8 != zzjqVarZza2.zzz))))) {
                                }
                                i51++;
                                i40 = i6;
                                iArr15 = iArr6;
                            } else {
                                i6 = i40;
                                iArr6 = iArr15;
                            }
                            iArr16[i50] = i51;
                            i50++;
                            i51++;
                            i40 = i6;
                            iArr15 = iArr6;
                        }
                        i2 = i40;
                        int[] iArrCopyOf = Arrays.copyOf(iArr16, i50);
                        i4 = 1;
                        if (iArrCopyOf.length > 1) {
                            i5 = 0;
                            zzadgVar = new zzadg(zzacfVarZza4, iArrCopyOf, 0);
                        }
                        if (zzadgVar == null) {
                            int[] iArr17 = new int[i4];
                            iArr17[i5] = i45;
                            zzadgVar = new zzadg(zzacfVarZza4, iArr17, i5);
                        }
                        if (zzacwVar2 != null) {
                            throw null;
                        }
                        pairCreate2 = Pair.create(zzadgVar, zzacwVar2);
                    }
                    i5 = 0;
                    zzadgVar = null;
                    if (zzadgVar == null) {
                        int[] iArr18 = new int[i4];
                        iArr18[i5] = i45;
                        zzadgVar = new zzadg(zzacfVarZza4, iArr18, i5);
                    }
                    if (zzacwVar2 != null) {
                        throw null;
                    }
                    pairCreate2 = Pair.create(zzadgVar, zzacwVar2);
                }
                if (pairCreate2 != null && (zzacwVar == null || ((zzacw) pairCreate2.second).zza(zzacwVar) > 0)) {
                    if (i41 != -1) {
                        zzadgVarArr3[i41] = null;
                    }
                    zzadg zzadgVar4 = (zzadg) pairCreate2.first;
                    zzadgVarArr3[i2] = zzadgVar4;
                    String str10 = zzadgVar4.zza.zza(zzadgVar4.zzb[0]).zzc;
                    zzacwVar = (zzacw) pairCreate2.second;
                    str8 = str10;
                    i41 = i2;
                }
                i40 = i2 + 1;
                zzadiVar3 = zzadiVar;
                i39 = i3;
                zzaczVar7 = zzaczVar2;
            } else {
                i2 = i40;
                str3 = str8;
                zzaczVar2 = zzaczVar7;
                i3 = i39;
            }
            str8 = str3;
            i40 = i2 + 1;
            zzadiVar3 = zzadiVar;
            i39 = i3;
            zzaczVar7 = zzaczVar2;
        }
        String str11 = str8;
        zzacz zzaczVar8 = zzaczVar7;
        int i52 = i39;
        int i53 = 0;
        zzadd zzaddVar = null;
        int i54 = -1;
        while (i53 < i52) {
            int iZzb = zzadiVar.zzb(i53);
            if (iZzb == 1 || iZzb == 2) {
                str = str11;
                zzaczVar = zzaczVar8;
            } else if (iZzb != 3) {
                zzach zzachVarZzc3 = zzadiVar.zzc(i53);
                int[][] iArr19 = iArr[i53];
                int i55 = 0;
                int i56 = 0;
                zzacf zzacfVar5 = null;
                zzacx zzacxVar = null;
                while (i55 < zzachVarZzc3.zzb) {
                    zzacf zzacfVarZza5 = zzachVarZzc3.zza(i55);
                    int[] iArr20 = iArr19[i55];
                    zzacx zzacxVar2 = zzacxVar;
                    zzacf zzacfVar6 = zzacfVar5;
                    int i57 = i56;
                    int i58 = 0;
                    while (i58 < zzacfVarZza5.zza) {
                        zzach zzachVar3 = zzachVarZzc3;
                        zzacz zzaczVar9 = zzaczVar8;
                        if (zzd(iArr20[i58], zzaczVar9.zzz)) {
                            iArr5 = iArr19;
                            zzacx zzacxVar3 = new zzacx(zzacfVarZza5.zza(i58), iArr20[i58]);
                            if (zzacxVar2 == null || zzacxVar3.compareTo(zzacxVar2) > 0) {
                                i57 = i58;
                                zzacfVar6 = zzacfVarZza5;
                                zzacxVar2 = zzacxVar3;
                            }
                        } else {
                            iArr5 = iArr19;
                        }
                        i58++;
                        zzachVarZzc3 = zzachVar3;
                        zzaczVar8 = zzaczVar9;
                        iArr19 = iArr5;
                    }
                    i55++;
                    i56 = i57;
                    zzacfVar5 = zzacfVar6;
                    zzacxVar = zzacxVar2;
                }
                zzaczVar = zzaczVar8;
                zzadgVarArr3[i53] = zzacfVar5 == null ? null : new zzadg(zzacfVar5, new int[]{i56}, 0);
                str = str11;
            } else {
                zzaczVar = zzaczVar8;
                zzach zzachVarZzc4 = zzadiVar.zzc(i53);
                int[][] iArr21 = iArr[i53];
                int i59 = 0;
                zzacf zzacfVar7 = null;
                zzadd zzaddVar2 = null;
                int i60 = -1;
                while (i59 < zzachVarZzc4.zzb) {
                    zzacf zzacfVarZza6 = zzachVarZzc4.zza(i59);
                    int[] iArr22 = iArr21[i59];
                    int i61 = i60;
                    zzadd zzaddVar3 = zzaddVar2;
                    zzacf zzacfVar8 = zzacfVar7;
                    int i62 = 0;
                    while (i62 < zzacfVarZza6.zza) {
                        zzach zzachVar4 = zzachVarZzc4;
                        if (zzd(iArr22[i62], zzaczVar.zzz)) {
                            iArr4 = iArr21;
                            zzacfVar = zzacfVarZza6;
                            str2 = str11;
                            zzadd zzaddVar4 = new zzadd(zzacfVarZza6.zza(i62), zzaczVar, iArr22[i62], str2);
                            if (zzaddVar4.zza && (zzaddVar3 == null || zzaddVar4.compareTo(zzaddVar3) > 0)) {
                                i61 = i62;
                                zzaddVar3 = zzaddVar4;
                                zzacfVar8 = zzacfVar;
                            }
                        } else {
                            iArr4 = iArr21;
                            zzacfVar = zzacfVarZza6;
                            str2 = str11;
                        }
                        i62++;
                        zzachVarZzc4 = zzachVar4;
                        str11 = str2;
                        iArr21 = iArr4;
                        zzacfVarZza6 = zzacfVar;
                    }
                    i59++;
                    zzacfVar7 = zzacfVar8;
                    zzaddVar2 = zzaddVar3;
                    i60 = i61;
                }
                str = str11;
                if (zzacfVar7 == null) {
                    pairCreate = null;
                } else {
                    zzadg zzadgVar5 = new zzadg(zzacfVar7, new int[]{i60}, 0);
                    if (zzaddVar2 == null) {
                        throw null;
                    }
                    pairCreate = Pair.create(zzadgVar5, zzaddVar2);
                }
                if (pairCreate != null && (zzaddVar == null || ((zzadd) pairCreate.second).compareTo(zzaddVar) > 0)) {
                    if (i54 != -1) {
                        zzadgVarArr3[i54] = null;
                    }
                    zzadgVarArr3[i53] = (zzadg) pairCreate.first;
                    zzaddVar = (zzadd) pairCreate.second;
                    i54 = i53;
                }
            }
            i53++;
            str11 = str;
            zzaczVar8 = zzaczVar;
        }
        zzacz zzaczVar10 = zzaczVar8;
        for (int i63 = 0; i63 < i38; i63++) {
            if (zzaczVar10.zza(i63)) {
                zzadgVarArr3[i63] = null;
            } else {
                zzach zzachVarZzc5 = zzadiVar.zzc(i63);
                if (zzaczVar10.zzb(i63, zzachVarZzc5)) {
                    zzadc zzadcVarZzc = zzaczVar10.zzc(i63, zzachVarZzc5);
                    zzadgVarArr3[i63] = zzadcVarZzc == null ? null : new zzadg(zzachVarZzc5.zza(zzadcVarZzc.zza), zzadcVarZzc.zzb, zzadcVarZzc.zzc);
                }
            }
        }
        zzacp zzacpVar = this.zzf;
        zzadx zzadxVarZzm = zzm();
        zzfgz zzfgzVarZza = zzacq.zza(zzadgVarArr3);
        zzacs[] zzacsVarArr = new zzacs[i52];
        int i64 = 0;
        while (i64 < i52) {
            zzadg zzadgVar6 = zzadgVarArr3[i64];
            if (zzadgVar6 == null || (length = (iArr3 = zzadgVar6.zzb).length) == 0) {
                i64 = i64;
            } else {
                zzacsVarArr[i64] = length == 1 ? new zzadh(zzadgVar6.zza, iArr3[0], zzadgVar6.zzc, 0, null) : zzacpVar.zza(zzadgVar6.zza, iArr3, zzadgVar6.zzc, zzadxVarZzm, (zzfgz) zzfgzVarZza.get(i64));
            }
            i64++;
        }
        zzli[] zzliVarArr = new zzli[i38];
        for (int i65 = 0; i65 < i38; i65++) {
            zzliVarArr[i65] = (zzaczVar10.zza(i65) || (zzadiVar.zzb(i65) != 7 && zzacsVarArr[i65] == null)) ? null : zzli.zza;
        }
        if (zzaczVar10.zzA) {
            int i66 = 0;
            int i67 = -1;
            int i68 = -1;
            while (true) {
                if (i66 >= zzadiVar.zza()) {
                    i = -1;
                    z = true;
                    break;
                }
                int iZzb2 = zzadiVar.zzb(i66);
                zzacs zzacsVar = zzacsVarArr[i66];
                if (iZzb2 != 1) {
                    if (iZzb2 != 2) {
                        break;
                    }
                    iZzb2 = 2;
                    i66++;
                }
                if (zzacsVar == null) {
                    break;
                    break;
                }
                int[][] iArr23 = iArr[i66];
                int iZzb3 = zzadiVar.zzc(i66).zzb(zzacsVar.zza);
                int i69 = 0;
                while (true) {
                    int[] iArr24 = zzacsVar.zzc;
                    if (i69 >= iArr24.length) {
                        if (iZzb2 != 1) {
                            i = -1;
                            if (i68 == -1) {
                                i68 = i66;
                                break;
                            }
                            z = false;
                            break;
                        }
                        i = -1;
                        if (i67 == -1) {
                            i67 = i66;
                            break;
                        }
                        z = false;
                        break;
                    }
                    if ((iArr23[iZzb3][iArr24[i69]] & 32) != 32) {
                        break;
                        break;
                    }
                    i69++;
                }
                i66++;
            }
            if (z & ((i67 == i || i68 == i) ? false : true)) {
                zzli zzliVar = new zzli(true);
                zzliVarArr[i67] = zzliVar;
                zzliVarArr[i68] = zzliVar;
            }
        }
        return Pair.create(zzliVarArr, zzacsVarArr);
    }
}
