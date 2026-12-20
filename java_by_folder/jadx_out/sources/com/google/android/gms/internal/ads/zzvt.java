package com.google.android.gms.internal.ads;

import androidx.core.view.InputDeviceCompat;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzvt implements zzwg {
    private final zzvs zza;
    private final zzahd zzb = new zzahd(32);
    private int zzc;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    public zzvt(zzvs zzvsVar) {
        this.zza = zzvsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzwg
    public final void zza(zzahq zzahqVar, zzpu zzpuVar, zzwf zzwfVar) {
        this.zza.zza(zzahqVar, zzpuVar, zzwfVar);
        this.zzf = true;
    }

    @Override // com.google.android.gms.internal.ads.zzwg
    public final void zzb() {
        this.zzf = true;
    }

    @Override // com.google.android.gms.internal.ads.zzwg
    public final void zzc(zzahd zzahdVar, int i) {
        int iZzg;
        int i2 = i & 1;
        if (i2 != 0) {
            iZzg = zzahdVar.zzg() + zzahdVar.zzn();
        } else {
            iZzg = -1;
        }
        if (this.zzf) {
            if (i2 == 0) {
                return;
            }
            this.zzf = false;
            zzahdVar.zzh(iZzg);
            this.zzd = 0;
        }
        while (zzahdVar.zzd() > 0) {
            int i3 = this.zzd;
            if (i3 < 3) {
                if (i3 == 0) {
                    int iZzn = zzahdVar.zzn();
                    zzahdVar.zzh(zzahdVar.zzg() - 1);
                    if (iZzn == 255) {
                        this.zzf = true;
                        return;
                    }
                }
                int iMin = Math.min(zzahdVar.zzd(), 3 - this.zzd);
                zzahdVar.zzm(this.zzb.zzi(), this.zzd, iMin);
                int i4 = this.zzd + iMin;
                this.zzd = i4;
                if (i4 == 3) {
                    this.zzb.zzh(0);
                    this.zzb.zzf(3);
                    this.zzb.zzk(1);
                    int iZzn2 = this.zzb.zzn();
                    int iZzn3 = this.zzb.zzn();
                    this.zze = (iZzn2 & 128) != 0;
                    this.zzc = (((iZzn2 & 15) << 8) | iZzn3) + 3;
                    int iZzj = this.zzb.zzj();
                    int i5 = this.zzc;
                    if (iZzj < i5) {
                        int iZzj2 = this.zzb.zzj();
                        this.zzb.zzc(Math.min(InputDeviceCompat.SOURCE_TOUCHSCREEN, Math.max(i5, iZzj2 + iZzj2)));
                    }
                }
            } else {
                int iMin2 = Math.min(zzahdVar.zzd(), this.zzc - this.zzd);
                zzahdVar.zzm(this.zzb.zzi(), this.zzd, iMin2);
                int i6 = this.zzd + iMin2;
                this.zzd = i6;
                int i7 = this.zzc;
                if (i6 != i7) {
                    continue;
                } else {
                    if (!this.zze) {
                        this.zzb.zzf(i7);
                    } else {
                        if (zzaht.zzS(this.zzb.zzi(), 0, this.zzc, -1) != 0) {
                            this.zzf = true;
                            return;
                        }
                        this.zzb.zzf(this.zzc - 4);
                    }
                    this.zzb.zzh(0);
                    this.zza.zzb(this.zzb);
                    this.zzd = 0;
                }
            }
        }
    }
}
