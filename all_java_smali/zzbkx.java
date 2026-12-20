package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final /* synthetic */ class zzbkx implements zzfei {
    static final zzfei zza = new zzbkx();

    private zzbkx() {
    }

    @Override // com.google.android.gms.internal.ads.zzfei
    public final Object apply(Object obj) {
        Throwable th = (Throwable) obj;
        zzblp<zzcib> zzblpVar = zzblo.zza;
        if (!zzbhc.zzj.zze().booleanValue()) {
            return "failure_click_attok";
        }
        com.google.android.gms.ads.internal.zzs.zzg().zzg(th, "prepareClickUrl.attestation1");
        return "failure_click_attok";
    }
}
