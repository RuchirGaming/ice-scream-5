package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.util.Clock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcac {
    private Context zza;
    private Clock zzb;
    private com.google.android.gms.ads.internal.util.zzg zzc;
    private zzcaw zzd;

    private zzcac() {
    }

    /* synthetic */ zzcac(zzcab zzcabVar) {
    }

    public final zzcac zza(Context context) {
        if (context == null) {
            throw null;
        }
        this.zza = context;
        return this;
    }

    public final zzcac zzb(Clock clock) {
        if (clock == null) {
            throw null;
        }
        this.zzb = clock;
        return this;
    }

    public final zzcac zzc(com.google.android.gms.ads.internal.util.zzg zzgVar) {
        this.zzc = zzgVar;
        return this;
    }

    public final zzcac zzd(zzcaw zzcawVar) {
        this.zzd = zzcawVar;
        return this;
    }

    public final zzcax zze() {
        zzgdw.zzc(this.zza, Context.class);
        zzgdw.zzc(this.zzb, Clock.class);
        zzgdw.zzc(this.zzc, com.google.android.gms.ads.internal.util.zzg.class);
        zzgdw.zzc(this.zzd, zzcaw.class);
        return new zzcad(this.zza, this.zzb, this.zzc, this.zzd, null);
    }
}
