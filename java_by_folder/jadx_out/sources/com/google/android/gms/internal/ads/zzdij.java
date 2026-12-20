package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.view.View;
import com.google.android.exoplayer2.C;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdij {
    private final zzdmy zza;
    private final zzdlt zzb;
    private final zzcph zzc;
    private final zzdhh zzd;

    public zzdij(zzdmy zzdmyVar, zzdlt zzdltVar, zzcph zzcphVar, zzdhh zzdhhVar) {
        this.zza = zzdmyVar;
        this.zzb = zzdltVar;
        this.zzc = zzcphVar;
        this.zzd = zzdhhVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View zza() throws zzcim {
        zzcib zzcibVarZza = this.zza.zza(zzazx.zzb(), null, null);
        View view = (View) zzcibVarZza;
        view.setVisibility(8);
        zzcibVarZza.zzab("/sendMessageToSdk", new zzblp(this) { // from class: com.google.android.gms.internal.ads.zzdid
            private final zzdij zza;

            {
                this.zza = this;
            }

            @Override // com.google.android.gms.internal.ads.zzblp
            public final void zza(Object obj, Map map) {
                this.zza.zzf((zzcib) obj, map);
            }
        });
        zzcibVarZza.zzab("/adMuted", new zzblp(this) { // from class: com.google.android.gms.internal.ads.zzdie
            private final zzdij zza;

            {
                this.zza = this;
            }

            @Override // com.google.android.gms.internal.ads.zzblp
            public final void zza(Object obj, Map map) {
                this.zza.zze((zzcib) obj, map);
            }
        });
        this.zzb.zzh(new WeakReference(zzcibVarZza), "/loadHtml", new zzblp(this) { // from class: com.google.android.gms.internal.ads.zzdif
            private final zzdij zza;

            {
                this.zza = this;
            }

            @Override // com.google.android.gms.internal.ads.zzblp
            public final void zza(Object obj, final Map map) {
                final zzdij zzdijVar = this.zza;
                zzcib zzcibVar = (zzcib) obj;
                zzcibVar.zzR().zzw(new zzcjn(zzdijVar, map) { // from class: com.google.android.gms.internal.ads.zzdii
                    private final zzdij zza;
                    private final Map zzb;

                    {
                        this.zza = zzdijVar;
                        this.zzb = map;
                    }

                    @Override // com.google.android.gms.internal.ads.zzcjn
                    public final void zza(boolean z) {
                        this.zza.zzd(this.zzb, z);
                    }
                });
                String str = (String) map.get("overlayHtml");
                String str2 = (String) map.get("baseUrl");
                if (TextUtils.isEmpty(str2)) {
                    zzcibVar.loadData(str, "text/html", C.UTF8_NAME);
                } else {
                    zzcibVar.loadDataWithBaseURL(str2, str, "text/html", C.UTF8_NAME, null);
                }
            }
        });
        this.zzb.zzh(new WeakReference(zzcibVarZza), "/showOverlay", new zzblp(this) { // from class: com.google.android.gms.internal.ads.zzdig
            private final zzdij zza;

            {
                this.zza = this;
            }

            @Override // com.google.android.gms.internal.ads.zzblp
            public final void zza(Object obj, Map map) {
                this.zza.zzc((zzcib) obj, map);
            }
        });
        this.zzb.zzh(new WeakReference(zzcibVarZza), "/hideOverlay", new zzblp(this) { // from class: com.google.android.gms.internal.ads.zzdih
            private final zzdij zza;

            {
                this.zza = this;
            }

            @Override // com.google.android.gms.internal.ads.zzblp
            public final void zza(Object obj, Map map) {
                this.zza.zzb((zzcib) obj, map);
            }
        });
        return view;
    }

    final /* synthetic */ void zzb(zzcib zzcibVar, Map map) {
        com.google.android.gms.ads.internal.util.zze.zzh("Hiding native ads overlay.");
        zzcibVar.zzH().setVisibility(8);
        this.zzc.zze(false);
    }

    final /* synthetic */ void zzc(zzcib zzcibVar, Map map) {
        com.google.android.gms.ads.internal.util.zze.zzh("Showing native ads overlay.");
        zzcibVar.zzH().setVisibility(0);
        this.zzc.zze(true);
    }

    final /* synthetic */ void zzd(Map map, boolean z) {
        HashMap map2 = new HashMap();
        map2.put("messageType", "htmlLoaded");
        map2.put("id", (String) map.get("id"));
        this.zzb.zzf("sendMessageToNativeJs", map2);
    }

    final /* synthetic */ void zze(zzcib zzcibVar, Map map) {
        this.zzd.zzs();
    }

    final /* synthetic */ void zzf(zzcib zzcibVar, Map map) {
        this.zzb.zzf("sendMessageToNativeJs", map);
    }
}
