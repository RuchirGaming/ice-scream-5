package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdsa {
    private final zzdro zza;
    private final zzdni zzb;
    private final Object zzc = new Object();
    private final List<zzdrz> zzd = new ArrayList();
    private boolean zze;

    zzdsa(zzdro zzdroVar, zzdni zzdniVar) {
        this.zza = zzdroVar;
        this.zzb = zzdniVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzd(List<zzbnj> list) {
        zzbty zzbtyVar;
        synchronized (this.zzc) {
            if (this.zze) {
                return;
            }
            for (zzbnj zzbnjVar : list) {
                List<zzdrz> list2 = this.zzd;
                String str = zzbnjVar.zza;
                zzdnh zzdnhVarZzc = this.zzb.zzc(str);
                String string = (zzdnhVarZzc == null || (zzbtyVar = zzdnhVarZzc.zzb) == null) ? "" : zzbtyVar.toString();
                list2.add(new zzdrz(str, string, zzbnjVar.zzb ? 1 : 0, zzbnjVar.zzd, zzbnjVar.zzc));
            }
            this.zze = true;
        }
    }

    public final void zza() {
        this.zza.zzb(new zzdry(this));
    }

    public final JSONArray zzb() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        synchronized (this.zzc) {
            if (!this.zze) {
                if (!this.zza.zze()) {
                    zza();
                    return jSONArray;
                }
                zzd(this.zza.zzd());
            }
            Iterator<zzdrz> it = this.zzd.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().zza());
            }
            return jSONArray;
        }
    }
}
