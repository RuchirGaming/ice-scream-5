package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfca extends zzfym<zzfca, zzfbz> implements zzfzv {
    private static final zzfys<Integer, zzfby> zzf = new zzfbv();
    private static final zzfca zzj;
    private int zzb;
    private zzfyr zze = zzaB();
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";

    static {
        zzfca zzfcaVar = new zzfca();
        zzj = zzfcaVar;
        zzfym.zzay(zzfca.class, zzfcaVar);
    }

    private zzfca() {
    }

    public static zzfbz zza() {
        return zzj.zzas();
    }

    static /* synthetic */ void zzd(zzfca zzfcaVar, zzfby zzfbyVar) {
        zzfbyVar.getClass();
        zzfyr zzfyrVar = zzfcaVar.zze;
        if (!zzfyrVar.zza()) {
            zzfcaVar.zze = zzfym.zzaC(zzfyrVar);
        }
        zzfcaVar.zze.zzh(zzfbyVar.zza());
    }

    static /* synthetic */ void zze(zzfca zzfcaVar, String str) {
        str.getClass();
        zzfcaVar.zzb |= 1;
        zzfcaVar.zzg = str;
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzj, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001e\u0002ဈ\u0000\u0003ဈ\u0001\u0004ဈ\u0002", new Object[]{"zzb", "zze", zzfby.zzc(), "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zzfca();
        }
        zzfbv zzfbvVar = null;
        if (i2 == 4) {
            return new zzfbz(zzfbvVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzj;
    }
}
