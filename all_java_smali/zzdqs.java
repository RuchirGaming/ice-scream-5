package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.JsonReader;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.sdk.constants.Constants;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdqs extends zzbmm {
    private final zzdqv zza;
    private final zzdqq zzb;
    private final Map<Long, zzdql> zzc = new HashMap();

    zzdqs(zzdqv zzdqvVar, zzdqq zzdqqVar) {
        this.zza = zzdqvVar;
        this.zzb = zzdqqVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x0081  */
    private static zzazs zzc(Map<String, String> map) {
        zzazt zzaztVar = new zzazt();
        String str = map.get("ad_request");
        if (str == null) {
            return zzaztVar.zza();
        }
        JsonReader jsonReader = new JsonReader(new StringReader(Uri.decode(str)));
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                switch (jsonReader.nextName()) {
                    case "extras":
                        jsonReader.beginObject();
                        Bundle bundle = new Bundle();
                        while (jsonReader.hasNext()) {
                            bundle.putString(jsonReader.nextName(), jsonReader.nextString());
                        }
                        jsonReader.endObject();
                        zzaztVar.zzb(bundle);
                        break;
                    case "keywords":
                        jsonReader.beginArray();
                        ArrayList arrayList = new ArrayList();
                        while (jsonReader.hasNext()) {
                            arrayList.add(jsonReader.nextString());
                        }
                        jsonReader.endArray();
                        zzaztVar.zzc(arrayList);
                        break;
                    case "isTestDevice":
                        zzaztVar.zzd(jsonReader.nextBoolean());
                        break;
                    case "tagForChildDirectedTreatment":
                        if (!jsonReader.nextBoolean()) {
                            zzaztVar.zze(0);
                            break;
                        } else {
                            zzaztVar.zze(1);
                            break;
                        }
                        break;
                    case "tagForUnderAgeOfConsent":
                        if (!jsonReader.nextBoolean()) {
                            zzaztVar.zzf(0);
                            break;
                        } else {
                            zzaztVar.zzf(1);
                            break;
                        }
                        break;
                    case "maxAdContentRating":
                        String strNextString = jsonReader.nextString();
                        if (!RequestConfiguration.zza.contains(strNextString)) {
                            break;
                        } else {
                            zzaztVar.zzg(strNextString);
                            break;
                        }
                        break;
                    case "httpTimeoutMillis":
                        zzaztVar.zzh(jsonReader.nextInt());
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
        } catch (IOException unused) {
            com.google.android.gms.ads.internal.util.zze.zzd("Ad Request json was malformed, parsing ended early.");
        }
        zzazs zzazsVarZza = zzaztVar.zza();
        Bundle bundle2 = zzazsVarZza.zzm.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle2 == null) {
            bundle2 = zzazsVarZza.zzc;
            zzazsVarZza.zzm.putBundle("com.google.ads.mediation.admob.AdMobAdapter", bundle2);
        }
        return new zzazs(zzazsVarZza.zza, zzazsVarZza.zzb, bundle2, zzazsVarZza.zzd, zzazsVarZza.zze, zzazsVarZza.zzf, zzazsVarZza.zzg, zzazsVarZza.zzh, zzazsVarZza.zzi, zzazsVarZza.zzj, zzazsVarZza.zzk, zzazsVarZza.zzl, zzazsVarZza.zzm, zzazsVarZza.zzn, zzazsVarZza.zzo, zzazsVarZza.zzp, zzazsVarZza.zzq, zzazsVarZza.zzr, zzazsVarZza.zzs, zzazsVarZza.zzt, zzazsVarZza.zzu, zzazsVarZza.zzv, zzazsVarZza.zzw, zzazsVarZza.zzx);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0071  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d2  */
    @Override // com.google.android.gms.internal.ads.zzbmn
    public final void zze(String str) throws RemoteException {
        byte b;
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzgn)).booleanValue()) {
            String strValueOf = String.valueOf(str);
            com.google.android.gms.ads.internal.util.zze.zza(strValueOf.length() != 0 ? "Received H5 gmsg: ".concat(strValueOf) : new String("Received H5 gmsg: "));
            Uri uri = Uri.parse(str);
            com.google.android.gms.ads.internal.zzs.zzc();
            Map<String, String> mapZzQ = com.google.android.gms.ads.internal.util.zzr.zzQ(uri);
            String str2 = mapZzQ.get(Constants.ParametersKeys.ACTION);
            if (TextUtils.isEmpty(str2)) {
                com.google.android.gms.ads.internal.util.zze.zzd("H5 gmsg did not contain an action");
                return;
            }
            int iHashCode = str2.hashCode();
            if (iHashCode != 579053441) {
                if (iHashCode == 871091088 && str2.equals("initialize")) {
                    b = 0;
                } else {
                    b = -1;
                }
            } else if (str2.equals("dispose_all")) {
                b = 1;
            } else {
                b = -1;
            }
            if (b == 0) {
                this.zzc.clear();
                this.zzb.zza();
                return;
            }
            if (b == 1) {
                Iterator<zzdql> it = this.zzc.values().iterator();
                while (it.hasNext()) {
                    it.next().zzc();
                }
                this.zzc.clear();
                return;
            }
            String str3 = mapZzQ.get("obj_id");
            try {
                str3.getClass();
                long j = Long.parseLong(str3);
                switch (str2) {
                    case "create_interstitial_ad":
                        if (this.zzc.size() >= ((Integer) zzbba.zzc().zzb(zzbfq.zzgo)).intValue()) {
                            com.google.android.gms.ads.internal.util.zze.zzi("Could not create H5 ad, too many existing objects");
                            this.zzb.zzc(j);
                            break;
                        } else {
                            Map<Long, zzdql> map = this.zzc;
                            Long lValueOf = Long.valueOf(j);
                            if (!map.containsKey(lValueOf)) {
                                String str4 = mapZzQ.get("ad_unit");
                                if (!TextUtils.isEmpty(str4)) {
                                    zzdqm zzdqmVarZzb = this.zza.zzb();
                                    zzdqmVarZzb.zzc(j);
                                    zzdqmVarZzb.zzb(str4);
                                    this.zzc.put(lValueOf, zzdqmVarZzb.zza().zza());
                                    this.zzb.zzb(j);
                                    StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 59);
                                    sb.append("Created H5 interstitial #");
                                    sb.append(j);
                                    sb.append(" with ad unit ");
                                    sb.append(str4);
                                    com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
                                } else {
                                    com.google.android.gms.ads.internal.util.zze.zzi("Could not create H5 ad, missing ad unit id");
                                    this.zzb.zzc(j);
                                }
                            } else {
                                com.google.android.gms.ads.internal.util.zze.zzd("Could not create H5 ad, object ID already exists");
                                this.zzb.zzc(j);
                            }
                            break;
                        }
                        break;
                    case "load_interstitial_ad":
                        zzdql zzdqlVar = this.zzc.get(Long.valueOf(j));
                        if (zzdqlVar == null) {
                            com.google.android.gms.ads.internal.util.zze.zzd("Could not load H5 ad, object ID does not exist");
                            this.zzb.zzd(j);
                            break;
                        } else {
                            zzdqlVar.zza(zzc(mapZzQ));
                            break;
                        }
                        break;
                    case "show_interstitial_ad":
                        zzdql zzdqlVar2 = this.zzc.get(Long.valueOf(j));
                        if (zzdqlVar2 == null) {
                            com.google.android.gms.ads.internal.util.zze.zzd("Could not show H5 ad, object ID does not exist");
                            this.zzb.zzd(j);
                            break;
                        } else {
                            zzdqlVar2.zzb();
                            break;
                        }
                        break;
                    case "create_rewarded_ad":
                        if (this.zzc.size() >= ((Integer) zzbba.zzc().zzb(zzbfq.zzgo)).intValue()) {
                            com.google.android.gms.ads.internal.util.zze.zzi("Could not create H5 ad, too many existing objects");
                            this.zzb.zzc(j);
                            break;
                        } else {
                            Map<Long, zzdql> map2 = this.zzc;
                            Long lValueOf2 = Long.valueOf(j);
                            if (!map2.containsKey(lValueOf2)) {
                                String str5 = mapZzQ.get("ad_unit");
                                if (!TextUtils.isEmpty(str5)) {
                                    zzdqm zzdqmVarZzb2 = this.zza.zzb();
                                    zzdqmVarZzb2.zzc(j);
                                    zzdqmVarZzb2.zzb(str5);
                                    this.zzc.put(lValueOf2, zzdqmVarZzb2.zza().zzb());
                                    this.zzb.zzb(j);
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 55);
                                    sb2.append("Created H5 rewarded #");
                                    sb2.append(j);
                                    sb2.append(" with ad unit ");
                                    sb2.append(str5);
                                    com.google.android.gms.ads.internal.util.zze.zza(sb2.toString());
                                } else {
                                    com.google.android.gms.ads.internal.util.zze.zzi("Could not create H5 ad, missing ad unit id");
                                    this.zzb.zzc(j);
                                }
                            } else {
                                com.google.android.gms.ads.internal.util.zze.zzd("Could not create H5 ad, object ID already exists");
                                this.zzb.zzc(j);
                            }
                            break;
                        }
                        break;
                    case "load_rewarded_ad":
                        zzdql zzdqlVar3 = this.zzc.get(Long.valueOf(j));
                        if (zzdqlVar3 == null) {
                            com.google.android.gms.ads.internal.util.zze.zzd("Could not load H5 ad, object ID does not exist");
                            this.zzb.zzj(j);
                            break;
                        } else {
                            zzdqlVar3.zza(zzc(mapZzQ));
                            break;
                        }
                        break;
                    case "show_rewarded_ad":
                        zzdql zzdqlVar4 = this.zzc.get(Long.valueOf(j));
                        if (zzdqlVar4 == null) {
                            com.google.android.gms.ads.internal.util.zze.zzd("Could not show H5 ad, object ID does not exist");
                            this.zzb.zzj(j);
                            break;
                        } else {
                            zzdqlVar4.zzb();
                            break;
                        }
                        break;
                    case "dispose":
                        Map<Long, zzdql> map3 = this.zzc;
                        Long lValueOf3 = Long.valueOf(j);
                        zzdql zzdqlVar5 = map3.get(lValueOf3);
                        if (zzdqlVar5 == null) {
                            com.google.android.gms.ads.internal.util.zze.zzd("Could not dispose H5 ad, object ID does not exist");
                            break;
                        } else {
                            zzdqlVar5.zzc();
                            this.zzc.remove(lValueOf3);
                            StringBuilder sb3 = new StringBuilder(36);
                            sb3.append("Disposed H5 ad #");
                            sb3.append(j);
                            com.google.android.gms.ads.internal.util.zze.zza(sb3.toString());
                            break;
                        }
                        break;
                    default:
                        String strValueOf2 = String.valueOf(str2);
                        com.google.android.gms.ads.internal.util.zze.zzd(strValueOf2.length() != 0 ? "H5 gmsg contained invalid action: ".concat(strValueOf2) : new String("H5 gmsg contained invalid action: "));
                        break;
                }
            } catch (NullPointerException | NumberFormatException unused) {
                String strValueOf3 = String.valueOf(str3);
                com.google.android.gms.ads.internal.util.zze.zzd(strValueOf3.length() != 0 ? "H5 gmsg did not contain a valid object id: ".concat(strValueOf3) : new String("H5 gmsg did not contain a valid object id: "));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbmn
    public final void zzf() {
        this.zzc.clear();
    }
}
