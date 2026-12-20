package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.ads.zzcpw;
import com.google.android.gms.internal.ads.zzcsn;
import com.google.android.gms.internal.ads.zzcvp;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class zzeod<AppOpenAd extends zzcsn, AppOpenRequestComponent extends zzcpw<AppOpenAd>, AppOpenRequestComponentBuilder extends zzcvp<AppOpenRequestComponent>> implements zzefu<AppOpenAd> {
    protected final zzcjz zza;
    private final Context zzb;
    private final Executor zzc;
    private final zzeoq zzd;
    private final zzeqj<AppOpenRequestComponent, AppOpenAd> zze;
    private final ViewGroup zzf;
    private final zzetj zzg;

    @Nullable
    private zzfla<AppOpenAd> zzh;

    protected zzeod(Context context, Executor executor, zzcjz zzcjzVar, zzeqj<AppOpenRequestComponent, AppOpenAd> zzeqjVar, zzeoq zzeoqVar, zzetj zzetjVar) {
        this.zzb = context;
        this.zzc = executor;
        this.zza = zzcjzVar;
        this.zze = zzeqjVar;
        this.zzd = zzeoqVar;
        this.zzg = zzetjVar;
        this.zzf = new FrameLayout(context);
    }

    static /* synthetic */ zzfla zzf(zzeod zzeodVar, zzfla zzflaVar) {
        zzeodVar.zzh = null;
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzl, reason: merged with bridge method [inline-methods] */
    public final synchronized AppOpenRequestComponentBuilder zzk(zzeqh zzeqhVar) {
        zzeoc zzeocVar = (zzeoc) zzeqhVar;
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfu)).booleanValue()) {
            zzcql zzcqlVar = new zzcql(this.zzf);
            zzcvs zzcvsVar = new zzcvs();
            zzcvsVar.zza(this.zzb);
            zzcvsVar.zzb(zzeocVar.zza);
            return (AppOpenRequestComponentBuilder) zzc(zzcqlVar, zzcvsVar.zzd(), new zzdbg().zzm());
        }
        zzeoq zzeoqVarZzf = zzeoq.zzf(this.zzd);
        zzdbg zzdbgVar = new zzdbg();
        zzdbgVar.zzc(zzeoqVarZzf, this.zzc);
        zzdbgVar.zzh(zzeoqVarZzf, this.zzc);
        zzdbgVar.zzi(zzeoqVarZzf, this.zzc);
        zzdbgVar.zzj(zzeoqVarZzf, this.zzc);
        zzdbgVar.zzk(zzeoqVarZzf);
        zzcql zzcqlVar2 = new zzcql(this.zzf);
        zzcvs zzcvsVar2 = new zzcvs();
        zzcvsVar2.zza(this.zzb);
        zzcvsVar2.zzb(zzeocVar.zza);
        return (AppOpenRequestComponentBuilder) zzc(zzcqlVar2, zzcvsVar2.zzd(), zzdbgVar.zzm());
    }

    @Override // com.google.android.gms.internal.ads.zzefu
    public final synchronized boolean zza(zzazs zzazsVar, String str, zzefs zzefsVar, zzeft<? super AppOpenAd> zzeftVar) throws RemoteException {
        Preconditions.checkMainThread("loadAd must be called on the main UI thread.");
        if (str == null) {
            com.google.android.gms.ads.internal.util.zze.zzf("Ad unit ID should not be null for app open ad.");
            this.zzc.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.zzeny
                private final zzeod zza;

                {
                    this.zza = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zze();
                }
            });
            return false;
        }
        if (this.zzh != null) {
            return false;
        }
        zzeua.zzb(this.zzb, zzazsVar.zzf);
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfU)).booleanValue() && zzazsVar.zzf) {
            this.zza.zzz().zzc(true);
        }
        zzetj zzetjVar = this.zzg;
        zzetjVar.zzf(str);
        zzetjVar.zzc(zzazx.zzd());
        zzetjVar.zza(zzazsVar);
        zzetk zzetkVarZzu = zzetjVar.zzu();
        zzeoc zzeocVar = new zzeoc(null);
        zzeocVar.zza = zzetkVarZzu;
        zzfla<AppOpenAd> zzflaVarZzb = this.zze.zzb(new zzeqk(zzeocVar, null), new zzeqi(this) { // from class: com.google.android.gms.internal.ads.zzenz
            private final zzeod zza;

            {
                this.zza = this;
            }

            @Override // com.google.android.gms.internal.ads.zzeqi
            public final zzcvp zza(zzeqh zzeqhVar) {
                return this.zza.zzk(zzeqhVar);
            }
        });
        this.zzh = zzflaVarZzb;
        zzfks.zzp(zzflaVarZzb, new zzeob(this, zzeftVar, zzeocVar), this.zzc);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzefu
    public final boolean zzb() {
        zzfla<AppOpenAd> zzflaVar = this.zzh;
        return (zzflaVar == null || zzflaVar.isDone()) ? false : true;
    }

    protected abstract AppOpenRequestComponentBuilder zzc(zzcql zzcqlVar, zzcvt zzcvtVar, zzdbh zzdbhVar);

    public final void zzd(zzbad zzbadVar) {
        this.zzg.zzo(zzbadVar);
    }

    final /* synthetic */ void zze() {
        this.zzd.zzbM(zzeuf.zzd(6, null, null));
    }
}
