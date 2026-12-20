package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzasz implements Runnable {
    final /* synthetic */ zzata zza;

    zzasz(zzata zzataVar) {
        this.zza = zzataVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.zza.zzc) {
            if (this.zza.zzd && this.zza.zze) {
                zzata.zzi(this.zza, false);
                com.google.android.gms.ads.internal.util.zze.zzd("App went background");
                Iterator it = this.zza.zzf.iterator();
                while (it.hasNext()) {
                    try {
                        ((zzatb) it.next()).zza(false);
                    } catch (Exception e) {
                        zzccn.zzg("", e);
                    }
                }
            } else {
                com.google.android.gms.ads.internal.util.zze.zzd("App is still foreground");
            }
        }
    }
}
