package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzmy extends Exception {
    public final boolean zza;
    public final zzjq zzb;

    public zzmy(int i, zzjq zzjqVar, boolean z) {
        StringBuilder sb = new StringBuilder(36);
        sb.append("AudioTrack write failed: ");
        sb.append(i);
        super(sb.toString());
        this.zza = z;
        this.zzb = zzjqVar;
    }
}
