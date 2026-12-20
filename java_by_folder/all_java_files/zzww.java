package com.google.android.gms.internal.ads;

import android.media.MediaCodec;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class zzww extends zzoj {
    public final zzwx zza;
    public final String zzb;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzww(Throwable th, zzwx zzwxVar) {
        String diagnosticInfo = null;
        String strValueOf = String.valueOf(zzwxVar == null ? null : zzwxVar.zza);
        super(strValueOf.length() != 0 ? "Decoder failed: ".concat(strValueOf) : new String("Decoder failed: "), th);
        this.zza = zzwxVar;
        if (zzaht.zza >= 21 && (th instanceof MediaCodec.CodecException)) {
            diagnosticInfo = ((MediaCodec.CodecException) th).getDiagnosticInfo();
        }
        this.zzb = diagnosticInfo;
    }
}
