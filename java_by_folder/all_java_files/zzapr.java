package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzapr extends zzapv {
    private final AtomicReference<zzapq> zza;

    public zzapr() {
        this(null);
    }

    protected static boolean zza(int i, boolean z) {
        int i2 = i & 3;
        return i2 == 3 || (z && i2 == 2);
    }

    private static int zzh(int i, int i2) {
        if (i == -1) {
            return i2 != -1 ? -1 : 0;
        }
        if (i2 == -1) {
            return 1;
        }
        return i - i2;
    }

    @Override // com.google.android.gms.internal.ads.zzapv
    protected final zzapp[] zzb(zzajz[] zzajzVarArr, zzapl[] zzaplVarArr, int[][][] iArr) throws zzajf {
        int[] iArr2;
        boolean z;
        int i = 2;
        zzapp[] zzappVarArr = new zzapp[2];
        zzapq zzapqVar = this.zza.get();
        int i2 = 0;
        boolean z2 = false;
        while (i2 < i) {
            if (zzajzVarArr[i2].zza() == i) {
                if (!z2) {
                    zzajz zzajzVar = zzajzVarArr[i2];
                    zzapl zzaplVar = zzaplVarArr[i2];
                    int[][] iArr3 = iArr[i2];
                    int i3 = zzapqVar.zzd;
                    int i4 = zzapqVar.zze;
                    int i5 = zzapqVar.zzf;
                    boolean z3 = zzapqVar.zzc;
                    boolean z4 = zzapqVar.zzb;
                    int i6 = zzapqVar.zzi;
                    int i7 = zzapqVar.zzj;
                    boolean z5 = zzapqVar.zzk;
                    boolean z6 = zzapqVar.zzg;
                    boolean z7 = zzapqVar.zzh;
                    int i8 = 0;
                    zzapk zzapkVar = null;
                    int i9 = 0;
                    int i10 = 0;
                    int i11 = -1;
                    int i12 = -1;
                    while (i8 < zzaplVar.zzb) {
                        zzapk zzapkVarZza = zzaplVar.zza(i8);
                        ArrayList arrayList = new ArrayList(zzapkVarZza.zza);
                        for (int i13 = 0; i13 < zzapkVarZza.zza; i13++) {
                            arrayList.add(Integer.valueOf(i13));
                        }
                        int[] iArr4 = iArr3[i8];
                        int iZzk = i12;
                        int i14 = 0;
                        while (i14 < zzapkVarZza.zza) {
                            zzapl zzaplVar2 = zzaplVar;
                            if (zza(iArr4[i14], true)) {
                                zzajt zzajtVarZza = zzapkVarZza.zza(i14);
                                if (arrayList.contains(Integer.valueOf(i14))) {
                                    int i15 = zzajtVarZza.zzj;
                                    int i16 = zzajtVarZza.zzk;
                                    int i17 = zzajtVarZza.zzb;
                                    z = true;
                                } else {
                                    z = false;
                                }
                                int i18 = true != z ? 1 : 2;
                                iArr2 = iArr4;
                                boolean zZza = zza(iArr4[i14], false);
                                if (zZza) {
                                    i18 += 1000;
                                }
                                boolean z8 = i18 > i10;
                                if (i18 == i10) {
                                    int iZzh = zzajtVarZza.zzk() != iZzk ? zzh(zzajtVarZza.zzk(), iZzk) : zzh(zzajtVarZza.zzb, i11);
                                    z8 = !(zZza && z) ? iZzh >= 0 : iZzh <= 0;
                                }
                                if (z8) {
                                    i11 = zzajtVarZza.zzb;
                                    iZzk = zzajtVarZza.zzk();
                                    i10 = i18;
                                    i9 = i14;
                                    zzapkVar = zzapkVarZza;
                                }
                            } else {
                                zzapkVarZza = zzapkVarZza;
                                iArr2 = iArr4;
                                arrayList = arrayList;
                            }
                            i14++;
                            zzaplVar = zzaplVar2;
                            zzapkVarZza = zzapkVarZza;
                            arrayList = arrayList;
                            iArr4 = iArr2;
                        }
                        i8++;
                        i12 = iZzk;
                    }
                    zzaps zzapsVar = zzapkVar == null ? null : new zzaps(zzapkVar, i9, 0, null);
                    zzappVarArr[i2] = zzapsVar;
                    z2 = zzapsVar != null;
                }
                int i19 = zzaplVarArr[i2].zzb;
            }
            i2++;
            i = 2;
        }
        int i20 = 0;
        boolean z9 = false;
        while (i20 < i) {
            if (zzajzVarArr[i20].zza() == 1 && !z9) {
                zzapl zzaplVar3 = zzaplVarArr[i20];
                int[][] iArr5 = iArr[i20];
                String str = zzapqVar.zza;
                boolean z10 = zzapqVar.zzh;
                boolean z11 = zzapqVar.zzb;
                int i21 = -1;
                int i22 = -1;
                int i23 = 0;
                int i24 = 0;
                while (i23 < zzaplVar3.zzb) {
                    zzapk zzapkVarZza2 = zzaplVar3.zza(i23);
                    int[] iArr6 = iArr5[i23];
                    int i25 = i24;
                    int i26 = i22;
                    int i27 = i21;
                    for (int i28 = 0; i28 < zzapkVarZza2.zza; i28++) {
                        if (zza(iArr6[i28], true)) {
                            zzajt zzajtVarZza2 = zzapkVarZza2.zza(i28);
                            int i29 = iArr6[i28];
                            int i30 = 1 != (zzajtVarZza2.zzx & 1) ? 1 : 2;
                            if (zza(i29, false)) {
                                i30 += 1000;
                            }
                            if (i30 > i25) {
                                i26 = i28;
                                i27 = i23;
                                i25 = i30;
                            }
                        }
                    }
                    i23++;
                    i21 = i27;
                    i22 = i26;
                    i24 = i25;
                }
                zzaps zzapsVar2 = i21 == -1 ? null : new zzaps(zzaplVar3.zza(i21), i22, 0, null);
                zzappVarArr[i20] = zzapsVar2;
                z9 = zzapsVar2 != null;
            }
            i20++;
            i = 2;
        }
        return zzappVarArr;
    }

    public zzapr(zzapw zzapwVar) {
        this.zza = new AtomicReference<>(new zzapq());
    }
}
