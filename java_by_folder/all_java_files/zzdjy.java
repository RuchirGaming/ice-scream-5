package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import com.google.android.gms.ads.AdSize;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdjy {
    private final Context zza;
    private final zzdjh zzb;
    private final zzfb zzc;
    private final zzcct zzd;
    private final com.google.android.gms.ads.internal.zza zze;
    private final zzavg zzf;
    private final Executor zzg;
    private final zzbhy zzh;
    private final zzdkq zzi;
    private final zzdmy zzj;
    private final ScheduledExecutorService zzk;

    public zzdjy(Context context, zzdjh zzdjhVar, zzfb zzfbVar, zzcct zzcctVar, com.google.android.gms.ads.internal.zza zzaVar, zzavg zzavgVar, Executor executor, zzetk zzetkVar, zzdkq zzdkqVar, zzdmy zzdmyVar, ScheduledExecutorService scheduledExecutorService) {
        this.zza = context;
        this.zzb = zzdjhVar;
        this.zzc = zzfbVar;
        this.zzd = zzcctVar;
        this.zze = zzaVar;
        this.zzf = zzavgVar;
        this.zzg = executor;
        this.zzh = zzetkVar.zzi;
        this.zzi = zzdkqVar;
        this.zzj = zzdmyVar;
        this.zzk = scheduledExecutorService;
    }

    public static final zzbea zzi(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("mute");
        if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("default_reason")) == null) {
            return null;
        }
        return zzr(jSONObjectOptJSONObject);
    }

    public static final List<zzbea> zzj(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("mute");
        if (jSONObjectOptJSONObject == null) {
            return zzfgz.zzi();
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("reasons");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return zzfgz.zzi();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            zzbea zzbeaVarZzr = zzr(jSONArrayOptJSONArray.optJSONObject(i));
            if (zzbeaVarZzr != null) {
                arrayList.add(zzbeaVarZzr);
            }
        }
        return zzfgz.zzp(arrayList);
    }

    private final zzfla<List<zzbhu>> zzk(JSONArray jSONArray, boolean z, boolean z2) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return zzfks.zza(Collections.emptyList());
        }
        ArrayList arrayList = new ArrayList();
        int length = z2 ? jSONArray.length() : 1;
        for (int i = 0; i < length; i++) {
            arrayList.add(zzl(jSONArray.optJSONObject(i), z));
        }
        return zzfks.zzj(zzfks.zzk(arrayList), zzdjn.zza, this.zzg);
    }

    private final zzfla<zzbhu> zzl(JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            return zzfks.zza(null);
        }
        final String strOptString = jSONObject.optString("url");
        if (TextUtils.isEmpty(strOptString)) {
            return zzfks.zza(null);
        }
        final double dOptDouble = jSONObject.optDouble("scale", 1.0d);
        boolean zOptBoolean = jSONObject.optBoolean("is_transparent", true);
        final int iOptInt = jSONObject.optInt("width", -1);
        final int iOptInt2 = jSONObject.optInt("height", -1);
        if (z) {
            return zzfks.zza(new zzbhu(null, Uri.parse(strOptString), dOptDouble, iOptInt, iOptInt2));
        }
        return zzp(jSONObject.optBoolean("require"), zzfks.zzj(this.zzb.zza(strOptString, dOptDouble, zOptBoolean), new zzfei(strOptString, dOptDouble, iOptInt, iOptInt2) { // from class: com.google.android.gms.internal.ads.zzdjp
            private final String zza;
            private final double zzb;
            private final int zzc;
            private final int zzd;

            {
                this.zza = strOptString;
                this.zzb = dOptDouble;
                this.zzc = iOptInt;
                this.zzd = iOptInt2;
            }

            @Override // com.google.android.gms.internal.ads.zzfei
            public final Object apply(Object obj) {
                String str = this.zza;
                return new zzbhu(new BitmapDrawable(Resources.getSystem(), (Bitmap) obj), Uri.parse(str), this.zzb, this.zzc, this.zzd);
            }
        }, this.zzg), null);
    }

    private static Integer zzm(JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            return Integer.valueOf(Color.rgb(jSONObject2.getInt("r"), jSONObject2.getInt("g"), jSONObject2.getInt("b")));
        } catch (JSONException unused) {
            return null;
        }
    }

    private final zzfla<zzcib> zzn(JSONObject jSONObject, zzess zzessVar, zzesv zzesvVar) {
        final zzfla<zzcib> zzflaVarZzb = this.zzi.zzb(jSONObject.optString("base_url"), jSONObject.optString(TJAdUnitConstants.String.HTML), zzessVar, zzesvVar, zzq(jSONObject.optInt("width", 0), jSONObject.optInt("height", 0)));
        return zzfks.zzi(zzflaVarZzb, new zzfjz(zzflaVarZzb) { // from class: com.google.android.gms.internal.ads.zzdju
            private final zzfla zza;

            {
                this.zza = zzflaVarZzb;
            }

            @Override // com.google.android.gms.internal.ads.zzfjz
            public final zzfla zza(Object obj) throws zzebr {
                zzfla zzflaVar = this.zza;
                zzcib zzcibVar = (zzcib) obj;
                if (zzcibVar == null || zzcibVar.zzh() == null) {
                    throw new zzebr(1, "Retrieve video view in html5 ad response failed.");
                }
                return zzflaVar;
            }
        }, zzccz.zzf);
    }

    private static <T> zzfla<T> zzo(zzfla<T> zzflaVar, T t) {
        final Object obj = null;
        return zzfks.zzg(zzflaVar, Exception.class, new zzfjz(obj) { // from class: com.google.android.gms.internal.ads.zzdjv
            @Override // com.google.android.gms.internal.ads.zzfjz
            public final zzfla zza(Object obj2) {
                com.google.android.gms.ads.internal.util.zze.zzb("Error during loading assets.", (Exception) obj2);
                return zzfks.zza(null);
            }
        }, zzccz.zzf);
    }

    private static <T> zzfla<T> zzp(boolean z, final zzfla<T> zzflaVar, T t) {
        return z ? zzfks.zzi(zzflaVar, new zzfjz(zzflaVar) { // from class: com.google.android.gms.internal.ads.zzdjw
            private final zzfla zza;

            {
                this.zza = zzflaVar;
            }

            @Override // com.google.android.gms.internal.ads.zzfjz
            public final zzfla zza(Object obj) {
                return obj != null ? this.zza : zzfks.zzc(new zzebr(1, "Retrieve required value in native ad response failed."));
            }
        }, zzccz.zzf) : zzo(zzflaVar, null);
    }

    private static final zzbea zzr(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString(IronSourceConstants.EVENTS_ERROR_REASON);
        String strOptString2 = jSONObject.optString("ping_url");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
            return null;
        }
        return new zzbea(strOptString, strOptString2);
    }

    public final zzfla<zzbhu> zza(JSONObject jSONObject, String str) {
        return zzl(jSONObject.optJSONObject(str), this.zzh.zzb);
    }

    public final zzfla<List<zzbhu>> zzb(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("images");
        zzbhy zzbhyVar = this.zzh;
        return zzk(jSONArrayOptJSONArray, zzbhyVar.zzb, zzbhyVar.zzd);
    }

    public final zzfla<zzcib> zzc(JSONObject jSONObject, String str, final zzess zzessVar, final zzesv zzesvVar) {
        if (!((Boolean) zzbba.zzc().zzb(zzbfq.zzgs)).booleanValue()) {
            return zzfks.zza(null);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("images");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return zzfks.zza(null);
        }
        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
        if (jSONObjectOptJSONObject == null) {
            return zzfks.zza(null);
        }
        final String strOptString = jSONObjectOptJSONObject.optString("base_url");
        final String strOptString2 = jSONObjectOptJSONObject.optString(TJAdUnitConstants.String.HTML);
        final zzazx zzazxVarZzq = zzq(jSONObjectOptJSONObject.optInt("width", 0), jSONObjectOptJSONObject.optInt("height", 0));
        if (TextUtils.isEmpty(strOptString2)) {
            return zzfks.zza(null);
        }
        final zzfla zzflaVarZzi = zzfks.zzi(zzfks.zza(null), new zzfjz(this, zzazxVarZzq, zzessVar, zzesvVar, strOptString, strOptString2) { // from class: com.google.android.gms.internal.ads.zzdjq
            private final zzdjy zza;
            private final zzazx zzb;
            private final zzess zzc;
            private final zzesv zzd;
            private final String zze;
            private final String zzf;

            {
                this.zza = this;
                this.zzb = zzazxVarZzq;
                this.zzc = zzessVar;
                this.zzd = zzesvVar;
                this.zze = strOptString;
                this.zzf = strOptString2;
            }

            @Override // com.google.android.gms.internal.ads.zzfjz
            public final zzfla zza(Object obj) {
                return this.zza.zzh(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, obj);
            }
        }, zzccz.zze);
        return zzfks.zzi(zzflaVarZzi, new zzfjz(zzflaVarZzi) { // from class: com.google.android.gms.internal.ads.zzdjr
            private final zzfla zza;

            {
                this.zza = zzflaVarZzi;
            }

            @Override // com.google.android.gms.internal.ads.zzfjz
            public final zzfla zza(Object obj) throws zzebr {
                zzfla zzflaVar = this.zza;
                if (((zzcib) obj) != null) {
                    return zzflaVar;
                }
                throw new zzebr(1, "Retrieve Web View from image ad response failed.");
            }
        }, zzccz.zzf);
    }

    public final zzfla<zzbhr> zzd(JSONObject jSONObject, String str) {
        final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("attribution");
        if (jSONObjectOptJSONObject == null) {
            return zzfks.zza(null);
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("images");
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("image");
        if (jSONArrayOptJSONArray == null && jSONObjectOptJSONObject2 != null) {
            jSONArrayOptJSONArray = new JSONArray();
            jSONArrayOptJSONArray.put(jSONObjectOptJSONObject2);
        }
        return zzp(jSONObjectOptJSONObject.optBoolean("require"), zzfks.zzj(zzk(jSONArrayOptJSONArray, false, true), new zzfei(this, jSONObjectOptJSONObject) { // from class: com.google.android.gms.internal.ads.zzdjs
            private final zzdjy zza;
            private final JSONObject zzb;

            {
                this.zza = this;
                this.zzb = jSONObjectOptJSONObject;
            }

            @Override // com.google.android.gms.internal.ads.zzfei
            public final Object apply(Object obj) {
                return this.zza.zzg(this.zzb, (List) obj);
            }
        }, this.zzg), null);
    }

    public final zzfla<zzcib> zze(JSONObject jSONObject, zzess zzessVar, zzesv zzesvVar) {
        zzfla<zzcib> zzflaVarZza;
        JSONObject jSONObjectZzh = com.google.android.gms.ads.internal.util.zzbv.zzh(jSONObject, "html_containers", "instream");
        if (jSONObjectZzh != null) {
            return zzn(jSONObjectZzh, zzessVar, zzesvVar);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("video");
        if (jSONObjectOptJSONObject == null) {
            return zzfks.zza(null);
        }
        String strOptString = jSONObjectOptJSONObject.optString("vast_xml");
        boolean z = false;
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzgr)).booleanValue() && jSONObjectOptJSONObject.has(TJAdUnitConstants.String.HTML)) {
            z = true;
        }
        if (!TextUtils.isEmpty(strOptString)) {
            if (!z) {
                zzflaVarZza = this.zzi.zza(jSONObjectOptJSONObject);
            }
            return zzo(zzfks.zzh(zzflaVarZza, ((Integer) zzbba.zzc().zzb(zzbfq.zzcc)).intValue(), TimeUnit.SECONDS, this.zzk), null);
        }
        if (!z) {
            com.google.android.gms.ads.internal.util.zze.zzi("Required field 'vast_xml' or 'html' is missing");
            return zzfks.zza(null);
        }
        zzflaVarZza = zzn(jSONObjectOptJSONObject, zzessVar, zzesvVar);
        return zzo(zzfks.zzh(zzflaVarZza, ((Integer) zzbba.zzc().zzb(zzbfq.zzcc)).intValue(), TimeUnit.SECONDS, this.zzk), null);
    }

    final /* synthetic */ zzfla zzf(String str, Object obj) throws Exception {
        com.google.android.gms.ads.internal.zzs.zzd();
        zzcib zzcibVarZza = zzcin.zza(this.zza, zzcjr.zzb(), "native-omid", false, false, this.zzc, null, this.zzd, null, null, this.zze, this.zzf, null, null);
        final zzcdd zzcddVarZza = zzcdd.zza(zzcibVarZza);
        zzcibVarZza.zzR().zzw(new zzcjn(zzcddVarZza) { // from class: com.google.android.gms.internal.ads.zzdjx
            private final zzcdd zza;

            {
                this.zza = zzcddVarZza;
            }

            @Override // com.google.android.gms.internal.ads.zzcjn
            public final void zza(boolean z) {
                this.zza.zzb();
            }
        });
        zzcibVarZza.loadData(str, "text/html", C.UTF8_NAME);
        return zzcddVarZza;
    }

    final /* synthetic */ zzbhr zzg(JSONObject jSONObject, List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        String strOptString = jSONObject.optString("text");
        Integer numZzm = zzm(jSONObject, "bg_color");
        Integer numZzm2 = zzm(jSONObject, "text_color");
        int iOptInt = jSONObject.optInt("text_size", -1);
        boolean zOptBoolean = jSONObject.optBoolean("allow_pub_rendering");
        int iOptInt2 = jSONObject.optInt("animation_ms", 1000);
        return new zzbhr(strOptString, list, numZzm, numZzm2, iOptInt > 0 ? Integer.valueOf(iOptInt) : null, jSONObject.optInt("presentation_ms", 4000) + iOptInt2, this.zzh.zze, zOptBoolean);
    }

    final /* synthetic */ zzfla zzh(zzazx zzazxVar, zzess zzessVar, zzesv zzesvVar, String str, String str2, Object obj) throws Exception {
        zzcib zzcibVarZza = this.zzj.zza(zzazxVar, zzessVar, zzesvVar);
        final zzcdd zzcddVarZza = zzcdd.zza(zzcibVarZza);
        zzcibVarZza.zzR().zzG(true);
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzcb)).booleanValue()) {
            zzcibVarZza.zzab("/getNativeAdViewSignals", zzblo.zzt);
        }
        zzcibVarZza.zzab("/canOpenApp", zzblo.zzb);
        zzcibVarZza.zzab("/canOpenURLs", zzblo.zza);
        zzcibVarZza.zzab("/canOpenIntents", zzblo.zzc);
        zzcibVarZza.zzR().zzw(new zzcjn(zzcddVarZza) { // from class: com.google.android.gms.internal.ads.zzdjo
            private final zzcdd zza;

            {
                this.zza = zzcddVarZza;
            }

            @Override // com.google.android.gms.internal.ads.zzcjn
            public final void zza(boolean z) {
                zzcdd zzcddVar = this.zza;
                if (z) {
                    zzcddVar.zzb();
                } else {
                    zzcddVar.zzd(new zzebr(1, "Image Web View failed to load."));
                }
            }
        });
        zzcibVarZza.zzat(str, str2, null);
        return zzcddVarZza;
    }

    private final zzazx zzq(int i, int i2) {
        if (i == 0) {
            if (i2 == 0) {
                return zzazx.zzb();
            }
            i = 0;
        }
        return new zzazx(this.zza, new AdSize(i, i2));
    }
}
