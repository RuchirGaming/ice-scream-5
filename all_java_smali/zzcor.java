package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcor implements zzblp<Object> {
    final /* synthetic */ zzcos zza;

    zzcor(zzcos zzcosVar) {
        this.zza = zzcosVar;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object obj, Map<String, String> map) {
        if (zzcos.zze(this.zza, map)) {
            this.zza.zzc.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.zzcoq
                private final zzcor zza;

                {
                    this.zza = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zza.zzd.zzg();
                }
            });
        }
    }
}
