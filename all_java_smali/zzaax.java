package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzaax implements zzaah, zzaag {
    private final zzaah[] zza;
    private zzaag zzd;
    private zzach zze;
    private final zzzv zzh;
    private final ArrayList<zzaah> zzc = new ArrayList<>();
    private zzabz zzg = new zzzu(new zzabz[0]);
    private final IdentityHashMap<zzabx, Integer> zzb = new IdentityHashMap<>();
    private zzaah[] zzf = new zzaah[0];

    public zzaax(zzzv zzzvVar, long[] jArr, zzaah[] zzaahVarArr, byte... bArr) {
        this.zzh = zzzvVar;
        this.zza = zzaahVarArr;
        for (int i = 0; i < zzaahVarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.zza[i] = new zzaav(zzaahVarArr[i], j);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaah
    public final void zza(zzaag zzaagVar, long j) {
        this.zzd = zzaagVar;
        Collections.addAll(this.zzc, this.zza);
        for (zzaah zzaahVar : this.zza) {
            zzaahVar.zza(this, j);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaah
    public final void zzb() throws IOException {
        for (zzaah zzaahVar : this.zza) {
            zzaahVar.zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaah
    public final zzach zzc() {
        zzach zzachVar = this.zze;
        if (zzachVar != null) {
            return zzachVar;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzaah
    public final void zzd(long j, boolean z) {
        for (zzaah zzaahVar : this.zzf) {
            zzaahVar.zzd(j, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaah, com.google.android.gms.internal.ads.zzabz
    public final void zze(long j) {
        this.zzg.zze(j);
    }

    @Override // com.google.android.gms.internal.ads.zzaah
    public final long zzf() {
        long j = -9223372036854775807L;
        for (zzaah zzaahVar : this.zzf) {
            long jZzf = zzaahVar.zzf();
            if (jZzf == C.TIME_UNSET) {
                if (j != C.TIME_UNSET && zzaahVar.zzh(j) != j) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j == C.TIME_UNSET) {
                for (zzaah zzaahVar2 : this.zzf) {
                    if (zzaahVar2 == zzaahVar) {
                        break;
                    }
                    if (zzaahVar2.zzh(jZzf) != jZzf) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j = jZzf;
            } else if (jZzf != j) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzaah, com.google.android.gms.internal.ads.zzabz
    public final long zzg() {
        return this.zzg.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzaah
    public final long zzh(long j) {
        long jZzh = this.zzf[0].zzh(j);
        int i = 1;
        while (true) {
            zzaah[] zzaahVarArr = this.zzf;
            if (i >= zzaahVarArr.length) {
                return jZzh;
            }
            if (zzaahVarArr[i].zzh(jZzh) != jZzh) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaah
    public final long zzi(long j, zzlj zzljVar) {
        zzaah[] zzaahVarArr = this.zzf;
        return (zzaahVarArr.length > 0 ? zzaahVarArr[0] : this.zza[0]).zzi(j, zzljVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaag
    public final void zzj(zzaah zzaahVar) {
        this.zzc.remove(zzaahVar);
        if (this.zzc.isEmpty()) {
            int i = 0;
            for (zzaah zzaahVar2 : this.zza) {
                i += zzaahVar2.zzc().zzb;
            }
            zzacf[] zzacfVarArr = new zzacf[i];
            int i2 = 0;
            for (zzaah zzaahVar3 : this.zza) {
                zzach zzachVarZzc = zzaahVar3.zzc();
                int i3 = zzachVarZzc.zzb;
                int i4 = 0;
                while (i4 < i3) {
                    zzacfVarArr[i2] = zzachVarZzc.zza(i4);
                    i4++;
                    i2++;
                }
            }
            this.zze = new zzach(zzacfVarArr);
            zzaag zzaagVar = this.zzd;
            if (zzaagVar == null) {
                throw null;
            }
            zzaagVar.zzj(this);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaah, com.google.android.gms.internal.ads.zzabz
    public final long zzk() {
        return this.zzg.zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzaah, com.google.android.gms.internal.ads.zzabz
    public final boolean zzl(long j) {
        if (this.zzc.isEmpty()) {
            return this.zzg.zzl(j);
        }
        int size = this.zzc.size();
        for (int i = 0; i < size; i++) {
            this.zzc.get(i).zzl(j);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzaby
    public final /* bridge */ /* synthetic */ void zzm(zzabz zzabzVar) {
        zzaag zzaagVar = this.zzd;
        if (zzaagVar == null) {
            throw null;
        }
        zzaagVar.zzm(this);
    }

    @Override // com.google.android.gms.internal.ads.zzaah, com.google.android.gms.internal.ads.zzabz
    public final boolean zzn() {
        return this.zzg.zzn();
    }

    public final zzaah zzo(int i) {
        zzaah zzaahVar = this.zza[i];
        return zzaahVar instanceof zzaav ? ((zzaav) zzaahVar).zza : zzaahVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaah
    public final long zzp(zzacs[] zzacsVarArr, boolean[] zArr, zzabx[] zzabxVarArr, boolean[] zArr2, long j) {
        int length;
        ArrayList arrayList;
        int length2 = zzacsVarArr.length;
        int[] iArr = new int[length2];
        int[] iArr2 = new int[length2];
        int i = 0;
        while (true) {
            length = zzacsVarArr.length;
            if (i >= length) {
                break;
            }
            zzabx zzabxVar = zzabxVarArr[i];
            Integer num = zzabxVar != null ? this.zzb.get(zzabxVar) : null;
            iArr[i] = num == null ? -1 : num.intValue();
            iArr2[i] = -1;
            zzacs zzacsVar = zzacsVarArr[i];
            if (zzacsVar != null) {
                zzacf zzacfVarZzb = zzacsVar.zzb();
                int i2 = 0;
                while (true) {
                    zzaah[] zzaahVarArr = this.zza;
                    if (i2 >= zzaahVarArr.length) {
                        break;
                    }
                    if (zzaahVarArr[i2].zzc().zzb(zzacfVarZzb) != -1) {
                        iArr2[i] = i2;
                        break;
                    }
                    i2++;
                }
            }
            i++;
        }
        this.zzb.clear();
        zzabx[] zzabxVarArr2 = new zzabx[length];
        zzabx[] zzabxVarArr3 = new zzabx[length];
        zzacs[] zzacsVarArr2 = new zzacs[length];
        ArrayList arrayList2 = new ArrayList(this.zza.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < this.zza.length) {
            for (int i4 = 0; i4 < zzacsVarArr.length; i4++) {
                zzabxVarArr3[i4] = iArr[i4] == i3 ? zzabxVarArr[i4] : null;
                zzacsVarArr2[i4] = iArr2[i4] == i3 ? zzacsVarArr[i4] : null;
            }
            int i5 = i3;
            ArrayList arrayList3 = arrayList2;
            zzabx[] zzabxVarArr4 = zzabxVarArr3;
            zzacs[] zzacsVarArr3 = zzacsVarArr2;
            long jZzp = this.zza[i3].zzp(zzacsVarArr2, zArr, zzabxVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = jZzp;
            } else if (jZzp != j2) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z = false;
            for (int i6 = 0; i6 < zzacsVarArr.length; i6++) {
                if (iArr2[i6] == i5) {
                    zzabx zzabxVar2 = zzabxVarArr4[i6];
                    if (zzabxVar2 == null) {
                        throw null;
                    }
                    zzabxVarArr2[i6] = zzabxVar2;
                    this.zzb.put(zzabxVar2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr[i6] == i5) {
                    zzafs.zzd(zzabxVarArr4[i6] == null);
                }
            }
            if (z) {
                arrayList = arrayList3;
                arrayList.add(this.zza[i5]);
            } else {
                arrayList = arrayList3;
            }
            i3 = i5 + 1;
            arrayList2 = arrayList;
            zzabxVarArr3 = zzabxVarArr4;
            zzacsVarArr2 = zzacsVarArr3;
        }
        System.arraycopy(zzabxVarArr2, 0, zzabxVarArr, 0, length);
        zzaah[] zzaahVarArr2 = (zzaah[]) arrayList2.toArray(new zzaah[0]);
        this.zzf = zzaahVarArr2;
        this.zzg = new zzzu(zzaahVarArr2);
        return j2;
    }
}
