package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzcsn;
import com.google.android.gms.internal.ads.zzcvq;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzepo<R extends zzcvq<AdT>, AdT extends zzcsn> implements zzevp<AdT> {
    private final zzeqj<R, zzeve<AdT>> zza;

    public zzepo(zzeqj<R, zzeve<AdT>> zzeqjVar) {
        this.zza = zzeqjVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzevp
    public final zzfla<zzeve<AdT>> zza(zzevq zzevqVar) {
        zzepp zzeppVar = (zzepp) zzevqVar;
        return this.zza.zzb(zzeppVar.zzb, zzeppVar.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzevp
    public final void zzb(zzeve<AdT> zzeveVar) {
        zzeveVar.zza = ((zzepk) this.zza).zza().zzc();
    }
}
