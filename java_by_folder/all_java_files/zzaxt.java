package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzaxt extends zzfym<zzaxt, zzaxs> implements zzfzv {
    private static final zzfys<Integer, zzawg> zzj = new zzaxr();
    private static final zzaxt zzr;
    private int zzb;
    private long zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private zzfyr zzi = zzaB();
    private zzaxo zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private int zzo;
    private int zzp;
    private int zzq;

    static {
        zzaxt zzaxtVar = new zzaxt();
        zzr = zzaxtVar;
        zzfym.zzay(zzaxt.class, zzaxtVar);
    }

    private zzaxt() {
    }

    static /* synthetic */ void zzA(zzaxt zzaxtVar, zzawy zzawyVar) {
        zzaxtVar.zzp = zzawyVar.zza();
        zzaxtVar.zzb |= 512;
    }

    static /* synthetic */ void zzB(zzaxt zzaxtVar, zzaxx zzaxxVar) {
        zzaxtVar.zzq = zzaxxVar.zza();
        zzaxtVar.zzb |= 1024;
    }

    public static zzaxt zzn(byte[] bArr) throws zzfyy {
        return (zzaxt) zzfym.zzaJ(zzr, bArr);
    }

    public static zzaxs zzo() {
        return zzr.zzas();
    }

    static /* synthetic */ void zzq(zzaxt zzaxtVar, long j) {
        zzaxtVar.zzb |= 1;
        zzaxtVar.zze = j;
    }

    static /* synthetic */ void zzr(zzaxt zzaxtVar, zzawy zzawyVar) {
        zzaxtVar.zzf = zzawyVar.zza();
        zzaxtVar.zzb |= 2;
    }

    static /* synthetic */ void zzs(zzaxt zzaxtVar, long j) {
        zzaxtVar.zzb |= 4;
        zzaxtVar.zzg = j;
    }

    static /* synthetic */ void zzt(zzaxt zzaxtVar, long j) {
        zzaxtVar.zzb |= 8;
        zzaxtVar.zzh = j;
    }

    static /* synthetic */ void zzu(zzaxt zzaxtVar, Iterable iterable) {
        zzfyr zzfyrVar = zzaxtVar.zzi;
        if (!zzfyrVar.zza()) {
            zzaxtVar.zzi = zzfym.zzaC(zzfyrVar);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zzaxtVar.zzi.zzh(((zzawg) it.next()).zza());
        }
    }

    static /* synthetic */ void zzv(zzaxt zzaxtVar, zzaxo zzaxoVar) {
        zzaxoVar.getClass();
        zzaxtVar.zzk = zzaxoVar;
        zzaxtVar.zzb |= 16;
    }

    static /* synthetic */ void zzw(zzaxt zzaxtVar, zzawy zzawyVar) {
        zzaxtVar.zzl = zzawyVar.zza();
        zzaxtVar.zzb |= 32;
    }

    static /* synthetic */ void zzx(zzaxt zzaxtVar, zzawy zzawyVar) {
        zzaxtVar.zzm = zzawyVar.zza();
        zzaxtVar.zzb |= 64;
    }

    static /* synthetic */ void zzy(zzaxt zzaxtVar, zzawy zzawyVar) {
        zzaxtVar.zzn = zzawyVar.zza();
        zzaxtVar.zzb |= 128;
    }

    static /* synthetic */ void zzz(zzaxt zzaxtVar, int i) {
        zzaxtVar.zzb |= 256;
        zzaxtVar.zzo = i;
    }

    public final long zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzr, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဌ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005\u001e\u0006ဉ\u0004\u0007ဌ\u0005\bဌ\u0006\tဌ\u0007\nင\b\u000bဌ\t\fဌ\n", new Object[]{"zzb", "zze", "zzf", zzawy.zzc(), "zzg", "zzh", "zzi", zzawg.zzc(), "zzk", "zzl", zzawy.zzc(), "zzm", zzawy.zzc(), "zzn", zzawy.zzc(), "zzo", "zzp", zzawy.zzc(), "zzq", zzaxx.zzc()});
        }
        if (i2 == 3) {
            return new zzaxt();
        }
        zzavn zzavnVar = null;
        if (i2 == 4) {
            return new zzaxs(zzavnVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzr;
    }

    public final zzawy zzc() {
        zzawy zzawyVarZzb = zzawy.zzb(this.zzf);
        return zzawyVarZzb == null ? zzawy.ENUM_FALSE : zzawyVarZzb;
    }

    public final long zzd() {
        return this.zzg;
    }

    public final long zze() {
        return this.zzh;
    }

    public final List<zzawg> zzf() {
        return new zzfyt(this.zzi, zzj);
    }

    public final zzaxo zzg() {
        zzaxo zzaxoVar = this.zzk;
        return zzaxoVar == null ? zzaxo.zzg() : zzaxoVar;
    }

    public final zzawy zzh() {
        zzawy zzawyVarZzb = zzawy.zzb(this.zzl);
        return zzawyVarZzb == null ? zzawy.ENUM_FALSE : zzawyVarZzb;
    }

    public final zzawy zzi() {
        zzawy zzawyVarZzb = zzawy.zzb(this.zzm);
        return zzawyVarZzb == null ? zzawy.ENUM_FALSE : zzawyVarZzb;
    }

    public final zzawy zzj() {
        zzawy zzawyVarZzb = zzawy.zzb(this.zzn);
        return zzawyVarZzb == null ? zzawy.ENUM_FALSE : zzawyVarZzb;
    }

    public final int zzk() {
        return this.zzo;
    }

    public final zzawy zzl() {
        zzawy zzawyVarZzb = zzawy.zzb(this.zzp);
        return zzawyVarZzb == null ? zzawy.ENUM_FALSE : zzawyVarZzb;
    }

    public final zzaxx zzm() {
        zzaxx zzaxxVarZzb = zzaxx.zzb(this.zzq);
        return zzaxxVarZzb == null ? zzaxx.UNSPECIFIED : zzaxxVarZzb;
    }
}
