package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfan implements zzezs {
    private static final zzfan zza = new zzfan();
    private static final Handler zzb = new Handler(Looper.getMainLooper());
    private static Handler zzc = null;
    private static final Runnable zzj = new zzfaj();
    private static final Runnable zzk = new zzfak();
    private int zze;
    private long zzi;
    private final List<zzfam> zzd = new ArrayList();
    private final zzfag zzg = new zzfag();
    private final zzezu zzf = new zzezu();
    private final zzfah zzh = new zzfah(new zzfaq());

    zzfan() {
    }

    public static zzfan zzb() {
        return zza;
    }

    static /* synthetic */ void zzg(zzfan zzfanVar) {
        zzfanVar.zze = 0;
        zzfanVar.zzi = System.nanoTime();
        zzfanVar.zzg.zzd();
        long jNanoTime = System.nanoTime();
        zzezt zzeztVarZza = zzfanVar.zzf.zza();
        if (zzfanVar.zzg.zzb().size() > 0) {
            for (String str : zzfanVar.zzg.zzb()) {
                JSONObject jSONObjectZzb = zzfab.zzb(0, 0, 0, 0);
                View viewZzh = zzfanVar.zzg.zzh(str);
                zzezt zzeztVarZzb = zzfanVar.zzf.zzb();
                String strZzc = zzfanVar.zzg.zzc(str);
                if (strZzc != null) {
                    JSONObject jSONObjectZza = zzeztVarZzb.zza(viewZzh);
                    zzfab.zzd(jSONObjectZza, str);
                    zzfab.zze(jSONObjectZza, strZzc);
                    zzfab.zzg(jSONObjectZzb, jSONObjectZza);
                }
                zzfab.zzh(jSONObjectZzb);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(str);
                zzfanVar.zzh.zzb(jSONObjectZzb, hashSet, jNanoTime);
            }
        }
        if (zzfanVar.zzg.zza().size() > 0) {
            JSONObject jSONObjectZzb2 = zzfab.zzb(0, 0, 0, 0);
            zzfanVar.zzk(null, zzeztVarZza, jSONObjectZzb2, 1);
            zzfab.zzh(jSONObjectZzb2);
            zzfanVar.zzh.zza(jSONObjectZzb2, zzfanVar.zzg.zza(), jNanoTime);
        } else {
            zzfanVar.zzh.zzc();
        }
        zzfanVar.zzg.zze();
        long jNanoTime2 = System.nanoTime() - zzfanVar.zzi;
        if (zzfanVar.zzd.size() > 0) {
            for (zzfam zzfamVar : zzfanVar.zzd) {
                int i = zzfanVar.zze;
                TimeUnit.NANOSECONDS.toMillis(jNanoTime2);
                zzfamVar.zzb();
                if (zzfamVar instanceof zzfal) {
                    int i2 = zzfanVar.zze;
                    ((zzfal) zzfamVar).zza();
                }
            }
        }
    }

    private final void zzk(View view, zzezt zzeztVar, JSONObject jSONObject, int i) {
        zzeztVar.zzb(view, jSONObject, this, i == 1);
    }

    private static final void zzl() {
        Handler handler = zzc;
        if (handler != null) {
            handler.removeCallbacks(zzk);
            zzc = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzezs
    public final void zza(View view, zzezt zzeztVar, JSONObject jSONObject) {
        int iZzj;
        if (zzfae.zzb(view) != null || (iZzj = this.zzg.zzj(view)) == 3) {
            return;
        }
        JSONObject jSONObjectZza = zzeztVar.zza(view);
        zzfab.zzg(jSONObject, jSONObjectZza);
        String strZzg = this.zzg.zzg(view);
        if (strZzg != null) {
            zzfab.zzd(jSONObjectZza, strZzg);
            this.zzg.zzf();
        } else {
            zzfaf zzfafVarZzi = this.zzg.zzi(view);
            if (zzfafVarZzi != null) {
                zzfab.zzf(jSONObjectZza, zzfafVarZzi);
            }
            zzk(view, zzeztVar, jSONObjectZza, iZzj);
        }
        this.zze++;
    }

    public final void zzc() {
        if (zzc == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            zzc = handler;
            handler.post(zzj);
            zzc.postDelayed(zzk, 200L);
        }
    }

    public final void zzd() {
        zzl();
        this.zzd.clear();
        zzb.post(new zzfai(this));
    }

    public final void zze() {
        zzl();
    }
}
