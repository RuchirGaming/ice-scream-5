package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzvg implements zzut {
    private final String zza;
    private final zzahd zzb;
    private final zzahc zzc;
    private zzqq zzd;
    private String zze;
    private zzjq zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private long zzk;
    private boolean zzl;
    private int zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private long zzq;
    private int zzr;
    private long zzs;
    private int zzt;
    private String zzu;

    public zzvg(String str) {
        this.zza = str;
        zzahd zzahdVar = new zzahd(1024);
        this.zzb = zzahdVar;
        byte[] bArrZzi = zzahdVar.zzi();
        this.zzc = new zzahc(bArrZzi, bArrZzi.length);
    }

    private final int zzf(zzahc zzahcVar) throws zzkr {
        int iZzb = zzahcVar.zzb();
        zzlt zzltVarZzb = zzlu.zzb(zzahcVar, true);
        this.zzu = zzltVarZzb.zzc;
        this.zzr = zzltVarZzb.zza;
        this.zzt = zzltVarZzb.zzb;
        return iZzb - zzahcVar.zzb();
    }

    private static long zzg(zzahc zzahcVar) {
        return zzahcVar.zzh((zzahcVar.zzh(2) + 1) * 8);
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zza() {
        this.zzg = 0;
        this.zzl = false;
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzb(zzpu zzpuVar, zzwf zzwfVar) {
        zzwfVar.zza();
        this.zzd = zzpuVar.zzbi(zzwfVar.zzb(), 1);
        this.zze = zzwfVar.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzc(long j, int i) {
        this.zzk = j;
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzd(zzahd zzahdVar) throws zzkr {
        int i;
        int i2;
        int iZzh;
        boolean zZzg;
        zzafs.zzf(this.zzd);
        while (zzahdVar.zzd() > 0) {
            int i3 = this.zzg;
            if (i3 != 0) {
                if (i3 == 1) {
                    int iZzn = zzahdVar.zzn();
                    if ((iZzn & 224) == 224) {
                        this.zzj = iZzn;
                        this.zzg = 2;
                    } else if (iZzn != 86) {
                        this.zzg = 0;
                    }
                } else if (i3 != 2) {
                    int iMin = Math.min(zzahdVar.zzd(), this.zzi - this.zzh);
                    zzahdVar.zzm(this.zzc.zza, this.zzh, iMin);
                    int i4 = this.zzh + iMin;
                    this.zzh = i4;
                    if (i4 == this.zzi) {
                        this.zzc.zzd(0);
                        zzahc zzahcVar = this.zzc;
                        if (zzahcVar.zzg()) {
                            if (this.zzl) {
                            }
                            this.zzg = 0;
                        } else {
                            this.zzl = true;
                            int iZzh2 = zzahcVar.zzh(1);
                            if (iZzh2 == 1) {
                                iZzh = zzahcVar.zzh(1);
                                i2 = 1;
                            } else {
                                i2 = iZzh2;
                                iZzh = 0;
                            }
                            this.zzm = iZzh;
                            if (iZzh != 0) {
                                throw new zzkr();
                            }
                            if (i2 == 1) {
                                zzg(zzahcVar);
                                i2 = 1;
                            }
                            if (!zzahcVar.zzg()) {
                                throw new zzkr();
                            }
                            this.zzn = zzahcVar.zzh(6);
                            int iZzh3 = zzahcVar.zzh(4);
                            int iZzh4 = zzahcVar.zzh(3);
                            if (iZzh3 != 0 || iZzh4 != 0) {
                                throw new zzkr();
                            }
                            if (i2 == 0) {
                                int iZzc = zzahcVar.zzc();
                                int iZzf = zzf(zzahcVar);
                                zzahcVar.zzd(iZzc);
                                byte[] bArr = new byte[(iZzf + 7) / 8];
                                zzahcVar.zzi(bArr, 0, iZzf);
                                zzjp zzjpVar = new zzjp();
                                zzjpVar.zza(this.zze);
                                zzjpVar.zzj(MimeTypes.AUDIO_AAC);
                                zzjpVar.zzh(this.zzu);
                                zzjpVar.zzw(this.zzt);
                                zzjpVar.zzx(this.zzr);
                                zzjpVar.zzl(Collections.singletonList(bArr));
                                zzjpVar.zzd(this.zza);
                                zzjq zzjqVarZzD = zzjpVar.zzD();
                                if (!zzjqVarZzD.equals(this.zzf)) {
                                    this.zzf = zzjqVarZzD;
                                    this.zzs = 1024000000 / ((long) zzjqVarZzD.zzz);
                                    this.zzd.zza(zzjqVarZzD);
                                }
                            } else {
                                zzahcVar.zzf(((int) zzg(zzahcVar)) - zzf(zzahcVar));
                            }
                            int iZzh5 = zzahcVar.zzh(3);
                            this.zzo = iZzh5;
                            if (iZzh5 == 0) {
                                zzahcVar.zzf(8);
                            } else if (iZzh5 == 1) {
                                zzahcVar.zzf(9);
                            } else if (iZzh5 == 3 || iZzh5 == 4 || iZzh5 == 5) {
                                zzahcVar.zzf(6);
                            } else {
                                if (iZzh5 != 6 && iZzh5 != 7) {
                                    throw new IllegalStateException();
                                }
                                zzahcVar.zzf(1);
                            }
                            boolean zZzg2 = zzahcVar.zzg();
                            this.zzp = zZzg2;
                            this.zzq = 0L;
                            if (zZzg2) {
                                if (i2 != 1) {
                                    do {
                                        zZzg = zzahcVar.zzg();
                                        this.zzq = (this.zzq << 8) + ((long) zzahcVar.zzh(8));
                                    } while (zZzg);
                                } else {
                                    this.zzq = zzg(zzahcVar);
                                }
                            }
                            if (zzahcVar.zzg()) {
                                zzahcVar.zzf(8);
                            }
                        }
                        if (this.zzm != 0) {
                            throw new zzkr();
                        }
                        if (this.zzn != 0) {
                            throw new zzkr();
                        }
                        if (this.zzo != 0) {
                            throw new zzkr();
                        }
                        int i5 = 0;
                        while (true) {
                            int iZzh6 = zzahcVar.zzh(8);
                            i = i5 + iZzh6;
                            if (iZzh6 != 255) {
                                break;
                            } else {
                                i5 = i;
                            }
                        }
                        int iZzc2 = zzahcVar.zzc();
                        if ((iZzc2 & 7) == 0) {
                            this.zzb.zzh(iZzc2 >> 3);
                        } else {
                            zzahcVar.zzi(this.zzb.zzi(), 0, i * 8);
                            this.zzb.zzh(0);
                        }
                        zzqo.zzb(this.zzd, this.zzb, i);
                        this.zzd.zzd(this.zzk, 1, i, 0, null);
                        this.zzk += this.zzs;
                        if (this.zzp) {
                            zzahcVar.zzf((int) this.zzq);
                        }
                        this.zzg = 0;
                    } else {
                        continue;
                    }
                } else {
                    int iZzn2 = ((this.zzj & (-225)) << 8) | zzahdVar.zzn();
                    this.zzi = iZzn2;
                    if (iZzn2 > this.zzb.zzi().length) {
                        this.zzb.zza(this.zzi);
                        zzahc zzahcVar2 = this.zzc;
                        byte[] bArrZzi = this.zzb.zzi();
                        zzahcVar2.zza(bArrZzi, bArrZzi.length);
                    }
                    this.zzh = 0;
                    this.zzg = 3;
                }
            } else if (zzahdVar.zzn() == 86) {
                this.zzg = 1;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zze() {
    }
}
