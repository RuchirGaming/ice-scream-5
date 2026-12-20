package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final /* synthetic */ class zzdio implements zzblp {
    static final zzblp zza = new zzdio();

    private zzdio() {
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object obj, Map map) {
        com.google.android.gms.ads.internal.util.zze.zzd("Show native ad policy validator overlay.");
        ((zzcib) obj).zzH().setVisibility(0);
    }
}
