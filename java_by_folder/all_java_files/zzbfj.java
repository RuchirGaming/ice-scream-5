package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbfj {
    private final Collection<zzbfi<?>> zza = new ArrayList();
    private final Collection<zzbfi<String>> zzb = new ArrayList();
    private final Collection<zzbfi<String>> zzc = new ArrayList();

    public final void zza(zzbfi zzbfiVar) {
        this.zza.add(zzbfiVar);
    }

    public final void zzb(zzbfi<String> zzbfiVar) {
        this.zzb.add(zzbfiVar);
    }

    public final void zzc(SharedPreferences.Editor editor, int i, JSONObject jSONObject) {
        for (zzbfi<?> zzbfiVar : this.zza) {
            if (zzbfiVar.zzm() == 1) {
                zzbfiVar.zzb(editor, zzbfiVar.zzc(jSONObject));
            }
        }
        if (jSONObject != null) {
            editor.putString("flag_configuration", jSONObject.toString());
        } else {
            zzccn.zzf("Flag Json is null.");
        }
    }

    public final List<String> zzd() {
        ArrayList arrayList = new ArrayList();
        Iterator<zzbfi<String>> it = this.zzb.iterator();
        while (it.hasNext()) {
            String str = (String) zzbba.zzc().zzb(it.next());
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        arrayList.addAll(zzbfr.zza());
        return arrayList;
    }

    public final List<String> zze() {
        List<String> listZzd = zzd();
        Iterator<zzbfi<String>> it = this.zzc.iterator();
        while (it.hasNext()) {
            String str = (String) zzbba.zzc().zzb(it.next());
            if (!TextUtils.isEmpty(str)) {
                listZzd.add(str);
            }
        }
        listZzd.addAll(zzbfr.zzb());
        return listZzd;
    }
}
