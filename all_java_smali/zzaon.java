package com.google.android.gms.internal.ads;

import android.net.Uri;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzaon implements zzaqq {
    final /* synthetic */ zzaoq zza;
    private final Uri zzb;
    private final zzaqe zzc;
    private final zzaoo zzd;
    private final zzaqw zze;
    private final zzalz zzf;
    private volatile boolean zzg;
    private boolean zzh;
    private long zzi;
    private long zzj;

    public final void zza(long j, long j2) {
        this.zzf.zza = j;
        this.zzi = j2;
        this.zzh = true;
    }

    @Override // com.google.android.gms.internal.ads.zzaqq
    public final void zzb() {
        this.zzg = true;
    }

    @Override // com.google.android.gms.internal.ads.zzaqq
    public final boolean zzc() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzaqq
    public final void zzd() throws Throwable {
        zzalt zzaltVar;
        long j;
        while (!this.zzg) {
            int i = 0;
            try {
                long j2 = this.zzf.zza;
                long jZza = this.zzc.zza(new zzaqg(this.zzb, null, j2, j2, -1L, null, 0));
                this.zzj = jZza;
                if (jZza != -1) {
                    j = j2;
                    jZza += j;
                    this.zzj = jZza;
                } else {
                    j = j2;
                }
                zzaltVar = new zzalt(this.zzc, j, jZza);
                try {
                    zzalu zzaluVarZzb = this.zzd.zzb(zzaltVar, this.zzc.zzc());
                    if (this.zzh) {
                        zzaluVarZzb.zze(j, this.zzi);
                        this.zzh = false;
                    }
                    long jZzh = j;
                    int iZzg = 0;
                    while (iZzg == 0) {
                        try {
                            if (this.zzg) {
                                iZzg = 0;
                                break;
                            }
                            this.zze.zzc();
                            iZzg = zzaluVarZzb.zzg(zzaltVar, this.zzf);
                            if (zzaltVar.zzh() > this.zza.zzg + jZzh) {
                                jZzh = zzaltVar.zzh();
                                this.zze.zzb();
                                this.zza.zzm.post(this.zza.zzl);
                            }
                        } catch (Throwable th) {
                            th = th;
                            i = iZzg;
                            if (i != 1 && zzaltVar != null) {
                                this.zzf.zza = zzaltVar.zzh();
                            }
                            zzarj.zzc(this.zzc);
                            throw th;
                        }
                    }
                    if (iZzg != 1) {
                        this.zzf.zza = zzaltVar.zzh();
                        i = iZzg;
                    }
                    zzarj.zzc(this.zzc);
                    if (i != 0) {
                        return;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                zzaltVar = null;
            }
        }
    }

    public zzaon(zzaoq zzaoqVar, Uri uri, zzaqe zzaqeVar, zzaoo zzaooVar, zzaqw zzaqwVar) {
        this.zza = zzaoqVar;
        if (uri == null) {
            throw null;
        }
        this.zzb = uri;
        if (zzaqeVar == null) {
            throw null;
        }
        this.zzc = zzaqeVar;
        if (zzaooVar == null) {
            throw null;
        }
        this.zzd = zzaooVar;
        this.zze = zzaqwVar;
        this.zzf = new zzalz();
        this.zzh = true;
        this.zzj = -1L;
    }
}
