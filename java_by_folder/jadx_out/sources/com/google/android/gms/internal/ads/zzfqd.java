package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfqd extends zzfym<zzfqd, zzfqc> implements zzfzv {
    private static final zzfqd zzg;
    private int zzb;
    private zzfqj zze;
    private zzfxj zzf = zzfxj.zzb;

    static {
        zzfqd zzfqdVar = new zzfqd();
        zzg = zzfqdVar;
        zzfym.zzay(zzfqd.class, zzfqdVar);
    }

    private zzfqd() {
    }

    public static zzfqd zze(zzfxj zzfxjVar, zzfxy zzfxyVar) throws zzfyy {
        return (zzfqd) zzfym.zzaI(zzg, zzfxjVar, zzfxyVar);
    }

    public static zzfqc zzf() {
        return zzg.zzas();
    }

    public static zzfqd zzg() {
        return zzg;
    }

    static /* synthetic */ void zzj(zzfqd zzfqdVar, zzfqj zzfqjVar) {
        zzfqjVar.getClass();
        zzfqdVar.zze = zzfqjVar;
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
            return zzaz(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzfqd();
        }
        zzfqb zzfqbVar = null;
        if (i2 == 4) {
            return new zzfqc(zzfqbVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final zzfqj zzc() {
        zzfqj zzfqjVar = this.zze;
        return zzfqjVar == null ? zzfqj.zzc() : zzfqjVar;
    }

    public final zzfxj zzd() {
        return this.zzf;
    }
}
