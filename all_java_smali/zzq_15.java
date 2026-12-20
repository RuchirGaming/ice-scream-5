package com.google.android.gms.ads.nonagon.signalgeneration;

import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzbba;
import com.google.android.gms.internal.ads.zzbfq;
import com.google.android.gms.internal.ads.zzcbg;
import com.google.android.gms.internal.ads.zzccn;
import com.google.android.gms.internal.ads.zzfko;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzq implements zzfko<zzaf> {
    final /* synthetic */ zzcbg zza;
    final /* synthetic */ zzt zzb;

    zzq(zzt zztVar, zzcbg zzcbgVar) {
        this.zzb = zztVar;
        this.zza = zzcbgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final void zza(Throwable th) {
        try {
            zzcbg zzcbgVar = this.zza;
            String strValueOf = String.valueOf(th.getMessage());
            zzcbgVar.zzb(strValueOf.length() != 0 ? "Internal error. ".concat(strValueOf) : new String("Internal error. "));
        } catch (RemoteException e) {
            zzccn.zzg("", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final /* bridge */ /* synthetic */ void zzb(zzaf zzafVar) {
        zzaf zzafVar2 = zzafVar;
        if (!((Boolean) zzbba.zzc().zzb(zzbfq.zzfc)).booleanValue()) {
            try {
                this.zza.zzb("QueryInfo generation has been disabled.");
                return;
            } catch (RemoteException e) {
                String strValueOf = String.valueOf(e);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 39);
                sb.append("QueryInfo generation has been disabled.");
                sb.append(strValueOf);
                com.google.android.gms.ads.internal.util.zze.zzf(sb.toString());
                return;
            }
        }
        try {
            if (zzafVar2 == null) {
                this.zza.zzc(null, null, null);
                return;
            }
            try {
                String strOptString = new JSONObject(zzafVar2.zzb).optString("request_id", "");
                if (TextUtils.isEmpty(strOptString)) {
                    com.google.android.gms.ads.internal.util.zze.zzi("The request ID is empty in request JSON.");
                    this.zza.zzb("Internal error: request ID is empty in request JSON.");
                } else {
                    if (((Boolean) zzbba.zzc().zzb(zzbfq.zzeZ)).booleanValue()) {
                        this.zzb.zzp.zza(strOptString, zzafVar2.zzb);
                    }
                    this.zza.zzc(zzafVar2.zza, zzafVar2.zzb, zzafVar2.zzc);
                }
            } catch (JSONException e2) {
                com.google.android.gms.ads.internal.util.zze.zzi("Failed to create JSON object from the request string.");
                zzcbg zzcbgVar = this.zza;
                String strValueOf2 = String.valueOf(e2);
                StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 33);
                sb2.append("Internal error for request JSON: ");
                sb2.append(strValueOf2);
                zzcbgVar.zzb(sb2.toString());
            }
        } catch (RemoteException e3) {
            zzccn.zzg("", e3);
        }
    }
}
