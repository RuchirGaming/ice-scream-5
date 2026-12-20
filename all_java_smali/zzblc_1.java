package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final /* synthetic */ class zzblc implements zzblp {
    static final zzblp zza = new zzblc();

    private zzblc() {
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object obj, Map map) {
        zzcjk zzcjkVar = (zzcjk) obj;
        zzblp<zzcib> zzblpVar = zzblo.zza;
        String str = (String) map.get("tx");
        String str2 = (String) map.get("ty");
        String str3 = (String) map.get("td");
        try {
            int i = Integer.parseInt(str);
            int i2 = Integer.parseInt(str2);
            int i3 = Integer.parseInt(str3);
            zzfb zzfbVarZzU = zzcjkVar.zzU();
            if (zzfbVarZzU != null) {
                zzfbVarZzU.zzb().zze(i, i2, i3);
            }
        } catch (NumberFormatException unused) {
            com.google.android.gms.ads.internal.util.zze.zzi("Could not parse touch parameters from gmsg.");
        }
    }
}
