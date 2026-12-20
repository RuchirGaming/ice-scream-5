package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.Wrappers;
import com.vungle.warren.model.CookieDBAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
@ParametersAreNonnullByDefault
public final class zzbzo implements zzbzu {
    public static final /* synthetic */ int zzb = 0;
    private static final List<Future<Void>> zzc = Collections.synchronizedList(new ArrayList());
    boolean zza;
    private final zzgbu zzd;
    private final LinkedHashMap<String, zzgcs> zze;
    private final Context zzh;
    private final zzbzr zzi;
    private final zzbzq zzn;
    private final List<String> zzf = new ArrayList();
    private final List<String> zzg = new ArrayList();
    private final Object zzj = new Object();
    private HashSet<String> zzk = new HashSet<>();
    private boolean zzl = false;
    private boolean zzm = false;

    public zzbzo(Context context, zzcct zzcctVar, zzbzr zzbzrVar, String str, zzbzq zzbzqVar, byte[] bArr) {
        Preconditions.checkNotNull(zzbzrVar, "SafeBrowsing config is not present.");
        this.zzh = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.zze = new LinkedHashMap<>();
        this.zzn = zzbzqVar;
        this.zzi = zzbzrVar;
        Iterator<String> it = zzbzrVar.zze.iterator();
        while (it.hasNext()) {
            this.zzk.add(it.next().toLowerCase(Locale.ENGLISH));
        }
        this.zzk.remove(CookieDBAdapter.CookieColumns.TABLE_NAME.toLowerCase(Locale.ENGLISH));
        zzgbu zzgbuVarZze = zzgcw.zze();
        zzgbuVarZze.zza(zzgco.OCTAGON_AD);
        zzgbuVarZze.zzc(str);
        zzgbuVarZze.zzd(str);
        zzgbv zzgbvVarZza = zzgbw.zza();
        String str2 = this.zzi.zza;
        if (str2 != null) {
            zzgbvVarZza.zza(str2);
        }
        zzgbuVarZze.zze(zzgbvVarZza.zzah());
        zzgcu zzgcuVarZza = zzgcv.zza();
        zzgcuVarZza.zzc(Wrappers.packageManager(this.zzh).isCallerInstantApp());
        String str3 = zzcctVar.zza;
        if (str3 != null) {
            zzgcuVarZza.zza(str3);
        }
        long apkVersion = GoogleApiAvailabilityLight.getInstance().getApkVersion(this.zzh);
        if (apkVersion > 0) {
            zzgcuVarZza.zzb(apkVersion);
        }
        zzgbuVarZze.zzl(zzgcuVarZza.zzah());
        this.zzd = zzgbuVarZze;
    }

    @Override // com.google.android.gms.internal.ads.zzbzu
    public final zzbzr zza() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzbzu
    public final void zzb(String str) {
        synchronized (this.zzj) {
            try {
                if (str == null) {
                    this.zzd.zzj();
                } else {
                    this.zzd.zzi(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbzu
    public final boolean zzc() {
        return PlatformVersion.isAtLeastKitKat() && this.zzi.zzc && !this.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzbzu
    public final void zzd(View view) {
        Bitmap bitmapCreateBitmap;
        if (this.zzi.zzc && !this.zzl) {
            com.google.android.gms.ads.internal.zzs.zzc();
            final Bitmap bitmap = null;
            if (view != null) {
                try {
                    boolean zIsDrawingCacheEnabled = view.isDrawingCacheEnabled();
                    view.setDrawingCacheEnabled(true);
                    Bitmap drawingCache = view.getDrawingCache();
                    bitmapCreateBitmap = drawingCache != null ? Bitmap.createBitmap(drawingCache) : null;
                    try {
                        view.setDrawingCacheEnabled(zIsDrawingCacheEnabled);
                    } catch (RuntimeException e) {
                        e = e;
                        com.google.android.gms.ads.internal.util.zze.zzg("Fail to capture the web view", e);
                    }
                } catch (RuntimeException e2) {
                    e = e2;
                    bitmapCreateBitmap = null;
                }
                if (bitmapCreateBitmap == null) {
                    try {
                        int width = view.getWidth();
                        int height = view.getHeight();
                        if (width == 0 || height == 0) {
                            com.google.android.gms.ads.internal.util.zze.zzi("Width or height of view is zero");
                        } else {
                            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                            Canvas canvas = new Canvas(bitmapCreateBitmap2);
                            view.layout(0, 0, width, height);
                            view.draw(canvas);
                            bitmap = bitmapCreateBitmap2;
                        }
                    } catch (RuntimeException e3) {
                        com.google.android.gms.ads.internal.util.zze.zzg("Fail to capture the webview", e3);
                    }
                } else {
                    bitmap = bitmapCreateBitmap;
                }
            }
            if (bitmap == null) {
                zzbzt.zza("Failed to capture the webview bitmap.");
            } else {
                this.zzl = true;
                com.google.android.gms.ads.internal.util.zzr.zzk(new Runnable(this, bitmap) { // from class: com.google.android.gms.internal.ads.zzbzj
                    private final zzbzo zza;
                    private final Bitmap zzb;

                    {
                        this.zza = this;
                        this.zzb = bitmap;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zza.zzh(this.zzb);
                    }
                });
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbzu
    public final void zze(String str, Map<String, String> map, int i) {
        synchronized (this.zzj) {
            if (i == 3) {
                this.zzm = true;
            }
            if (this.zze.containsKey(str)) {
                if (i == 3) {
                    this.zze.get(str).zzd(zzgcr.zzb(3));
                }
                return;
            }
            zzgcs zzgcsVarZzd = zzgct.zzd();
            zzgcr zzgcrVarZzb = zzgcr.zzb(i);
            if (zzgcrVarZzb != null) {
                zzgcsVarZzd.zzd(zzgcrVarZzb);
            }
            zzgcsVarZzd.zza(this.zze.size());
            zzgcsVarZzd.zzb(str);
            zzgbz zzgbzVarZza = zzgcc.zza();
            if (this.zzk.size() > 0 && map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey() != null ? entry.getKey() : "";
                    String value = entry.getValue() != null ? entry.getValue() : "";
                    if (this.zzk.contains(key.toLowerCase(Locale.ENGLISH))) {
                        zzgbx zzgbxVarZza = zzgby.zza();
                        zzgbxVarZza.zza(zzfxj.zzv(key));
                        zzgbxVarZza.zzb(zzfxj.zzv(value));
                        zzgbzVarZza.zza(zzgbxVarZza.zzah());
                    }
                }
            }
            zzgcsVarZzd.zzc(zzgbzVarZza.zzah());
            this.zze.put(str, zzgcsVarZzd);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbzu
    public final void zzf() {
        synchronized (this.zzj) {
            this.zze.keySet();
            zzfla zzflaVarZzi = zzfks.zzi(zzfks.zza(Collections.emptyMap()), new zzfjz(this) { // from class: com.google.android.gms.internal.ads.zzbzk
                private final zzbzo zza;

                {
                    this.zza = this;
                }

                @Override // com.google.android.gms.internal.ads.zzfjz
                public final zzfla zza(Object obj) {
                    return this.zza.zzg((Map) obj);
                }
            }, zzccz.zzf);
            zzfla zzflaVarZzh = zzfks.zzh(zzflaVarZzi, 10L, TimeUnit.SECONDS, zzccz.zzd);
            zzfks.zzp(zzflaVarZzi, new zzbzn(this, zzflaVarZzh), zzccz.zzf);
            zzc.add(zzflaVarZzh);
        }
    }

    final /* synthetic */ zzfla zzg(Map map) throws Exception {
        zzgcs zzgcsVar;
        zzfla zzflaVarZzj;
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    JSONArray jSONArrayOptJSONArray = new JSONObject((String) map.get(str)).optJSONArray("matches");
                    if (jSONArrayOptJSONArray != null) {
                        synchronized (this.zzj) {
                            int length = jSONArrayOptJSONArray.length();
                            synchronized (this.zzj) {
                                try {
                                    zzgcsVar = this.zze.get(str);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (zzgcsVar == null) {
                                String strValueOf = String.valueOf(str);
                                zzbzt.zza(strValueOf.length() != 0 ? "Cannot find the corresponding resource object for ".concat(strValueOf) : new String("Cannot find the corresponding resource object for "));
                            } else {
                                for (int i = 0; i < length; i++) {
                                    zzgcsVar.zze(jSONArrayOptJSONArray.getJSONObject(i).getString("threat_type"));
                                }
                                this.zza = (length > 0) | this.zza;
                            }
                        }
                    }
                }
            } catch (JSONException e) {
                if (zzbhi.zzb.zze().booleanValue()) {
                    com.google.android.gms.ads.internal.util.zze.zze("Failed to get SafeBrowsing metadata", e);
                }
                return zzfks.zzc(new Exception("Safebrowsing report transmission failed."));
            }
        }
        if (this.zza) {
            synchronized (this.zzj) {
                this.zzd.zza(zzgco.OCTAGON_AD_SB_MATCH);
            }
        }
        boolean z = this.zza;
        if (!(z && this.zzi.zzg) && (!(this.zzm && this.zzi.zzf) && (z || !this.zzi.zzd))) {
            return zzfks.zza(null);
        }
        synchronized (this.zzj) {
            Iterator<zzgcs> it = this.zze.values().iterator();
            while (it.hasNext()) {
                this.zzd.zzg(it.next().zzah());
            }
            this.zzd.zzm(this.zzf);
            this.zzd.zzn(this.zzg);
            if (zzbzt.zzb()) {
                String strZzb = this.zzd.zzb();
                String strZzh = this.zzd.zzh();
                StringBuilder sb = new StringBuilder(String.valueOf(strZzb).length() + 53 + String.valueOf(strZzh).length());
                sb.append("Sending SB report\n  url: ");
                sb.append(strZzb);
                sb.append("\n  clickUrl: ");
                sb.append(strZzh);
                sb.append("\n  resources: \n");
                StringBuilder sb2 = new StringBuilder(sb.toString());
                for (zzgct zzgctVar : this.zzd.zzf()) {
                    sb2.append("    [");
                    sb2.append(zzgctVar.zzc());
                    sb2.append("] ");
                    sb2.append(zzgctVar.zza());
                }
                zzbzt.zza(sb2.toString());
            }
            zzfla<String> zzflaVarZzb = new com.google.android.gms.ads.internal.util.zzbp(this.zzh).zzb(1, this.zzi.zzb, null, this.zzd.zzah().zzao());
            if (zzbzt.zzb()) {
                zzflaVarZzb.zze(zzbzl.zza, zzccz.zza);
            }
            zzflaVarZzj = zzfks.zzj(zzflaVarZzb, zzbzm.zza, zzccz.zzf);
        }
        return zzflaVarZzj;
    }

    final /* synthetic */ void zzh(Bitmap bitmap) {
        zzfxh zzfxhVarZzB = zzfxj.zzB();
        bitmap.compress(Bitmap.CompressFormat.PNG, 0, zzfxhVarZzB);
        synchronized (this.zzj) {
            zzgbu zzgbuVar = this.zzd;
            zzgch zzgchVarZza = zzgcl.zza();
            zzgchVarZza.zzc(zzfxhVarZzB.zza());
            zzgchVarZza.zzb("image/png");
            zzgchVarZza.zza(zzgck.TYPE_CREATIVE);
            zzgbuVar.zzk(zzgchVarZza.zzah());
        }
    }
}
