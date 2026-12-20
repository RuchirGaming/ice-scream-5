package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzgf extends zzga {
    zzgf() {
    }

    @Override // com.google.android.gms.internal.measurement.zzga
    public final void zza(Throwable th, Throwable th2) {
        th.addSuppressed(th2);
    }
}
