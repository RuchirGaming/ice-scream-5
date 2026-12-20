package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.ads.mediation.AdUrlAdapter;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdnl {
    private final zzdni zza;
    private final AtomicReference<zzbre> zzb = new AtomicReference<>();

    zzdnl(zzdni zzdniVar) {
        this.zza = zzdniVar;
    }

    private final zzbre zze() throws RemoteException {
        zzbre zzbreVar = this.zzb.get();
        if (zzbreVar != null) {
            return zzbreVar;
        }
        com.google.android.gms.ads.internal.util.zze.zzi("Unexpected call to adapter creator.");
        throw new RemoteException();
    }

    public final void zza(zzbre zzbreVar) {
        this.zzb.compareAndSet(null, zzbreVar);
    }

    public final zzeub zzb(String str, JSONObject jSONObject) throws zzetp {
        zzbrh zzbrhVarZzb;
        try {
            if ("com.google.ads.mediation.admob.AdMobAdapter".equals(str)) {
                zzbrhVarZzb = new zzbsd(new AdMobAdapter());
            } else if ("com.google.ads.mediation.AdUrlAdapter".equals(str)) {
                zzbrhVarZzb = new zzbsd(new AdUrlAdapter());
            } else if ("com.google.ads.mediation.admob.AdMobCustomTabsAdapter".equals(str)) {
                zzbrhVarZzb = new zzbsd(new zzbuc());
            } else {
                zzbre zzbreVarZze = zze();
                if ("com.google.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                    try {
                        String string = jSONObject.getString("class_name");
                        if (zzbreVarZze.zzc(string)) {
                            zzbrhVarZzb = zzbreVarZze.zzb("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter");
                        } else {
                            zzbrhVarZzb = zzbreVarZze.zzd(string) ? zzbreVarZze.zzb(string) : zzbreVarZze.zzb("com.google.ads.mediation.customevent.CustomEventAdapter");
                        }
                    } catch (JSONException e) {
                        com.google.android.gms.ads.internal.util.zze.zzg("Invalid custom event.", e);
                        zzbrhVarZzb = zzbreVarZze.zzb(str);
                    }
                } else {
                    zzbrhVarZzb = zzbreVarZze.zzb(str);
                }
            }
            zzeub zzeubVar = new zzeub(zzbrhVarZzb);
            this.zza.zza(str, zzeubVar);
            return zzeubVar;
        } catch (Throwable th) {
            throw new zzetp(th);
        }
    }

    public final zzbtl zzc(String str) throws RemoteException {
        zzbtl zzbtlVarZzf = zze().zzf(str);
        this.zza.zzb(str, zzbtlVarZzf);
        return zzbtlVarZzf;
    }

    public final boolean zzd() {
        return this.zzb.get() != null;
    }
}
