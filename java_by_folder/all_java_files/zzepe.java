package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzepe implements zzefu<zzcqo> {
    private final Context zza;
    private final Executor zzb;
    private final zzcjz zzc;
    private final zzefe zzd;
    private final zzefi zze;
    private final ViewGroup zzf;
    private zzbgl zzg;
    private final zzcyt zzh;
    private final zzetj zzi;
    private zzfla<zzcqo> zzj;

    public zzepe(Context context, Executor executor, zzazx zzazxVar, zzcjz zzcjzVar, zzefe zzefeVar, zzefi zzefiVar, zzetj zzetjVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzcjzVar;
        this.zzd = zzefeVar;
        this.zze = zzefiVar;
        this.zzi = zzetjVar;
        this.zzh = zzcjzVar.zzh();
        this.zzf = new FrameLayout(context);
        zzetjVar.zzc(zzazxVar);
    }

    static /* synthetic */ zzfla zzk(zzepe zzepeVar, zzfla zzflaVar) {
        zzepeVar.zzj = null;
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzefu
    public final boolean zza(zzazs zzazsVar, String str, zzefs zzefsVar, zzeft<? super zzcqo> zzeftVar) throws RemoteException {
        zzcrl zzcrlVarZza;
        if (str == null) {
            com.google.android.gms.ads.internal.util.zze.zzf("Ad unit ID should not be null for banner ad.");
            this.zzb.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.zzepa
                private final zzepe zza;

                {
                    this.zza = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzj();
                }
            });
            return false;
        }
        if (zzb()) {
            return false;
        }
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfU)).booleanValue() && zzazsVar.zzf) {
            this.zzc.zzz().zzc(true);
        }
        zzetj zzetjVar = this.zzi;
        zzetjVar.zzf(str);
        zzetjVar.zza(zzazsVar);
        zzetk zzetkVarZzu = zzetjVar.zzu();
        if (zzbhg.zzc.zze().booleanValue() && this.zzi.zze().zzk) {
            zzefe zzefeVar = this.zzd;
            if (zzefeVar != null) {
                zzefeVar.zzbM(zzeuf.zzd(7, null, null));
            }
            return false;
        }
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzft)).booleanValue()) {
            zzcrk zzcrkVarZzk = this.zzc.zzk();
            zzcvs zzcvsVar = new zzcvs();
            zzcvsVar.zza(this.zza);
            zzcvsVar.zzb(zzetkVarZzu);
            zzcrkVarZzk.zzj(zzcvsVar.zzd());
            zzdbg zzdbgVar = new zzdbg();
            zzdbgVar.zzl(this.zzd, this.zzb);
            zzdbgVar.zze(this.zzd, this.zzb);
            zzcrkVarZzk.zzk(zzdbgVar.zzm());
            zzcrkVarZzk.zze(new zzedp(this.zzg));
            zzcrkVarZzk.zzb(new zzdfi(zzdhk.zza, null));
            zzcrkVarZzk.zzd(new zzcsh(this.zzh));
            zzcrkVarZzk.zzc(new zzcql(this.zzf));
            zzcrlVarZza = zzcrkVarZzk.zza();
        } else {
            zzcrk zzcrkVarZzk2 = this.zzc.zzk();
            zzcvs zzcvsVar2 = new zzcvs();
            zzcvsVar2.zza(this.zza);
            zzcvsVar2.zzb(zzetkVarZzu);
            zzcrkVarZzk2.zzj(zzcvsVar2.zzd());
            zzdbg zzdbgVar2 = new zzdbg();
            zzdbgVar2.zzl(this.zzd, this.zzb);
            zzdbgVar2.zzf(this.zzd, this.zzb);
            zzdbgVar2.zzf(this.zze, this.zzb);
            zzdbgVar2.zzg(this.zzd, this.zzb);
            zzdbgVar2.zza(this.zzd, this.zzb);
            zzdbgVar2.zzb(this.zzd, this.zzb);
            zzdbgVar2.zzc(this.zzd, this.zzb);
            zzdbgVar2.zze(this.zzd, this.zzb);
            zzdbgVar2.zzj(this.zzd, this.zzb);
            zzcrkVarZzk2.zzk(zzdbgVar2.zzm());
            zzcrkVarZzk2.zze(new zzedp(this.zzg));
            zzcrkVarZzk2.zzb(new zzdfi(zzdhk.zza, null));
            zzcrkVarZzk2.zzd(new zzcsh(this.zzh));
            zzcrkVarZzk2.zzc(new zzcql(this.zzf));
            zzcrlVarZza = zzcrkVarZzk2.zza();
        }
        zzctq<zzcqo> zzctqVarZzb = zzcrlVarZza.zzb();
        zzfla<zzcqo> zzflaVarZzc = zzctqVarZzb.zzc(zzctqVarZzb.zzb());
        this.zzj = zzflaVarZzc;
        zzfks.zzp(zzflaVarZzc, new zzepd(this, zzeftVar, zzcrlVarZza), this.zzb);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzefu
    public final boolean zzb() {
        zzfla<zzcqo> zzflaVar = this.zzj;
        return (zzflaVar == null || zzflaVar.isDone()) ? false : true;
    }

    public final ViewGroup zzc() {
        return this.zzf;
    }

    public final void zzd(zzbgl zzbglVar) {
        this.zzg = zzbglVar;
    }

    public final void zze(zzbbe zzbbeVar) {
        this.zze.zza(zzbbeVar);
    }

    public final zzetj zzf() {
        return this.zzi;
    }

    public final boolean zzg() {
        Object parent = this.zzf.getParent();
        if (!(parent instanceof View)) {
            return false;
        }
        View view = (View) parent;
        com.google.android.gms.ads.internal.zzs.zzc();
        return com.google.android.gms.ads.internal.util.zzr.zzY(view, view.getContext());
    }

    public final void zzh(zzcyu zzcyuVar) {
        this.zzh.zzh(zzcyuVar, this.zzb);
    }

    public final void zzi() {
        this.zzh.zzd(60);
    }

    final /* synthetic */ void zzj() {
        this.zzd.zzbM(zzeuf.zzd(6, null, null));
    }
}
