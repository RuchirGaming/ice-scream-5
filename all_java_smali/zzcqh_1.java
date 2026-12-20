package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcqh extends zzcsn {
    private final zzcib zzc;
    private final int zzd;
    private final Context zze;
    private final zzcpp zzf;
    private final zzdez zzg;
    private boolean zzh;

    zzcqh(zzcsm zzcsmVar, Context context, zzcib zzcibVar, int i, zzcpp zzcppVar, zzdez zzdezVar) {
        super(zzcsmVar);
        this.zzh = false;
        this.zzc = zzcibVar;
        this.zze = context;
        this.zzd = i;
        this.zzf = zzcppVar;
        this.zzg = zzdezVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcsn
    public final void zzR() {
        super.zzR();
        zzcib zzcibVar = this.zzc;
        if (zzcibVar != null) {
            zzcibVar.destroy();
        }
    }

    public final void zza(zzatv zzatvVar) {
        zzcib zzcibVar = this.zzc;
        if (zzcibVar != null) {
            zzcibVar.zzax(zzatvVar);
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
    public final void zzb(Activity activity, zzaui zzauiVar, boolean z) throws RemoteException {
        Context context = activity;
        if (activity == null) {
            context = this.zze;
        }
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzar)).booleanValue()) {
            com.google.android.gms.ads.internal.zzs.zzc();
            if (com.google.android.gms.ads.internal.util.zzr.zzJ(context)) {
                com.google.android.gms.ads.internal.util.zze.zzi("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://googlemobileadssdk.page.link/admob-interstitial-policies");
                zzauiVar.zze(zzeuf.zzd(11, null, null));
                if (((Boolean) zzbba.zzc().zzb(zzbfq.zzas)).booleanValue()) {
                    new zzfbm(context.getApplicationContext(), com.google.android.gms.ads.internal.zzs.zzq().zza()).zza(this.zza.zzb.zzb.zzb);
                    return;
                }
                return;
            }
        }
        if (this.zzh) {
            com.google.android.gms.ads.internal.util.zze.zzi("App open interstitial ad is already visible.");
        }
        if (this.zzh) {
            return;
        }
        try {
            this.zzg.zza(z, context);
            this.zzh = true;
        } catch (zzdey e) {
            zzauiVar.zze(zzeuf.zza(e));
        }
    }

    public final int zzc() {
        return this.zzd;
    }

    public final void zze(long j, int i) {
        this.zzf.zza(j, i);
    }
}
