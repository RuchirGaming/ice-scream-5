package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.MobileAds;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzebn implements zzfko {
    final /* synthetic */ long zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzess zzc;
    final /* synthetic */ zzesv zzd;
    final /* synthetic */ zzebo zze;

    zzebn(zzebo zzeboVar, long j, String str, zzess zzessVar, zzesv zzesvVar) {
        this.zze = zzeboVar;
        this.zza = j;
        this.zzb = str;
        this.zzc = zzessVar;
        this.zzd = zzesvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final void zza(Throwable th) {
        int i;
        zzazm zzazmVar;
        long jElapsedRealtime = this.zze.zza.elapsedRealtime() - this.zza;
        if (th instanceof TimeoutException) {
            i = 2;
        } else if (th instanceof zzebd) {
            i = 3;
        } else if (th instanceof CancellationException) {
            i = 4;
        } else if (th instanceof zzetp) {
            i = 5;
        } else {
            i = ((th instanceof zzdsp) && zzeuf.zza(th).zza == 3) ? 1 : 6;
        }
        zzebo.zzd(this.zze, this.zzb, i, jElapsedRealtime, this.zzc.zzaa);
        if (this.zze.zzd) {
            this.zze.zzb.zza(this.zzd, this.zzc, i, th instanceof zzdye ? (zzdye) th : null, jElapsedRealtime);
        }
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfC)).booleanValue()) {
            zzazm zzazmVarZza = zzeuf.zza(th);
            int i2 = zzazmVarZza.zza;
            if ((i2 == 3 || i2 == 0) && (zzazmVar = zzazmVarZza.zzd) != null && !zzazmVar.zzc.equals(MobileAds.ERROR_DOMAIN)) {
                zzazmVarZza = zzeuf.zza(new zzdye(13, zzazmVarZza.zzd));
            }
            this.zze.zze.zzc(this.zzc, jElapsedRealtime, zzazmVarZza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final void zzb(Object obj) {
        long jElapsedRealtime = this.zze.zza.elapsedRealtime() - this.zza;
        zzebo.zzd(this.zze, this.zzb, 0, jElapsedRealtime, this.zzc.zzaa);
        if (this.zze.zzd) {
            this.zze.zzb.zza(this.zzd, this.zzc, 0, null, jElapsedRealtime);
        }
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfC)).booleanValue()) {
            this.zze.zze.zzc(this.zzc, jElapsedRealtime, null);
        }
    }
}
