package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcb extends zzfym<zzcb, zzbv> implements zzfzv {
    private static final zzcb zzr;
    private int zzb;
    private long zzf;
    private long zzj;
    private long zzk;
    private long zzm;
    private int zzq;
    private String zze = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzl = "";
    private String zzn = "";
    private String zzo = "";
    private zzfyv<zzbx> zzp = zzaE();

    static {
        zzcb zzcbVar = new zzcb();
        zzr = zzcbVar;
        zzfym.zzay(zzcb.class, zzcbVar);
    }

    private zzcb() {
    }

    public static zzbv zza() {
        return zzr.zzas();
    }

    static /* synthetic */ void zzd(zzcb zzcbVar, String str) {
        str.getClass();
        zzcbVar.zzb |= 1;
        zzcbVar.zze = str;
    }

    static /* synthetic */ void zze(zzcb zzcbVar, long j) {
        zzcbVar.zzb |= 2;
        zzcbVar.zzf = j;
    }

    static /* synthetic */ void zzf(zzcb zzcbVar, String str) {
        str.getClass();
        zzcbVar.zzb |= 4;
        zzcbVar.zzg = str;
    }

    static /* synthetic */ void zzg(zzcb zzcbVar, String str) {
        str.getClass();
        zzcbVar.zzb |= 8;
        zzcbVar.zzh = str;
    }

    static /* synthetic */ void zzh(zzcb zzcbVar, String str) {
        zzcbVar.zzb |= 16;
        zzcbVar.zzi = str;
    }

    static /* synthetic */ void zzi(zzcb zzcbVar, String str) {
        zzcbVar.zzb |= 1024;
        zzcbVar.zzo = str;
    }

    static /* synthetic */ void zzj(zzcb zzcbVar, zzca zzcaVar) {
        zzcbVar.zzq = zzcaVar.zza();
        zzcbVar.zzb |= 2048;
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzr, "\u0001\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဈ\u0007\tဂ\b\nဈ\t\u000bဈ\n\f\u001b\rဌ\u000b", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", zzbx.class, "zzq", zzca.zzc()});
        }
        if (i2 == 3) {
            return new zzcb();
        }
        zzbu zzbuVar = null;
        if (i2 == 4) {
            return new zzbv(zzbuVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzr;
    }
}
