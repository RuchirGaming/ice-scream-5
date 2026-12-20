package com.google.android.gms.internal.ads;

import android.net.Uri;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzabf implements zzafh, zzzy {
    final /* synthetic */ zzabk zza;
    private final Uri zzc;
    private final zzafo zzd;
    private final zzabb zze;
    private final zzpu zzf;
    private final zzafv zzg;
    private volatile boolean zzi;
    private long zzk;
    private zzqq zzn;
    private boolean zzo;
    private final zzqj zzh = new zzqj();
    private boolean zzj = true;
    private long zzm = -1;
    private final long zzb = zzaaa.zza();
    private zzaej zzl = zzj(0);

    public zzabf(zzabk zzabkVar, Uri uri, zzaef zzaefVar, zzabb zzabbVar, zzpu zzpuVar, zzafv zzafvVar) {
        this.zza = zzabkVar;
        this.zzc = uri;
        this.zzd = new zzafo(zzaefVar);
        this.zze = zzabbVar;
        this.zzf = zzpuVar;
        this.zzg = zzafvVar;
    }

    static /* synthetic */ void zzi(zzabf zzabfVar, long j, long j2) {
        zzabfVar.zzh.zza = j;
        zzabfVar.zzk = j2;
        zzabfVar.zzj = true;
        zzabfVar.zzo = false;
    }

    private final zzaej zzj(long j) {
        zzaei zzaeiVar = new zzaei();
        zzaeiVar.zza(this.zzc);
        zzaeiVar.zzc(j);
        zzaeiVar.zzd(6);
        zzaeiVar.zzb(zzabk.zzb);
        return zzaeiVar.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzafh
    public final void zzb() {
        this.zzi = true;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x01ea */
    @Override // com.google.android.gms.internal.ads.zzafh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzc() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 559
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzabf.zzc():void");
    }

    @Override // com.google.android.gms.internal.ads.zzzy
    public final void zza(zzahd zzahdVar) {
        long jMax = !this.zzo ? this.zzk : Math.max(this.zza.zzS(), this.zzk);
        int iZzd = zzahdVar.zzd();
        zzqq zzqqVar = this.zzn;
        if (zzqqVar == null) {
            throw null;
        }
        zzqo.zzb(zzqqVar, zzahdVar, iZzd);
        zzqqVar.zzd(jMax, 1, iZzd, 0, null);
        this.zzo = true;
    }
}
