package com.google.android.gms.internal.ads;

import android.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzvf implements zzut {
    private final zzahd zza = new zzahd(10);
    private zzqq zzb;
    private boolean zzc;
    private long zzd;
    private int zze;
    private int zzf;

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zza() {
        this.zzc = false;
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzb(zzpu zzpuVar, zzwf zzwfVar) {
        zzwfVar.zza();
        zzqq zzqqVarZzbi = zzpuVar.zzbi(zzwfVar.zzb(), 5);
        this.zzb = zzqqVarZzbi;
        zzjp zzjpVar = new zzjp();
        zzjpVar.zza(zzwfVar.zzc());
        zzjpVar.zzj(MimeTypes.APPLICATION_ID3);
        zzqqVarZzbi.zza(zzjpVar.zzD());
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzc(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.zzc = true;
        this.zzd = j;
        this.zze = 0;
        this.zzf = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzd(zzahd zzahdVar) {
        zzafs.zzf(this.zzb);
        if (this.zzc) {
            int iZzd = zzahdVar.zzd();
            int i = this.zzf;
            if (i < 10) {
                int iMin = Math.min(iZzd, 10 - i);
                System.arraycopy(zzahdVar.zzi(), zzahdVar.zzg(), this.zza.zzi(), this.zzf, iMin);
                if (this.zzf + iMin == 10) {
                    this.zza.zzh(0);
                    if (this.zza.zzn() != 73 || this.zza.zzn() != 68 || this.zza.zzn() != 51) {
                        Log.w("Id3Reader", "Discarding invalid ID3 tag");
                        this.zzc = false;
                        return;
                    } else {
                        this.zza.zzk(3);
                        this.zze = this.zza.zzA() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iZzd, this.zze - this.zzf);
            zzqo.zzb(this.zzb, zzahdVar, iMin2);
            this.zzf += iMin2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zze() {
        int i;
        zzafs.zzf(this.zzb);
        if (this.zzc && (i = this.zze) != 0 && this.zzf == i) {
            this.zzb.zzd(this.zzd, 1, i, 0, null);
            this.zzc = false;
        }
    }
}
