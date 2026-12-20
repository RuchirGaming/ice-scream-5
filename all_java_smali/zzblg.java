package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzblg implements zzblp<zzcib> {
    zzblg() {
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(zzcib zzcibVar, Map map) {
        zzcib zzcibVar2 = zzcibVar;
        if (zzcibVar2.zzay() != null) {
            zzcibVar2.zzay().zza();
        }
        com.google.android.gms.ads.internal.overlay.zzl zzlVarZzN = zzcibVar2.zzN();
        if (zzlVarZzN != null) {
            zzlVarZzN.zzb();
            return;
        }
        com.google.android.gms.ads.internal.overlay.zzl zzlVarZzO = zzcibVar2.zzO();
        if (zzlVarZzO != null) {
            zzlVarZzO.zzb();
        } else {
            com.google.android.gms.ads.internal.util.zze.zzi("A GMSG tried to close something that wasn't an overlay.");
        }
    }
}
