package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzmv extends Exception {
    public final boolean zza;
    public final zzjq zzb;

    public zzmv(int i, int i2, int i3, int i4, zzjq zzjqVar, boolean z, Exception exc) {
        StringBuilder sb = new StringBuilder(80);
        sb.append("AudioTrack init failed ");
        sb.append(i);
        sb.append(" Config(");
        sb.append(i2);
        sb.append(", ");
        sb.append(i3);
        sb.append(", ");
        sb.append(i4);
        sb.append(")");
        sb.append("");
        super(sb.toString(), exc);
        this.zza = false;
        this.zzb = zzjqVar;
    }
}
