package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@17.6.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
abstract class zzk extends zzi {
    private static final WeakReference<byte[]> zzb = new WeakReference<>(null);
    private WeakReference<byte[]> zza;

    zzk(byte[] bArr) {
        super(bArr);
        this.zza = zzb;
    }

    protected abstract byte[] zzb();

    @Override // com.google.android.gms.common.zzi
    final byte[] zzc() {
        byte[] bArrZzb;
        synchronized (this) {
            bArrZzb = this.zza.get();
            if (bArrZzb == null) {
                bArrZzb = zzb();
                this.zza = new WeakReference<>(bArrZzb);
            }
        }
        return bArrZzb;
    }
}
