package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzrk extends zzrj {
    private final zzahd zzb;
    private final zzahd zzc;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private int zzg;

    public zzrk(zzqq zzqqVar) {
        super(zzqqVar);
        this.zzb = new zzahd(zzagv.zza);
        this.zzc = new zzahd(4);
    }

    @Override // com.google.android.gms.internal.ads.zzrj
    protected final boolean zza(zzahd zzahdVar) throws zzri {
        int iZzn = zzahdVar.zzn();
        int i = iZzn >> 4;
        int i2 = iZzn & 15;
        if (i2 == 7) {
            this.zzg = i;
            return i != 5;
        }
        StringBuilder sb = new StringBuilder(39);
        sb.append("Video format not supported: ");
        sb.append(i2);
        throw new zzri(sb.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzrj
    protected final boolean zzb(zzahd zzahdVar, long j) throws zzkr {
        int iZzn = zzahdVar.zzn();
        long jZzs = j + (((long) zzahdVar.zzs()) * 1000);
        if (iZzn == 0) {
            if (!this.zze) {
                zzahd zzahdVar2 = new zzahd(new byte[zzahdVar.zzd()]);
                zzahdVar.zzm(zzahdVar2.zzi(), 0, zzahdVar.zzd());
                zzahv zzahvVarZza = zzahv.zza(zzahdVar2);
                this.zzd = zzahvVarZza.zzb;
                zzjp zzjpVar = new zzjp();
                zzjpVar.zzj(MimeTypes.VIDEO_H264);
                zzjpVar.zzh(zzahvVarZza.zzf);
                zzjpVar.zzo(zzahvVarZza.zzc);
                zzjpVar.zzp(zzahvVarZza.zzd);
                zzjpVar.zzs(zzahvVarZza.zze);
                zzjpVar.zzl(zzahvVarZza.zza);
                this.zza.zza(zzjpVar.zzD());
                this.zze = true;
                return false;
            }
        } else if (iZzn == 1 && this.zze) {
            int i = this.zzg == 1 ? 1 : 0;
            if (!this.zzf && i == 0) {
                return false;
            }
            byte[] bArrZzi = this.zzc.zzi();
            bArrZzi[0] = 0;
            bArrZzi[1] = 0;
            bArrZzi[2] = 0;
            int i2 = 4 - this.zzd;
            int i3 = 0;
            while (zzahdVar.zzd() > 0) {
                zzahdVar.zzm(this.zzc.zzi(), i2, this.zzd);
                this.zzc.zzh(0);
                int iZzB = this.zzc.zzB();
                this.zzb.zzh(0);
                this.zza.zzf(this.zzb, 4);
                this.zza.zzf(zzahdVar, iZzB);
                i3 = i3 + 4 + iZzB;
            }
            this.zza.zzd(jZzs, i, i3, 0, null);
            this.zzf = true;
            return true;
        }
        return false;
    }
}
