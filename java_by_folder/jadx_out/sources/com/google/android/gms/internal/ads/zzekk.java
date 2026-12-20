package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzekk implements zzeld<zzekl> {
    final String zza;
    private final zzflb zzb;
    private final ScheduledExecutorService zzc;
    private final zzeed zzd;
    private final Context zze;
    private final zzetk zzf;
    private final zzedy zzg;

    public zzekk(zzflb zzflbVar, ScheduledExecutorService scheduledExecutorService, String str, zzeed zzeedVar, Context context, zzetk zzetkVar, zzedy zzedyVar) {
        this.zzb = zzflbVar;
        this.zzc = scheduledExecutorService;
        this.zza = str;
        this.zzd = zzeedVar;
        this.zze = context;
        this.zzf = zzetkVar;
        this.zzg = zzedyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeld
    public final zzfla<zzekl> zza() {
        return zzfks.zze(new zzfjy(this) { // from class: com.google.android.gms.internal.ads.zzekg
            private final zzekk zza;

            {
                this.zza = this;
            }

            @Override // com.google.android.gms.internal.ads.zzfjy
            public final zzfla zza() {
                return this.zza.zzc();
            }
        }, this.zzb);
    }

    final /* synthetic */ zzfla zzb(String str, List list, Bundle bundle) throws Exception {
        zzcde zzcdeVar = new zzcde();
        this.zzg.zza(str);
        zzbtl zzbtlVarZzb = this.zzg.zzb(str);
        if (zzbtlVarZzb == null) {
            throw null;
        }
        zzbtlVarZzb.zze(ObjectWrapper.wrap(this.zze), this.zza, bundle, (Bundle) list.get(0), this.zzf.zze, new zzeeg(str, zzbtlVarZzb, zzcdeVar));
        return zzcdeVar;
    }

    final /* bridge */ /* synthetic */ zzfla zzc() {
        Map<String, List<Bundle>> mapZzb = this.zzd.zzb(this.zza, this.zzf.zzf);
        final ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<Bundle>> entry : mapZzb.entrySet()) {
            final String key = entry.getKey();
            final List<Bundle> value = entry.getValue();
            Bundle bundle = this.zzf.zzd.zzm;
            final Bundle bundle2 = bundle != null ? bundle.getBundle(key) : null;
            arrayList.add(zzfks.zzf((zzfkj) zzfks.zzh(zzfkj.zzw(zzfks.zze(new zzfjy(this, key, value, bundle2) { // from class: com.google.android.gms.internal.ads.zzekh
                private final zzekk zza;
                private final String zzb;
                private final List zzc;
                private final Bundle zzd;

                {
                    this.zza = this;
                    this.zzb = key;
                    this.zzc = value;
                    this.zzd = bundle2;
                }

                @Override // com.google.android.gms.internal.ads.zzfjy
                public final zzfla zza() {
                    return this.zza.zzb(this.zzb, this.zzc, this.zzd);
                }
            }, this.zzb)), ((Long) zzbba.zzc().zzb(zzbfq.zzaX)).longValue(), TimeUnit.MILLISECONDS, this.zzc), Throwable.class, new zzfei(key) { // from class: com.google.android.gms.internal.ads.zzeki
                private final String zza;

                {
                    this.zza = key;
                }

                @Override // com.google.android.gms.internal.ads.zzfei
                public final Object apply(Object obj) {
                    String strValueOf = String.valueOf(this.zza);
                    com.google.android.gms.ads.internal.util.zze.zzf(strValueOf.length() != 0 ? "Error calling adapter: ".concat(strValueOf) : new String("Error calling adapter: "));
                    return null;
                }
            }, this.zzb));
        }
        return zzfks.zzo(arrayList).zza(new Callable(arrayList) { // from class: com.google.android.gms.internal.ads.zzekj
            private final List zza;

            {
                this.zza = arrayList;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                List<zzfla> list = this.zza;
                JSONArray jSONArray = new JSONArray();
                for (zzfla zzflaVar : list) {
                    if (((JSONObject) zzflaVar.get()) != null) {
                        jSONArray.put(zzflaVar.get());
                    }
                }
                if (jSONArray.length() == 0) {
                    return null;
                }
                return new zzekl(jSONArray.toString());
            }
        }, this.zzb);
    }
}
