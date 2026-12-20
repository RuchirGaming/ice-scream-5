package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdmb extends zzcsn {
    private final Context zzc;
    private final WeakReference<zzcib> zzd;
    private final zzdez zze;
    private final zzdco zzf;
    private final zzcws zzg;
    private final zzcxz zzh;
    private final zzcth zzi;
    private final zzbyl zzj;
    private final zzfbm zzk;
    private boolean zzl;

    zzdmb(zzcsm zzcsmVar, Context context, zzcib zzcibVar, zzdez zzdezVar, zzdco zzdcoVar, zzcws zzcwsVar, zzcxz zzcxzVar, zzcth zzcthVar, zzess zzessVar, zzfbm zzfbmVar) {
        super(zzcsmVar);
        this.zzl = false;
        this.zzc = context;
        this.zze = zzdezVar;
        this.zzd = new WeakReference<>(zzcibVar);
        this.zzf = zzdcoVar;
        this.zzg = zzcwsVar;
        this.zzh = zzcxzVar;
        this.zzi = zzcthVar;
        this.zzk = zzfbmVar;
        zzbyh zzbyhVar = zzessVar.zzl;
        this.zzj = new zzbzf(zzbyhVar != null ? zzbyhVar.zza : "", zzbyhVar != null ? zzbyhVar.zzb : 1);
    }

    public final void finalize() throws Throwable {
        try {
            zzcib zzcibVar = this.zzd.get();
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzeQ)).booleanValue()) {
                if (!this.zzl && zzcibVar != null) {
                    zzccz.zze.execute(zzdma.zza(zzcibVar));
                }
            } else if (zzcibVar != null) {
                zzcibVar.destroy();
            }
        } finally {
            super.finalize();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean zza(boolean z, Activity activity) {
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzar)).booleanValue()) {
            com.google.android.gms.ads.internal.zzs.zzc();
            if (com.google.android.gms.ads.internal.util.zzr.zzJ(this.zzc)) {
                com.google.android.gms.ads.internal.util.zze.zzi("Rewarded ads that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit https://googlemobileadssdk.page.link/admob-interstitial-policies");
                this.zzg.zzd();
                if (((Boolean) zzbba.zzc().zzb(zzbfq.zzas)).booleanValue()) {
                    this.zzk.zza(this.zza.zzb.zzb.zzb);
                }
                return false;
            }
        }
        if (this.zzl) {
            com.google.android.gms.ads.internal.util.zze.zzi("The rewarded ad have been showed.");
            this.zzg.zza(zzeuf.zzd(10, null, null));
            return false;
        }
        this.zzl = true;
        this.zzf.zza();
        Context context = activity;
        if (activity == null) {
            context = this.zzc;
        }
        try {
            this.zze.zza(z, context);
            this.zzf.zzb();
            return true;
        } catch (zzdey e) {
            this.zzg.zzc(e);
            return false;
        }
    }

    public final boolean zzb() {
        return this.zzl;
    }

    public final zzbyl zzc() {
        return this.zzj;
    }

    public final boolean zze() {
        return this.zzi.zzf();
    }

    public final boolean zzf() {
        zzcib zzcibVar = this.zzd.get();
        return (zzcibVar == null || zzcibVar.zzaA()) ? false : true;
    }

    public final Bundle zzg() {
        return this.zzh.zzb();
    }
}
