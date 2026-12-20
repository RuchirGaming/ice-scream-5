package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.net.URISyntaxException;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzblo {
    public static final zzblp<zzcib> zza = zzbku.zza;
    public static final zzblp<zzcib> zzb = zzbkv.zza;
    public static final zzblp<zzcib> zzc = zzbkw.zza;
    public static final zzblp<zzcib> zzd = zzbla.zza;
    public static final zzblp<zzcib> zze = new zzblg();
    public static final zzblp<zzcib> zzf = new zzblh();
    public static final zzblp<zzcib> zzg = zzblb.zza;
    public static final zzblp<Object> zzh = new zzbli();
    public static final zzblp<zzcib> zzi = new zzblj();
    public static final zzblp<zzcib> zzj = zzblc.zza;
    public static final zzblp<zzcib> zzk = new zzblk();
    public static final zzblp<zzcib> zzl = new zzbll();
    public static final zzblp<zzceu> zzm = new zzcgh();
    public static final zzblp<zzceu> zzn = new zzcgi();
    public static final zzblp<zzcib> zzo = new zzbkt();
    public static final zzbmd zzp = new zzbmd();
    public static final zzblp<zzcib> zzq = new zzblm();
    public static final zzblp<zzcib> zzr = new zzbln();
    public static final zzblp<zzcib> zzs = new zzbld();
    public static final zzblp<zzcib> zzt = new zzble();

    public static zzfla<String> zza(zzcib zzcibVar, String str) {
        Uri uriZze = Uri.parse(str);
        try {
            zzfb zzfbVarZzU = zzcibVar.zzU();
            if (zzfbVarZzU != null && zzfbVarZzU.zza(uriZze)) {
                uriZze = zzfbVarZzU.zze(uriZze, zzcibVar.getContext(), zzcibVar.zzH(), zzcibVar.zzj());
            }
        } catch (zzfc unused) {
            com.google.android.gms.ads.internal.util.zze.zzi(str.length() != 0 ? "Unable to append parameter to URL: ".concat(str) : new String("Unable to append parameter to URL: "));
        }
        final String strZzb = zzcay.zzb(uriZze, zzcibVar.getContext());
        return zzbhc.zzf.zze().booleanValue() ? zzfks.zzf(zzfks.zzj(zzfks.zzf(zzfkj.zzw((zzfla) zzcibVar.zzaE()), Throwable.class, zzbkx.zza, zzccz.zzf), new zzfei(strZzb) { // from class: com.google.android.gms.internal.ads.zzbky
            private final String zza;

            {
                this.zza = strZzb;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x004f  */
            /* JADX WARN: Code duplicated, block: B:19:0x0059  */
            /* JADX WARN: Code duplicated, block: B:21:0x0067  */
            @Override // com.google.android.gms.internal.ads.zzfei
            public final Object apply(Object obj) {
                String strZze;
                String strZze2;
                Uri uri;
                String strReplace = this.zza;
                String str2 = (String) obj;
                zzblp<zzcib> zzblpVar = zzblo.zza;
                if (str2 != null) {
                    if (zzbhc.zze.zze().booleanValue()) {
                        String[] strArr = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};
                        String host = Uri.parse(strReplace).getHost();
                        for (int i = 0; i < 3; i++) {
                            if (host.endsWith(strArr[i])) {
                                strZze = zzbhc.zza.zze();
                                strZze2 = zzbhc.zzb.zze();
                                if (!TextUtils.isEmpty(strZze)) {
                                    strReplace = strReplace.replace(strZze, str2);
                                }
                                if (!TextUtils.isEmpty(strZze2)) {
                                    uri = Uri.parse(strReplace);
                                    if (!TextUtils.isEmpty(uri.getQueryParameter(strZze2))) {
                                        break;
                                    }
                                    return uri.buildUpon().appendQueryParameter(strZze2, str2).toString();
                                }
                                break;
                            }
                        }
                    } else {
                        strZze = zzbhc.zza.zze();
                        strZze2 = zzbhc.zzb.zze();
                        if (!TextUtils.isEmpty(strZze)) {
                            strReplace = strReplace.replace(strZze, str2);
                        }
                        if (!TextUtils.isEmpty(strZze2)) {
                            uri = Uri.parse(strReplace);
                            if (!TextUtils.isEmpty(uri.getQueryParameter(strZze2))) {
                                return uri.buildUpon().appendQueryParameter(strZze2, str2).toString();
                            }
                        }
                    }
                }
                return strReplace;
            }
        }, zzccz.zzf), Throwable.class, new zzfei(strZzb) { // from class: com.google.android.gms.internal.ads.zzbkz
            private final String zza;

            {
                this.zza = strZzb;
            }

            @Override // com.google.android.gms.internal.ads.zzfei
            public final Object apply(Object obj) {
                String str2 = this.zza;
                Throwable th = (Throwable) obj;
                zzblp<zzcib> zzblpVar = zzblo.zza;
                if (zzbhc.zzj.zze().booleanValue()) {
                    com.google.android.gms.ads.internal.zzs.zzg().zzg(th, "prepareClickUrl.attestation2");
                }
                return str2;
            }
        }, zzccz.zzf) : zzfks.zza(strZzb);
    }

    static final /* synthetic */ void zzb(zzcjd zzcjdVar, Map map) {
        PackageManager packageManager = zzcjdVar.getContext().getPackageManager();
        try {
            try {
                JSONArray jSONArray = new JSONObject((String) map.get("data")).getJSONArray("intents");
                JSONObject jSONObject = new JSONObject();
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        String strOptString = jSONObject2.optString("id");
                        String strOptString2 = jSONObject2.optString("u");
                        String strOptString3 = jSONObject2.optString("i");
                        String strOptString4 = jSONObject2.optString(InneractiveMediationDefs.GENDER_MALE);
                        String strOptString5 = jSONObject2.optString(TtmlNode.TAG_P);
                        String strOptString6 = jSONObject2.optString("c");
                        String strOptString7 = jSONObject2.optString("intent_url");
                        Intent uri = null;
                        if (!TextUtils.isEmpty(strOptString7)) {
                            try {
                                uri = Intent.parseUri(strOptString7, 0);
                            } catch (URISyntaxException e) {
                                String strValueOf = String.valueOf(strOptString7);
                                com.google.android.gms.ads.internal.util.zze.zzg(strValueOf.length() != 0 ? "Error parsing the url: ".concat(strValueOf) : new String("Error parsing the url: "), e);
                            }
                        }
                        if (uri == null) {
                            uri = new Intent();
                            if (!TextUtils.isEmpty(strOptString2)) {
                                uri.setData(Uri.parse(strOptString2));
                            }
                            if (!TextUtils.isEmpty(strOptString3)) {
                                uri.setAction(strOptString3);
                            }
                            if (!TextUtils.isEmpty(strOptString4)) {
                                uri.setType(strOptString4);
                            }
                            if (!TextUtils.isEmpty(strOptString5)) {
                                uri.setPackage(strOptString5);
                            }
                            if (!TextUtils.isEmpty(strOptString6)) {
                                String[] strArrSplit = strOptString6.split("/", 2);
                                if (strArrSplit.length == 2) {
                                    uri.setComponent(new ComponentName(strArrSplit[0], strArrSplit[1]));
                                }
                            }
                        }
                        try {
                            jSONObject.put(strOptString, packageManager.resolveActivity(uri, 65536) != null);
                        } catch (JSONException e2) {
                            com.google.android.gms.ads.internal.util.zze.zzg("Error constructing openable urls response.", e2);
                        }
                    } catch (JSONException e3) {
                        com.google.android.gms.ads.internal.util.zze.zzg("Error parsing the intent data.", e3);
                    }
                }
                ((zzbog) zzcjdVar).zzd("openableIntents", jSONObject);
            } catch (JSONException unused) {
                ((zzbog) zzcjdVar).zzd("openableIntents", new JSONObject());
            }
        } catch (JSONException unused2) {
            ((zzbog) zzcjdVar).zzd("openableIntents", new JSONObject());
        }
    }
}
