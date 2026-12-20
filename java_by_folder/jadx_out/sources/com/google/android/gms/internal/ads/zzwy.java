package com.google.android.gms.internal.ads;

import android.media.MediaCodec;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzwy extends Exception {
    public final String zza;
    public final boolean zzb;
    public final zzwx zzc;
    public final String zzd;
    public final zzwy zze;

    public zzwy(zzjq zzjqVar, Throwable th, boolean z, int i) {
        String strValueOf = String.valueOf(zzjqVar);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 36);
        sb.append("Decoder init failed: [");
        sb.append(i);
        sb.append("], ");
        sb.append(strValueOf);
        String string = sb.toString();
        String str = zzjqVar.zzl;
        int iAbs = Math.abs(i);
        StringBuilder sb2 = new StringBuilder(75);
        sb2.append("com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_neg_");
        sb2.append(iAbs);
        this(string, th, str, false, null, sb2.toString(), null);
    }

    static /* synthetic */ zzwy zza(zzwy zzwyVar, zzwy zzwyVar2) {
        return new zzwy(zzwyVar.getMessage(), zzwyVar.getCause(), zzwyVar.zza, false, zzwyVar.zzc, zzwyVar.zzd, zzwyVar2);
    }

    public zzwy(zzjq zzjqVar, Throwable th, boolean z, zzwx zzwxVar) {
        String str = zzwxVar.zza;
        String strValueOf = String.valueOf(zzjqVar);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 23 + String.valueOf(strValueOf).length());
        sb.append("Decoder init failed: ");
        sb.append(str);
        sb.append(", ");
        sb.append(strValueOf);
        this(sb.toString(), th, zzjqVar.zzl, false, zzwxVar, (zzaht.zza < 21 || !(th instanceof MediaCodec.CodecException)) ? null : ((MediaCodec.CodecException) th).getDiagnosticInfo(), null);
    }

    private zzwy(String str, Throwable th, String str2, boolean z, zzwx zzwxVar, String str3, zzwy zzwyVar) {
        super(str, th);
        this.zza = str2;
        this.zzb = false;
        this.zzc = zzwxVar;
        this.zzd = str3;
        this.zze = zzwyVar;
    }
}
