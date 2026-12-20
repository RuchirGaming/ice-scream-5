package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class zzddu extends zzcsn {
    private final Context zzc;
    private final WeakReference<zzcib> zzd;
    private final zzdco zze;
    private final zzdez zzf;
    private final zzcth zzg;
    private final zzfbm zzh;
    private final zzcws zzi;
    private boolean zzj;

    zzddu(zzcsm zzcsmVar, Context context, @Nullable zzcib zzcibVar, zzdco zzdcoVar, zzdez zzdezVar, zzcth zzcthVar, zzfbm zzfbmVar, zzcws zzcwsVar) {
        super(zzcsmVar);
        this.zzj = false;
        this.zzc = context;
        this.zzd = new WeakReference<>(zzcibVar);
        this.zze = zzdcoVar;
        this.zzf = zzdezVar;
        this.zzg = zzcthVar;
        this.zzh = zzfbmVar;
        this.zzi = zzcwsVar;
    }

    public final void finalize() throws Throwable {
        try {
            zzcib zzcibVar = this.zzd.get();
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzeQ)).booleanValue()) {
                if (!this.zzj && zzcibVar != null) {
                    zzccz.zze.execute(zzddt.zza(zzcibVar));
                }
            } else if (zzcibVar != null) {
                zzcibVar.destroy();
            }
        } finally {
            super.finalize();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004c  */
    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:9:0x0048  */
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
    public final boolean zza(boolean z, @Nullable Activity activity) {
        Context context;
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzar)).booleanValue()) {
            com.google.android.gms.ads.internal.zzs.zzc();
            if (com.google.android.gms.ads.internal.util.zzr.zzJ(this.zzc)) {
                com.google.android.gms.ads.internal.util.zze.zzi("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://googlemobileadssdk.page.link/admob-interstitial-policies");
                this.zzi.zzd();
                if (((Boolean) zzbba.zzc().zzb(zzbfq.zzas)).booleanValue()) {
                    this.zzh.zza(this.zza.zzb.zzb.zzb);
                }
            } else if (!this.zzj) {
                this.zze.zza();
                context = activity;
                if (activity == null) {
                    context = this.zzc;
                }
                try {
                    this.zzf.zza(z, context);
                    this.zze.zzb();
                    this.zzj = true;
                    return true;
                } catch (zzdey e) {
                    this.zzi.zzc(e);
                }
            }
        } else if (!this.zzj) {
            this.zze.zza();
            context = activity;
            if (activity == null) {
                context = this.zzc;
            }
            this.zzf.zza(z, context);
            this.zze.zzb();
            this.zzj = true;
            return true;
        }
        return false;
    }

    public final boolean zzb() {
        return this.zzg.zzf();
    }
}
