package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzrd implements zzpr {
    public static final zzpx zza = zzrc.zza;
    private final byte[] zzb;
    private final zzahd zzc;
    private final zzpy zzd;
    private zzpu zze;
    private zzqq zzf;
    private int zzg;
    private zzxu zzh;
    private zzqe zzi;
    private int zzj;
    private int zzk;
    private zzrb zzl;
    private int zzm;
    private long zzn;

    public zzrd() {
        this(0);
    }

    private final long zza(zzahd zzahdVar, boolean z) {
        boolean zZza;
        if (this.zzi == null) {
            throw null;
        }
        int iZzg = zzahdVar.zzg();
        while (iZzg <= zzahdVar.zze() - 16) {
            zzahdVar.zzh(iZzg);
            if (zzpz.zza(zzahdVar, this.zzi, this.zzk, this.zzd)) {
                zzahdVar.zzh(iZzg);
                return this.zzd.zza;
            }
            iZzg++;
        }
        if (!z) {
            zzahdVar.zzh(iZzg);
            return -1L;
        }
        while (iZzg <= zzahdVar.zze() - this.zzj) {
            zzahdVar.zzh(iZzg);
            try {
                zZza = zzpz.zza(zzahdVar, this.zzi, this.zzk, this.zzd);
            } catch (IndexOutOfBoundsException unused) {
                zZza = false;
            }
            if (zzahdVar.zzg() <= zzahdVar.zze() && zZza) {
                zzahdVar.zzh(iZzg);
                return this.zzd.zza;
            }
            iZzg++;
        }
        zzahdVar.zzh(zzahdVar.zze());
        return -1L;
    }

    private final void zzb() {
        long j = this.zzn;
        zzqe zzqeVar = this.zzi;
        int i = zzaht.zza;
        this.zzf.zzd((j * 1000000) / ((long) zzqeVar.zze), 1, this.zzm, 0, null);
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final boolean zzd(zzps zzpsVar) throws Throwable {
        zzqb.zza(zzpsVar, false);
        zzahd zzahdVar = new zzahd(4);
        ((zzpo) zzpsVar).zzh(zzahdVar.zzi(), 0, 4, false);
        return zzahdVar.zzt() == 1716281667;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zze(zzpu zzpuVar) {
        this.zze = zzpuVar;
        this.zzf = zzpuVar.zzbi(0, 1);
        zzpuVar.zzbj();
    }

    public zzrd(int i) {
        this.zzb = new byte[42];
        this.zzc = new zzahd(new byte[32768], 0);
        this.zzd = new zzpy();
        this.zzg = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zzg(long j, long j2) {
        if (j == 0) {
            this.zzg = 0;
        } else {
            zzrb zzrbVar = this.zzl;
            if (zzrbVar != null) {
                zzrbVar.zzb(j2);
            }
        }
        this.zzn = j2 != 0 ? -1L : 0L;
        this.zzm = 0;
        this.zzc.zza(0);
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final int zzf(zzps zzpsVar, zzqj zzqjVar) throws Throwable {
        boolean zZzg;
        zzqe zzqeVar;
        zzqm zzqlVar;
        boolean z;
        int i = this.zzg;
        if (i == 0) {
            zzpsVar.zzl();
            long jZzm = zzpsVar.zzm();
            zzxu zzxuVarZza = zzqb.zza(zzpsVar, true);
            ((zzpo) zzpsVar).zze((int) (zzpsVar.zzm() - jZzm), false);
            this.zzh = zzxuVarZza;
            this.zzg = 1;
            return 0;
        }
        if (i == 1) {
            ((zzpo) zzpsVar).zzh(this.zzb, 0, 42, false);
            zzpsVar.zzl();
            this.zzg = 2;
            return 0;
        }
        if (i == 2) {
            zzahd zzahdVar = new zzahd(4);
            ((zzpo) zzpsVar).zzb(zzahdVar.zzi(), 0, 4, false);
            if (zzahdVar.zzt() != 1716281667) {
                throw new zzkr("Failed to read FLAC stream marker.");
            }
            this.zzg = 3;
            return 0;
        }
        if (i == 3) {
            zzqa zzqaVar = new zzqa(this.zzi);
            do {
                zzpsVar.zzl();
                zzahc zzahcVar = new zzahc(new byte[4], 4);
                zzpo zzpoVar = (zzpo) zzpsVar;
                zzpoVar.zzh(zzahcVar.zza, 0, 4, false);
                zZzg = zzahcVar.zzg();
                int iZzh = zzahcVar.zzh(7);
                int iZzh2 = zzahcVar.zzh(24) + 4;
                if (iZzh == 0) {
                    byte[] bArr = new byte[38];
                    zzpoVar.zzb(bArr, 0, 38, false);
                    zzqaVar.zza = new zzqe(bArr, 4);
                } else {
                    zzqe zzqeVar2 = zzqaVar.zza;
                    if (zzqeVar2 == null) {
                        throw new IllegalArgumentException();
                    }
                    if (iZzh == 3) {
                        zzahd zzahdVar2 = new zzahd(iZzh2);
                        zzpoVar.zzb(zzahdVar2.zzi(), 0, iZzh2, false);
                        zzqaVar.zza = zzqeVar2.zze(zzqb.zzb(zzahdVar2));
                    } else if (iZzh == 4) {
                        zzahd zzahdVar3 = new zzahd(iZzh2);
                        zzpoVar.zzb(zzahdVar3.zzi(), 0, iZzh2, false);
                        zzahdVar3.zzk(4);
                        zzqaVar.zza = zzqeVar2.zzf(Arrays.asList(zzqv.zzb(zzahdVar3, false, false).zzb));
                    } else if (iZzh == 6) {
                        zzahd zzahdVar4 = new zzahd(iZzh2);
                        zzpoVar.zzb(zzahdVar4.zzi(), 0, iZzh2, false);
                        zzahdVar4.zzk(4);
                        int iZzv = zzahdVar4.zzv();
                        String strZzE = zzahdVar4.zzE(zzahdVar4.zzv(), zzfeg.zza);
                        String strZzE2 = zzahdVar4.zzE(zzahdVar4.zzv(), zzfeg.zzc);
                        int iZzv2 = zzahdVar4.zzv();
                        int iZzv3 = zzahdVar4.zzv();
                        int iZzv4 = zzahdVar4.zzv();
                        int iZzv5 = zzahdVar4.zzv();
                        int iZzv6 = zzahdVar4.zzv();
                        byte[] bArr2 = new byte[iZzv6];
                        zzahdVar4.zzm(bArr2, 0, iZzv6);
                        zzqaVar.zza = zzqeVar2.zzg(Collections.singletonList(new zzya(iZzv, strZzE, strZzE2, iZzv2, iZzv3, iZzv4, iZzv5, bArr2)));
                    } else {
                        zzpoVar.zze(iZzh2, false);
                    }
                }
                zzqeVar = zzqaVar.zza;
                int i2 = zzaht.zza;
                this.zzi = zzqeVar;
            } while (!zZzg);
            if (zzqeVar == null) {
                throw null;
            }
            this.zzj = Math.max(zzqeVar.zzc, 6);
            this.zzf.zza(this.zzi.zzc(this.zzb, this.zzh));
            this.zzg = 4;
            return 0;
        }
        if (i == 4) {
            zzpsVar.zzl();
            zzahd zzahdVar5 = new zzahd(2);
            ((zzpo) zzpsVar).zzh(zzahdVar5.zzi(), 0, 2, false);
            int iZzo = zzahdVar5.zzo();
            if ((iZzo >> 2) != 16382) {
                zzpsVar.zzl();
                throw new zzkr("First frame does not start with sync code.");
            }
            zzpsVar.zzl();
            this.zzk = iZzo;
            zzpu zzpuVar = this.zze;
            int i3 = zzaht.zza;
            long jZzn = zzpsVar.zzn();
            long jZzo = zzpsVar.zzo();
            zzqe zzqeVar3 = this.zzi;
            if (zzqeVar3 == null) {
                throw null;
            }
            if (zzqeVar3.zzk != null) {
                zzqlVar = new zzqc(zzqeVar3, jZzn);
            } else if (jZzo == -1 || zzqeVar3.zzj <= 0) {
                zzqlVar = new zzql(zzqeVar3.zza(), 0L);
            } else {
                zzrb zzrbVar = new zzrb(zzqeVar3, this.zzk, jZzn, jZzo);
                this.zzl = zzrbVar;
                zzqlVar = zzrbVar.zza();
            }
            zzpuVar.zzbk(zzqlVar);
            this.zzg = 5;
            return 0;
        }
        if (this.zzf == null || this.zzi == null) {
            throw null;
        }
        zzrb zzrbVar2 = this.zzl;
        if (zzrbVar2 != null && zzrbVar2.zzc()) {
            return this.zzl.zzd(zzpsVar, zzqjVar);
        }
        if (this.zzn == -1) {
            this.zzn = zzpz.zzc(zzpsVar, this.zzi);
            return 0;
        }
        int iZze = this.zzc.zze();
        if (iZze < 32768) {
            int iZza = zzpsVar.zza(this.zzc.zzi(), iZze, 32768 - iZze);
            z = iZza == -1;
            if (!z) {
                this.zzc.zzf(iZze + iZza);
            } else if (this.zzc.zzd() == 0) {
                zzb();
                return -1;
            }
        } else {
            z = false;
        }
        int iZzg = this.zzc.zzg();
        int i4 = this.zzm;
        int i5 = this.zzj;
        if (i4 < i5) {
            zzahd zzahdVar6 = this.zzc;
            zzahdVar6.zzk(Math.min(i5 - i4, zzahdVar6.zzd()));
        }
        long jZza = zza(this.zzc, z);
        int iZzg2 = this.zzc.zzg() - iZzg;
        this.zzc.zzh(iZzg);
        zzqo.zzb(this.zzf, this.zzc, iZzg2);
        this.zzm += iZzg2;
        if (jZza != -1) {
            zzb();
            this.zzm = 0;
            this.zzn = jZza;
        }
        if (this.zzc.zzd() >= 16) {
            return 0;
        }
        int iZzd = this.zzc.zzd();
        System.arraycopy(this.zzc.zzi(), this.zzc.zzg(), this.zzc.zzi(), 0, iZzd);
        this.zzc.zzh(0);
        this.zzc.zzf(iZzd);
        return 0;
    }
}
