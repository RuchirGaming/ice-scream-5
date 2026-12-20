package com.google.android.gms.internal.ads;

import android.util.Pair;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzht extends zzlq {
    private final int zzc;
    private final zzaca zzd;

    public zzht(boolean z, zzaca zzacaVar, byte[] bArr) {
        this.zzd = zzacaVar;
        this.zzc = zzacaVar.zza();
    }

    private final int zzq(int i, boolean z) {
        if (z) {
            return this.zzd.zzb(i);
        }
        if (i >= this.zzc - 1) {
            return -1;
        }
        return i + 1;
    }

    private final int zzx(int i, boolean z) {
        if (z) {
            return this.zzd.zzc(i);
        }
        if (i <= 0) {
            return -1;
        }
        return i - 1;
    }

    @Override // com.google.android.gms.internal.ads.zzlq
    public final int zza(int i, int i2, boolean z) {
        int iZzk = zzk(i);
        int iZzo = zzo(iZzk);
        int iZza = zzm(iZzk).zza(i - iZzo, i2 == 2 ? 0 : i2, z);
        if (iZza != -1) {
            return iZzo + iZza;
        }
        int iZzq = zzq(iZzk, z);
        while (iZzq != -1 && zzm(iZzq).zzt()) {
            iZzq = zzq(iZzq, z);
        }
        if (iZzq != -1) {
            return zzo(iZzq) + zzm(iZzq).zzd(z);
        }
        if (i2 == 2) {
            return zzd(z);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzlq
    public final int zzb(int i, int i2, boolean z) {
        int iZzk = zzk(i);
        int iZzo = zzo(iZzk);
        int iZzb = zzm(iZzk).zzb(i - iZzo, 0, false);
        if (iZzb != -1) {
            return iZzo + iZzb;
        }
        int iZzx = zzx(iZzk, false);
        while (iZzx != -1 && zzm(iZzx).zzt()) {
            iZzx = zzx(iZzx, false);
        }
        if (iZzx != -1) {
            return zzo(iZzx) + zzm(iZzx).zzc(false);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzlq
    public final int zzc(boolean z) {
        int i = this.zzc;
        if (i == 0) {
            return -1;
        }
        int iZzd = z ? this.zzd.zzd() : i - 1;
        while (zzm(iZzd).zzt()) {
            iZzd = zzx(iZzd, z);
            if (iZzd == -1) {
                return -1;
            }
        }
        return zzo(iZzd) + zzm(iZzd).zzc(z);
    }

    @Override // com.google.android.gms.internal.ads.zzlq
    public final int zzd(boolean z) {
        if (this.zzc == 0) {
            return -1;
        }
        int iZze = z ? this.zzd.zze() : 0;
        while (zzm(iZze).zzt()) {
            iZze = zzq(iZze, z);
            if (iZze == -1) {
                return -1;
            }
        }
        return zzo(iZze) + zzm(iZze).zzd(z);
    }

    @Override // com.google.android.gms.internal.ads.zzlq
    public final zzlp zze(int i, zzlp zzlpVar, long j) {
        int iZzk = zzk(i);
        int iZzo = zzo(iZzk);
        int iZzn = zzn(iZzk);
        zzm(iZzk).zze(i - iZzo, zzlpVar, j);
        Object objZzp = zzp(iZzk);
        if (!zzlp.zza.equals(zzlpVar.zzb)) {
            objZzp = Pair.create(objZzp, zzlpVar.zzb);
        }
        zzlpVar.zzb = objZzp;
        zzlpVar.zzo += iZzn;
        zzlpVar.zzp += iZzn;
        return zzlpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzlq
    public final zzln zzf(Object obj, zzln zzlnVar) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int iZzl = zzl(obj2);
        int iZzo = zzo(iZzl);
        zzm(iZzl).zzf(obj3, zzlnVar);
        zzlnVar.zzc += iZzo;
        zzlnVar.zzb = obj;
        return zzlnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzlq
    public final zzln zzg(int i, zzln zzlnVar, boolean z) {
        int iZzj = zzj(i);
        int iZzo = zzo(iZzj);
        zzm(iZzj).zzg(i - zzn(iZzj), zzlnVar, z);
        zzlnVar.zzc += iZzo;
        if (z) {
            Object objZzp = zzp(iZzj);
            Object obj = zzlnVar.zzb;
            if (obj == null) {
                throw null;
            }
            zzlnVar.zzb = Pair.create(objZzp, obj);
        }
        return zzlnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzlq
    public final int zzh(Object obj) {
        int iZzh;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int iZzl = zzl(obj2);
        if (iZzl == -1 || (iZzh = zzm(iZzl).zzh(obj3)) == -1) {
            return -1;
        }
        return zzn(iZzl) + iZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzlq
    public final Object zzi(int i) {
        int iZzj = zzj(i);
        return Pair.create(zzp(iZzj), zzm(iZzj).zzi(i - zzn(iZzj)));
    }

    protected abstract int zzj(int i);

    protected abstract int zzk(int i);

    protected abstract int zzl(Object obj);

    protected abstract zzlq zzm(int i);

    protected abstract int zzn(int i);

    protected abstract int zzo(int i);

    protected abstract Object zzp(int i);
}
