package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfcs implements zzfbe {
    private final Object zza;
    private final zzfct zzb;
    private final zzfde zzc;
    private final zzfbb zzd;

    zzfcs(Object obj, zzfct zzfctVar, zzfde zzfdeVar, zzfbb zzfbbVar) {
        this.zza = obj;
        this.zzb = zzfctVar;
        this.zzc = zzfdeVar;
        this.zzd = zzfbbVar;
    }

    private static String zzi(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        zzdu zzduVarZza = zzdv.zza();
        zzduVarZza.zzc(zzdj.DG);
        zzduVarZza.zza(zzfxj.zzt(bArr));
        return Base64.encodeToString(zzduVarZza.zzah().zzao(), 11);
    }

    private final synchronized byte[] zzj(Map<String, String> map, Map<String, Object> map2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
        } catch (Exception e) {
            this.zzd.zzd(2007, System.currentTimeMillis() - jCurrentTimeMillis, e);
            return null;
        }
        return (byte[]) this.zza.getClass().getDeclaredMethod("xss", Map.class, Map.class).invoke(this.zza, null, map2);
    }

    @Override // com.google.android.gms.internal.ads.zzfbe
    public final synchronized String zza(Context context, String str) {
        Map<String, Object> mapZzb;
        mapZzb = this.zzc.zzb();
        mapZzb.put(InneractiveMediationDefs.GENDER_FEMALE, "q");
        mapZzb.put("ctx", context);
        mapZzb.put("aid", null);
        return zzi(zzj(null, mapZzb));
    }

    @Override // com.google.android.gms.internal.ads.zzfbe
    public final synchronized String zzb(Context context, String str, View view, Activity activity) {
        Map<String, Object> mapZzc;
        mapZzc = this.zzc.zzc();
        mapZzc.put(InneractiveMediationDefs.GENDER_FEMALE, "v");
        mapZzc.put("ctx", context);
        mapZzc.put("aid", null);
        mapZzc.put("view", view);
        mapZzc.put("act", null);
        return zzi(zzj(null, mapZzc));
    }

    @Override // com.google.android.gms.internal.ads.zzfbe
    public final synchronized String zzc(Context context, String str, String str2, View view, Activity activity) {
        Map<String, Object> mapZzd;
        mapZzd = this.zzc.zzd();
        mapZzd.put(InneractiveMediationDefs.GENDER_FEMALE, "c");
        mapZzd.put("ctx", context);
        mapZzd.put("cs", str2);
        mapZzd.put("aid", null);
        mapZzd.put("view", view);
        mapZzd.put("act", activity);
        return zzi(zzj(null, mapZzd));
    }

    @Override // com.google.android.gms.internal.ads.zzfbe
    public final synchronized void zzd(String str, MotionEvent motionEvent) throws zzfdc {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap map = new HashMap();
            map.put("t", new Throwable());
            map.put("aid", null);
            map.put("evt", motionEvent);
            this.zza.getClass().getDeclaredMethod("he", Map.class).invoke(this.zza, map);
            this.zzd.zzc(3003, System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Exception e) {
            throw new zzfdc(IronSourceConstants.IS_INSTANCE_OPENED, e);
        }
    }

    final zzfct zze() {
        return this.zzb;
    }

    final synchronized boolean zzf() throws zzfdc {
        try {
        } catch (Exception e) {
            throw new zzfdc(2001, e);
        }
        return ((Boolean) this.zza.getClass().getDeclaredMethod("init", new Class[0]).invoke(this.zza, new Object[0])).booleanValue();
    }

    public final synchronized void zzg() throws zzfdc {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.zza.getClass().getDeclaredMethod("close", new Class[0]).invoke(this.zza, new Object[0]);
            this.zzd.zzc(3001, System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Exception e) {
            throw new zzfdc(2003, e);
        }
    }

    public final synchronized int zzh() throws zzfdc {
        try {
        } catch (Exception e) {
            throw new zzfdc(2006, e);
        }
        return ((Integer) this.zza.getClass().getDeclaredMethod("lcs", new Class[0]).invoke(this.zza, new Object[0])).intValue();
    }
}
