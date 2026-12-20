package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdc extends zzfym<zzdc, zzcn> implements zzfzv {
    private static final zzdc zzaH;
    private long zzA;
    private long zzB;
    private long zzF;
    private long zzG;
    private long zzH;
    private long zzJ;
    private zzde zzM;
    private long zzaA;
    private boolean zzaD;
    private long zzaF;
    private zzdr zzaG;
    private zzcz zzae;
    private zzdb zzag;
    private int zzar;
    private int zzas;
    private int zzat;
    private zzdt zzau;
    private int zzb;
    private int zze;
    private int zzf;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzq;
    private long zzr;
    private long zzt;
    private long zzu;
    private long zzv;
    private long zzw;
    private long zzx;
    private long zzy;
    private long zzz;
    private String zzg = "";
    private String zzh = "";
    private String zzs = "";
    private String zzC = "";
    private String zzD = "D";
    private String zzE = "";
    private String zzI = "";
    private long zzK = -1;
    private long zzL = -1;
    private long zzN = -1;
    private long zzO = -1;
    private long zzP = -1;
    private long zzQ = -1;
    private long zzR = -1;
    private long zzS = -1;
    private String zzT = "D";
    private String zzU = "D";
    private long zzV = -1;
    private int zzW = 1000;
    private int zzX = 1000;
    private long zzY = -1;
    private long zzZ = -1;
    private long zzaa = -1;
    private long zzab = -1;
    private long zzac = -1;
    private int zzad = 1000;
    private zzfyv<zzcz> zzaf = zzaE();
    private long zzah = -1;
    private long zzai = -1;
    private long zzaj = -1;
    private long zzak = -1;
    private long zzal = -1;
    private long zzam = -1;
    private long zzan = -1;
    private long zzao = -1;
    private String zzap = "D";
    private long zzaq = -1;
    private long zzav = -1;
    private int zzaw = 1000;
    private int zzax = 1000;
    private String zzay = "D";
    private zzfyv<zzcx> zzaz = zzaE();
    private String zzaB = "";
    private int zzaC = 2;
    private String zzaE = "";

    static {
        zzdc zzdcVar = new zzdc();
        zzaH = zzdcVar;
        zzfym.zzay(zzdc.class, zzdcVar);
    }

    private zzdc() {
    }

    static /* synthetic */ void zzA(zzdc zzdcVar, String str) {
        str.getClass();
        zzdcVar.zzb |= 4194304;
        zzdcVar.zzC = str;
    }

    static /* synthetic */ void zzB(zzdc zzdcVar, String str) {
        str.getClass();
        zzdcVar.zzb |= 16777216;
        zzdcVar.zzE = str;
    }

    static /* synthetic */ void zzC(zzdc zzdcVar, long j) {
        zzdcVar.zzb |= 33554432;
        zzdcVar.zzF = j;
    }

    static /* synthetic */ void zzD(zzdc zzdcVar, long j) {
        zzdcVar.zzb |= 67108864;
        zzdcVar.zzG = j;
    }

    static /* synthetic */ void zzE(zzdc zzdcVar, long j) {
        zzdcVar.zzb |= 134217728;
        zzdcVar.zzH = j;
    }

    static /* synthetic */ void zzF(zzdc zzdcVar, String str) {
        str.getClass();
        zzdcVar.zzb |= 268435456;
        zzdcVar.zzI = str;
    }

    static /* synthetic */ void zzG(zzdc zzdcVar, long j) {
        zzdcVar.zzb |= 536870912;
        zzdcVar.zzJ = j;
    }

    static /* synthetic */ void zzH(zzdc zzdcVar, long j) {
        zzdcVar.zzb |= 1073741824;
        zzdcVar.zzK = j;
    }

    static /* synthetic */ void zzI(zzdc zzdcVar, long j) {
        zzdcVar.zzb |= Integer.MIN_VALUE;
        zzdcVar.zzL = j;
    }

    static /* synthetic */ void zzJ(zzdc zzdcVar, long j) {
        zzdcVar.zze |= 2;
        zzdcVar.zzN = j;
    }

    static /* synthetic */ void zzK(zzdc zzdcVar, long j) {
        zzdcVar.zze |= 4;
        zzdcVar.zzO = j;
    }

    static /* synthetic */ void zzL(zzdc zzdcVar, long j) {
        zzdcVar.zze |= 8;
        zzdcVar.zzP = j;
    }

    static /* synthetic */ void zzM(zzdc zzdcVar, long j) {
        zzdcVar.zze |= 16;
        zzdcVar.zzQ = j;
    }

    static /* synthetic */ void zzN(zzdc zzdcVar, long j) {
        zzdcVar.zze |= 32;
        zzdcVar.zzR = j;
    }

    static /* synthetic */ void zzO(zzdc zzdcVar, long j) {
        zzdcVar.zze |= 64;
        zzdcVar.zzS = j;
    }

    static /* synthetic */ void zzP(zzdc zzdcVar, String str) {
        str.getClass();
        zzdcVar.zze |= 128;
        zzdcVar.zzT = str;
    }

    static /* synthetic */ void zzQ(zzdc zzdcVar, String str) {
        str.getClass();
        zzdcVar.zze |= 256;
        zzdcVar.zzU = str;
    }

    static /* synthetic */ void zzR(zzdc zzdcVar, zzdm zzdmVar) {
        zzdcVar.zzW = zzdmVar.zza();
        zzdcVar.zze |= 1024;
    }

    static /* synthetic */ void zzS(zzdc zzdcVar, zzdm zzdmVar) {
        zzdcVar.zzX = zzdmVar.zza();
        zzdcVar.zze |= 2048;
    }

    static /* synthetic */ void zzT(zzdc zzdcVar, long j) {
        zzdcVar.zze |= 4096;
        zzdcVar.zzY = j;
    }

    static /* synthetic */ void zzU(zzdc zzdcVar, long j) {
        zzdcVar.zze |= 8192;
        zzdcVar.zzZ = j;
    }

    static /* synthetic */ void zzV(zzdc zzdcVar, long j) {
        zzdcVar.zze |= 16384;
        zzdcVar.zzaa = j;
    }

    static /* synthetic */ void zzW(zzdc zzdcVar, zzdm zzdmVar) {
        zzdcVar.zzad = zzdmVar.zza();
        zzdcVar.zze |= 131072;
    }

    static /* synthetic */ void zzX(zzdc zzdcVar, zzcz zzczVar) {
        zzczVar.getClass();
        zzdcVar.zzae = zzczVar;
        zzdcVar.zze |= 262144;
    }

    static /* synthetic */ void zzY(zzdc zzdcVar, zzcz zzczVar) {
        zzczVar.getClass();
        zzfyv<zzcz> zzfyvVar = zzdcVar.zzaf;
        if (!zzfyvVar.zza()) {
            zzdcVar.zzaf = zzfym.zzaF(zzfyvVar);
        }
        zzdcVar.zzaf.add(zzczVar);
    }

    static /* synthetic */ void zzaa(zzdc zzdcVar, zzdb zzdbVar) {
        zzdbVar.getClass();
        zzdcVar.zzag = zzdbVar;
        zzdcVar.zze |= 524288;
    }

    static /* synthetic */ void zzab(zzdc zzdcVar, long j) {
        zzdcVar.zze |= 2097152;
        zzdcVar.zzai = j;
    }

    static /* synthetic */ void zzac(zzdc zzdcVar, long j) {
        zzdcVar.zze |= 4194304;
        zzdcVar.zzaj = j;
    }

    static /* synthetic */ void zzad(zzdc zzdcVar, long j) {
        zzdcVar.zze |= 8388608;
        zzdcVar.zzak = j;
    }

    static /* synthetic */ void zzae(zzdc zzdcVar, long j) {
        zzdcVar.zze |= 67108864;
        zzdcVar.zzan = j;
    }

    static /* synthetic */ void zzaf(zzdc zzdcVar, long j) {
        zzdcVar.zze |= 134217728;
        zzdcVar.zzao = j;
    }

    static /* synthetic */ void zzag(zzdc zzdcVar, String str) {
        str.getClass();
        zzdcVar.zze |= 268435456;
        zzdcVar.zzap = str;
    }

    static /* synthetic */ void zzah(zzdc zzdcVar, zzdm zzdmVar) {
        zzdcVar.zzaw = zzdmVar.zza();
        zzdcVar.zzf |= 8;
    }

    static /* synthetic */ void zzai(zzdc zzdcVar, zzdm zzdmVar) {
        zzdcVar.zzax = zzdmVar.zza();
        zzdcVar.zzf |= 16;
    }

    static /* synthetic */ void zzaj(zzdc zzdcVar, String str) {
        str.getClass();
        zzdcVar.zzf |= 128;
        zzdcVar.zzaB = str;
    }

    static /* synthetic */ void zzak(zzdc zzdcVar, zzct zzctVar) {
        zzdcVar.zzaC = zzctVar.zza();
        zzdcVar.zzf |= 256;
    }

    static /* synthetic */ void zzal(zzdc zzdcVar, boolean z) {
        zzdcVar.zzf |= 512;
        zzdcVar.zzaD = z;
    }

    static /* synthetic */ void zzam(zzdc zzdcVar, long j) {
        zzdcVar.zzf |= 2048;
        zzdcVar.zzaF = j;
    }

    public static zzdc zzi(byte[] bArr, zzfxy zzfxyVar) throws zzfyy {
        return (zzdc) zzfym.zzaK(zzaH, bArr, zzfxyVar);
    }

    public static zzcn zzj() {
        return zzaH.zzas();
    }

    public static zzdc zzk() {
        return zzaH;
    }

    static /* synthetic */ void zzm(zzdc zzdcVar, String str) {
        str.getClass();
        zzdcVar.zzb |= 1;
        zzdcVar.zzg = str;
    }

    static /* synthetic */ void zzn(zzdc zzdcVar, String str) {
        str.getClass();
        zzdcVar.zzb |= 2;
        zzdcVar.zzh = str;
    }

    static /* synthetic */ void zzo(zzdc zzdcVar, long j) {
        zzdcVar.zzb |= 4;
        zzdcVar.zzi = j;
    }

    static /* synthetic */ void zzp(zzdc zzdcVar, long j) {
        zzdcVar.zzb |= 16;
        zzdcVar.zzk = j;
    }

    static /* synthetic */ void zzq(zzdc zzdcVar, long j) {
        zzdcVar.zzb |= 32;
        zzdcVar.zzl = j;
    }

    static /* synthetic */ void zzr(zzdc zzdcVar, long j) {
        zzdcVar.zzb |= 1024;
        zzdcVar.zzq = j;
    }

    static /* synthetic */ void zzs(zzdc zzdcVar, long j) {
        zzdcVar.zzb |= 2048;
        zzdcVar.zzr = j;
    }

    static /* synthetic */ void zzt(zzdc zzdcVar, long j) {
        zzdcVar.zzb |= 8192;
        zzdcVar.zzt = j;
    }

    static /* synthetic */ void zzu(zzdc zzdcVar, long j) {
        zzdcVar.zzb |= 16384;
        zzdcVar.zzu = j;
    }

    static /* synthetic */ void zzv(zzdc zzdcVar, long j) {
        zzdcVar.zzb |= 32768;
        zzdcVar.zzv = j;
    }

    static /* synthetic */ void zzw(zzdc zzdcVar, long j) {
        zzdcVar.zzb |= 65536;
        zzdcVar.zzw = j;
    }

    static /* synthetic */ void zzx(zzdc zzdcVar, long j) {
        zzdcVar.zzb |= 524288;
        zzdcVar.zzz = j;
    }

    static /* synthetic */ void zzy(zzdc zzdcVar, long j) {
        zzdcVar.zzb |= 1048576;
        zzdcVar.zzA = j;
    }

    static /* synthetic */ void zzz(zzdc zzdcVar, long j) {
        zzdcVar.zzb |= 2097152;
        zzdcVar.zzB = j;
    }

    public final boolean zza() {
        return (this.zzb & 4194304) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzaH, "\u0001O\u0000\u0003\u0001ÉO\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007\tဂ\b\nဂ\t\u000bဂ\n\fဂ\u000b\rဈ\f\u000eဂ\r\u000fဂ\u000e\u0010ဂ\u000f\u0011ဂ\u0010\u0012ဂ\u0011\u0013ဂ\u0012\u0014ဂ\u0013\u0015ဂF\u0016ဂ\u0014\u0017ဂ\u0015\u0018ဈG\u0019ဂK\u001aဌH\u001bဈ\u0016\u001cဇI\u001dဈ\u0018\u001eဈJ\u001fဂ\u0019 ဂ\u001a!ဂ\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဂ\u001f&ဉ 'ဂ!(ဂ\")ဂ#*ဂ$+\u001b,ဂ%-ဂ&.ဈ'/ဈ(0ဌ*1ဌ+2ဉ23ဂ,4ဂ-5ဂ.6ဂ/7ဂ08ဌ19ဉ3:ဂ4;ဂ5<ဂ6=ဂ7>ဂ:?ဂ;@ဂ=Aဌ>Bဌ?Cဈ<Dဌ@EဉAFဂBGဂ8Hဂ9IဌCJဂ)Kဈ\u0017LဌDMဈEN\u001bÉဉL", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzaA", "zzA", "zzB", "zzaB", "zzaF", "zzaC", zzct.zzc(), "zzC", "zzaD", "zzE", "zzaE", "zzF", "zzG", "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzaf", zzcz.class, "zzR", "zzS", "zzT", "zzU", "zzW", zzdm.zzc(), "zzX", zzdm.zzc(), "zzae", "zzY", "zzZ", "zzaa", "zzab", "zzac", "zzad", zzdm.zzc(), "zzag", "zzah", "zzai", "zzaj", "zzak", "zzan", "zzao", "zzaq", "zzar", zzdj.zzc(), "zzas", zzdp.zzb(), "zzap", "zzat", zzcq.zzb(), "zzau", "zzav", "zzal", "zzam", "zzaw", zzdm.zzc(), "zzV", "zzD", "zzax", zzdm.zzc(), "zzay", "zzaz", zzcx.class, "zzaG"});
        }
        if (i2 == 3) {
            return new zzdc();
        }
        zzcm zzcmVar = null;
        if (i2 == 4) {
            return new zzcn(zzcmVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzaH;
    }

    public final String zzc() {
        return this.zzC;
    }

    public final String zzd() {
        return this.zzaB;
    }

    public final zzct zze() {
        zzct zzctVarZzb = zzct.zzb(this.zzaC);
        return zzctVarZzb == null ? zzct.DEVICE_IDENTIFIER_GLOBAL_ID : zzctVarZzb;
    }

    public final boolean zzf() {
        return this.zzaD;
    }

    public final boolean zzg() {
        return (this.zzf & 4096) != 0;
    }

    public final zzdr zzh() {
        zzdr zzdrVar = this.zzaG;
        return zzdrVar == null ? zzdr.zzd() : zzdrVar;
    }
}
