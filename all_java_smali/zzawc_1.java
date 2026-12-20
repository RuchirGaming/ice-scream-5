package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzawc extends zzfym<zzawc, zzawb> implements zzfzv {
    private static final zzawc zzh;
    private int zzb;
    private boolean zze;
    private boolean zzf;
    private int zzg;

    static {
        zzawc zzawcVar = new zzawc();
        zzh = zzawcVar;
        zzfym.zzay(zzawc.class, zzawcVar);
    }

    private zzawc() {
    }

    public static zzawb zza() {
        return zzh.zzas();
    }

    static /* synthetic */ void zzd(zzawc zzawcVar, boolean z) {
        zzawcVar.zzb |= 1;
        zzawcVar.zze = z;
    }

    static /* synthetic */ void zze(zzawc zzawcVar, boolean z) {
        zzawcVar.zzb |= 2;
        zzawcVar.zzf = z;
    }

    static /* synthetic */ void zzf(zzawc zzawcVar, int i) {
        zzawcVar.zzb |= 4;
        zzawcVar.zzg = i;
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဋ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzawc();
        }
        zzavn zzavnVar = null;
        if (i2 == 4) {
            return new zzawb(zzavnVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
