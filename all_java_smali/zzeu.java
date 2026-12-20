package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzeu implements zzex {
    private static zzeu zzb;
    private final Context zzc;
    private final zzfcu zzd;
    private final zzfdb zze;
    private final zzfdd zzf;
    private final zzfs zzg;
    private final zzfbb zzh;
    private final Executor zzi;
    private final zzhj zzj;
    private final zzfda zzk;
    private volatile boolean zzm;
    volatile long zza = 0;
    private final Object zzl = new Object();
    private volatile boolean zzn = false;

    zzeu(Context context, zzfbb zzfbbVar, zzfcu zzfcuVar, zzfdb zzfdbVar, zzfdd zzfddVar, zzfs zzfsVar, Executor executor, zzfax zzfaxVar, zzhj zzhjVar) {
        this.zzc = context;
        this.zzh = zzfbbVar;
        this.zzd = zzfcuVar;
        this.zze = zzfdbVar;
        this.zzf = zzfddVar;
        this.zzg = zzfsVar;
        this.zzi = executor;
        this.zzj = zzhjVar;
        this.zzk = new zzes(this, zzfaxVar);
    }

    public static synchronized zzeu zza(String str, Context context, boolean z, boolean z2) {
        if (zzb == null) {
            zzfbc zzfbcVarZzd = zzfbd.zzd();
            zzfbcVarZzd.zza(str);
            zzfbcVarZzd.zzb(z);
            zzfbd zzfbdVarZzd = zzfbcVarZzd.zzd();
            ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
            zzfbb zzfbbVarZzb = zzfbb.zzb(context, executorServiceNewCachedThreadPool, z2);
            zzfbu zzfbuVarZza = zzfbu.zza(context, executorServiceNewCachedThreadPool, zzfbbVarZzb, zzfbdVarZzd);
            zzfr zzfrVar = new zzfr(context);
            zzfs zzfsVar = new zzfs(zzfbdVarZzd, zzfbuVarZza, new zzgf(context, zzfrVar), zzfrVar);
            zzhj zzhjVarZzb = zzfch.zzb(context, zzfbbVarZzb);
            zzfax zzfaxVar = new zzfax();
            zzeu zzeuVar = new zzeu(context, zzfbbVarZzb, new zzfcu(context, zzhjVarZzb), new zzfdb(context, zzhjVarZzb, new zzer(zzfbbVarZzb), ((Boolean) zzbba.zzc().zzb(zzbfq.zzbr)).booleanValue()), new zzfdd(context, zzfsVar, zzfbbVarZzb, zzfaxVar), zzfsVar, executorServiceNewCachedThreadPool, zzfaxVar, zzhjVarZzb);
            zzb = zzeuVar;
            zzeuVar.zzc();
            zzb.zzk();
        }
        return zzb;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0099, code lost:
    
        if (r4.zza().zzc().equals(r5.zzc()) != false) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ void zzo(com.google.android.gms.internal.ads.zzeu r12) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeu.zzo(com.google.android.gms.internal.ads.zzeu):void");
    }

    private final zzfct zzq(int i) {
        if (zzfch.zza(this.zzj)) {
            return ((Boolean) zzbba.zzc().zzb(zzbfq.zzbp)).booleanValue() ? this.zze.zzc(1) : this.zzd.zzc(1);
        }
        return null;
    }

    public final synchronized boolean zzb() {
        return this.zzn;
    }

    final synchronized void zzc() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        zzfct zzfctVarZzq = zzq(1);
        if (zzfctVarZzq == null) {
            this.zzh.zzc(4013, System.currentTimeMillis() - jCurrentTimeMillis);
        } else if (this.zzf.zza(zzfctVarZzq)) {
            this.zzn = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzex
    public final void zzd(MotionEvent motionEvent) {
        zzfbe zzfbeVarZzb = this.zzf.zzb();
        if (zzfbeVarZzb != null) {
            try {
                zzfbeVarZzb.zzd(null, motionEvent);
            } catch (zzfdc e) {
                this.zzh.zzd(e.zza(), -1L, e);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzex
    public final void zze(int i, int i2, int i3) {
    }

    @Override // com.google.android.gms.internal.ads.zzex
    public final String zzf(Context context, String str, View view, Activity activity) {
        zzk();
        zzfbe zzfbeVarZzb = this.zzf.zzb();
        if (zzfbeVarZzb == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strZzc = zzfbeVarZzb.zzc(context, null, str, view, activity);
        this.zzh.zze(5000, System.currentTimeMillis() - jCurrentTimeMillis, strZzc, null);
        return strZzc;
    }

    @Override // com.google.android.gms.internal.ads.zzex
    public final String zzg(Context context, String str, View view) {
        return zzf(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.zzex
    public final void zzh(View view) {
        this.zzg.zza(view);
    }

    @Override // com.google.android.gms.internal.ads.zzex
    public final String zzi(Context context, View view, Activity activity) {
        zzk();
        zzfbe zzfbeVarZzb = this.zzf.zzb();
        if (zzfbeVarZzb == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strZzb = zzfbeVarZzb.zzb(context, null, view, null);
        this.zzh.zze(IronSourceConstants.errorCode_isReadyException, System.currentTimeMillis() - jCurrentTimeMillis, strZzb, null);
        return strZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzex
    public final String zzj(Context context) {
        zzk();
        zzfbe zzfbeVarZzb = this.zzf.zzb();
        if (zzfbeVarZzb == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strZza = zzfbeVarZzb.zza(context, null);
        this.zzh.zze(IronSourceConstants.errorCode_biddingDataException, System.currentTimeMillis() - jCurrentTimeMillis, strZza, null);
        return strZza;
    }

    public final void zzk() {
        if (this.zzm) {
            return;
        }
        synchronized (this.zzl) {
            if (!this.zzm) {
                if ((System.currentTimeMillis() / 1000) - this.zza < 3600) {
                    return;
                }
                zzfct zzfctVarZzc = this.zzf.zzc();
                if ((zzfctVarZzc == null || zzfctVarZzc.zze(3600L)) && zzfch.zza(this.zzj)) {
                    this.zzi.execute(new zzet(this));
                }
            }
        }
    }
}
