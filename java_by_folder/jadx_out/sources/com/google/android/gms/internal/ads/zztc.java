package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zztc {
    public final zzqq zza;
    public zztp zzd;
    public zzsy zze;
    public int zzf;
    public int zzg;
    public int zzh;
    public int zzi;
    private boolean zzl;
    public final zzto zzb = new zzto();
    public final zzahd zzc = new zzahd();
    private final zzahd zzj = new zzahd(1);
    private final zzahd zzk = new zzahd();

    public zztc(zzqq zzqqVar, zztp zztpVar, zzsy zzsyVar) {
        this.zza = zzqqVar;
        this.zzd = zztpVar;
        this.zze = zzsyVar;
        zza(zztpVar, zzsyVar);
    }

    static /* synthetic */ boolean zzj(zztc zztcVar, boolean z) {
        zztcVar.zzl = true;
        return true;
    }

    public final void zza(zztp zztpVar, zzsy zzsyVar) {
        this.zzd = zztpVar;
        this.zze = zzsyVar;
        this.zza.zza(zztpVar.zza.zzf);
        zzb();
    }

    public final void zzb() {
        zzto zztoVar = this.zzb;
        zztoVar.zzd = 0;
        zztoVar.zzq = 0L;
        zztoVar.zzr = false;
        zztoVar.zzl = false;
        zztoVar.zzp = false;
        zztoVar.zzn = null;
        this.zzf = 0;
        this.zzh = 0;
        this.zzg = 0;
        this.zzi = 0;
        this.zzl = false;
    }

    public final long zzc() {
        return !this.zzl ? this.zzd.zzf[this.zzf] : this.zzb.zzb(this.zzf);
    }

    public final long zzd() {
        return !this.zzl ? this.zzd.zzc[this.zzf] : this.zzb.zzf[this.zzh];
    }

    public final int zze() {
        return !this.zzl ? this.zzd.zzd[this.zzf] : this.zzb.zzh[this.zzf];
    }

    public final int zzf() {
        int i;
        if (this.zzl) {
            i = this.zzb.zzk[this.zzf] ? 1 : 0;
        } else {
            i = this.zzd.zzg[this.zzf];
        }
        return zzi() != null ? i | 1073741824 : i;
    }

    public final boolean zzg() {
        this.zzf++;
        if (!this.zzl) {
            return false;
        }
        int i = this.zzg + 1;
        this.zzg = i;
        int[] iArr = this.zzb.zzg;
        int i2 = this.zzh;
        if (i != iArr[i2]) {
            return true;
        }
        this.zzh = i2 + 1;
        this.zzg = 0;
        return false;
    }

    public final int zzh(int i, int i2) {
        zzahd zzahdVar;
        zztn zztnVarZzi = zzi();
        if (zztnVarZzi == null) {
            return 0;
        }
        int i3 = zztnVarZzi.zzd;
        if (i3 != 0) {
            zzahdVar = this.zzb.zzo;
        } else {
            byte[] bArr = (byte[]) zzaht.zzd(zztnVarZzi.zze);
            zzahd zzahdVar2 = this.zzk;
            int length = bArr.length;
            zzahdVar2.zzb(bArr, length);
            zzahdVar = this.zzk;
            i3 = length;
        }
        boolean zZzc = this.zzb.zzc(this.zzf);
        boolean z = zZzc || i2 != 0;
        this.zzj.zzi()[0] = (byte) ((true != z ? 0 : 128) | i3);
        this.zzj.zzh(0);
        this.zza.zzc(this.zzj, 1, 1);
        this.zza.zzc(zzahdVar, i3, 1);
        if (!z) {
            return i3 + 1;
        }
        if (!zZzc) {
            this.zzc.zza(8);
            byte[] bArrZzi = this.zzc.zzi();
            bArrZzi[0] = 0;
            bArrZzi[1] = 1;
            bArrZzi[2] = 0;
            bArrZzi[3] = (byte) i2;
            bArrZzi[4] = (byte) ((i >> 24) & 255);
            bArrZzi[5] = (byte) ((i >> 16) & 255);
            bArrZzi[6] = (byte) ((i >> 8) & 255);
            bArrZzi[7] = (byte) (i & 255);
            this.zza.zzc(this.zzc, 8, 1);
            return i3 + 9;
        }
        zzahd zzahdVar3 = this.zzb.zzo;
        int iZzo = zzahdVar3.zzo();
        zzahdVar3.zzk(-2);
        int i4 = (iZzo * 6) + 2;
        if (i2 != 0) {
            this.zzc.zza(i4);
            byte[] bArrZzi2 = this.zzc.zzi();
            zzahdVar3.zzm(bArrZzi2, 0, i4);
            int i5 = (((bArrZzi2[2] & 255) << 8) | (bArrZzi2[3] & 255)) + i2;
            bArrZzi2[2] = (byte) ((i5 >> 8) & 255);
            bArrZzi2[3] = (byte) (i5 & 255);
            zzahdVar3 = this.zzc;
        }
        this.zza.zzc(zzahdVar3, i4, 1);
        return i3 + 1 + i4;
    }

    public final zztn zzi() {
        if (!this.zzl) {
            return null;
        }
        zzto zztoVar = this.zzb;
        zzsy zzsyVar = zztoVar.zza;
        int i = zzaht.zza;
        int i2 = zzsyVar.zza;
        zztn zztnVarZza = zztoVar.zzn;
        if (zztnVarZza == null) {
            zztnVarZza = this.zzd.zza.zza(i2);
        }
        if (zztnVarZza == null || !zztnVarZza.zza) {
            return null;
        }
        return zztnVarZza;
    }
}
