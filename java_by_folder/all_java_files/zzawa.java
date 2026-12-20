package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzawa extends zzfym<zzawa, zzavz> implements zzfzv {
    private static final zzawa zzg;
    private int zzb;
    private boolean zze;
    private int zzf;

    static {
        zzawa zzawaVar = new zzawa();
        zzg = zzawaVar;
        zzfym.zzay(zzawa.class, zzawaVar);
    }

    private zzawa() {
    }

    public static zzavz zza() {
        return zzg.zzas();
    }

    static /* synthetic */ void zzd(zzawa zzawaVar, boolean z) {
        zzawaVar.zzb |= 1;
        zzawaVar.zze = z;
    }

    static /* synthetic */ void zze(zzawa zzawaVar, int i) {
        zzawaVar.zzb |= 2;
        zzawaVar.zzf = i;
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဋ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzawa();
        }
        zzavn zzavnVar = null;
        if (i2 == 4) {
            return new zzavz(zzavnVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
