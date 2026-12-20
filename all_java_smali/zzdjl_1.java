package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.vungle.warren.model.ReportDBAdapter;
import com.vungle.warren.model.VisionDataDBAdapter;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdjl {
    private final zzflb zza;
    private final zzdjy zzb;
    private final zzdkd zzc;

    public zzdjl(zzflb zzflbVar, zzdjy zzdjyVar, zzdkd zzdkdVar) {
        this.zza = zzflbVar;
        this.zzb = zzdjyVar;
        this.zzc = zzdkdVar;
    }

    public final zzfla<zzdgz> zza(final zzete zzeteVar, final zzess zzessVar, final JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        zzfla zzflaVarZza;
        final zzfla zzflaVarZzb = this.zza.zzb(new Callable(this, zzeteVar, zzessVar, jSONObject) { // from class: com.google.android.gms.internal.ads.zzdjj
            private final zzdjl zza;
            private final zzete zzb;
            private final zzess zzc;
            private final JSONObject zzd;

            {
                this.zza = this;
                this.zzb = zzeteVar;
                this.zzc = zzessVar;
                this.zzd = jSONObject;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() throws zzebr {
                zzete zzeteVar2 = this.zzb;
                zzess zzessVar2 = this.zzc;
                JSONObject jSONObject2 = this.zzd;
                zzdgz zzdgzVar = new zzdgz();
                zzdgzVar.zza(jSONObject2.optInt(ReportDBAdapter.ReportColumns.COLUMN_TEMPATE_ID, -1));
                zzdgzVar.zzl(jSONObject2.optString("custom_template_id"));
                JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("omid_settings");
                zzdgzVar.zzt(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("omid_partner_name") : null);
                zzetk zzetkVar = zzeteVar2.zza.zza;
                if (!zzetkVar.zzg.contains(Integer.toString(zzdgzVar.zzv()))) {
                    int iZzv = zzdgzVar.zzv();
                    StringBuilder sb = new StringBuilder(32);
                    sb.append("Invalid template ID: ");
                    sb.append(iZzv);
                    throw new zzebr(1, sb.toString());
                }
                if (zzdgzVar.zzv() == 3) {
                    if (zzdgzVar.zzQ() == null) {
                        throw new zzebr(1, "No custom template id for custom template ad response.");
                    }
                    if (!zzetkVar.zzh.contains(zzdgzVar.zzQ())) {
                        throw new zzebr(1, "Unexpected custom template id in the response.");
                    }
                }
                zzdgzVar.zzi(jSONObject2.optDouble(InMobiNetworkValues.RATING, -1.0d));
                String strOptString = jSONObject2.optString("headline", null);
                if (zzessVar2.zzH) {
                    com.google.android.gms.ads.internal.zzs.zzc();
                    String strZzC = com.google.android.gms.ads.internal.util.zzr.zzC();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(strZzC).length() + 3 + String.valueOf(strOptString).length());
                    sb2.append(strZzC);
                    sb2.append(" : ");
                    sb2.append(strOptString);
                    strOptString = sb2.toString();
                }
                zzdgzVar.zzq("headline", strOptString);
                zzdgzVar.zzq(TtmlNode.TAG_BODY, jSONObject2.optString(TtmlNode.TAG_BODY, null));
                zzdgzVar.zzq("call_to_action", jSONObject2.optString("call_to_action", null));
                zzdgzVar.zzq("store", jSONObject2.optString("store", null));
                zzdgzVar.zzq("price", jSONObject2.optString("price", null));
                zzdgzVar.zzq(VisionDataDBAdapter.VisionDataColumns.COLUMN_ADVERTISER, jSONObject2.optString(VisionDataDBAdapter.VisionDataColumns.COLUMN_ADVERTISER, null));
                return zzdgzVar;
            }
        });
        final zzfla<List<zzbhu>> zzflaVarZzb2 = this.zzb.zzb(jSONObject, "images");
        final zzfla<zzcib> zzflaVarZzc = this.zzb.zzc(jSONObject, "images", zzessVar, zzeteVar.zzb.zzb);
        final zzfla<zzbhu> zzflaVarZza2 = this.zzb.zza(jSONObject, "secondary_image");
        final zzfla<zzbhu> zzflaVarZza3 = this.zzb.zza(jSONObject, "app_icon");
        final zzfla<zzbhr> zzflaVarZzd = this.zzb.zzd(jSONObject, "attribution");
        final zzfla<zzcib> zzflaVarZze = this.zzb.zze(jSONObject, zzessVar, zzeteVar.zzb.zzb);
        final zzdjy zzdjyVar = this.zzb;
        if (jSONObject.optBoolean("enable_omid") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("omid_settings")) != null) {
            final String strOptString = jSONObjectOptJSONObject.optString("omid_html");
            zzflaVarZza = TextUtils.isEmpty(strOptString) ? zzfks.zza(null) : zzfks.zzi(zzfks.zza(null), new zzfjz(zzdjyVar, strOptString) { // from class: com.google.android.gms.internal.ads.zzdjt
                private final zzdjy zza;
                private final String zzb;

                {
                    this.zza = zzdjyVar;
                    this.zzb = strOptString;
                }

                @Override // com.google.android.gms.internal.ads.zzfjz
                public final zzfla zza(Object obj) {
                    return this.zza.zzf(this.zzb, obj);
                }
            }, zzccz.zze);
        } else {
            zzflaVarZza = zzfks.zza(null);
        }
        final zzfla zzflaVar = zzflaVarZza;
        final zzfla<List<zzdkc>> zzflaVarZza4 = this.zzc.zza(jSONObject, "custom_assets");
        return zzfks.zzl(zzflaVarZzb, zzflaVarZzb2, zzflaVarZzc, zzflaVarZza2, zzflaVarZza3, zzflaVarZzd, zzflaVarZze, zzflaVar, zzflaVarZza4).zza(new Callable(this, zzflaVarZzb, zzflaVarZzb2, zzflaVarZza3, zzflaVarZza2, zzflaVarZzd, jSONObject, zzflaVarZze, zzflaVarZzc, zzflaVar, zzflaVarZza4) { // from class: com.google.android.gms.internal.ads.zzdjk
            private final zzdjl zza;
            private final zzfla zzb;
            private final zzfla zzc;
            private final zzfla zzd;
            private final zzfla zze;
            private final zzfla zzf;
            private final JSONObject zzg;
            private final zzfla zzh;
            private final zzfla zzi;
            private final zzfla zzj;
            private final zzfla zzk;

            {
                this.zza = this;
                this.zzb = zzflaVarZzb;
                this.zzc = zzflaVarZzb2;
                this.zzd = zzflaVarZza3;
                this.zze = zzflaVarZza2;
                this.zzf = zzflaVarZzd;
                this.zzg = jSONObject;
                this.zzh = zzflaVarZze;
                this.zzi = zzflaVarZzc;
                this.zzj = zzflaVar;
                this.zzk = zzflaVarZza4;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                zzfla zzflaVar2 = this.zzb;
                zzfla zzflaVar3 = this.zzc;
                zzfla zzflaVar4 = this.zzd;
                zzfla zzflaVar5 = this.zze;
                zzfla zzflaVar6 = this.zzf;
                JSONObject jSONObject2 = this.zzg;
                zzfla zzflaVar7 = this.zzh;
                zzfla zzflaVar8 = this.zzi;
                zzfla zzflaVar9 = this.zzj;
                zzfla zzflaVar10 = this.zzk;
                zzdgz zzdgzVar = (zzdgz) zzflaVar2.get();
                zzdgzVar.zzd((List) zzflaVar3.get());
                zzdgzVar.zzj((zzbik) zzflaVar4.get());
                zzdgzVar.zzk((zzbik) zzflaVar5.get());
                zzdgzVar.zzc((zzbic) zzflaVar6.get());
                zzdgzVar.zze(zzdjy.zzj(jSONObject2));
                zzdgzVar.zzf(zzdjy.zzi(jSONObject2));
                zzcib zzcibVar = (zzcib) zzflaVar7.get();
                if (zzcibVar != null) {
                    zzdgzVar.zzm(zzcibVar);
                    zzdgzVar.zzg(zzcibVar.zzH());
                    zzdgzVar.zzb(zzcibVar.zzh());
                }
                zzcib zzcibVar2 = (zzcib) zzflaVar8.get();
                if (zzcibVar2 != null) {
                    zzdgzVar.zzn(zzcibVar2);
                    zzdgzVar.zzh(zzcibVar2.zzH());
                }
                zzcib zzcibVar3 = (zzcib) zzflaVar9.get();
                if (zzcibVar3 != null) {
                    zzdgzVar.zzo(zzcibVar3);
                }
                for (zzdkc zzdkcVar : (List) zzflaVar10.get()) {
                    if (zzdkcVar.zza != 1) {
                        zzdgzVar.zzr(zzdkcVar.zzb, zzdkcVar.zzd);
                    } else {
                        zzdgzVar.zzq(zzdkcVar.zzb, zzdkcVar.zzc);
                    }
                }
                return zzdgzVar;
            }
        }, this.zza);
    }
}
