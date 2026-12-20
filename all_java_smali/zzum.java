package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.primitives.SignedBytes;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzum implements zzut {
    private final zzahc zza;
    private final zzahd zzb;
    private final String zzc;
    private String zzd;
    private zzqq zze;
    private int zzf;
    private int zzg;
    private boolean zzh;
    private boolean zzi;
    private long zzj;
    private zzjq zzk;
    private int zzl;
    private long zzm;

    public zzum() {
        this(null);
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zza() {
        this.zzf = 0;
        this.zzg = 0;
        this.zzh = false;
        this.zzi = false;
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzb(zzpu zzpuVar, zzwf zzwfVar) {
        zzwfVar.zza();
        this.zzd = zzwfVar.zzc();
        this.zze = zzpuVar.zzbi(zzwfVar.zzb(), 1);
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzc(long j, int i) {
        this.zzm = j;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0119  */
    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzd(zzahd zzahdVar) {
        zzafs.zzf(this.zze);
        while (zzahdVar.zzd() > 0) {
            int i = this.zzf;
            if (i == 0) {
                while (true) {
                    if (zzahdVar.zzd() > 0) {
                        if (this.zzh) {
                            int iZzn = zzahdVar.zzn();
                            this.zzh = iZzn == 172;
                            byte b = SignedBytes.MAX_POWER_OF_TWO;
                            if (iZzn == 64) {
                                boolean z = iZzn == 65;
                                this.zzi = z;
                                this.zzf = 1;
                                this.zzb.zzi()[0] = -84;
                                byte[] bArrZzi = this.zzb.zzi();
                                if (true == this.zzi) {
                                    b = 65;
                                }
                                bArrZzi[1] = b;
                                this.zzg = 2;
                            } else if (iZzn == 65) {
                            }
                            this.zzi = z;
                            this.zzf = 1;
                            this.zzb.zzi()[0] = -84;
                            byte[] bArrZzi2 = this.zzb.zzi();
                            if (true == this.zzi) {
                                b = 65;
                            }
                            bArrZzi2[1] = b;
                            this.zzg = 2;
                        } else {
                            this.zzh = zzahdVar.zzn() == 172;
                        }
                    }
                }
            } else if (i != 1) {
                int iMin = Math.min(zzahdVar.zzd(), this.zzl - this.zzg);
                zzqo.zzb(this.zze, zzahdVar, iMin);
                int i2 = this.zzg + iMin;
                this.zzg = i2;
                int i3 = this.zzl;
                if (i2 == i3) {
                    this.zze.zzd(this.zzm, 1, i3, 0, null);
                    this.zzm += this.zzj;
                    this.zzf = 0;
                }
            } else {
                byte[] bArrZzi3 = this.zzb.zzi();
                int iMin2 = Math.min(zzahdVar.zzd(), 16 - this.zzg);
                zzahdVar.zzm(bArrZzi3, this.zzg, iMin2);
                int i4 = this.zzg + iMin2;
                this.zzg = i4;
                if (i4 == 16) {
                    this.zza.zzd(0);
                    zzlz zzlzVarZza = zzma.zza(this.zza);
                    zzjq zzjqVar = this.zzk;
                    if (zzjqVar == null || zzjqVar.zzy != 2 || zzlzVarZza.zza != zzjqVar.zzz || !MimeTypes.AUDIO_AC4.equals(zzjqVar.zzl)) {
                        zzjp zzjpVar = new zzjp();
                        zzjpVar.zza(this.zzd);
                        zzjpVar.zzj(MimeTypes.AUDIO_AC4);
                        zzjpVar.zzw(2);
                        zzjpVar.zzx(zzlzVarZza.zza);
                        zzjpVar.zzd(this.zzc);
                        zzjq zzjqVarZzD = zzjpVar.zzD();
                        this.zzk = zzjqVarZzD;
                        this.zze.zza(zzjqVarZzD);
                    }
                    this.zzl = zzlzVarZza.zzb;
                    this.zzj = (((long) zzlzVarZza.zzc) * 1000000) / ((long) this.zzk.zzz);
                    this.zzb.zzh(0);
                    zzqo.zzb(this.zze, this.zzb, 16);
                    this.zzf = 2;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zze() {
    }

    public zzum(String str) {
        zzahc zzahcVar = new zzahc(new byte[16], 16);
        this.zza = zzahcVar;
        this.zzb = new zzahd(zzahcVar.zza);
        this.zzf = 0;
        this.zzg = 0;
        this.zzh = false;
        this.zzi = false;
        this.zzc = str;
    }
}
