package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzvh implements zzut {
    private final zzahd zza;
    private final zznw zzb;
    private final String zzc;
    private zzqq zzd;
    private String zze;
    private int zzf;
    private int zzg;
    private boolean zzh;
    private boolean zzi;
    private long zzj;
    private int zzk;
    private long zzl;

    public zzvh() {
        this(null);
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zza() {
        this.zzf = 0;
        this.zzg = 0;
        this.zzi = false;
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzb(zzpu zzpuVar, zzwf zzwfVar) {
        zzwfVar.zza();
        this.zze = zzwfVar.zzc();
        this.zzd = zzpuVar.zzbi(zzwfVar.zzb(), 1);
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzc(long j, int i) {
        this.zzl = j;
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzd(zzahd zzahdVar) {
        zzafs.zzf(this.zzd);
        while (zzahdVar.zzd() > 0) {
            int i = this.zzf;
            if (i == 0) {
                byte[] bArrZzi = zzahdVar.zzi();
                int iZzg = zzahdVar.zzg();
                int iZze = zzahdVar.zze();
                while (true) {
                    if (iZzg >= iZze) {
                        zzahdVar.zzh(iZze);
                        break;
                    }
                    byte b = bArrZzi[iZzg];
                    boolean z = (b & 255) == 255;
                    boolean z2 = this.zzi && (b & 224) == 224;
                    this.zzi = z;
                    if (z2) {
                        zzahdVar.zzh(iZzg + 1);
                        this.zzi = false;
                        this.zza.zzi()[1] = bArrZzi[iZzg];
                        this.zzg = 2;
                        this.zzf = 1;
                        break;
                    }
                    iZzg++;
                }
            } else if (i != 1) {
                int iMin = Math.min(zzahdVar.zzd(), this.zzk - this.zzg);
                zzqo.zzb(this.zzd, zzahdVar, iMin);
                int i2 = this.zzg + iMin;
                this.zzg = i2;
                int i3 = this.zzk;
                if (i2 >= i3) {
                    this.zzd.zzd(this.zzl, 1, i3, 0, null);
                    this.zzl += this.zzj;
                    this.zzg = 0;
                    this.zzf = 0;
                }
            } else {
                int iMin2 = Math.min(zzahdVar.zzd(), 4 - this.zzg);
                zzahdVar.zzm(this.zza.zzi(), this.zzg, iMin2);
                int i4 = this.zzg + iMin2;
                this.zzg = i4;
                if (i4 >= 4) {
                    this.zza.zzh(0);
                    if (this.zzb.zza(this.zza.zzv())) {
                        zznw zznwVar = this.zzb;
                        this.zzk = zznwVar.zzc;
                        if (!this.zzh) {
                            this.zzj = (((long) zznwVar.zzg) * 1000000) / ((long) zznwVar.zzd);
                            zzjp zzjpVar = new zzjp();
                            zzjpVar.zza(this.zze);
                            zzjpVar.zzj(this.zzb.zzb);
                            zzjpVar.zzk(4096);
                            zzjpVar.zzw(this.zzb.zze);
                            zzjpVar.zzx(this.zzb.zzd);
                            zzjpVar.zzd(this.zzc);
                            this.zzd.zza(zzjpVar.zzD());
                            this.zzh = true;
                        }
                        this.zza.zzh(0);
                        zzqo.zzb(this.zzd, this.zza, 4);
                        this.zzf = 2;
                    } else {
                        this.zzg = 0;
                        this.zzf = 1;
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zze() {
    }

    public zzvh(String str) {
        this.zzf = 0;
        zzahd zzahdVar = new zzahd(4);
        this.zza = zzahdVar;
        zzahdVar.zzi()[0] = -1;
        this.zzb = new zznw();
        this.zzc = str;
    }
}
