package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcop implements zzblp<Object> {
    final /* synthetic */ zzcos zza;

    zzcop(zzcos zzcosVar) {
        this.zza = zzcosVar;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object obj, Map<String, String> map) {
        if (zzcos.zze(this.zza, map)) {
            this.zza.zzc.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.zzcoo
                private final zzcop zza;

                {
                    this.zza = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zza.zzd.zzf();
                }
            });
        }
    }
}
