package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.ump:user-messaging-platform@@1.0.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzaj implements zzi {
    private final Application zza;
    private final zzal zzb;
    private final Executor zzc;

    public zzaj(Application application, zzal zzalVar, Executor executor) {
        this.zza = application;
        this.zzb = zzalVar;
        this.zzc = executor;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzi
    public final Executor zza() {
        return this.zzc;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // com.google.android.gms.internal.consent_sdk.zzi
    public final boolean zza(String str, JSONObject jSONObject) {
        byte b;
        int iHashCode = str.hashCode();
        if (iHashCode != 94746189) {
            if (iHashCode == 113399775 && str.equals("write")) {
                b = 0;
            } else {
                b = -1;
            }
        } else if (str.equals("clear")) {
            b = 1;
        } else {
            b = -1;
        }
        if (b == 0) {
            zzce zzceVar = new zzce(this.zza);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                String strValueOf = String.valueOf(objOpt);
                StringBuilder sb = new StringBuilder(String.valueOf(next).length() + 23 + String.valueOf(strValueOf).length());
                sb.append("Writing to storage: [");
                sb.append(next);
                sb.append("] ");
                sb.append(strValueOf);
                Log.d("UserMessagingPlatform", sb.toString());
                if (zzceVar.zza(next, objOpt)) {
                    this.zzb.zzd().add(next);
                } else {
                    String strValueOf2 = String.valueOf(next);
                    Log.d("UserMessagingPlatform", strValueOf2.length() != 0 ? "Failed writing key: ".concat(strValueOf2) : new String("Failed writing key: "));
                }
            }
            this.zzb.zze();
            zzceVar.zza();
            return true;
        }
        if (b != 1) {
            return false;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("keys");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            String strValueOf3 = String.valueOf(jSONObject.toString());
            Log.d("UserMessagingPlatform", strValueOf3.length() != 0 ? "Action[clear]: wrong args.".concat(strValueOf3) : new String("Action[clear]: wrong args."));
        } else {
            HashSet hashSet = new HashSet();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (TextUtils.isEmpty(strOptString)) {
                    StringBuilder sb2 = new StringBuilder(46);
                    sb2.append("Action[clear]: empty key at index: ");
                    sb2.append(i);
                    Log.d("UserMessagingPlatform", sb2.toString());
                } else {
                    hashSet.add(strOptString);
                }
            }
            zzcc.zza(this.zza, hashSet);
        }
        return true;
    }
}
