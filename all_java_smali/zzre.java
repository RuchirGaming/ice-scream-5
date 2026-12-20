package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzre extends zzrj {
    private static final int[] zzb = {5512, 11025, 22050, 44100};
    private boolean zzc;
    private boolean zzd;
    private int zze;

    public zzre(zzqq zzqqVar) {
        super(zzqqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzrj
    protected final boolean zza(zzahd zzahdVar) throws zzri {
        if (this.zzc) {
            zzahdVar.zzk(1);
        } else {
            int iZzn = zzahdVar.zzn();
            int i = iZzn >> 4;
            this.zze = i;
            if (i == 2) {
                int i2 = zzb[(iZzn >> 2) & 3];
                zzjp zzjpVar = new zzjp();
                zzjpVar.zzj(MimeTypes.AUDIO_MPEG);
                zzjpVar.zzw(1);
                zzjpVar.zzx(i2);
                this.zza.zza(zzjpVar.zzD());
                this.zzd = true;
            } else if (i == 7 || i == 8) {
                String str = i == 7 ? MimeTypes.AUDIO_ALAW : MimeTypes.AUDIO_MLAW;
                zzjp zzjpVar2 = new zzjp();
                zzjpVar2.zzj(str);
                zzjpVar2.zzw(1);
                zzjpVar2.zzx(8000);
                this.zza.zza(zzjpVar2.zzD());
                this.zzd = true;
            } else if (i != 10) {
                StringBuilder sb = new StringBuilder(39);
                sb.append("Audio format not supported: ");
                sb.append(i);
                throw new zzri(sb.toString());
            }
            this.zzc = true;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzrj
    protected final boolean zzb(zzahd zzahdVar, long j) throws zzkr {
        if (this.zze == 2) {
            int iZzd = zzahdVar.zzd();
            this.zza.zzf(zzahdVar, iZzd);
            this.zza.zzd(j, 1, iZzd, 0, null);
            return true;
        }
        int iZzn = zzahdVar.zzn();
        if (iZzn != 0 || this.zzd) {
            if (this.zze == 10 && iZzn != 1) {
                return false;
            }
            int iZzd2 = zzahdVar.zzd();
            this.zza.zzf(zzahdVar, iZzd2);
            this.zza.zzd(j, 1, iZzd2, 0, null);
            return true;
        }
        int iZzd3 = zzahdVar.zzd();
        byte[] bArr = new byte[iZzd3];
        zzahdVar.zzm(bArr, 0, iZzd3);
        zzlt zzltVarZza = zzlu.zza(bArr);
        zzjp zzjpVar = new zzjp();
        zzjpVar.zzj(MimeTypes.AUDIO_AAC);
        zzjpVar.zzh(zzltVarZza.zzc);
        zzjpVar.zzw(zzltVarZza.zzb);
        zzjpVar.zzx(zzltVarZza.zza);
        zzjpVar.zzl(Collections.singletonList(bArr));
        this.zza.zza(zzjpVar.zzD());
        this.zzd = true;
        return false;
    }
}
