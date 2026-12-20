package com.google.android.gms.internal.ads;

import com.google.common.base.Ascii;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzuj implements zzut {
    private final zzahc zza;
    private final zzahd zzb;
    private final String zzc;
    private String zzd;
    private zzqq zze;
    private int zzf;
    private int zzg;
    private boolean zzh;
    private long zzi;
    private zzjq zzj;
    private int zzk;
    private long zzl;

    public zzuj() {
        this(null);
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zza() {
        this.zzf = 0;
        this.zzg = 0;
        this.zzh = false;
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzb(zzpu zzpuVar, zzwf zzwfVar) {
        zzwfVar.zza();
        this.zzd = zzwfVar.zzc();
        this.zze = zzpuVar.zzbi(zzwfVar.zzb(), 1);
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzc(long j, int i) {
        this.zzl = j;
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzd(zzahd zzahdVar) {
        zzafs.zzf(this.zze);
        while (zzahdVar.zzd() > 0) {
            int i = this.zzf;
            if (i == 0) {
                while (zzahdVar.zzd() > 0) {
                    if (this.zzh) {
                        int iZzn = zzahdVar.zzn();
                        if (iZzn == 119) {
                            this.zzh = false;
                            this.zzf = 1;
                            this.zzb.zzi()[0] = Ascii.VT;
                            this.zzb.zzi()[1] = 119;
                            this.zzg = 2;
                            break;
                        }
                        this.zzh = iZzn == 11;
                    } else {
                        this.zzh = zzahdVar.zzn() == 11;
                    }
                }
            } else if (i != 1) {
                int iMin = Math.min(zzahdVar.zzd(), this.zzk - this.zzg);
                zzqo.zzb(this.zze, zzahdVar, iMin);
                int i2 = this.zzg + iMin;
                this.zzg = i2;
                int i3 = this.zzk;
                if (i2 == i3) {
                    this.zze.zzd(this.zzl, 1, i3, 0, null);
                    this.zzl += this.zzi;
                    this.zzf = 0;
                }
            } else {
                byte[] bArrZzi = this.zzb.zzi();
                int iMin2 = Math.min(zzahdVar.zzd(), 128 - this.zzg);
                zzahdVar.zzm(bArrZzi, this.zzg, iMin2);
                int i4 = this.zzg + iMin2;
                this.zzg = i4;
                if (i4 == 128) {
                    this.zza.zzd(0);
                    zzlw zzlwVarZzc = zzlx.zzc(this.zza);
                    zzjq zzjqVar = this.zzj;
                    if (zzjqVar == null || zzlwVarZzc.zzc != zzjqVar.zzy || zzlwVarZzc.zzb != zzjqVar.zzz || !zzaht.zzc(zzlwVarZzc.zza, zzjqVar.zzl)) {
                        zzjp zzjpVar = new zzjp();
                        zzjpVar.zza(this.zzd);
                        zzjpVar.zzj(zzlwVarZzc.zza);
                        zzjpVar.zzw(zzlwVarZzc.zzc);
                        zzjpVar.zzx(zzlwVarZzc.zzb);
                        zzjpVar.zzd(this.zzc);
                        zzjq zzjqVarZzD = zzjpVar.zzD();
                        this.zzj = zzjqVarZzD;
                        this.zze.zza(zzjqVarZzD);
                    }
                    this.zzk = zzlwVarZzc.zzd;
                    this.zzi = (((long) zzlwVarZzc.zze) * 1000000) / ((long) this.zzj.zzz);
                    this.zzb.zzh(0);
                    zzqo.zzb(this.zze, this.zzb, 128);
                    this.zzf = 2;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zze() {
    }

    public zzuj(String str) {
        zzahc zzahcVar = new zzahc(new byte[128], 128);
        this.zza = zzahcVar;
        this.zzb = new zzahd(zzahcVar.zza);
        this.zzf = 0;
        this.zzc = str;
    }
}
