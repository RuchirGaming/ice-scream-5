package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.controller.BannerJSAdapter;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
@ParametersAreNonnullByDefault
public final class zzbmd implements zzblp<Object> {
    private final Object zza = new Object();
    private final Map<String, zzbmc> zzb = new HashMap();

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object obj, Map<String, String> map) {
        String strConcat;
        String str = map.get("id");
        String str2 = map.get(BannerJSAdapter.FAIL);
        String str3 = map.get("fail_reason");
        String str4 = map.get("fail_stack");
        String str5 = map.get(IronSourceConstants.EVENTS_RESULT);
        if (true == TextUtils.isEmpty(str4)) {
            str3 = "Unknown Fail Reason.";
        }
        if (TextUtils.isEmpty(str4)) {
            strConcat = "";
        } else {
            String strValueOf = String.valueOf(str4);
            strConcat = strValueOf.length() != 0 ? "\n".concat(strValueOf) : new String("\n");
        }
        synchronized (this.zza) {
            zzbmc zzbmcVarRemove = this.zzb.remove(str);
            if (zzbmcVarRemove == null) {
                String strValueOf2 = String.valueOf(str);
                com.google.android.gms.ads.internal.util.zze.zzi(strValueOf2.length() != 0 ? "Received result for unexpected method invocation: ".concat(strValueOf2) : new String("Received result for unexpected method invocation: "));
                return;
            }
            if (!TextUtils.isEmpty(str2)) {
                String strValueOf3 = String.valueOf(str3);
                String strValueOf4 = String.valueOf(strConcat);
                zzbmcVarRemove.zzb(strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3));
            } else {
                if (str5 == null) {
                    zzbmcVarRemove.zza(null);
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str5);
                    if (com.google.android.gms.ads.internal.util.zze.zzc()) {
                        String strValueOf5 = String.valueOf(jSONObject.toString(2));
                        com.google.android.gms.ads.internal.util.zze.zza(strValueOf5.length() != 0 ? "Result GMSG: ".concat(strValueOf5) : new String("Result GMSG: "));
                    }
                    zzbmcVarRemove.zza(jSONObject);
                } catch (JSONException e) {
                    zzbmcVarRemove.zzb(e.getMessage());
                }
            }
        }
    }

    public final void zzb(String str, zzbmc zzbmcVar) {
        synchronized (this.zza) {
            this.zzb.put(str, zzbmcVar);
        }
    }

    public final <EngineT extends zzbou> zzfla<JSONObject> zzc(EngineT enginet, String str, JSONObject jSONObject) {
        zzcde zzcdeVar = new zzcde();
        com.google.android.gms.ads.internal.zzs.zzc();
        String string = UUID.randomUUID().toString();
        zzb(string, new zzbmb(this, zzcdeVar));
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", string);
            jSONObject2.put("args", jSONObject);
            enginet.zzr(str, jSONObject2);
        } catch (Exception e) {
            zzcdeVar.zzd(e);
        }
        return zzcdeVar;
    }
}
