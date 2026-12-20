package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzev implements Runnable {
    final /* synthetic */ zzew zza;

    zzev(zzew zzewVar) {
        this.zza = zzewVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zBooleanValue;
        if (this.zza.zzb != null) {
            return;
        }
        synchronized (zzew.zzd) {
            if (this.zza.zzb == null) {
                boolean z = false;
                try {
                    zBooleanValue = zzbfq.zzbz.zze().booleanValue();
                } catch (IllegalStateException unused) {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    try {
                        zzew.zza = new zzfdh(this.zza.zzc.zza, "ADSHIELD", null);
                    } catch (Throwable unused2) {
                    }
                }
                z = zBooleanValue;
                this.zza.zzb = Boolean.valueOf(z);
                zzew.zzd.open();
            }
        }
    }
}
