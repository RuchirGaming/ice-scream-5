package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzvb {
    private final zzqq zza;
    private final zzahe zzd;
    private final byte[] zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private long zzl;
    private long zzm;
    private boolean zzn;
    private final SparseArray<zzagu> zzb = new SparseArray<>();
    private final SparseArray<zzagt> zzc = new SparseArray<>();
    private final zzva zzi = new zzva(null);
    private final zzva zzj = new zzva(null);
    private boolean zzk = false;

    public zzvb(zzqq zzqqVar, boolean z, boolean z2) {
        this.zza = zzqqVar;
        byte[] bArr = new byte[128];
        this.zze = bArr;
        this.zzd = new zzahe(bArr, 0, 0);
    }

    public final void zza(zzagu zzaguVar) {
        this.zzb.append(zzaguVar.zzd, zzaguVar);
    }

    public final void zzb(zzagt zzagtVar) {
        this.zzc.append(zzagtVar.zza, zzagtVar);
    }

    public final void zzc() {
        this.zzk = false;
    }

    public final void zzd(long j, int i, long j2) {
        this.zzf = i;
        this.zzh = j2;
        this.zzg = j;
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
    public final boolean zze(long j, int i, boolean z, boolean z2) {
        boolean z3 = false;
        if (this.zzf == 9) {
            if (z && this.zzk) {
                long j2 = this.zzg;
                boolean z4 = this.zzn;
                long j3 = this.zzl;
                this.zza.zzd(this.zzm, z4 ? 1 : 0, (int) (j2 - j3), i + ((int) (j - j2)), null);
            }
            this.zzl = this.zzg;
            this.zzm = this.zzh;
            this.zzn = false;
            this.zzk = true;
        }
        boolean z5 = this.zzn;
        int i2 = this.zzf;
        if (i2 == 5 || (z2 && i2 == 1)) {
            z3 = true;
        }
        boolean z6 = z5 | z3;
        this.zzn = z6;
        return z6;
    }
}
