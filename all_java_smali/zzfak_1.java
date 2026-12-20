package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfak implements Runnable {
    zzfak() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (zzfan.zzc != null) {
            zzfan.zzc.post(zzfan.zzj);
            zzfan.zzc.postDelayed(zzfan.zzk, 200L);
        }
    }
}
