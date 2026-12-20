package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfpo extends zzfym<zzfpo, zzfpn> implements zzfzv {
    private static final zzfpo zzg;
    private int zzb;
    private zzfxj zze = zzfxj.zzb;
    private zzfpu zzf;

    static {
        zzfpo zzfpoVar = new zzfpo();
        zzg = zzfpoVar;
        zzfym.zzay(zzfpo.class, zzfpoVar);
    }

    private zzfpo() {
    }

    public static zzfpo zze(zzfxj zzfxjVar, zzfxy zzfxyVar) throws zzfyy {
        return (zzfpo) zzfym.zzaI(zzg, zzfxjVar, zzfxyVar);
    }

    public static zzfpn zzf() {
        return zzg.zzas();
    }

    static /* synthetic */ void zzj(zzfpo zzfpoVar, zzfpu zzfpuVar) {
        zzfpuVar.getClass();
        zzfpoVar.zzf = zzfpuVar;
    }

    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003\t", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzfpo();
        }
        zzfpm zzfpmVar = null;
        if (i2 == 4) {
            return new zzfpn(zzfpmVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final zzfxj zzc() {
        return this.zze;
    }

    public final zzfpu zzd() {
        zzfpu zzfpuVar = this.zzf;
        return zzfpuVar == null ? zzfpu.zzc() : zzfpuVar;
    }
}
