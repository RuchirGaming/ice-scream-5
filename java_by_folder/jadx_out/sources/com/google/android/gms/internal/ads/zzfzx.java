package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfzx<T> implements zzgak<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzgbi.zzt();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzfzu zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzfzi zzn;
    private final zzgay<?, ?> zzo;
    private final zzfxz<?> zzp;
    private final zzfzz zzq;
    private final zzfzp zzr;

    /* JADX WARN: Multi-variable type inference failed */
    private zzfzx(int[] iArr, int[] iArr2, Object[] objArr, int i, int i2, zzfzu zzfzuVar, boolean z, boolean z2, int[] iArr3, int i3, int i4, zzfzz zzfzzVar, zzfzi zzfziVar, zzgay<?, ?> zzgayVar, zzfxz<?> zzfxzVar, zzfzp zzfzpVar) {
        this.zzc = iArr;
        this.zzd = iArr2;
        this.zze = objArr;
        this.zzf = i;
        this.zzi = i2 instanceof zzfym;
        this.zzj = zzfzuVar;
        boolean z3 = false;
        if (zzgayVar != 0 && zzgayVar.zza((zzfzu) i2)) {
            z3 = true;
        }
        this.zzh = z3;
        this.zzk = z2;
        this.zzl = iArr3;
        this.zzm = i3;
        this.zzq = i4;
        this.zzn = zzfzzVar;
        this.zzo = zzfziVar;
        this.zzp = zzgayVar;
        this.zzg = i2;
        this.zzr = zzfxzVar;
    }

    private final <UT, UB> UB zzA(Object obj, int i, UB ub, zzgay<UT, UB> zzgayVar) {
        int i2 = this.zzc[i];
        Object objZzn = zzgbi.zzn(obj, zzD(i) & 1048575);
        if (objZzn == null || zzy(i) == null) {
            return ub;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zzB(Object obj, int i, zzgak zzgakVar) {
        return zzgakVar.zzk(zzgbi.zzn(obj, i & 1048575));
    }

    private final void zzC(Object obj, int i, zzgaf zzgafVar) throws IOException {
        if (zzG(i)) {
            zzgbi.zzo(obj, i & 1048575, zzgafVar.zzn());
        } else if (this.zzi) {
            zzgbi.zzo(obj, i & 1048575, zzgafVar.zzm());
        } else {
            zzgbi.zzo(obj, i & 1048575, zzgafVar.zzq());
        }
    }

    private final int zzD(int i) {
        return this.zzc[i + 1];
    }

    private final int zzE(int i) {
        return this.zzc[i + 2];
    }

    private static int zzF(int i) {
        return (i >>> 20) & 255;
    }

    private static boolean zzG(int i) {
        return (i & 536870912) != 0;
    }

    private static <T> double zzH(T t, long j) {
        return ((Double) zzgbi.zzn(t, j)).doubleValue();
    }

    private static <T> float zzI(T t, long j) {
        return ((Float) zzgbi.zzn(t, j)).floatValue();
    }

    private static <T> int zzJ(T t, long j) {
        return ((Integer) zzgbi.zzn(t, j)).intValue();
    }

    private static <T> long zzK(T t, long j) {
        return ((Long) zzgbi.zzn(t, j)).longValue();
    }

    private static <T> boolean zzL(T t, long j) {
        return ((Boolean) zzgbi.zzn(t, j)).booleanValue();
    }

    private final boolean zzM(T t, T t2, int i) {
        return zzO(t, i) == zzO(t2, i);
    }

    private final boolean zzN(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzO(t, i);
        }
        return (i3 & i4) != 0;
    }

    private final boolean zzO(T t, int i) {
        int iZzE = zzE(i);
        long j = iZzE & 1048575;
        if (j != 1048575) {
            return (zzgbi.zzd(t, j) & (1 << (iZzE >>> 20))) != 0;
        }
        int iZzD = zzD(i);
        long j2 = iZzD & 1048575;
        switch (zzF(iZzD)) {
            case 0:
                return zzgbi.zzl(t, j2) != 0.0d;
            case 1:
                return zzgbi.zzj(t, j2) != 0.0f;
            case 2:
                return zzgbi.zzf(t, j2) != 0;
            case 3:
                return zzgbi.zzf(t, j2) != 0;
            case 4:
                return zzgbi.zzd(t, j2) != 0;
            case 5:
                return zzgbi.zzf(t, j2) != 0;
            case 6:
                return zzgbi.zzd(t, j2) != 0;
            case 7:
                return zzgbi.zzh(t, j2);
            case 8:
                Object objZzn = zzgbi.zzn(t, j2);
                if (objZzn instanceof String) {
                    return !((String) objZzn).isEmpty();
                }
                if (objZzn instanceof zzfxj) {
                    return !zzfxj.zzb.equals(objZzn);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzgbi.zzn(t, j2) != null;
            case 10:
                return !zzfxj.zzb.equals(zzgbi.zzn(t, j2));
            case 11:
                return zzgbi.zzd(t, j2) != 0;
            case 12:
                return zzgbi.zzd(t, j2) != 0;
            case 13:
                return zzgbi.zzd(t, j2) != 0;
            case 14:
                return zzgbi.zzf(t, j2) != 0;
            case 15:
                return zzgbi.zzd(t, j2) != 0;
            case 16:
                return zzgbi.zzf(t, j2) != 0;
            case 17:
                return zzgbi.zzn(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final void zzP(T t, int i) {
        int iZzE = zzE(i);
        long j = 1048575 & iZzE;
        if (j == 1048575) {
            return;
        }
        zzgbi.zze(t, j, (1 << (iZzE >>> 20)) | zzgbi.zzd(t, j));
    }

    private final boolean zzQ(T t, int i, int i2) {
        return zzgbi.zzd(t, (long) (zzE(i2) & 1048575)) == i;
    }

    private final void zzR(T t, int i, int i2) {
        zzgbi.zze(t, zzE(i2) & 1048575, i);
    }

    private final int zzS(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzU(i, 0);
    }

    private final int zzT(int i, int i2) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzU(i, i2);
    }

    private final int zzU(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private final void zzV(T t, zzfxu zzfxuVar) throws IOException {
        int i;
        if (this.zzh) {
            this.zzp.zzb(t);
            throw null;
        }
        int length = this.zzc.length;
        Unsafe unsafe = zzb;
        int i2 = 1048575;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i3 < length) {
            int iZzD = zzD(i3);
            int i6 = this.zzc[i3];
            int iZzF = zzF(iZzD);
            if (iZzF <= 17) {
                int i7 = this.zzc[i3 + 2];
                int i8 = i7 & i2;
                if (i8 != i5) {
                    i4 = unsafe.getInt(t, i8);
                    i5 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            long j = iZzD & i2;
            switch (iZzF) {
                case 0:
                    if ((i4 & i) != 0) {
                        zzfxuVar.zzf(i6, zzgbi.zzl(t, j));
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 1:
                    if ((i4 & i) != 0) {
                        zzfxuVar.zze(i6, zzgbi.zzj(t, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 2:
                    if ((i4 & i) != 0) {
                        zzfxuVar.zzc(i6, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 3:
                    if ((i4 & i) != 0) {
                        zzfxuVar.zzh(i6, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 4:
                    if ((i4 & i) != 0) {
                        zzfxuVar.zzi(i6, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 5:
                    if ((i4 & i) != 0) {
                        zzfxuVar.zzj(i6, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 6:
                    if ((i4 & i) != 0) {
                        zzfxuVar.zzk(i6, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 7:
                    if ((i4 & i) != 0) {
                        zzfxuVar.zzl(i6, zzgbi.zzh(t, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 8:
                    if ((i4 & i) != 0) {
                        zzX(i6, unsafe.getObject(t, j), zzfxuVar);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 9:
                    if ((i4 & i) != 0) {
                        zzfxuVar.zzr(i6, unsafe.getObject(t, j), zzw(i3));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 10:
                    if ((i4 & i) != 0) {
                        zzfxuVar.zzn(i6, (zzfxj) unsafe.getObject(t, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 11:
                    if ((i4 & i) != 0) {
                        zzfxuVar.zzo(i6, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 12:
                    if ((i4 & i) != 0) {
                        zzfxuVar.zzg(i6, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 13:
                    if ((i4 & i) != 0) {
                        zzfxuVar.zzb(i6, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 14:
                    if ((i4 & i) != 0) {
                        zzfxuVar.zzd(i6, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 15:
                    if ((i4 & i) != 0) {
                        zzfxuVar.zzp(i6, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 16:
                    if ((i4 & i) != 0) {
                        zzfxuVar.zzq(i6, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 17:
                    if ((i4 & i) != 0) {
                        zzfxuVar.zzs(i6, unsafe.getObject(t, j), zzw(i3));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 18:
                    zzgam.zzJ(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 19:
                    zzgam.zzK(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 20:
                    zzgam.zzL(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 21:
                    zzgam.zzM(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 22:
                    zzgam.zzQ(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 23:
                    zzgam.zzO(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 24:
                    zzgam.zzT(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 25:
                    zzgam.zzW(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 26:
                    zzgam.zzX(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar);
                    break;
                case 27:
                    zzgam.zzZ(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, zzw(i3));
                    break;
                case 28:
                    zzgam.zzY(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar);
                    break;
                case 29:
                    zzgam.zzR(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, false);
                    break;
                case 30:
                    zzgam.zzV(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, false);
                    break;
                case 31:
                    zzgam.zzU(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, false);
                    break;
                case 32:
                    zzgam.zzP(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, false);
                    break;
                case 33:
                    zzgam.zzS(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, false);
                    break;
                case 34:
                    zzgam.zzN(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, false);
                    break;
                case 35:
                    zzgam.zzJ(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, true);
                    break;
                case 36:
                    zzgam.zzK(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, true);
                    break;
                case 37:
                    zzgam.zzL(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, true);
                    break;
                case 38:
                    zzgam.zzM(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, true);
                    break;
                case 39:
                    zzgam.zzQ(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, true);
                    break;
                case 40:
                    zzgam.zzO(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, true);
                    break;
                case 41:
                    zzgam.zzT(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, true);
                    break;
                case 42:
                    zzgam.zzW(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, true);
                    break;
                case 43:
                    zzgam.zzR(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, true);
                    break;
                case 44:
                    zzgam.zzV(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, true);
                    break;
                case 45:
                    zzgam.zzU(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, true);
                    break;
                case 46:
                    zzgam.zzP(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, true);
                    break;
                case 47:
                    zzgam.zzS(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, true);
                    break;
                case 48:
                    zzgam.zzN(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, true);
                    break;
                case 49:
                    zzgam.zzaa(this.zzc[i3], (List) unsafe.getObject(t, j), zzfxuVar, zzw(i3));
                    break;
                case 50:
                    zzW(zzfxuVar, i6, unsafe.getObject(t, j), i3);
                    break;
                case 51:
                    if (zzQ(t, i6, i3)) {
                        zzfxuVar.zzf(i6, zzH(t, j));
                    }
                    break;
                case 52:
                    if (zzQ(t, i6, i3)) {
                        zzfxuVar.zze(i6, zzI(t, j));
                    }
                    break;
                case 53:
                    if (zzQ(t, i6, i3)) {
                        zzfxuVar.zzc(i6, zzK(t, j));
                    }
                    break;
                case 54:
                    if (zzQ(t, i6, i3)) {
                        zzfxuVar.zzh(i6, zzK(t, j));
                    }
                    break;
                case 55:
                    if (zzQ(t, i6, i3)) {
                        zzfxuVar.zzi(i6, zzJ(t, j));
                    }
                    break;
                case 56:
                    if (zzQ(t, i6, i3)) {
                        zzfxuVar.zzj(i6, zzK(t, j));
                    }
                    break;
                case 57:
                    if (zzQ(t, i6, i3)) {
                        zzfxuVar.zzk(i6, zzJ(t, j));
                    }
                    break;
                case 58:
                    if (zzQ(t, i6, i3)) {
                        zzfxuVar.zzl(i6, zzL(t, j));
                    }
                    break;
                case 59:
                    if (zzQ(t, i6, i3)) {
                        zzX(i6, unsafe.getObject(t, j), zzfxuVar);
                    }
                    break;
                case 60:
                    if (zzQ(t, i6, i3)) {
                        zzfxuVar.zzr(i6, unsafe.getObject(t, j), zzw(i3));
                    }
                    break;
                case 61:
                    if (zzQ(t, i6, i3)) {
                        zzfxuVar.zzn(i6, (zzfxj) unsafe.getObject(t, j));
                    }
                    break;
                case 62:
                    if (zzQ(t, i6, i3)) {
                        zzfxuVar.zzo(i6, zzJ(t, j));
                    }
                    break;
                case 63:
                    if (zzQ(t, i6, i3)) {
                        zzfxuVar.zzg(i6, zzJ(t, j));
                    }
                    break;
                case 64:
                    if (zzQ(t, i6, i3)) {
                        zzfxuVar.zzb(i6, zzJ(t, j));
                    }
                    break;
                case 65:
                    if (zzQ(t, i6, i3)) {
                        zzfxuVar.zzd(i6, zzK(t, j));
                    }
                    break;
                case 66:
                    if (zzQ(t, i6, i3)) {
                        zzfxuVar.zzp(i6, zzJ(t, j));
                    }
                    break;
                case 67:
                    if (zzQ(t, i6, i3)) {
                        zzfxuVar.zzq(i6, zzK(t, j));
                    }
                    break;
                case 68:
                    if (zzQ(t, i6, i3)) {
                        zzfxuVar.zzs(i6, unsafe.getObject(t, j), zzw(i3));
                    }
                    break;
            }
            i3 += 3;
            i2 = 1048575;
        }
        zzgay<?, ?> zzgayVar = this.zzo;
        zzgayVar.zzr(zzgayVar.zzj(t), zzfxuVar);
    }

    private final <K, V> void zzW(zzfxu zzfxuVar, int i, Object obj, int i2) throws IOException {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private static final void zzX(int i, Object obj, zzfxu zzfxuVar) throws IOException {
        if (obj instanceof String) {
            zzfxuVar.zzm(i, (String) obj);
        } else {
            zzfxuVar.zzn(i, (zzfxj) obj);
        }
    }

    static zzgaz zzg(Object obj) {
        zzfym zzfymVar = (zzfym) obj;
        zzgaz zzgazVar = zzfymVar.zzc;
        if (zzgazVar != zzgaz.zza()) {
            return zzgazVar;
        }
        zzgaz zzgazVarZzb = zzgaz.zzb();
        zzfymVar.zzc = zzgazVarZzb;
        return zzgazVarZzb;
    }

    static <T> zzfzx<T> zzl(Class<T> cls, zzfzr zzfzrVar, zzfzz zzfzzVar, zzfzi zzfziVar, zzgay<?, ?> zzgayVar, zzfxz<?> zzfxzVar, zzfzp zzfzpVar) {
        if (zzfzrVar instanceof zzgae) {
            return zzm((zzgae) zzfzrVar, zzfzzVar, zzfziVar, zzgayVar, zzfxzVar, zzfzpVar);
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x025d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0260  */
    /* JADX WARN: Code duplicated, block: B:127:0x0278  */
    /* JADX WARN: Code duplicated, block: B:128:0x027b  */
    /* JADX WARN: Code duplicated, block: B:162:0x032b  */
    /* JADX WARN: Code duplicated, block: B:177:0x0378  */
    /* JADX WARN: Code duplicated, block: B:180:0x0385  */
    static <T> zzfzx<T> zzm(zzgae zzgaeVar, zzfzz zzfzzVar, zzfzi zzfziVar, zzgay<?, ?> zzgayVar, zzfxz<?> zzfxzVar, zzfzp zzfzpVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int[] iArr;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        char cCharAt;
        int i7;
        char cCharAt2;
        int i8;
        char cCharAt3;
        int i9;
        char cCharAt4;
        int i10;
        char cCharAt5;
        int i11;
        char cCharAt6;
        int i12;
        char cCharAt7;
        int i13;
        char cCharAt8;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iObjectFieldOffset;
        int i19;
        int iObjectFieldOffset2;
        int i20;
        Field fieldZzo;
        char cCharAt9;
        int i21;
        int i22;
        int i23;
        int i24;
        Object obj;
        Field fieldZzo2;
        int i25;
        Object obj2;
        Field fieldZzo3;
        int i26;
        char cCharAt10;
        int i27;
        char cCharAt11;
        int i28;
        char cCharAt12;
        int i29;
        char cCharAt13;
        boolean z = zzgaeVar.zzc() == 2;
        String strZzd = zzgaeVar.zzd();
        int length = strZzd.length();
        char c = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i30 = 1;
            while (true) {
                i = i30 + 1;
                if (strZzd.charAt(i30) < 55296) {
                    break;
                }
                i30 = i;
            }
        } else {
            i = 1;
        }
        int i31 = i + 1;
        int iCharAt4 = strZzd.charAt(i);
        if (iCharAt4 >= 55296) {
            int i32 = iCharAt4 & 8191;
            int i33 = 13;
            while (true) {
                i29 = i31 + 1;
                cCharAt13 = strZzd.charAt(i31);
                if (cCharAt13 < 55296) {
                    break;
                }
                i32 |= (cCharAt13 & 8191) << i33;
                i33 += 13;
                i31 = i29;
            }
            iCharAt4 = i32 | (cCharAt13 << i33);
            i31 = i29;
        }
        if (iCharAt4 == 0) {
            iArr = zza;
            i3 = 0;
            iCharAt = 0;
            i5 = 0;
            iCharAt2 = 0;
            i4 = 0;
            iCharAt3 = 0;
            i2 = 0;
        } else {
            int i34 = i31 + 1;
            int iCharAt5 = strZzd.charAt(i31);
            if (iCharAt5 >= 55296) {
                int i35 = iCharAt5 & 8191;
                int i36 = 13;
                while (true) {
                    i13 = i34 + 1;
                    cCharAt8 = strZzd.charAt(i34);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i35 |= (cCharAt8 & 8191) << i36;
                    i36 += 13;
                    i34 = i13;
                }
                iCharAt5 = i35 | (cCharAt8 << i36);
                i34 = i13;
            }
            int i37 = i34 + 1;
            int iCharAt6 = strZzd.charAt(i34);
            if (iCharAt6 >= 55296) {
                int i38 = iCharAt6 & 8191;
                int i39 = 13;
                while (true) {
                    i12 = i37 + 1;
                    cCharAt7 = strZzd.charAt(i37);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt7 & 8191) << i39;
                    i39 += 13;
                    i37 = i12;
                }
                iCharAt6 = i38 | (cCharAt7 << i39);
                i37 = i12;
            }
            int i40 = i37 + 1;
            iCharAt = strZzd.charAt(i37);
            if (iCharAt >= 55296) {
                int i41 = iCharAt & 8191;
                int i42 = 13;
                while (true) {
                    i11 = i40 + 1;
                    cCharAt6 = strZzd.charAt(i40);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt6 & 8191) << i42;
                    i42 += 13;
                    i40 = i11;
                }
                iCharAt = i41 | (cCharAt6 << i42);
                i40 = i11;
            }
            int i43 = i40 + 1;
            int iCharAt7 = strZzd.charAt(i40);
            if (iCharAt7 >= 55296) {
                int i44 = iCharAt7 & 8191;
                int i45 = 13;
                while (true) {
                    i10 = i43 + 1;
                    cCharAt5 = strZzd.charAt(i43);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt5 & 8191) << i45;
                    i45 += 13;
                    i43 = i10;
                }
                iCharAt7 = i44 | (cCharAt5 << i45);
                i43 = i10;
            }
            int i46 = i43 + 1;
            iCharAt2 = strZzd.charAt(i43);
            if (iCharAt2 >= 55296) {
                int i47 = iCharAt2 & 8191;
                int i48 = 13;
                while (true) {
                    i9 = i46 + 1;
                    cCharAt4 = strZzd.charAt(i46);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt4 & 8191) << i48;
                    i48 += 13;
                    i46 = i9;
                }
                iCharAt2 = i47 | (cCharAt4 << i48);
                i46 = i9;
            }
            int i49 = i46 + 1;
            int iCharAt8 = strZzd.charAt(i46);
            if (iCharAt8 >= 55296) {
                int i50 = iCharAt8 & 8191;
                int i51 = 13;
                while (true) {
                    i8 = i49 + 1;
                    cCharAt3 = strZzd.charAt(i49);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt3 & 8191) << i51;
                    i51 += 13;
                    i49 = i8;
                }
                iCharAt8 = i50 | (cCharAt3 << i51);
                i49 = i8;
            }
            int i52 = i49 + 1;
            int iCharAt9 = strZzd.charAt(i49);
            if (iCharAt9 >= 55296) {
                int i53 = iCharAt9 & 8191;
                int i54 = 13;
                while (true) {
                    i7 = i52 + 1;
                    cCharAt2 = strZzd.charAt(i52);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt2 & 8191) << i54;
                    i54 += 13;
                    i52 = i7;
                }
                iCharAt9 = i53 | (cCharAt2 << i54);
                i52 = i7;
            }
            int i55 = i52 + 1;
            iCharAt3 = strZzd.charAt(i52);
            if (iCharAt3 >= 55296) {
                int i56 = iCharAt3 & 8191;
                int i57 = 13;
                while (true) {
                    i6 = i55 + 1;
                    cCharAt = strZzd.charAt(i55);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i56 |= (cCharAt & 8191) << i57;
                    i57 += 13;
                    i55 = i6;
                }
                iCharAt3 = i56 | (cCharAt << i57);
                i55 = i6;
            }
            iArr = new int[iCharAt3 + iCharAt8 + iCharAt9];
            i2 = iCharAt5 + iCharAt5 + iCharAt6;
            i3 = iCharAt5;
            i31 = i55;
            int i58 = iCharAt8;
            i4 = iCharAt7;
            i5 = i58;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzgaeVar.zze();
        Class<?> cls = zzgaeVar.zzb().getClass();
        int[] iArr2 = new int[iCharAt2 * 3];
        Object[] objArr = new Object[iCharAt2 + iCharAt2];
        int i59 = iCharAt3 + i5;
        int i60 = iCharAt3;
        int i61 = i59;
        int i62 = 0;
        int i63 = 0;
        while (i31 < length) {
            int i64 = i31 + 1;
            int iCharAt10 = strZzd.charAt(i31);
            if (iCharAt10 >= c) {
                int i65 = iCharAt10 & 8191;
                int i66 = i64;
                int i67 = 13;
                while (true) {
                    i28 = i66 + 1;
                    cCharAt12 = strZzd.charAt(i66);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i65 |= (cCharAt12 & 8191) << i67;
                    i67 += 13;
                    i66 = i28;
                }
                iCharAt10 = i65 | (cCharAt12 << i67);
                i14 = i28;
            } else {
                i14 = i64;
            }
            int i68 = i14 + 1;
            int iCharAt11 = strZzd.charAt(i14);
            if (iCharAt11 >= c) {
                int i69 = iCharAt11 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i27 = i70 + 1;
                    cCharAt11 = strZzd.charAt(i70);
                    i15 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i69 |= (cCharAt11 & 8191) << i71;
                    i71 += 13;
                    i70 = i27;
                    length = i15;
                }
                iCharAt11 = i69 | (cCharAt11 << i71);
                i16 = i27;
            } else {
                i15 = length;
                i16 = i68;
            }
            int i72 = iCharAt11 & 255;
            int i73 = iCharAt3;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i63] = i62;
                i63++;
            }
            if (i72 >= 51) {
                int i74 = i16 + 1;
                int iCharAt12 = strZzd.charAt(i16);
                if (iCharAt12 >= 55296) {
                    int i75 = iCharAt12 & 8191;
                    int i76 = i74;
                    int i77 = 13;
                    while (true) {
                        i26 = i76 + 1;
                        cCharAt10 = strZzd.charAt(i76);
                        i17 = i4;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i75 |= (cCharAt10 & 8191) << i77;
                        i77 += 13;
                        i76 = i26;
                        i4 = i17;
                    }
                    iCharAt12 = i75 | (cCharAt10 << i77);
                    i22 = i26;
                } else {
                    i17 = i4;
                    i22 = i74;
                }
                int i78 = i72 - 51;
                i19 = i22;
                if (i78 == 9 || i78 == 17) {
                    int i79 = i62 / 3;
                    i23 = i2 + 1;
                    objArr[i79 + i79 + 1] = objArrZze[i2];
                } else {
                    if (i78 == 12 && !z) {
                        int i80 = i62 / 3;
                        i23 = i2 + 1;
                        objArr[i80 + i80 + 1] = objArrZze[i2];
                    }
                    i24 = iCharAt12 + iCharAt12;
                    obj = objArrZze[i24];
                    if (obj instanceof Field) {
                        fieldZzo2 = (Field) obj;
                    } else {
                        fieldZzo2 = zzo(cls, (String) obj);
                        objArrZze[i24] = fieldZzo2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzo2);
                    i25 = i24 + 1;
                    obj2 = objArrZze[i25];
                    if (obj2 instanceof Field) {
                        fieldZzo3 = (Field) obj2;
                    } else {
                        fieldZzo3 = zzo(cls, (String) obj2);
                        objArrZze[i25] = fieldZzo3;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzo3);
                    strZzd = strZzd;
                    cls = cls;
                    iObjectFieldOffset2 = iObjectFieldOffset4;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i20 = 0;
                }
                i2 = i23;
                i24 = iCharAt12 + iCharAt12;
                obj = objArrZze[i24];
                if (obj instanceof Field) {
                    fieldZzo2 = (Field) obj;
                } else {
                    fieldZzo2 = zzo(cls, (String) obj);
                    objArrZze[i24] = fieldZzo2;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldZzo2);
                i25 = i24 + 1;
                obj2 = objArrZze[i25];
                if (obj2 instanceof Field) {
                    fieldZzo3 = (Field) obj2;
                } else {
                    fieldZzo3 = zzo(cls, (String) obj2);
                    objArrZze[i25] = fieldZzo3;
                }
                int iObjectFieldOffset6 = (int) unsafe.objectFieldOffset(fieldZzo3);
                strZzd = strZzd;
                cls = cls;
                iObjectFieldOffset2 = iObjectFieldOffset6;
                iObjectFieldOffset = iObjectFieldOffset5;
                i20 = 0;
            } else {
                i17 = i4;
                int i81 = i2 + 1;
                Field fieldZzo4 = zzo(cls, (String) objArrZze[i2]);
                if (i72 == 9 || i72 == 17) {
                    int i82 = i62 / 3;
                    objArr[i82 + i82 + 1] = fieldZzo4.getType();
                } else {
                    if (i72 == 27 || i72 == 49) {
                        int i83 = i62 / 3;
                        i21 = i81 + 1;
                        objArr[i83 + i83 + 1] = objArrZze[i81];
                    } else if (i72 == 12 || i72 == 30 || i72 == 44) {
                        if (!z) {
                            int i84 = i62 / 3;
                            i21 = i81 + 1;
                            objArr[i84 + i84 + 1] = objArrZze[i81];
                        }
                    } else if (i72 == 50) {
                        int i85 = i60 + 1;
                        iArr[i60] = i62;
                        int i86 = i62 / 3;
                        int i87 = i86 + i86;
                        int i88 = i81 + 1;
                        objArr[i87] = objArrZze[i81];
                        if ((iCharAt11 & 2048) != 0) {
                            i81 = i88 + 1;
                            objArr[i87 + 1] = objArrZze[i88];
                            i60 = i85;
                        } else {
                            i60 = i85;
                            i18 = i88;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzo4);
                        if ((iCharAt11 & 4096) == 4096 || i72 > 17) {
                            i19 = i16;
                            iObjectFieldOffset2 = 1048575;
                            i20 = 0;
                        } else {
                            int i89 = i16 + 1;
                            int iCharAt13 = strZzd.charAt(i16);
                            if (iCharAt13 >= 55296) {
                                int i90 = iCharAt13 & 8191;
                                int i91 = 13;
                                while (true) {
                                    i19 = i89 + 1;
                                    cCharAt9 = strZzd.charAt(i89);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i90 |= (cCharAt9 & 8191) << i91;
                                    i91 += 13;
                                    i89 = i19;
                                }
                                iCharAt13 = i90 | (cCharAt9 << i91);
                            } else {
                                i19 = i89;
                            }
                            int i92 = i3 + i3 + (iCharAt13 / 32);
                            Object obj3 = objArrZze[i92];
                            if (obj3 instanceof Field) {
                                fieldZzo = (Field) obj3;
                            } else {
                                fieldZzo = zzo(cls, (String) obj3);
                                objArrZze[i92] = fieldZzo;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzo);
                            i20 = iCharAt13 % 32;
                        }
                        if (i72 >= 18 && i72 <= 49) {
                            iArr[i61] = iObjectFieldOffset;
                            i61++;
                        }
                        i2 = i18;
                    }
                    i18 = i21;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzo4);
                    if ((iCharAt11 & 4096) == 4096) {
                        i19 = i16;
                        iObjectFieldOffset2 = 1048575;
                        i20 = 0;
                    } else {
                        i19 = i16;
                        iObjectFieldOffset2 = 1048575;
                        i20 = 0;
                    }
                    if (i72 >= 18) {
                        iArr[i61] = iObjectFieldOffset;
                        i61++;
                    }
                    i2 = i18;
                }
                i18 = i81;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzo4);
                if ((iCharAt11 & 4096) == 4096) {
                    i19 = i16;
                    iObjectFieldOffset2 = 1048575;
                    i20 = 0;
                } else {
                    i19 = i16;
                    iObjectFieldOffset2 = 1048575;
                    i20 = 0;
                }
                if (i72 >= 18) {
                    iArr[i61] = iObjectFieldOffset;
                    i61++;
                }
                i2 = i18;
            }
            int i93 = i62 + 1;
            iArr2[i62] = iCharAt10;
            int i94 = i93 + 1;
            iArr2[i93] = ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | (i72 << 20) | iObjectFieldOffset;
            i62 = i94 + 1;
            iArr2[i94] = (i20 << 20) | iObjectFieldOffset2;
            cls = cls;
            iCharAt = iCharAt;
            iCharAt3 = i73;
            i31 = i19;
            length = i15;
            objArr = objArr;
            strZzd = strZzd;
            iArr2 = iArr2;
            i4 = i17;
            c = 55296;
        }
        return new zzfzx<>(iArr2, objArr, iCharAt, i4, zzgaeVar.zzb(), z, false, iArr, iCharAt3, i59, zzfzzVar, zzfziVar, zzgayVar, zzfxzVar, zzfzpVar, null);
    }

    private static Field zzo(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(name).length() + String.valueOf(string).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(string);
            throw new RuntimeException(sb.toString());
        }
    }

    private final void zzp(T t, T t2, int i) {
        long jZzD = zzD(i) & 1048575;
        if (zzO(t2, i)) {
            Object objZzn = zzgbi.zzn(t, jZzD);
            Object objZzn2 = zzgbi.zzn(t2, jZzD);
            if (objZzn != null && objZzn2 != null) {
                zzgbi.zzo(t, jZzD, zzfyw.zzi(objZzn, objZzn2));
                zzP(t, i);
            } else if (objZzn2 != null) {
                zzgbi.zzo(t, jZzD, objZzn2);
                zzP(t, i);
            }
        }
    }

    private final void zzq(T t, T t2, int i) {
        int iZzD = zzD(i);
        int i2 = this.zzc[i];
        long j = iZzD & 1048575;
        if (zzQ(t2, i2, i)) {
            Object objZzn = zzQ(t, i2, i) ? zzgbi.zzn(t, j) : null;
            Object objZzn2 = zzgbi.zzn(t2, j);
            if (objZzn != null && objZzn2 != null) {
                zzgbi.zzo(t, j, zzfyw.zzi(objZzn, objZzn2));
                zzR(t, i2, i);
            } else if (objZzn2 != null) {
                zzgbi.zzo(t, j, objZzn2);
                zzR(t, i2, i);
            }
        }
    }

    private final int zzr(T t) {
        int i;
        int iZzw;
        int iZzw2;
        int iZzw3;
        int iZzx;
        int iZzw4;
        int iZzv;
        int iZzw5;
        int iZzw6;
        int iZzc;
        int iZzw7;
        int iZzw8;
        int iZzu;
        int iZzw9;
        int i2;
        Unsafe unsafe = zzb;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        for (int i6 = 0; i6 < this.zzc.length; i6 += 3) {
            int iZzD = zzD(i6);
            int i7 = this.zzc[i6];
            int iZzF = zzF(iZzD);
            if (iZzF <= 17) {
                int i8 = this.zzc[i6 + 2];
                int i9 = i8 & 1048575;
                i = 1 << (i8 >>> 20);
                if (i9 != i5) {
                    i4 = unsafe.getInt(t, i9);
                    i5 = i9;
                }
            } else {
                i = 0;
            }
            long j = iZzD & 1048575;
            switch (iZzF) {
                case 0:
                    if ((i4 & i) != 0) {
                        iZzw = zzfxt.zzw(i7 << 3);
                        iZzw8 = iZzw + 8;
                        i3 += iZzw8;
                    }
                    break;
                case 1:
                    if ((i4 & i) != 0) {
                        iZzw2 = zzfxt.zzw(i7 << 3);
                        iZzw8 = iZzw2 + 4;
                        i3 += iZzw8;
                    }
                    break;
                case 2:
                    if ((i4 & i) != 0) {
                        long j2 = unsafe.getLong(t, j);
                        iZzw3 = zzfxt.zzw(i7 << 3);
                        iZzx = zzfxt.zzx(j2);
                        iZzw8 = iZzw3 + iZzx;
                        i3 += iZzw8;
                    }
                    break;
                case 3:
                    if ((i4 & i) != 0) {
                        long j3 = unsafe.getLong(t, j);
                        iZzw3 = zzfxt.zzw(i7 << 3);
                        iZzx = zzfxt.zzx(j3);
                        iZzw8 = iZzw3 + iZzx;
                        i3 += iZzw8;
                    }
                    break;
                case 4:
                    if ((i4 & i) != 0) {
                        int i10 = unsafe.getInt(t, j);
                        iZzw4 = zzfxt.zzw(i7 << 3);
                        iZzv = zzfxt.zzv(i10);
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 5:
                    if ((i4 & i) != 0) {
                        iZzw = zzfxt.zzw(i7 << 3);
                        iZzw8 = iZzw + 8;
                        i3 += iZzw8;
                    }
                    break;
                case 6:
                    if ((i4 & i) != 0) {
                        iZzw2 = zzfxt.zzw(i7 << 3);
                        iZzw8 = iZzw2 + 4;
                        i3 += iZzw8;
                    }
                    break;
                case 7:
                    if ((i4 & i) != 0) {
                        iZzw5 = zzfxt.zzw(i7 << 3);
                        iZzw8 = iZzw5 + 1;
                        i3 += iZzw8;
                    }
                    break;
                case 8:
                    if ((i4 & i) != 0) {
                        Object object = unsafe.getObject(t, j);
                        if (object instanceof zzfxj) {
                            iZzw6 = zzfxt.zzw(i7 << 3);
                            iZzc = ((zzfxj) object).zzc();
                            iZzw7 = zzfxt.zzw(iZzc);
                            i2 = iZzw6 + iZzw7 + iZzc;
                            i3 += i2;
                        } else {
                            iZzw4 = zzfxt.zzw(i7 << 3);
                            iZzv = zzfxt.zzy((String) object);
                            i2 = iZzw4 + iZzv;
                            i3 += i2;
                        }
                    }
                    break;
                case 9:
                    if ((i4 & i) != 0) {
                        iZzw8 = zzgam.zzw(i7, unsafe.getObject(t, j), zzw(i6));
                        i3 += iZzw8;
                    }
                    break;
                case 10:
                    if ((i4 & i) != 0) {
                        zzfxj zzfxjVar = (zzfxj) unsafe.getObject(t, j);
                        iZzw6 = zzfxt.zzw(i7 << 3);
                        iZzc = zzfxjVar.zzc();
                        iZzw7 = zzfxt.zzw(iZzc);
                        i2 = iZzw6 + iZzw7 + iZzc;
                        i3 += i2;
                    }
                    break;
                case 11:
                    if ((i4 & i) != 0) {
                        int i11 = unsafe.getInt(t, j);
                        iZzw4 = zzfxt.zzw(i7 << 3);
                        iZzv = zzfxt.zzw(i11);
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 12:
                    if ((i4 & i) != 0) {
                        int i12 = unsafe.getInt(t, j);
                        iZzw4 = zzfxt.zzw(i7 << 3);
                        iZzv = zzfxt.zzv(i12);
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 13:
                    if ((i4 & i) != 0) {
                        iZzw2 = zzfxt.zzw(i7 << 3);
                        iZzw8 = iZzw2 + 4;
                        i3 += iZzw8;
                    }
                    break;
                case 14:
                    if ((i4 & i) != 0) {
                        iZzw = zzfxt.zzw(i7 << 3);
                        iZzw8 = iZzw + 8;
                        i3 += iZzw8;
                    }
                    break;
                case 15:
                    if ((i4 & i) != 0) {
                        int i13 = unsafe.getInt(t, j);
                        iZzw4 = zzfxt.zzw(i7 << 3);
                        iZzv = zzfxt.zzw((i13 >> 31) ^ (i13 + i13));
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 16:
                    if ((i4 & i) != 0) {
                        long j4 = unsafe.getLong(t, j);
                        iZzw4 = zzfxt.zzw(i7 << 3);
                        iZzv = zzfxt.zzx((j4 >> 63) ^ (j4 + j4));
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 17:
                    if ((i4 & i) != 0) {
                        iZzw8 = zzfxt.zzE(i7, (zzfzu) unsafe.getObject(t, j), zzw(i6));
                        i3 += iZzw8;
                    }
                    break;
                case 18:
                    iZzw8 = zzgam.zzs(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzw8;
                    break;
                case 19:
                    iZzw8 = zzgam.zzq(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzw8;
                    break;
                case 20:
                    iZzw8 = zzgam.zzc(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzw8;
                    break;
                case 21:
                    iZzw8 = zzgam.zze(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzw8;
                    break;
                case 22:
                    iZzw8 = zzgam.zzk(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzw8;
                    break;
                case 23:
                    iZzw8 = zzgam.zzs(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzw8;
                    break;
                case 24:
                    iZzw8 = zzgam.zzq(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzw8;
                    break;
                case 25:
                    iZzw8 = zzgam.zzu(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzw8;
                    break;
                case 26:
                    iZzw8 = zzgam.zzv(i7, (List) unsafe.getObject(t, j));
                    i3 += iZzw8;
                    break;
                case 27:
                    iZzw8 = zzgam.zzx(i7, (List) unsafe.getObject(t, j), zzw(i6));
                    i3 += iZzw8;
                    break;
                case 28:
                    iZzw8 = zzgam.zzy(i7, (List) unsafe.getObject(t, j));
                    i3 += iZzw8;
                    break;
                case 29:
                    iZzw8 = zzgam.zzm(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzw8;
                    break;
                case 30:
                    iZzw8 = zzgam.zzi(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzw8;
                    break;
                case 31:
                    iZzw8 = zzgam.zzq(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzw8;
                    break;
                case 32:
                    iZzw8 = zzgam.zzs(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzw8;
                    break;
                case 33:
                    iZzw8 = zzgam.zzo(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzw8;
                    break;
                case 34:
                    iZzw8 = zzgam.zzg(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzw8;
                    break;
                case 35:
                    iZzv = zzgam.zzr((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i7);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 36:
                    iZzv = zzgam.zzp((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i7);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 37:
                    iZzv = zzgam.zzb((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i7);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 38:
                    iZzv = zzgam.zzd((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i7);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 39:
                    iZzv = zzgam.zzj((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i7);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 40:
                    iZzv = zzgam.zzr((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i7);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 41:
                    iZzv = zzgam.zzp((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i7);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 42:
                    iZzv = zzgam.zzt((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i7);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 43:
                    iZzv = zzgam.zzl((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i7);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 44:
                    iZzv = zzgam.zzh((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i7);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 45:
                    iZzv = zzgam.zzp((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i7);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 46:
                    iZzv = zzgam.zzr((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i7);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 47:
                    iZzv = zzgam.zzn((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i7);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 48:
                    iZzv = zzgam.zzf((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i7);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 49:
                    iZzw8 = zzgam.zzz(i7, (List) unsafe.getObject(t, j), zzw(i6));
                    i3 += iZzw8;
                    break;
                case 50:
                    zzfzp.zza(i7, unsafe.getObject(t, j), zzx(i6));
                    break;
                case 51:
                    if (zzQ(t, i7, i6)) {
                        iZzw = zzfxt.zzw(i7 << 3);
                        iZzw8 = iZzw + 8;
                        i3 += iZzw8;
                    }
                    break;
                case 52:
                    if (zzQ(t, i7, i6)) {
                        iZzw2 = zzfxt.zzw(i7 << 3);
                        iZzw8 = iZzw2 + 4;
                        i3 += iZzw8;
                    }
                    break;
                case 53:
                    if (zzQ(t, i7, i6)) {
                        long jZzK = zzK(t, j);
                        iZzw3 = zzfxt.zzw(i7 << 3);
                        iZzx = zzfxt.zzx(jZzK);
                        iZzw8 = iZzw3 + iZzx;
                        i3 += iZzw8;
                    }
                    break;
                case 54:
                    if (zzQ(t, i7, i6)) {
                        long jZzK2 = zzK(t, j);
                        iZzw3 = zzfxt.zzw(i7 << 3);
                        iZzx = zzfxt.zzx(jZzK2);
                        iZzw8 = iZzw3 + iZzx;
                        i3 += iZzw8;
                    }
                    break;
                case 55:
                    if (zzQ(t, i7, i6)) {
                        int iZzJ = zzJ(t, j);
                        iZzw4 = zzfxt.zzw(i7 << 3);
                        iZzv = zzfxt.zzv(iZzJ);
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 56:
                    if (zzQ(t, i7, i6)) {
                        iZzw = zzfxt.zzw(i7 << 3);
                        iZzw8 = iZzw + 8;
                        i3 += iZzw8;
                    }
                    break;
                case 57:
                    if (zzQ(t, i7, i6)) {
                        iZzw2 = zzfxt.zzw(i7 << 3);
                        iZzw8 = iZzw2 + 4;
                        i3 += iZzw8;
                    }
                    break;
                case 58:
                    if (zzQ(t, i7, i6)) {
                        iZzw5 = zzfxt.zzw(i7 << 3);
                        iZzw8 = iZzw5 + 1;
                        i3 += iZzw8;
                    }
                    break;
                case 59:
                    if (zzQ(t, i7, i6)) {
                        Object object2 = unsafe.getObject(t, j);
                        if (object2 instanceof zzfxj) {
                            iZzw6 = zzfxt.zzw(i7 << 3);
                            iZzc = ((zzfxj) object2).zzc();
                            iZzw7 = zzfxt.zzw(iZzc);
                            i2 = iZzw6 + iZzw7 + iZzc;
                            i3 += i2;
                        } else {
                            iZzw4 = zzfxt.zzw(i7 << 3);
                            iZzv = zzfxt.zzy((String) object2);
                            i2 = iZzw4 + iZzv;
                            i3 += i2;
                        }
                    }
                    break;
                case 60:
                    if (zzQ(t, i7, i6)) {
                        iZzw8 = zzgam.zzw(i7, unsafe.getObject(t, j), zzw(i6));
                        i3 += iZzw8;
                    }
                    break;
                case 61:
                    if (zzQ(t, i7, i6)) {
                        zzfxj zzfxjVar2 = (zzfxj) unsafe.getObject(t, j);
                        iZzw6 = zzfxt.zzw(i7 << 3);
                        iZzc = zzfxjVar2.zzc();
                        iZzw7 = zzfxt.zzw(iZzc);
                        i2 = iZzw6 + iZzw7 + iZzc;
                        i3 += i2;
                    }
                    break;
                case 62:
                    if (zzQ(t, i7, i6)) {
                        int iZzJ2 = zzJ(t, j);
                        iZzw4 = zzfxt.zzw(i7 << 3);
                        iZzv = zzfxt.zzw(iZzJ2);
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 63:
                    if (zzQ(t, i7, i6)) {
                        int iZzJ3 = zzJ(t, j);
                        iZzw4 = zzfxt.zzw(i7 << 3);
                        iZzv = zzfxt.zzv(iZzJ3);
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 64:
                    if (zzQ(t, i7, i6)) {
                        iZzw2 = zzfxt.zzw(i7 << 3);
                        iZzw8 = iZzw2 + 4;
                        i3 += iZzw8;
                    }
                    break;
                case 65:
                    if (zzQ(t, i7, i6)) {
                        iZzw = zzfxt.zzw(i7 << 3);
                        iZzw8 = iZzw + 8;
                        i3 += iZzw8;
                    }
                    break;
                case 66:
                    if (zzQ(t, i7, i6)) {
                        int iZzJ4 = zzJ(t, j);
                        iZzw4 = zzfxt.zzw(i7 << 3);
                        iZzv = zzfxt.zzw((iZzJ4 >> 31) ^ (iZzJ4 + iZzJ4));
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 67:
                    if (zzQ(t, i7, i6)) {
                        long jZzK3 = zzK(t, j);
                        iZzw4 = zzfxt.zzw(i7 << 3);
                        iZzv = zzfxt.zzx((jZzK3 >> 63) ^ (jZzK3 + jZzK3));
                        i2 = iZzw4 + iZzv;
                        i3 += i2;
                    }
                    break;
                case 68:
                    if (zzQ(t, i7, i6)) {
                        iZzw8 = zzfxt.zzE(i7, (zzfzu) unsafe.getObject(t, j), zzw(i6));
                        i3 += iZzw8;
                    }
                    break;
            }
        }
        zzgay<?, ?> zzgayVar = this.zzo;
        int iZzq = i3 + zzgayVar.zzq(zzgayVar.zzj(t));
        if (!this.zzh) {
            return iZzq;
        }
        this.zzp.zzb(t);
        throw null;
    }

    private final int zzs(T t) {
        int iZzw;
        int iZzw2;
        int iZzw3;
        int iZzx;
        int iZzw4;
        int iZzv;
        int iZzw5;
        int iZzw6;
        int iZzc;
        int iZzw7;
        int iZzw8;
        int iZzu;
        int iZzw9;
        int i;
        Unsafe unsafe = zzb;
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzc.length; i3 += 3) {
            int iZzD = zzD(i3);
            int iZzF = zzF(iZzD);
            int i4 = this.zzc[i3];
            long j = iZzD & 1048575;
            if (iZzF >= zzfye.DOUBLE_LIST_PACKED.zza() && iZzF <= zzfye.SINT64_LIST_PACKED.zza()) {
                int i5 = this.zzc[i3 + 2];
            }
            switch (iZzF) {
                case 0:
                    if (zzO(t, i3)) {
                        iZzw = zzfxt.zzw(i4 << 3);
                        iZzw8 = iZzw + 8;
                        i2 += iZzw8;
                    }
                    break;
                case 1:
                    if (zzO(t, i3)) {
                        iZzw2 = zzfxt.zzw(i4 << 3);
                        iZzw8 = iZzw2 + 4;
                        i2 += iZzw8;
                    }
                    break;
                case 2:
                    if (zzO(t, i3)) {
                        long jZzf = zzgbi.zzf(t, j);
                        iZzw3 = zzfxt.zzw(i4 << 3);
                        iZzx = zzfxt.zzx(jZzf);
                        i2 += iZzw3 + iZzx;
                    }
                    break;
                case 3:
                    if (zzO(t, i3)) {
                        long jZzf2 = zzgbi.zzf(t, j);
                        iZzw3 = zzfxt.zzw(i4 << 3);
                        iZzx = zzfxt.zzx(jZzf2);
                        i2 += iZzw3 + iZzx;
                    }
                    break;
                case 4:
                    if (zzO(t, i3)) {
                        int iZzd = zzgbi.zzd(t, j);
                        iZzw4 = zzfxt.zzw(i4 << 3);
                        iZzv = zzfxt.zzv(iZzd);
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 5:
                    if (zzO(t, i3)) {
                        iZzw = zzfxt.zzw(i4 << 3);
                        iZzw8 = iZzw + 8;
                        i2 += iZzw8;
                    }
                    break;
                case 6:
                    if (zzO(t, i3)) {
                        iZzw2 = zzfxt.zzw(i4 << 3);
                        iZzw8 = iZzw2 + 4;
                        i2 += iZzw8;
                    }
                    break;
                case 7:
                    if (zzO(t, i3)) {
                        iZzw5 = zzfxt.zzw(i4 << 3);
                        iZzw8 = iZzw5 + 1;
                        i2 += iZzw8;
                    }
                    break;
                case 8:
                    if (zzO(t, i3)) {
                        Object objZzn = zzgbi.zzn(t, j);
                        if (objZzn instanceof zzfxj) {
                            iZzw6 = zzfxt.zzw(i4 << 3);
                            iZzc = ((zzfxj) objZzn).zzc();
                            iZzw7 = zzfxt.zzw(iZzc);
                            i = iZzw6 + iZzw7 + iZzc;
                            i2 += i;
                        } else {
                            iZzw4 = zzfxt.zzw(i4 << 3);
                            iZzv = zzfxt.zzy((String) objZzn);
                            i = iZzw4 + iZzv;
                            i2 += i;
                        }
                    }
                    break;
                case 9:
                    if (zzO(t, i3)) {
                        iZzw8 = zzgam.zzw(i4, zzgbi.zzn(t, j), zzw(i3));
                        i2 += iZzw8;
                    }
                    break;
                case 10:
                    if (zzO(t, i3)) {
                        zzfxj zzfxjVar = (zzfxj) zzgbi.zzn(t, j);
                        iZzw6 = zzfxt.zzw(i4 << 3);
                        iZzc = zzfxjVar.zzc();
                        iZzw7 = zzfxt.zzw(iZzc);
                        i = iZzw6 + iZzw7 + iZzc;
                        i2 += i;
                    }
                    break;
                case 11:
                    if (zzO(t, i3)) {
                        int iZzd2 = zzgbi.zzd(t, j);
                        iZzw4 = zzfxt.zzw(i4 << 3);
                        iZzv = zzfxt.zzw(iZzd2);
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 12:
                    if (zzO(t, i3)) {
                        int iZzd3 = zzgbi.zzd(t, j);
                        iZzw4 = zzfxt.zzw(i4 << 3);
                        iZzv = zzfxt.zzv(iZzd3);
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 13:
                    if (zzO(t, i3)) {
                        iZzw2 = zzfxt.zzw(i4 << 3);
                        iZzw8 = iZzw2 + 4;
                        i2 += iZzw8;
                    }
                    break;
                case 14:
                    if (zzO(t, i3)) {
                        iZzw = zzfxt.zzw(i4 << 3);
                        iZzw8 = iZzw + 8;
                        i2 += iZzw8;
                    }
                    break;
                case 15:
                    if (zzO(t, i3)) {
                        int iZzd4 = zzgbi.zzd(t, j);
                        iZzw4 = zzfxt.zzw(i4 << 3);
                        iZzv = zzfxt.zzw((iZzd4 >> 31) ^ (iZzd4 + iZzd4));
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 16:
                    if (zzO(t, i3)) {
                        long jZzf3 = zzgbi.zzf(t, j);
                        iZzw4 = zzfxt.zzw(i4 << 3);
                        iZzv = zzfxt.zzx((jZzf3 >> 63) ^ (jZzf3 + jZzf3));
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 17:
                    if (zzO(t, i3)) {
                        iZzw8 = zzfxt.zzE(i4, (zzfzu) zzgbi.zzn(t, j), zzw(i3));
                        i2 += iZzw8;
                    }
                    break;
                case 18:
                    iZzw8 = zzgam.zzs(i4, (List) zzgbi.zzn(t, j), false);
                    i2 += iZzw8;
                    break;
                case 19:
                    iZzw8 = zzgam.zzq(i4, (List) zzgbi.zzn(t, j), false);
                    i2 += iZzw8;
                    break;
                case 20:
                    iZzw8 = zzgam.zzc(i4, (List) zzgbi.zzn(t, j), false);
                    i2 += iZzw8;
                    break;
                case 21:
                    iZzw8 = zzgam.zze(i4, (List) zzgbi.zzn(t, j), false);
                    i2 += iZzw8;
                    break;
                case 22:
                    iZzw8 = zzgam.zzk(i4, (List) zzgbi.zzn(t, j), false);
                    i2 += iZzw8;
                    break;
                case 23:
                    iZzw8 = zzgam.zzs(i4, (List) zzgbi.zzn(t, j), false);
                    i2 += iZzw8;
                    break;
                case 24:
                    iZzw8 = zzgam.zzq(i4, (List) zzgbi.zzn(t, j), false);
                    i2 += iZzw8;
                    break;
                case 25:
                    iZzw8 = zzgam.zzu(i4, (List) zzgbi.zzn(t, j), false);
                    i2 += iZzw8;
                    break;
                case 26:
                    iZzw8 = zzgam.zzv(i4, (List) zzgbi.zzn(t, j));
                    i2 += iZzw8;
                    break;
                case 27:
                    iZzw8 = zzgam.zzx(i4, (List) zzgbi.zzn(t, j), zzw(i3));
                    i2 += iZzw8;
                    break;
                case 28:
                    iZzw8 = zzgam.zzy(i4, (List) zzgbi.zzn(t, j));
                    i2 += iZzw8;
                    break;
                case 29:
                    iZzw8 = zzgam.zzm(i4, (List) zzgbi.zzn(t, j), false);
                    i2 += iZzw8;
                    break;
                case 30:
                    iZzw8 = zzgam.zzi(i4, (List) zzgbi.zzn(t, j), false);
                    i2 += iZzw8;
                    break;
                case 31:
                    iZzw8 = zzgam.zzq(i4, (List) zzgbi.zzn(t, j), false);
                    i2 += iZzw8;
                    break;
                case 32:
                    iZzw8 = zzgam.zzs(i4, (List) zzgbi.zzn(t, j), false);
                    i2 += iZzw8;
                    break;
                case 33:
                    iZzw8 = zzgam.zzo(i4, (List) zzgbi.zzn(t, j), false);
                    i2 += iZzw8;
                    break;
                case 34:
                    iZzw8 = zzgam.zzg(i4, (List) zzgbi.zzn(t, j), false);
                    i2 += iZzw8;
                    break;
                case 35:
                    iZzv = zzgam.zzr((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i4);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 36:
                    iZzv = zzgam.zzp((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i4);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 37:
                    iZzv = zzgam.zzb((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i4);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 38:
                    iZzv = zzgam.zzd((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i4);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 39:
                    iZzv = zzgam.zzj((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i4);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 40:
                    iZzv = zzgam.zzr((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i4);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 41:
                    iZzv = zzgam.zzp((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i4);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 42:
                    iZzv = zzgam.zzt((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i4);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 43:
                    iZzv = zzgam.zzl((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i4);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 44:
                    iZzv = zzgam.zzh((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i4);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 45:
                    iZzv = zzgam.zzp((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i4);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 46:
                    iZzv = zzgam.zzr((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i4);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 47:
                    iZzv = zzgam.zzn((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i4);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 48:
                    iZzv = zzgam.zzf((List) unsafe.getObject(t, j));
                    if (iZzv > 0) {
                        iZzu = zzfxt.zzu(i4);
                        iZzw9 = zzfxt.zzw(iZzv);
                        iZzw4 = iZzu + iZzw9;
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 49:
                    iZzw8 = zzgam.zzz(i4, (List) zzgbi.zzn(t, j), zzw(i3));
                    i2 += iZzw8;
                    break;
                case 50:
                    zzfzp.zza(i4, zzgbi.zzn(t, j), zzx(i3));
                    break;
                case 51:
                    if (zzQ(t, i4, i3)) {
                        iZzw = zzfxt.zzw(i4 << 3);
                        iZzw8 = iZzw + 8;
                        i2 += iZzw8;
                    }
                    break;
                case 52:
                    if (zzQ(t, i4, i3)) {
                        iZzw2 = zzfxt.zzw(i4 << 3);
                        iZzw8 = iZzw2 + 4;
                        i2 += iZzw8;
                    }
                    break;
                case 53:
                    if (zzQ(t, i4, i3)) {
                        long jZzK = zzK(t, j);
                        iZzw3 = zzfxt.zzw(i4 << 3);
                        iZzx = zzfxt.zzx(jZzK);
                        i2 += iZzw3 + iZzx;
                    }
                    break;
                case 54:
                    if (zzQ(t, i4, i3)) {
                        long jZzK2 = zzK(t, j);
                        iZzw3 = zzfxt.zzw(i4 << 3);
                        iZzx = zzfxt.zzx(jZzK2);
                        i2 += iZzw3 + iZzx;
                    }
                    break;
                case 55:
                    if (zzQ(t, i4, i3)) {
                        int iZzJ = zzJ(t, j);
                        iZzw4 = zzfxt.zzw(i4 << 3);
                        iZzv = zzfxt.zzv(iZzJ);
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 56:
                    if (zzQ(t, i4, i3)) {
                        iZzw = zzfxt.zzw(i4 << 3);
                        iZzw8 = iZzw + 8;
                        i2 += iZzw8;
                    }
                    break;
                case 57:
                    if (zzQ(t, i4, i3)) {
                        iZzw2 = zzfxt.zzw(i4 << 3);
                        iZzw8 = iZzw2 + 4;
                        i2 += iZzw8;
                    }
                    break;
                case 58:
                    if (zzQ(t, i4, i3)) {
                        iZzw5 = zzfxt.zzw(i4 << 3);
                        iZzw8 = iZzw5 + 1;
                        i2 += iZzw8;
                    }
                    break;
                case 59:
                    if (zzQ(t, i4, i3)) {
                        Object objZzn2 = zzgbi.zzn(t, j);
                        if (objZzn2 instanceof zzfxj) {
                            iZzw6 = zzfxt.zzw(i4 << 3);
                            iZzc = ((zzfxj) objZzn2).zzc();
                            iZzw7 = zzfxt.zzw(iZzc);
                            i = iZzw6 + iZzw7 + iZzc;
                            i2 += i;
                        } else {
                            iZzw4 = zzfxt.zzw(i4 << 3);
                            iZzv = zzfxt.zzy((String) objZzn2);
                            i = iZzw4 + iZzv;
                            i2 += i;
                        }
                    }
                    break;
                case 60:
                    if (zzQ(t, i4, i3)) {
                        iZzw8 = zzgam.zzw(i4, zzgbi.zzn(t, j), zzw(i3));
                        i2 += iZzw8;
                    }
                    break;
                case 61:
                    if (zzQ(t, i4, i3)) {
                        zzfxj zzfxjVar2 = (zzfxj) zzgbi.zzn(t, j);
                        iZzw6 = zzfxt.zzw(i4 << 3);
                        iZzc = zzfxjVar2.zzc();
                        iZzw7 = zzfxt.zzw(iZzc);
                        i = iZzw6 + iZzw7 + iZzc;
                        i2 += i;
                    }
                    break;
                case 62:
                    if (zzQ(t, i4, i3)) {
                        int iZzJ2 = zzJ(t, j);
                        iZzw4 = zzfxt.zzw(i4 << 3);
                        iZzv = zzfxt.zzw(iZzJ2);
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 63:
                    if (zzQ(t, i4, i3)) {
                        int iZzJ3 = zzJ(t, j);
                        iZzw4 = zzfxt.zzw(i4 << 3);
                        iZzv = zzfxt.zzv(iZzJ3);
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 64:
                    if (zzQ(t, i4, i3)) {
                        iZzw2 = zzfxt.zzw(i4 << 3);
                        iZzw8 = iZzw2 + 4;
                        i2 += iZzw8;
                    }
                    break;
                case 65:
                    if (zzQ(t, i4, i3)) {
                        iZzw = zzfxt.zzw(i4 << 3);
                        iZzw8 = iZzw + 8;
                        i2 += iZzw8;
                    }
                    break;
                case 66:
                    if (zzQ(t, i4, i3)) {
                        int iZzJ4 = zzJ(t, j);
                        iZzw4 = zzfxt.zzw(i4 << 3);
                        iZzv = zzfxt.zzw((iZzJ4 >> 31) ^ (iZzJ4 + iZzJ4));
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 67:
                    if (zzQ(t, i4, i3)) {
                        long jZzK3 = zzK(t, j);
                        iZzw4 = zzfxt.zzw(i4 << 3);
                        iZzv = zzfxt.zzx((jZzK3 >> 63) ^ (jZzK3 + jZzK3));
                        i = iZzw4 + iZzv;
                        i2 += i;
                    }
                    break;
                case 68:
                    if (zzQ(t, i4, i3)) {
                        iZzw8 = zzfxt.zzE(i4, (zzfzu) zzgbi.zzn(t, j), zzw(i3));
                        i2 += iZzw8;
                    }
                    break;
            }
        }
        zzgay<?, ?> zzgayVar = this.zzo;
        return i2 + zzgayVar.zzq(zzgayVar.zzj(t));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int zzt(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, zzfww zzfwwVar) throws IOException {
        int i8;
        int i9;
        int i10;
        int i11;
        int iZza;
        int iZza2 = i;
        zzfyv zzfyvVarZze = (zzfyv) zzb.getObject(t, j2);
        if (!zzfyvVarZze.zza()) {
            int size = zzfyvVarZze.size();
            zzfyvVarZze = zzfyvVarZze.zze(size == 0 ? 10 : size + size);
            zzb.putObject(t, j2, zzfyvVarZze);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    zzfxv zzfxvVar = (zzfxv) zzfyvVarZze;
                    int iZza3 = zzfwx.zza(bArr, iZza2, zzfwwVar);
                    int i12 = zzfwwVar.zza + iZza3;
                    while (iZza3 < i12) {
                        zzfxvVar.zzd(Double.longBitsToDouble(zzfwx.zze(bArr, iZza3)));
                        iZza3 += 8;
                    }
                    if (iZza3 == i12) {
                        return iZza3;
                    }
                    throw zzfyy.zzd();
                }
                if (i5 == 1) {
                    zzfxv zzfxvVar2 = (zzfxv) zzfyvVarZze;
                    zzfxvVar2.zzd(Double.longBitsToDouble(zzfwx.zze(bArr, i)));
                    while (true) {
                        i8 = iZza2 + 8;
                        if (i8 < i2) {
                            iZza2 = zzfwx.zza(bArr, i8, zzfwwVar);
                            if (i3 == zzfwwVar.zza) {
                                zzfxvVar2.zzd(Double.longBitsToDouble(zzfwx.zze(bArr, iZza2)));
                            }
                        }
                    }
                    return i8;
                }
                return iZza2;
            case 19:
            case 36:
                if (i5 == 2) {
                    zzfyf zzfyfVar = (zzfyf) zzfyvVarZze;
                    int iZza4 = zzfwx.zza(bArr, iZza2, zzfwwVar);
                    int i13 = zzfwwVar.zza + iZza4;
                    while (iZza4 < i13) {
                        zzfyfVar.zzd(Float.intBitsToFloat(zzfwx.zzd(bArr, iZza4)));
                        iZza4 += 4;
                    }
                    if (iZza4 == i13) {
                        return iZza4;
                    }
                    throw zzfyy.zzd();
                }
                if (i5 == 5) {
                    zzfyf zzfyfVar2 = (zzfyf) zzfyvVarZze;
                    zzfyfVar2.zzd(Float.intBitsToFloat(zzfwx.zzd(bArr, i)));
                    while (true) {
                        i9 = iZza2 + 4;
                        if (i9 < i2) {
                            iZza2 = zzfwx.zza(bArr, i9, zzfwwVar);
                            if (i3 == zzfwwVar.zza) {
                                zzfyfVar2.zzd(Float.intBitsToFloat(zzfwx.zzd(bArr, iZza2)));
                            }
                        }
                    }
                    return i9;
                }
                return iZza2;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    zzfzj zzfzjVar = (zzfzj) zzfyvVarZze;
                    int iZza5 = zzfwx.zza(bArr, iZza2, zzfwwVar);
                    int i14 = zzfwwVar.zza + iZza5;
                    while (iZza5 < i14) {
                        iZza5 = zzfwx.zzc(bArr, iZza5, zzfwwVar);
                        zzfzjVar.zzg(zzfwwVar.zzb);
                    }
                    if (iZza5 == i14) {
                        return iZza5;
                    }
                    throw zzfyy.zzd();
                }
                if (i5 == 0) {
                    zzfzj zzfzjVar2 = (zzfzj) zzfyvVarZze;
                    int iZzc = zzfwx.zzc(bArr, iZza2, zzfwwVar);
                    zzfzjVar2.zzg(zzfwwVar.zzb);
                    while (iZzc < i2) {
                        int iZza6 = zzfwx.zza(bArr, iZzc, zzfwwVar);
                        if (i3 != zzfwwVar.zza) {
                            return iZzc;
                        }
                        iZzc = zzfwx.zzc(bArr, iZza6, zzfwwVar);
                        zzfzjVar2.zzg(zzfwwVar.zzb);
                    }
                    return iZzc;
                }
                return iZza2;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return zzfwx.zzl(bArr, iZza2, zzfyvVarZze, zzfwwVar);
                }
                if (i5 == 0) {
                    return zzfwx.zzk(i3, bArr, i, i2, zzfyvVarZze, zzfwwVar);
                }
                return iZza2;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    zzfzj zzfzjVar3 = (zzfzj) zzfyvVarZze;
                    int iZza7 = zzfwx.zza(bArr, iZza2, zzfwwVar);
                    int i15 = zzfwwVar.zza + iZza7;
                    while (iZza7 < i15) {
                        zzfzjVar3.zzg(zzfwx.zze(bArr, iZza7));
                        iZza7 += 8;
                    }
                    if (iZza7 == i15) {
                        return iZza7;
                    }
                    throw zzfyy.zzd();
                }
                if (i5 == 1) {
                    zzfzj zzfzjVar4 = (zzfzj) zzfyvVarZze;
                    zzfzjVar4.zzg(zzfwx.zze(bArr, i));
                    while (true) {
                        i10 = iZza2 + 8;
                        if (i10 < i2) {
                            iZza2 = zzfwx.zza(bArr, i10, zzfwwVar);
                            if (i3 == zzfwwVar.zza) {
                                zzfzjVar4.zzg(zzfwx.zze(bArr, iZza2));
                            }
                        }
                    }
                    return i10;
                }
                return iZza2;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    zzfyn zzfynVar = (zzfyn) zzfyvVarZze;
                    int iZza8 = zzfwx.zza(bArr, iZza2, zzfwwVar);
                    int i16 = zzfwwVar.zza + iZza8;
                    while (iZza8 < i16) {
                        zzfynVar.zzh(zzfwx.zzd(bArr, iZza8));
                        iZza8 += 4;
                    }
                    if (iZza8 == i16) {
                        return iZza8;
                    }
                    throw zzfyy.zzd();
                }
                if (i5 == 5) {
                    zzfyn zzfynVar2 = (zzfyn) zzfyvVarZze;
                    zzfynVar2.zzh(zzfwx.zzd(bArr, i));
                    while (true) {
                        i11 = iZza2 + 4;
                        if (i11 < i2) {
                            iZza2 = zzfwx.zza(bArr, i11, zzfwwVar);
                            if (i3 == zzfwwVar.zza) {
                                zzfynVar2.zzh(zzfwx.zzd(bArr, iZza2));
                            }
                        }
                    }
                    return i11;
                }
                return iZza2;
            case 25:
            case 42:
                if (i5 == 2) {
                    zzfwy zzfwyVar = (zzfwy) zzfyvVarZze;
                    iZza = zzfwx.zza(bArr, iZza2, zzfwwVar);
                    int i17 = zzfwwVar.zza + iZza;
                    while (iZza < i17) {
                        iZza = zzfwx.zzc(bArr, iZza, zzfwwVar);
                        zzfwyVar.zzd(zzfwwVar.zzb != 0);
                    }
                    if (iZza != i17) {
                        throw zzfyy.zzd();
                    }
                    return iZza;
                }
                if (i5 == 0) {
                    zzfwy zzfwyVar2 = (zzfwy) zzfyvVarZze;
                    int iZzc2 = zzfwx.zzc(bArr, iZza2, zzfwwVar);
                    zzfwyVar2.zzd(zzfwwVar.zzb != 0);
                    while (iZzc2 < i2) {
                        int iZza9 = zzfwx.zza(bArr, iZzc2, zzfwwVar);
                        if (i3 != zzfwwVar.zza) {
                            return iZzc2;
                        }
                        iZzc2 = zzfwx.zzc(bArr, iZza9, zzfwwVar);
                        zzfwyVar2.zzd(zzfwwVar.zzb != 0);
                    }
                    return iZzc2;
                }
                return iZza2;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        iZza2 = zzfwx.zza(bArr, iZza2, zzfwwVar);
                        int i18 = zzfwwVar.zza;
                        if (i18 < 0) {
                            throw zzfyy.zze();
                        }
                        if (i18 == 0) {
                            zzfyvVarZze.add("");
                        } else {
                            zzfyvVarZze.add(new String(bArr, iZza2, i18, zzfyw.zza));
                            iZza2 += i18;
                        }
                        while (iZza2 < i2) {
                            int iZza10 = zzfwx.zza(bArr, iZza2, zzfwwVar);
                            if (i3 == zzfwwVar.zza) {
                                iZza2 = zzfwx.zza(bArr, iZza10, zzfwwVar);
                                int i19 = zzfwwVar.zza;
                                if (i19 < 0) {
                                    throw zzfyy.zze();
                                }
                                if (i19 == 0) {
                                    zzfyvVarZze.add("");
                                } else {
                                    zzfyvVarZze.add(new String(bArr, iZza2, i19, zzfyw.zza));
                                    iZza2 += i19;
                                }
                            }
                        }
                    } else {
                        iZza2 = zzfwx.zza(bArr, iZza2, zzfwwVar);
                        int i20 = zzfwwVar.zza;
                        if (i20 < 0) {
                            throw zzfyy.zze();
                        }
                        if (i20 == 0) {
                            zzfyvVarZze.add("");
                        } else {
                            int i21 = iZza2 + i20;
                            if (!zzgbn.zzb(bArr, iZza2, i21)) {
                                throw zzfyy.zzl();
                            }
                            zzfyvVarZze.add(new String(bArr, iZza2, i20, zzfyw.zza));
                            iZza2 = i21;
                        }
                        while (iZza2 < i2) {
                            int iZza11 = zzfwx.zza(bArr, iZza2, zzfwwVar);
                            if (i3 == zzfwwVar.zza) {
                                iZza2 = zzfwx.zza(bArr, iZza11, zzfwwVar);
                                int i22 = zzfwwVar.zza;
                                if (i22 < 0) {
                                    throw zzfyy.zze();
                                }
                                if (i22 == 0) {
                                    zzfyvVarZze.add("");
                                } else {
                                    int i23 = iZza2 + i22;
                                    if (!zzgbn.zzb(bArr, iZza2, i23)) {
                                        throw zzfyy.zzl();
                                    }
                                    zzfyvVarZze.add(new String(bArr, iZza2, i22, zzfyw.zza));
                                    iZza2 = i23;
                                }
                            }
                        }
                    }
                }
                return iZza2;
            case 27:
                if (i5 == 2) {
                    return zzfwx.zzm(zzw(i6), i3, bArr, i, i2, zzfyvVarZze, zzfwwVar);
                }
                return iZza2;
            case 28:
                if (i5 == 2) {
                    int iZza12 = zzfwx.zza(bArr, iZza2, zzfwwVar);
                    int i24 = zzfwwVar.zza;
                    if (i24 < 0) {
                        throw zzfyy.zze();
                    }
                    if (i24 > bArr.length - iZza12) {
                        throw zzfyy.zzd();
                    }
                    if (i24 == 0) {
                        zzfyvVarZze.add(zzfxj.zzb);
                    } else {
                        zzfyvVarZze.add(zzfxj.zzs(bArr, iZza12, i24));
                        iZza12 += i24;
                    }
                    while (iZza12 < i2) {
                        int iZza13 = zzfwx.zza(bArr, iZza12, zzfwwVar);
                        if (i3 != zzfwwVar.zza) {
                            return iZza12;
                        }
                        iZza12 = zzfwx.zza(bArr, iZza13, zzfwwVar);
                        int i25 = zzfwwVar.zza;
                        if (i25 < 0) {
                            throw zzfyy.zze();
                        }
                        if (i25 > bArr.length - iZza12) {
                            throw zzfyy.zzd();
                        }
                        if (i25 == 0) {
                            zzfyvVarZze.add(zzfxj.zzb);
                        } else {
                            zzfyvVarZze.add(zzfxj.zzs(bArr, iZza12, i25));
                            iZza12 += i25;
                        }
                    }
                    return iZza12;
                }
                return iZza2;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        iZza = zzfwx.zzk(i3, bArr, i, i2, zzfyvVarZze, zzfwwVar);
                    }
                    return iZza2;
                }
                iZza = zzfwx.zzl(bArr, iZza2, zzfyvVarZze, zzfwwVar);
                zzfym zzfymVar = (zzfym) t;
                zzgaz zzgazVar = zzfymVar.zzc;
                if (zzgazVar == zzgaz.zza()) {
                    zzgazVar = null;
                }
                Object objZzG = zzgam.zzG(i4, zzfyvVarZze, zzy(i6), zzgazVar, this.zzo);
                if (objZzG != null) {
                    zzfymVar.zzc = (zzgaz) objZzG;
                    return iZza;
                }
                return iZza;
            case 33:
            case 47:
                if (i5 == 2) {
                    zzfyn zzfynVar3 = (zzfyn) zzfyvVarZze;
                    int iZza14 = zzfwx.zza(bArr, iZza2, zzfwwVar);
                    int i26 = zzfwwVar.zza + iZza14;
                    while (iZza14 < i26) {
                        iZza14 = zzfwx.zza(bArr, iZza14, zzfwwVar);
                        zzfynVar3.zzh(zzfxo.zzG(zzfwwVar.zza));
                    }
                    if (iZza14 == i26) {
                        return iZza14;
                    }
                    throw zzfyy.zzd();
                }
                if (i5 == 0) {
                    zzfyn zzfynVar4 = (zzfyn) zzfyvVarZze;
                    int iZza15 = zzfwx.zza(bArr, iZza2, zzfwwVar);
                    zzfynVar4.zzh(zzfxo.zzG(zzfwwVar.zza));
                    while (iZza15 < i2) {
                        int iZza16 = zzfwx.zza(bArr, iZza15, zzfwwVar);
                        if (i3 != zzfwwVar.zza) {
                            return iZza15;
                        }
                        iZza15 = zzfwx.zza(bArr, iZza16, zzfwwVar);
                        zzfynVar4.zzh(zzfxo.zzG(zzfwwVar.zza));
                    }
                    return iZza15;
                }
                return iZza2;
            case 34:
            case 48:
                if (i5 == 2) {
                    zzfzj zzfzjVar5 = (zzfzj) zzfyvVarZze;
                    int iZza17 = zzfwx.zza(bArr, iZza2, zzfwwVar);
                    int i27 = zzfwwVar.zza + iZza17;
                    while (iZza17 < i27) {
                        iZza17 = zzfwx.zzc(bArr, iZza17, zzfwwVar);
                        zzfzjVar5.zzg(zzfxo.zzH(zzfwwVar.zzb));
                    }
                    if (iZza17 == i27) {
                        return iZza17;
                    }
                    throw zzfyy.zzd();
                }
                if (i5 == 0) {
                    zzfzj zzfzjVar6 = (zzfzj) zzfyvVarZze;
                    int iZzc3 = zzfwx.zzc(bArr, iZza2, zzfwwVar);
                    zzfzjVar6.zzg(zzfxo.zzH(zzfwwVar.zzb));
                    while (iZzc3 < i2) {
                        int iZza18 = zzfwx.zza(bArr, iZzc3, zzfwwVar);
                        if (i3 != zzfwwVar.zza) {
                            return iZzc3;
                        }
                        iZzc3 = zzfwx.zzc(bArr, iZza18, zzfwwVar);
                        zzfzjVar6.zzg(zzfxo.zzH(zzfwwVar.zzb));
                    }
                    return iZzc3;
                }
                return iZza2;
            default:
                if (i5 == 3) {
                    zzgak zzgakVarZzw = zzw(i6);
                    int i28 = (i3 & (-8)) | 4;
                    int iZzj = zzfwx.zzj(zzgakVarZzw, bArr, i, i2, i28, zzfwwVar);
                    zzfyvVarZze.add(zzfwwVar.zzc);
                    while (iZzj < i2) {
                        int iZza19 = zzfwx.zza(bArr, iZzj, zzfwwVar);
                        if (i3 != zzfwwVar.zza) {
                            return iZzj;
                        }
                        iZzj = zzfwx.zzj(zzgakVarZzw, bArr, iZza19, i2, i28, zzfwwVar);
                        zzfyvVarZze.add(zzfwwVar.zzc);
                    }
                    return iZzj;
                }
                return iZza2;
        }
    }

    private final <K, V> int zzu(T t, byte[] bArr, int i, int i2, int i3, long j, zzfww zzfwwVar) throws IOException {
        Unsafe unsafe = zzb;
        Object objZzx = zzx(i3);
        Object object = unsafe.getObject(t, j);
        if (zzfzp.zzb(object)) {
            zzfzo<K, V> zzfzoVarZzc = zzfzo.zza().zzc();
            zzfzp.zzc(zzfzoVarZzc, object);
            unsafe.putObject(t, j, zzfzoVarZzc);
        }
        throw null;
    }

    private final int zzv(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzfww zzfwwVar) throws IOException {
        Unsafe unsafe = zzb;
        long j2 = this.zzc[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Double.valueOf(Double.longBitsToDouble(zzfwx.zze(bArr, i))));
                unsafe.putInt(t, j2, i4);
                return i + 8;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Float.valueOf(Float.intBitsToFloat(zzfwx.zzd(bArr, i))));
                unsafe.putInt(t, j2, i4);
                return i + 4;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iZzc = zzfwx.zzc(bArr, i, zzfwwVar);
                unsafe.putObject(t, j, Long.valueOf(zzfwwVar.zzb));
                unsafe.putInt(t, j2, i4);
                return iZzc;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iZza = zzfwx.zza(bArr, i, zzfwwVar);
                unsafe.putObject(t, j, Integer.valueOf(zzfwwVar.zza));
                unsafe.putInt(t, j2, i4);
                return iZza;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Long.valueOf(zzfwx.zze(bArr, i)));
                unsafe.putInt(t, j2, i4);
                return i + 8;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Integer.valueOf(zzfwx.zzd(bArr, i)));
                unsafe.putInt(t, j2, i4);
                return i + 4;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iZzc2 = zzfwx.zzc(bArr, i, zzfwwVar);
                unsafe.putObject(t, j, Boolean.valueOf(zzfwwVar.zzb != 0));
                unsafe.putInt(t, j2, i4);
                return iZzc2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iZza2 = zzfwx.zza(bArr, i, zzfwwVar);
                int i9 = zzfwwVar.zza;
                if (i9 == 0) {
                    unsafe.putObject(t, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !zzgbn.zzb(bArr, iZza2, iZza2 + i9)) {
                        throw zzfyy.zzl();
                    }
                    unsafe.putObject(t, j, new String(bArr, iZza2, i9, zzfyw.zza));
                    iZza2 += i9;
                }
                unsafe.putInt(t, j2, i4);
                return iZza2;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int iZzi = zzfwx.zzi(zzw(i8), bArr, i, i2, zzfwwVar);
                Object object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                if (object == null) {
                    unsafe.putObject(t, j, zzfwwVar.zzc);
                } else {
                    unsafe.putObject(t, j, zzfyw.zzi(object, zzfwwVar.zzc));
                }
                unsafe.putInt(t, j2, i4);
                return iZzi;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iZzh = zzfwx.zzh(bArr, i, zzfwwVar);
                unsafe.putObject(t, j, zzfwwVar.zzc);
                unsafe.putInt(t, j2, i4);
                return iZzh;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iZza3 = zzfwx.zza(bArr, i, zzfwwVar);
                int i10 = zzfwwVar.zza;
                zzfyq zzfyqVarZzy = zzy(i8);
                if (zzfyqVarZzy == null || zzfyqVarZzy.zza(i10)) {
                    unsafe.putObject(t, j, Integer.valueOf(i10));
                    unsafe.putInt(t, j2, i4);
                } else {
                    zzg(t).zzh(i3, Long.valueOf(i10));
                }
                return iZza3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int iZza4 = zzfwx.zza(bArr, i, zzfwwVar);
                unsafe.putObject(t, j, Integer.valueOf(zzfxo.zzG(zzfwwVar.zza)));
                unsafe.putInt(t, j2, i4);
                return iZza4;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iZzc3 = zzfwx.zzc(bArr, i, zzfwwVar);
                unsafe.putObject(t, j, Long.valueOf(zzfxo.zzH(zzfwwVar.zzb)));
                unsafe.putInt(t, j2, i4);
                return iZzc3;
            case 68:
                if (i5 != 3) {
                    return i;
                }
                int iZzj = zzfwx.zzj(zzw(i8), bArr, i, i2, (i3 & (-8)) | 4, zzfwwVar);
                Object object2 = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                if (object2 == null) {
                    unsafe.putObject(t, j, zzfwwVar.zzc);
                } else {
                    unsafe.putObject(t, j, zzfyw.zzi(object2, zzfwwVar.zzc));
                }
                unsafe.putInt(t, j2, i4);
                return iZzj;
            default:
                return i;
        }
    }

    private final zzgak zzw(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzgak zzgakVar = (zzgak) this.zzd[i3];
        if (zzgakVar != null) {
            return zzgakVar;
        }
        zzgak<T> zzgakVarZzb = zzgac.zza().zzb((Class) this.zzd[i3 + 1]);
        this.zzd[i3] = zzgakVarZzb;
        return zzgakVarZzb;
    }

    private final Object zzx(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final zzfyq zzy(int i) {
        int i2 = i / 3;
        return (zzfyq) this.zzd[i2 + i2 + 1];
    }

    /* JADX WARN: Code duplicated, block: B:105:0x02aa A[PHI: r0 r19 r24 r25 r28
      0x02aa: PHI (r0v19 int) = (r0v14 int), (r0v17 int), (r0v21 int) binds: [B:117:0x0314, B:112:0x02f1, B:104:0x02a8] A[DONT_GENERATE, DONT_INLINE]
      0x02aa: PHI (r19v6 int) = (r19v4 int), (r19v4 int), (r19v7 int) binds: [B:117:0x0314, B:112:0x02f1, B:104:0x02a8] A[DONT_GENERATE, DONT_INLINE]
      0x02aa: PHI (r24v3 int) = (r24v1 int), (r24v1 int), (r24v4 int) binds: [B:117:0x0314, B:112:0x02f1, B:104:0x02a8] A[DONT_GENERATE, DONT_INLINE]
      0x02aa: PHI (r25v2 int) = (r25v0 int), (r25v0 int), (r25v3 int) binds: [B:117:0x0314, B:112:0x02f1, B:104:0x02a8] A[DONT_GENERATE, DONT_INLINE]
      0x02aa: PHI (r28v6 sun.misc.Unsafe) = (r28v4 sun.misc.Unsafe), (r28v4 sun.misc.Unsafe), (r28v7 sun.misc.Unsafe) binds: [B:117:0x0314, B:112:0x02f1, B:104:0x02a8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:106:0x02be A[PHI: r0 r19 r24 r25 r28
      0x02be: PHI (r0v18 int) = (r0v14 int), (r0v17 int), (r0v21 int) binds: [B:117:0x0314, B:112:0x02f1, B:104:0x02a8] A[DONT_GENERATE, DONT_INLINE]
      0x02be: PHI (r19v5 int) = (r19v4 int), (r19v4 int), (r19v7 int) binds: [B:117:0x0314, B:112:0x02f1, B:104:0x02a8] A[DONT_GENERATE, DONT_INLINE]
      0x02be: PHI (r24v2 int) = (r24v1 int), (r24v1 int), (r24v4 int) binds: [B:117:0x0314, B:112:0x02f1, B:104:0x02a8] A[DONT_GENERATE, DONT_INLINE]
      0x02be: PHI (r25v1 int) = (r25v0 int), (r25v0 int), (r25v3 int) binds: [B:117:0x0314, B:112:0x02f1, B:104:0x02a8] A[DONT_GENERATE, DONT_INLINE]
      0x02be: PHI (r28v5 sun.misc.Unsafe) = (r28v4 sun.misc.Unsafe), (r28v4 sun.misc.Unsafe), (r28v7 sun.misc.Unsafe) binds: [B:117:0x0314, B:112:0x02f1, B:104:0x02a8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x0097. Please report as an issue. */
    private final int zzz(T t, byte[] bArr, int i, int i2, zzfww zzfwwVar) throws IOException {
        int i3;
        int iZzb;
        int i4;
        int i5;
        Unsafe unsafe;
        int i6;
        int i7;
        Unsafe unsafe2;
        int i8;
        int i9;
        int i10;
        int iZzc;
        int i11;
        Unsafe unsafe3;
        this = this;
        t = t;
        bArr = bArr;
        i2 = i2;
        zzfwwVar = zzfwwVar;
        Unsafe unsafe4 = zzb;
        int i12 = -1;
        int i13 = 1048575;
        int iZzn = i;
        int i14 = -1;
        int i15 = 0;
        int i16 = 0;
        int i17 = 1048575;
        while (iZzn < i2) {
            int i18 = iZzn + 1;
            byte b = bArr[iZzn];
            if (b < 0) {
                iZzb = zzfwx.zzb(b, bArr, i18, zzfwwVar);
                i3 = zzfwwVar.zza;
            } else {
                i3 = b;
                iZzb = i18;
            }
            int i19 = i3 >>> 3;
            int i20 = i3 & 7;
            int iZzT = i19 > i14 ? this.zzT(i19, i15 / 3) : this.zzS(i19);
            if (iZzT == i12) {
                i4 = iZzb;
                i5 = i19;
                unsafe = unsafe4;
                i6 = 0;
            } else {
                int i21 = this.zzc[iZzT + 1];
                int iZzF = zzF(i21);
                Unsafe unsafe5 = unsafe4;
                long j = i21 & i13;
                if (iZzF <= 17) {
                    int i22 = this.zzc[iZzT + 2];
                    int i23 = 1 << (i22 >>> 20);
                    int i24 = i22 & 1048575;
                    if (i24 != i17) {
                        if (i17 != 1048575) {
                            long j2 = i17;
                            unsafe3 = unsafe5;
                            unsafe3.putInt(t, j2, i16);
                        } else {
                            unsafe3 = unsafe5;
                        }
                        if (i24 != 1048575) {
                            i16 = unsafe3.getInt(t, i24);
                        }
                        unsafe2 = unsafe3;
                        i17 = i24;
                    } else {
                        unsafe2 = unsafe5;
                    }
                    switch (iZzF) {
                        case 0:
                            i7 = iZzT;
                            i5 = i19;
                            if (i20 != 1) {
                                i4 = iZzb;
                                unsafe = unsafe2;
                                i6 = i7;
                            } else {
                                zzgbi.zzm(t, j, Double.longBitsToDouble(zzfwx.zze(bArr, iZzb)));
                                iZzn = iZzb + 8;
                                i16 |= i23;
                                unsafe4 = unsafe2;
                                i15 = i7;
                                i14 = i5;
                                i13 = 1048575;
                                i12 = -1;
                                i2 = i2;
                            }
                            break;
                        case 1:
                            i7 = iZzT;
                            i5 = i19;
                            if (i20 != 5) {
                                i4 = iZzb;
                                unsafe = unsafe2;
                                i6 = i7;
                            } else {
                                zzgbi.zzk(t, j, Float.intBitsToFloat(zzfwx.zzd(bArr, iZzb)));
                                iZzn = iZzb + 4;
                                i16 |= i23;
                                unsafe4 = unsafe2;
                                i15 = i7;
                                i14 = i5;
                                i13 = 1048575;
                                i12 = -1;
                                i2 = i2;
                            }
                            break;
                        case 2:
                        case 3:
                            i7 = iZzT;
                            i5 = i19;
                            if (i20 != 0) {
                                i4 = iZzb;
                                unsafe = unsafe2;
                                i6 = i7;
                            } else {
                                iZzc = zzfwx.zzc(bArr, iZzb, zzfwwVar);
                                unsafe2.putLong(t, j, zzfwwVar.zzb);
                                i16 |= i23;
                                unsafe4 = unsafe2;
                                i15 = i7;
                                iZzn = iZzc;
                                i14 = i5;
                                i13 = 1048575;
                                i12 = -1;
                                i2 = i2;
                            }
                            break;
                        case 4:
                        case 11:
                            i7 = iZzT;
                            i5 = i19;
                            if (i20 != 0) {
                                i4 = iZzb;
                                unsafe = unsafe2;
                                i6 = i7;
                            } else {
                                iZzn = zzfwx.zza(bArr, iZzb, zzfwwVar);
                                unsafe2.putInt(t, j, zzfwwVar.zza);
                                i16 |= i23;
                                unsafe4 = unsafe2;
                                i15 = i7;
                                i14 = i5;
                                i13 = 1048575;
                                i12 = -1;
                                i2 = i2;
                            }
                            break;
                        case 5:
                        case 14:
                            i7 = iZzT;
                            i5 = i19;
                            if (i20 != 1) {
                                i4 = iZzb;
                                unsafe = unsafe2;
                                i6 = i7;
                            } else {
                                unsafe2.putLong(t, j, zzfwx.zze(bArr, iZzb));
                                iZzn = iZzb + 8;
                                i16 |= i23;
                                unsafe4 = unsafe2;
                                i15 = i7;
                                i14 = i5;
                                i13 = 1048575;
                                i12 = -1;
                                i2 = i2;
                            }
                            break;
                        case 6:
                        case 13:
                            i11 = i2;
                            i7 = iZzT;
                            i5 = i19;
                            if (i20 != 5) {
                                i4 = iZzb;
                                unsafe = unsafe2;
                                i6 = i7;
                            } else {
                                unsafe2.putInt(t, j, zzfwx.zzd(bArr, iZzb));
                                iZzn = iZzb + 4;
                                i16 |= i23;
                                unsafe4 = unsafe2;
                                i14 = i5;
                                i13 = 1048575;
                                i12 = -1;
                                int i25 = i7;
                                i2 = i11;
                                i15 = i25;
                            }
                            break;
                        case 7:
                            i11 = i2;
                            i7 = iZzT;
                            i5 = i19;
                            if (i20 != 0) {
                                i4 = iZzb;
                                unsafe = unsafe2;
                                i6 = i7;
                            } else {
                                iZzn = zzfwx.zzc(bArr, iZzb, zzfwwVar);
                                zzgbi.zzi(t, j, zzfwwVar.zzb != 0);
                                i16 |= i23;
                                unsafe4 = unsafe2;
                                i14 = i5;
                                i13 = 1048575;
                                i12 = -1;
                                int i26 = i7;
                                i2 = i11;
                                i15 = i26;
                            }
                            break;
                        case 8:
                            i11 = i2;
                            i7 = iZzT;
                            i5 = i19;
                            if (i20 != 2) {
                                i4 = iZzb;
                                unsafe = unsafe2;
                                i6 = i7;
                            } else {
                                iZzn = (i21 & 536870912) == 0 ? zzfwx.zzf(bArr, iZzb, zzfwwVar) : zzfwx.zzg(bArr, iZzb, zzfwwVar);
                                unsafe2.putObject(t, j, zzfwwVar.zzc);
                                i16 |= i23;
                                unsafe4 = unsafe2;
                                i14 = i5;
                                i13 = 1048575;
                                i12 = -1;
                                int i27 = i7;
                                i2 = i11;
                                i15 = i27;
                            }
                            break;
                        case 9:
                            i7 = iZzT;
                            i5 = i19;
                            if (i20 != 2) {
                                i4 = iZzb;
                                unsafe = unsafe2;
                                i6 = i7;
                            } else {
                                i11 = i2;
                                iZzn = zzfwx.zzi(this.zzw(i7), bArr, iZzb, i11, zzfwwVar);
                                Object object = unsafe2.getObject(t, j);
                                if (object == null) {
                                    unsafe2.putObject(t, j, zzfwwVar.zzc);
                                } else {
                                    unsafe2.putObject(t, j, zzfyw.zzi(object, zzfwwVar.zzc));
                                }
                                i16 |= i23;
                                unsafe4 = unsafe2;
                                i14 = i5;
                                i13 = 1048575;
                                i12 = -1;
                                int i28 = i7;
                                i2 = i11;
                                i15 = i28;
                            }
                            break;
                        case 10:
                            i7 = iZzT;
                            i5 = i19;
                            if (i20 != 2) {
                                i4 = iZzb;
                                unsafe = unsafe2;
                                i6 = i7;
                            } else {
                                iZzn = zzfwx.zzh(bArr, iZzb, zzfwwVar);
                                unsafe2.putObject(t, j, zzfwwVar.zzc);
                                i16 |= i23;
                                unsafe4 = unsafe2;
                                i15 = i7;
                                i14 = i5;
                                i13 = 1048575;
                                i12 = -1;
                                i2 = i2;
                            }
                            break;
                        case 12:
                            i7 = iZzT;
                            i5 = i19;
                            if (i20 != 0) {
                                i4 = iZzb;
                                unsafe = unsafe2;
                                i6 = i7;
                            } else {
                                iZzn = zzfwx.zza(bArr, iZzb, zzfwwVar);
                                unsafe2.putInt(t, j, zzfwwVar.zza);
                                i16 |= i23;
                                unsafe4 = unsafe2;
                                i15 = i7;
                                i14 = i5;
                                i13 = 1048575;
                                i12 = -1;
                                i2 = i2;
                            }
                            break;
                        case 15:
                            i7 = iZzT;
                            i5 = i19;
                            if (i20 != 0) {
                                i4 = iZzb;
                                unsafe = unsafe2;
                                i6 = i7;
                            } else {
                                iZzn = zzfwx.zza(bArr, iZzb, zzfwwVar);
                                unsafe2.putInt(t, j, zzfxo.zzG(zzfwwVar.zza));
                                i16 |= i23;
                                unsafe4 = unsafe2;
                                i15 = i7;
                                i14 = i5;
                                i13 = 1048575;
                                i12 = -1;
                                i2 = i2;
                            }
                            break;
                        case 16:
                            if (i20 != 0) {
                                i7 = iZzT;
                                i5 = i19;
                                i4 = iZzb;
                                unsafe = unsafe2;
                                i6 = i7;
                            } else {
                                iZzc = zzfwx.zzc(bArr, iZzb, zzfwwVar);
                                i7 = iZzT;
                                i5 = i19;
                                unsafe2.putLong(t, j, zzfxo.zzH(zzfwwVar.zzb));
                                i16 |= i23;
                                unsafe4 = unsafe2;
                                i15 = i7;
                                iZzn = iZzc;
                                i14 = i5;
                                i13 = 1048575;
                                i12 = -1;
                                i2 = i2;
                            }
                            break;
                        default:
                            i7 = iZzT;
                            i5 = i19;
                            i4 = iZzb;
                            unsafe = unsafe2;
                            i6 = i7;
                            break;
                    }
                } else {
                    i5 = i19;
                    i7 = iZzT;
                    unsafe2 = unsafe5;
                    if (iZzF != 27) {
                        if (iZzF <= 49) {
                            int i29 = iZzb;
                            i9 = i16;
                            i10 = i17;
                            unsafe = unsafe2;
                            i6 = i7;
                            iZzn = zzt(t, bArr, iZzb, i2, i3, i5, i20, i7, i21, iZzF, j, zzfwwVar);
                            if (iZzn != i29) {
                                i15 = i6;
                                i14 = i5;
                                i16 = i9;
                                i17 = i10;
                            } else {
                                i4 = iZzn;
                                i16 = i9;
                                i17 = i10;
                            }
                        } else {
                            i8 = iZzb;
                            i9 = i16;
                            i10 = i17;
                            unsafe = unsafe2;
                            i6 = i7;
                            if (iZzF == 50) {
                                if (i20 == 2) {
                                    iZzn = zzu(t, bArr, i8, i2, i6, j, zzfwwVar);
                                    if (iZzn != i8) {
                                        i15 = i6;
                                        i14 = i5;
                                        i16 = i9;
                                        i17 = i10;
                                    } else {
                                        i4 = iZzn;
                                    }
                                }
                                i16 = i9;
                                i17 = i10;
                            } else {
                                iZzn = zzv(t, bArr, i8, i2, i3, i5, i20, i21, iZzF, j, i6, zzfwwVar);
                                if (iZzn != i8) {
                                    i15 = i6;
                                    i14 = i5;
                                    i16 = i9;
                                    i17 = i10;
                                } else {
                                    i4 = iZzn;
                                    i16 = i9;
                                    i17 = i10;
                                }
                            }
                        }
                        unsafe4 = unsafe;
                        i13 = 1048575;
                        i12 = -1;
                    } else if (i20 == 2) {
                        zzfyv zzfyvVarZze = (zzfyv) unsafe2.getObject(t, j);
                        if (!zzfyvVarZze.zza()) {
                            int size = zzfyvVarZze.size();
                            zzfyvVarZze = zzfyvVarZze.zze(size == 0 ? 10 : size + size);
                            unsafe2.putObject(t, j, zzfyvVarZze);
                        }
                        iZzn = zzfwx.zzm(this.zzw(i7), i3, bArr, iZzb, i2, zzfyvVarZze, zzfwwVar);
                        i16 = i16;
                        unsafe4 = unsafe2;
                        i15 = i7;
                        i14 = i5;
                        i13 = 1048575;
                        i12 = -1;
                        i2 = i2;
                    } else {
                        i8 = iZzb;
                        i9 = i16;
                        i10 = i17;
                        unsafe = unsafe2;
                        i6 = i7;
                    }
                    i4 = i8;
                    i16 = i9;
                    i17 = i10;
                }
            }
            iZzn = zzfwx.zzn(i3, bArr, i4, i2, zzg(t), zzfwwVar);
            i15 = i6;
            i14 = i5;
            unsafe4 = unsafe;
            i13 = 1048575;
            i12 = -1;
        }
        int i30 = i16;
        Unsafe unsafe6 = unsafe4;
        if (i17 != 1048575) {
            unsafe6.putInt(t, i17, i30);
        }
        if (iZzn == i2) {
            return iZzn;
        }
        throw zzfyy.zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzgak
    public final T zza() {
        return (T) ((zzfym) this.zzg).zzb(4, null, null);
    }

    @Override // com.google.android.gms.internal.ads.zzgak
    public final boolean zzb(T t, T t2) {
        boolean zZzD;
        int length = this.zzc.length;
        for (int i = 0; i < length; i += 3) {
            int iZzD = zzD(i);
            long j = iZzD & 1048575;
            switch (zzF(iZzD)) {
                case 0:
                    if (!zzM(t, t2, i) || Double.doubleToLongBits(zzgbi.zzl(t, j)) != Double.doubleToLongBits(zzgbi.zzl(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzM(t, t2, i) || Float.floatToIntBits(zzgbi.zzj(t, j)) != Float.floatToIntBits(zzgbi.zzj(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzM(t, t2, i) || zzgbi.zzf(t, j) != zzgbi.zzf(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzM(t, t2, i) || zzgbi.zzf(t, j) != zzgbi.zzf(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzM(t, t2, i) || zzgbi.zzd(t, j) != zzgbi.zzd(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzM(t, t2, i) || zzgbi.zzf(t, j) != zzgbi.zzf(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzM(t, t2, i) || zzgbi.zzd(t, j) != zzgbi.zzd(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzM(t, t2, i) || zzgbi.zzh(t, j) != zzgbi.zzh(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzM(t, t2, i) || !zzgam.zzD(zzgbi.zzn(t, j), zzgbi.zzn(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzM(t, t2, i) || !zzgam.zzD(zzgbi.zzn(t, j), zzgbi.zzn(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzM(t, t2, i) || !zzgam.zzD(zzgbi.zzn(t, j), zzgbi.zzn(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzM(t, t2, i) || zzgbi.zzd(t, j) != zzgbi.zzd(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzM(t, t2, i) || zzgbi.zzd(t, j) != zzgbi.zzd(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzM(t, t2, i) || zzgbi.zzd(t, j) != zzgbi.zzd(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzM(t, t2, i) || zzgbi.zzf(t, j) != zzgbi.zzf(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzM(t, t2, i) || zzgbi.zzd(t, j) != zzgbi.zzd(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzM(t, t2, i) || zzgbi.zzf(t, j) != zzgbi.zzf(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzM(t, t2, i) || !zzgam.zzD(zzgbi.zzn(t, j), zzgbi.zzn(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zZzD = zzgam.zzD(zzgbi.zzn(t, j), zzgbi.zzn(t2, j));
                    break;
                case 50:
                    zZzD = zzgam.zzD(zzgbi.zzn(t, j), zzgbi.zzn(t2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jZzE = zzE(i) & 1048575;
                    if (zzgbi.zzd(t, jZzE) != zzgbi.zzd(t2, jZzE) || !zzgam.zzD(zzgbi.zzn(t, j), zzgbi.zzn(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzD) {
                return false;
            }
        }
        if (!this.zzo.zzj(t).equals(this.zzo.zzj(t2))) {
            return false;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzp.zzb(t);
        this.zzp.zzb(t2);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgak
    public final int zzc(T t) {
        int i;
        int iZze;
        int length = this.zzc.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iZzD = zzD(i3);
            int i4 = this.zzc[i3];
            long j = 1048575 & iZzD;
            int iHashCode = 37;
            switch (zzF(iZzD)) {
                case 0:
                    i = i2 * 53;
                    iZze = zzfyw.zze(Double.doubleToLongBits(zzgbi.zzl(t, j)));
                    i2 = i + iZze;
                    break;
                case 1:
                    i = i2 * 53;
                    iZze = Float.floatToIntBits(zzgbi.zzj(t, j));
                    i2 = i + iZze;
                    break;
                case 2:
                    i = i2 * 53;
                    iZze = zzfyw.zze(zzgbi.zzf(t, j));
                    i2 = i + iZze;
                    break;
                case 3:
                    i = i2 * 53;
                    iZze = zzfyw.zze(zzgbi.zzf(t, j));
                    i2 = i + iZze;
                    break;
                case 4:
                    i = i2 * 53;
                    iZze = zzgbi.zzd(t, j);
                    i2 = i + iZze;
                    break;
                case 5:
                    i = i2 * 53;
                    iZze = zzfyw.zze(zzgbi.zzf(t, j));
                    i2 = i + iZze;
                    break;
                case 6:
                    i = i2 * 53;
                    iZze = zzgbi.zzd(t, j);
                    i2 = i + iZze;
                    break;
                case 7:
                    i = i2 * 53;
                    iZze = zzfyw.zzf(zzgbi.zzh(t, j));
                    i2 = i + iZze;
                    break;
                case 8:
                    i = i2 * 53;
                    iZze = ((String) zzgbi.zzn(t, j)).hashCode();
                    i2 = i + iZze;
                    break;
                case 9:
                    Object objZzn = zzgbi.zzn(t, j);
                    if (objZzn != null) {
                        iHashCode = objZzn.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iZze = zzgbi.zzn(t, j).hashCode();
                    i2 = i + iZze;
                    break;
                case 11:
                    i = i2 * 53;
                    iZze = zzgbi.zzd(t, j);
                    i2 = i + iZze;
                    break;
                case 12:
                    i = i2 * 53;
                    iZze = zzgbi.zzd(t, j);
                    i2 = i + iZze;
                    break;
                case 13:
                    i = i2 * 53;
                    iZze = zzgbi.zzd(t, j);
                    i2 = i + iZze;
                    break;
                case 14:
                    i = i2 * 53;
                    iZze = zzfyw.zze(zzgbi.zzf(t, j));
                    i2 = i + iZze;
                    break;
                case 15:
                    i = i2 * 53;
                    iZze = zzgbi.zzd(t, j);
                    i2 = i + iZze;
                    break;
                case 16:
                    i = i2 * 53;
                    iZze = zzfyw.zze(zzgbi.zzf(t, j));
                    i2 = i + iZze;
                    break;
                case 17:
                    Object objZzn2 = zzgbi.zzn(t, j);
                    if (objZzn2 != null) {
                        iHashCode = objZzn2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    iZze = zzgbi.zzn(t, j).hashCode();
                    i2 = i + iZze;
                    break;
                case 50:
                    i = i2 * 53;
                    iZze = zzgbi.zzn(t, j).hashCode();
                    i2 = i + iZze;
                    break;
                case 51:
                    if (zzQ(t, i4, i3)) {
                        i = i2 * 53;
                        iZze = zzfyw.zze(Double.doubleToLongBits(zzH(t, j)));
                        i2 = i + iZze;
                    }
                    break;
                case 52:
                    if (zzQ(t, i4, i3)) {
                        i = i2 * 53;
                        iZze = Float.floatToIntBits(zzI(t, j));
                        i2 = i + iZze;
                    }
                    break;
                case 53:
                    if (zzQ(t, i4, i3)) {
                        i = i2 * 53;
                        iZze = zzfyw.zze(zzK(t, j));
                        i2 = i + iZze;
                    }
                    break;
                case 54:
                    if (zzQ(t, i4, i3)) {
                        i = i2 * 53;
                        iZze = zzfyw.zze(zzK(t, j));
                        i2 = i + iZze;
                    }
                    break;
                case 55:
                    if (zzQ(t, i4, i3)) {
                        i = i2 * 53;
                        iZze = zzJ(t, j);
                        i2 = i + iZze;
                    }
                    break;
                case 56:
                    if (zzQ(t, i4, i3)) {
                        i = i2 * 53;
                        iZze = zzfyw.zze(zzK(t, j));
                        i2 = i + iZze;
                    }
                    break;
                case 57:
                    if (zzQ(t, i4, i3)) {
                        i = i2 * 53;
                        iZze = zzJ(t, j);
                        i2 = i + iZze;
                    }
                    break;
                case 58:
                    if (zzQ(t, i4, i3)) {
                        i = i2 * 53;
                        iZze = zzfyw.zzf(zzL(t, j));
                        i2 = i + iZze;
                    }
                    break;
                case 59:
                    if (zzQ(t, i4, i3)) {
                        i = i2 * 53;
                        iZze = ((String) zzgbi.zzn(t, j)).hashCode();
                        i2 = i + iZze;
                    }
                    break;
                case 60:
                    if (zzQ(t, i4, i3)) {
                        i = i2 * 53;
                        iZze = zzgbi.zzn(t, j).hashCode();
                        i2 = i + iZze;
                    }
                    break;
                case 61:
                    if (zzQ(t, i4, i3)) {
                        i = i2 * 53;
                        iZze = zzgbi.zzn(t, j).hashCode();
                        i2 = i + iZze;
                    }
                    break;
                case 62:
                    if (zzQ(t, i4, i3)) {
                        i = i2 * 53;
                        iZze = zzJ(t, j);
                        i2 = i + iZze;
                    }
                    break;
                case 63:
                    if (zzQ(t, i4, i3)) {
                        i = i2 * 53;
                        iZze = zzJ(t, j);
                        i2 = i + iZze;
                    }
                    break;
                case 64:
                    if (zzQ(t, i4, i3)) {
                        i = i2 * 53;
                        iZze = zzJ(t, j);
                        i2 = i + iZze;
                    }
                    break;
                case 65:
                    if (zzQ(t, i4, i3)) {
                        i = i2 * 53;
                        iZze = zzfyw.zze(zzK(t, j));
                        i2 = i + iZze;
                    }
                    break;
                case 66:
                    if (zzQ(t, i4, i3)) {
                        i = i2 * 53;
                        iZze = zzJ(t, j);
                        i2 = i + iZze;
                    }
                    break;
                case 67:
                    if (zzQ(t, i4, i3)) {
                        i = i2 * 53;
                        iZze = zzfyw.zze(zzK(t, j));
                        i2 = i + iZze;
                    }
                    break;
                case 68:
                    if (zzQ(t, i4, i3)) {
                        i = i2 * 53;
                        iZze = zzgbi.zzn(t, j).hashCode();
                        i2 = i + iZze;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.zzo.zzj(t).hashCode();
        if (!this.zzh) {
            return iHashCode2;
        }
        this.zzp.zzb(t);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgak
    public final void zzd(T t, T t2) {
        if (t2 == null) {
            throw null;
        }
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzD = zzD(i);
            long j = 1048575 & iZzD;
            int i2 = this.zzc[i];
            switch (zzF(iZzD)) {
                case 0:
                    if (zzO(t2, i)) {
                        zzgbi.zzm(t, j, zzgbi.zzl(t2, j));
                        zzP(t, i);
                    }
                    break;
                case 1:
                    if (zzO(t2, i)) {
                        zzgbi.zzk(t, j, zzgbi.zzj(t2, j));
                        zzP(t, i);
                    }
                    break;
                case 2:
                    if (zzO(t2, i)) {
                        zzgbi.zzg(t, j, zzgbi.zzf(t2, j));
                        zzP(t, i);
                    }
                    break;
                case 3:
                    if (zzO(t2, i)) {
                        zzgbi.zzg(t, j, zzgbi.zzf(t2, j));
                        zzP(t, i);
                    }
                    break;
                case 4:
                    if (zzO(t2, i)) {
                        zzgbi.zze(t, j, zzgbi.zzd(t2, j));
                        zzP(t, i);
                    }
                    break;
                case 5:
                    if (zzO(t2, i)) {
                        zzgbi.zzg(t, j, zzgbi.zzf(t2, j));
                        zzP(t, i);
                    }
                    break;
                case 6:
                    if (zzO(t2, i)) {
                        zzgbi.zze(t, j, zzgbi.zzd(t2, j));
                        zzP(t, i);
                    }
                    break;
                case 7:
                    if (zzO(t2, i)) {
                        zzgbi.zzi(t, j, zzgbi.zzh(t2, j));
                        zzP(t, i);
                    }
                    break;
                case 8:
                    if (zzO(t2, i)) {
                        zzgbi.zzo(t, j, zzgbi.zzn(t2, j));
                        zzP(t, i);
                    }
                    break;
                case 9:
                    zzp(t, t2, i);
                    break;
                case 10:
                    if (zzO(t2, i)) {
                        zzgbi.zzo(t, j, zzgbi.zzn(t2, j));
                        zzP(t, i);
                    }
                    break;
                case 11:
                    if (zzO(t2, i)) {
                        zzgbi.zze(t, j, zzgbi.zzd(t2, j));
                        zzP(t, i);
                    }
                    break;
                case 12:
                    if (zzO(t2, i)) {
                        zzgbi.zze(t, j, zzgbi.zzd(t2, j));
                        zzP(t, i);
                    }
                    break;
                case 13:
                    if (zzO(t2, i)) {
                        zzgbi.zze(t, j, zzgbi.zzd(t2, j));
                        zzP(t, i);
                    }
                    break;
                case 14:
                    if (zzO(t2, i)) {
                        zzgbi.zzg(t, j, zzgbi.zzf(t2, j));
                        zzP(t, i);
                    }
                    break;
                case 15:
                    if (zzO(t2, i)) {
                        zzgbi.zze(t, j, zzgbi.zzd(t2, j));
                        zzP(t, i);
                    }
                    break;
                case 16:
                    if (zzO(t2, i)) {
                        zzgbi.zzg(t, j, zzgbi.zzf(t2, j));
                        zzP(t, i);
                    }
                    break;
                case 17:
                    zzp(t, t2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzn.zzc(t, t2, j);
                    break;
                case 50:
                    zzgam.zzI(this.zzr, t, t2, j);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzQ(t2, i2, i)) {
                        zzgbi.zzo(t, j, zzgbi.zzn(t2, j));
                        zzR(t, i2, i);
                    }
                    break;
                case 60:
                    zzq(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzQ(t2, i2, i)) {
                        zzgbi.zzo(t, j, zzgbi.zzn(t2, j));
                        zzR(t, i2, i);
                    }
                    break;
                case 68:
                    zzq(t, t2, i);
                    break;
            }
        }
        zzgam.zzF(this.zzo, t, t2);
        if (this.zzh) {
            zzgam.zzE(this.zzp, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgak
    public final int zze(T t) {
        return this.zzj ? zzs(t) : zzr(t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.gms.internal.ads.zzgak
    public final void zzf(T t, zzgaf zzgafVar, zzfxy zzfxyVar) throws IOException {
        if (zzfxyVar == null) {
            throw null;
        }
        zzgay<?, ?> zzgayVar = this.zzo;
        zzfxz<?> zzfxzVar = this.zzp;
        zzfyd zzfydVarZzc = null;
        Object objZzA = null;
        while (true) {
            try {
                int iZzb = zzgafVar.zzb();
                int iZzS = zzS(iZzb);
                if (iZzS >= 0) {
                    int iZzD = zzD(iZzS);
                    try {
                        switch (zzF(iZzD)) {
                            case 0:
                                zzgbi.zzm(t, iZzD & 1048575, zzgafVar.zze());
                                zzP(t, iZzS);
                                break;
                            case 1:
                                zzgbi.zzk(t, iZzD & 1048575, zzgafVar.zzf());
                                zzP(t, iZzS);
                                break;
                            case 2:
                                zzgbi.zzg(t, iZzD & 1048575, zzgafVar.zzh());
                                zzP(t, iZzS);
                                break;
                            case 3:
                                zzgbi.zzg(t, iZzD & 1048575, zzgafVar.zzg());
                                zzP(t, iZzS);
                                break;
                            case 4:
                                zzgbi.zze(t, iZzD & 1048575, zzgafVar.zzi());
                                zzP(t, iZzS);
                                break;
                            case 5:
                                zzgbi.zzg(t, iZzD & 1048575, zzgafVar.zzj());
                                zzP(t, iZzS);
                                break;
                            case 6:
                                zzgbi.zze(t, iZzD & 1048575, zzgafVar.zzk());
                                zzP(t, iZzS);
                                break;
                            case 7:
                                zzgbi.zzi(t, iZzD & 1048575, zzgafVar.zzl());
                                zzP(t, iZzS);
                                break;
                            case 8:
                                zzC(t, iZzD, zzgafVar);
                                zzP(t, iZzS);
                                break;
                            case 9:
                                if (zzO(t, iZzS)) {
                                    long j = iZzD & 1048575;
                                    zzgbi.zzo(t, j, zzfyw.zzi(zzgbi.zzn(t, j), zzgafVar.zzo(zzw(iZzS), zzfxyVar)));
                                } else {
                                    zzgbi.zzo(t, iZzD & 1048575, zzgafVar.zzo(zzw(iZzS), zzfxyVar));
                                    zzP(t, iZzS);
                                }
                                break;
                            case 10:
                                zzgbi.zzo(t, iZzD & 1048575, zzgafVar.zzq());
                                zzP(t, iZzS);
                                break;
                            case 11:
                                zzgbi.zze(t, iZzD & 1048575, zzgafVar.zzr());
                                zzP(t, iZzS);
                                break;
                            case 12:
                                int iZzs = zzgafVar.zzs();
                                zzfyq zzfyqVarZzy = zzy(iZzS);
                                if (zzfyqVarZzy == null || zzfyqVarZzy.zza(iZzs)) {
                                    zzgbi.zze(t, iZzD & 1048575, iZzs);
                                    zzP(t, iZzS);
                                } else {
                                    objZzA = zzgam.zzH(iZzb, iZzs, objZzA, zzgayVar);
                                }
                                break;
                            case 13:
                                zzgbi.zze(t, iZzD & 1048575, zzgafVar.zzt());
                                zzP(t, iZzS);
                                break;
                            case 14:
                                zzgbi.zzg(t, iZzD & 1048575, zzgafVar.zzu());
                                zzP(t, iZzS);
                                break;
                            case 15:
                                zzgbi.zze(t, iZzD & 1048575, zzgafVar.zzv());
                                zzP(t, iZzS);
                                break;
                            case 16:
                                zzgbi.zzg(t, iZzD & 1048575, zzgafVar.zzw());
                                zzP(t, iZzS);
                                break;
                            case 17:
                                if (zzO(t, iZzS)) {
                                    long j2 = iZzD & 1048575;
                                    zzgbi.zzo(t, j2, zzfyw.zzi(zzgbi.zzn(t, j2), zzgafVar.zzp(zzw(iZzS), zzfxyVar)));
                                } else {
                                    zzgbi.zzo(t, iZzD & 1048575, zzgafVar.zzp(zzw(iZzS), zzfxyVar));
                                    zzP(t, iZzS);
                                }
                                break;
                            case 18:
                                zzgafVar.zzx(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 19:
                                zzgafVar.zzy(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 20:
                                zzgafVar.zzA(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 21:
                                zzgafVar.zzz(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 22:
                                zzgafVar.zzB(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 23:
                                zzgafVar.zzC(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 24:
                                zzgafVar.zzD(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 25:
                                zzgafVar.zzE(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 26:
                                if (zzG(iZzD)) {
                                    ((zzfxp) zzgafVar).zzF(this.zzn.zza(t, iZzD & 1048575), true);
                                } else {
                                    ((zzfxp) zzgafVar).zzF(this.zzn.zza(t, iZzD & 1048575), false);
                                }
                                break;
                            case 27:
                                zzgafVar.zzG(this.zzn.zza(t, iZzD & 1048575), zzw(iZzS), zzfxyVar);
                                break;
                            case 28:
                                zzgafVar.zzI(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 29:
                                zzgafVar.zzJ(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 30:
                                List<Integer> listZza = this.zzn.zza(t, iZzD & 1048575);
                                zzgafVar.zzK(listZza);
                                objZzA = zzgam.zzG(iZzb, listZza, zzy(iZzS), objZzA, zzgayVar);
                                break;
                            case 31:
                                zzgafVar.zzL(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 32:
                                zzgafVar.zzM(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 33:
                                zzgafVar.zzN(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 34:
                                zzgafVar.zzO(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 35:
                                zzgafVar.zzx(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 36:
                                zzgafVar.zzy(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 37:
                                zzgafVar.zzA(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 38:
                                zzgafVar.zzz(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 39:
                                zzgafVar.zzB(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 40:
                                zzgafVar.zzC(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 41:
                                zzgafVar.zzD(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 42:
                                zzgafVar.zzE(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 43:
                                zzgafVar.zzJ(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 44:
                                List<Integer> listZza2 = this.zzn.zza(t, iZzD & 1048575);
                                zzgafVar.zzK(listZza2);
                                objZzA = zzgam.zzG(iZzb, listZza2, zzy(iZzS), objZzA, zzgayVar);
                                break;
                            case 45:
                                zzgafVar.zzL(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 46:
                                zzgafVar.zzM(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 47:
                                zzgafVar.zzN(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 48:
                                zzgafVar.zzO(this.zzn.zza(t, iZzD & 1048575));
                                break;
                            case 49:
                                zzgafVar.zzH(this.zzn.zza(t, iZzD & 1048575), zzw(iZzS), zzfxyVar);
                                break;
                            case 50:
                                Object objZzx = zzx(iZzS);
                                long jZzD = zzD(iZzS) & 1048575;
                                Object objZzn = zzgbi.zzn(t, jZzD);
                                if (objZzn == null) {
                                    objZzn = zzfzo.zza().zzc();
                                    zzgbi.zzo(t, jZzD, objZzn);
                                } else if (zzfzp.zzb(objZzn)) {
                                    Object objZzc = zzfzo.zza().zzc();
                                    zzfzp.zzc(objZzc, objZzn);
                                    zzgbi.zzo(t, jZzD, objZzc);
                                    objZzn = objZzc;
                                }
                                throw null;
                            case 51:
                                zzgbi.zzo(t, iZzD & 1048575, Double.valueOf(zzgafVar.zze()));
                                zzR(t, iZzb, iZzS);
                                break;
                            case 52:
                                zzgbi.zzo(t, iZzD & 1048575, Float.valueOf(zzgafVar.zzf()));
                                zzR(t, iZzb, iZzS);
                                break;
                            case 53:
                                zzgbi.zzo(t, iZzD & 1048575, Long.valueOf(zzgafVar.zzh()));
                                zzR(t, iZzb, iZzS);
                                break;
                            case 54:
                                zzgbi.zzo(t, iZzD & 1048575, Long.valueOf(zzgafVar.zzg()));
                                zzR(t, iZzb, iZzS);
                                break;
                            case 55:
                                zzgbi.zzo(t, iZzD & 1048575, Integer.valueOf(zzgafVar.zzi()));
                                zzR(t, iZzb, iZzS);
                                break;
                            case 56:
                                zzgbi.zzo(t, iZzD & 1048575, Long.valueOf(zzgafVar.zzj()));
                                zzR(t, iZzb, iZzS);
                                break;
                            case 57:
                                zzgbi.zzo(t, iZzD & 1048575, Integer.valueOf(zzgafVar.zzk()));
                                zzR(t, iZzb, iZzS);
                                break;
                            case 58:
                                zzgbi.zzo(t, iZzD & 1048575, Boolean.valueOf(zzgafVar.zzl()));
                                zzR(t, iZzb, iZzS);
                                break;
                            case 59:
                                zzC(t, iZzD, zzgafVar);
                                zzR(t, iZzb, iZzS);
                                break;
                            case 60:
                                if (zzQ(t, iZzb, iZzS)) {
                                    long j3 = iZzD & 1048575;
                                    zzgbi.zzo(t, j3, zzfyw.zzi(zzgbi.zzn(t, j3), zzgafVar.zzo(zzw(iZzS), zzfxyVar)));
                                } else {
                                    zzgbi.zzo(t, iZzD & 1048575, zzgafVar.zzo(zzw(iZzS), zzfxyVar));
                                    zzP(t, iZzS);
                                }
                                zzR(t, iZzb, iZzS);
                                break;
                            case 61:
                                zzgbi.zzo(t, iZzD & 1048575, zzgafVar.zzq());
                                zzR(t, iZzb, iZzS);
                                break;
                            case 62:
                                zzgbi.zzo(t, iZzD & 1048575, Integer.valueOf(zzgafVar.zzr()));
                                zzR(t, iZzb, iZzS);
                                break;
                            case 63:
                                int iZzs2 = zzgafVar.zzs();
                                zzfyq zzfyqVarZzy2 = zzy(iZzS);
                                if (zzfyqVarZzy2 == null || zzfyqVarZzy2.zza(iZzs2)) {
                                    zzgbi.zzo(t, iZzD & 1048575, Integer.valueOf(iZzs2));
                                    zzR(t, iZzb, iZzS);
                                } else {
                                    objZzA = zzgam.zzH(iZzb, iZzs2, objZzA, zzgayVar);
                                }
                                break;
                            case 64:
                                zzgbi.zzo(t, iZzD & 1048575, Integer.valueOf(zzgafVar.zzt()));
                                zzR(t, iZzb, iZzS);
                                break;
                            case 65:
                                zzgbi.zzo(t, iZzD & 1048575, Long.valueOf(zzgafVar.zzu()));
                                zzR(t, iZzb, iZzS);
                                break;
                            case 66:
                                zzgbi.zzo(t, iZzD & 1048575, Integer.valueOf(zzgafVar.zzv()));
                                zzR(t, iZzb, iZzS);
                                break;
                            case 67:
                                zzgbi.zzo(t, iZzD & 1048575, Long.valueOf(zzgafVar.zzw()));
                                zzR(t, iZzb, iZzS);
                                break;
                            case 68:
                                zzgbi.zzo(t, iZzD & 1048575, zzgafVar.zzp(zzw(iZzS), zzfxyVar));
                                zzR(t, iZzb, iZzS);
                                break;
                            default:
                                if (objZzA == null) {
                                    objZzA = zzgayVar.zzg();
                                }
                                if (!zzgayVar.zzn((Object) objZzA, zzgafVar)) {
                                    for (int i = this.zzl; i < this.zzm; i++) {
                                        objZzA = zzA(t, this.zzk[i], objZzA, zzgayVar);
                                    }
                                    if (objZzA != null) {
                                        zzgayVar.zzl(t, (Object) objZzA);
                                        return;
                                    }
                                    return;
                                }
                                break;
                                break;
                        }
                    } catch (zzfyx unused) {
                        zzgayVar.zza(zzgafVar);
                        if (objZzA == null) {
                            objZzA = zzgayVar.zzk(t);
                        }
                        if (!zzgayVar.zzn((Object) objZzA, zzgafVar)) {
                            for (int i2 = this.zzl; i2 < this.zzm; i2++) {
                                objZzA = zzA(t, this.zzk[i2], objZzA, zzgayVar);
                            }
                            if (objZzA != null) {
                                zzgayVar.zzl(t, (Object) objZzA);
                                return;
                            }
                            return;
                        }
                    }
                } else {
                    if (iZzb == Integer.MAX_VALUE) {
                        for (int i3 = this.zzl; i3 < this.zzm; i3++) {
                            objZzA = zzA(t, this.zzk[i3], objZzA, zzgayVar);
                        }
                        if (objZzA != null) {
                            zzgayVar.zzl(t, (Object) objZzA);
                            return;
                        }
                        return;
                    }
                    Object objZzf = !this.zzh ? null : zzfxzVar.zzf(zzfxyVar, this.zzg, iZzb);
                    if (objZzf != null) {
                        if (zzfydVarZzc == null) {
                            zzfydVarZzc = zzfxzVar.zzc(t);
                        }
                        zzfyd zzfydVar = zzfydVarZzc;
                        objZzA = zzfxzVar.zze(zzgafVar, objZzf, zzfxyVar, zzfydVar, objZzA, zzgayVar);
                        zzfydVarZzc = zzfydVar;
                    } else {
                        zzgayVar.zza(zzgafVar);
                        if (objZzA == null) {
                            objZzA = zzgayVar.zzk(t);
                        }
                        if (!zzgayVar.zzn((Object) objZzA, zzgafVar)) {
                            for (int i4 = this.zzl; i4 < this.zzm; i4++) {
                                objZzA = zzA(t, this.zzk[i4], objZzA, zzgayVar);
                            }
                            if (objZzA != null) {
                                zzgayVar.zzl(t, (Object) objZzA);
                                return;
                            }
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                for (int i5 = this.zzl; i5 < this.zzm; i5++) {
                    objZzA = zzA(t, this.zzk[i5], objZzA, zzgayVar);
                }
                if (objZzA != null) {
                    zzgayVar.zzl(t, (Object) objZzA);
                }
                throw th;
            }
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11581. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    final int zzh(T r29, byte[] r30, int r31, int r32, int r33, com.google.android.gms.internal.ads.zzfww r34) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1158
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfzx.zzh(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.ads.zzfww):int");
    }

    @Override // com.google.android.gms.internal.ads.zzgak
    public final void zzi(T t, byte[] bArr, int i, int i2, zzfww zzfwwVar) throws IOException {
        if (this.zzj) {
            zzz(t, bArr, i, i2, zzfwwVar);
        } else {
            zzh(t, bArr, i, i2, 0, zzfwwVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgak
    public final void zzj(T t) {
        int i;
        int i2 = this.zzl;
        while (true) {
            i = this.zzm;
            if (i2 >= i) {
                break;
            }
            long jZzD = zzD(this.zzk[i2]) & 1048575;
            Object objZzn = zzgbi.zzn(t, jZzD);
            if (objZzn != null) {
                ((zzfzo) objZzn).zzd();
                zzgbi.zzo(t, jZzD, objZzn);
            }
            i2++;
        }
        int length = this.zzk.length;
        while (i < length) {
            this.zzn.zzb(t, this.zzk[i]);
            i++;
        }
        this.zzo.zzm(t);
        if (this.zzh) {
            this.zzp.zzd(t);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00af  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c5 A[LOOP:1: B:45:0x00b4->B:50:0x00c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzgak
    public final boolean zzk(T t) {
        int i;
        int i2;
        List list;
        zzgak zzgakVarZzw;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.zzl) {
            int i7 = this.zzk[i6];
            int i8 = this.zzc[i7];
            int iZzD = zzD(i7);
            int i9 = this.zzc[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = zzb.getInt(t, i10);
                }
                i2 = i5;
                i = i10;
            } else {
                i = i4;
                i2 = i5;
            }
            if ((268435456 & iZzD) != 0 && !zzN(t, i7, i, i2, i11)) {
                return false;
            }
            int iZzF = zzF(iZzD);
            if (iZzF == 9 || iZzF == 17) {
                if (zzN(t, i7, i, i2, i11) && !zzB(t, iZzD, zzw(i7))) {
                    return false;
                }
            } else if (iZzF == 27) {
                list = (List) zzgbi.zzn(t, iZzD & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzgakVarZzw = zzw(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!zzgakVarZzw.zzk(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iZzF == 60 || iZzF == 68) {
                if (zzQ(t, i8, i7) && !zzB(t, iZzD, zzw(i7))) {
                    return false;
                }
            } else if (iZzF == 49) {
                list = (List) zzgbi.zzn(t, iZzD & 1048575);
                if (list.isEmpty()) {
                    zzgakVarZzw = zzw(i7);
                    while (i3 < list.size()) {
                        if (!zzgakVarZzw.zzk(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzF == 50 && !((zzfzo) zzgbi.zzn(t, iZzD & 1048575)).isEmpty()) {
                throw null;
            }
            i6++;
            i4 = i;
            i5 = i2;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzp.zzb(t);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgak
    public final void zzn(T t, zzfxu zzfxuVar) throws IOException {
        if (!this.zzj) {
            zzV(t, zzfxuVar);
            return;
        }
        if (this.zzh) {
            this.zzp.zzb(t);
            throw null;
        }
        int length = this.zzc.length;
        for (int i = 0; i < length; i += 3) {
            int iZzD = zzD(i);
            int i2 = this.zzc[i];
            switch (zzF(iZzD)) {
                case 0:
                    if (zzO(t, i)) {
                        zzfxuVar.zzf(i2, zzgbi.zzl(t, iZzD & 1048575));
                    }
                    break;
                case 1:
                    if (zzO(t, i)) {
                        zzfxuVar.zze(i2, zzgbi.zzj(t, iZzD & 1048575));
                    }
                    break;
                case 2:
                    if (zzO(t, i)) {
                        zzfxuVar.zzc(i2, zzgbi.zzf(t, iZzD & 1048575));
                    }
                    break;
                case 3:
                    if (zzO(t, i)) {
                        zzfxuVar.zzh(i2, zzgbi.zzf(t, iZzD & 1048575));
                    }
                    break;
                case 4:
                    if (zzO(t, i)) {
                        zzfxuVar.zzi(i2, zzgbi.zzd(t, iZzD & 1048575));
                    }
                    break;
                case 5:
                    if (zzO(t, i)) {
                        zzfxuVar.zzj(i2, zzgbi.zzf(t, iZzD & 1048575));
                    }
                    break;
                case 6:
                    if (zzO(t, i)) {
                        zzfxuVar.zzk(i2, zzgbi.zzd(t, iZzD & 1048575));
                    }
                    break;
                case 7:
                    if (zzO(t, i)) {
                        zzfxuVar.zzl(i2, zzgbi.zzh(t, iZzD & 1048575));
                    }
                    break;
                case 8:
                    if (zzO(t, i)) {
                        zzX(i2, zzgbi.zzn(t, iZzD & 1048575), zzfxuVar);
                    }
                    break;
                case 9:
                    if (zzO(t, i)) {
                        zzfxuVar.zzr(i2, zzgbi.zzn(t, iZzD & 1048575), zzw(i));
                    }
                    break;
                case 10:
                    if (zzO(t, i)) {
                        zzfxuVar.zzn(i2, (zzfxj) zzgbi.zzn(t, iZzD & 1048575));
                    }
                    break;
                case 11:
                    if (zzO(t, i)) {
                        zzfxuVar.zzo(i2, zzgbi.zzd(t, iZzD & 1048575));
                    }
                    break;
                case 12:
                    if (zzO(t, i)) {
                        zzfxuVar.zzg(i2, zzgbi.zzd(t, iZzD & 1048575));
                    }
                    break;
                case 13:
                    if (zzO(t, i)) {
                        zzfxuVar.zzb(i2, zzgbi.zzd(t, iZzD & 1048575));
                    }
                    break;
                case 14:
                    if (zzO(t, i)) {
                        zzfxuVar.zzd(i2, zzgbi.zzf(t, iZzD & 1048575));
                    }
                    break;
                case 15:
                    if (zzO(t, i)) {
                        zzfxuVar.zzp(i2, zzgbi.zzd(t, iZzD & 1048575));
                    }
                    break;
                case 16:
                    if (zzO(t, i)) {
                        zzfxuVar.zzq(i2, zzgbi.zzf(t, iZzD & 1048575));
                    }
                    break;
                case 17:
                    if (zzO(t, i)) {
                        zzfxuVar.zzs(i2, zzgbi.zzn(t, iZzD & 1048575), zzw(i));
                    }
                    break;
                case 18:
                    zzgam.zzJ(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, false);
                    break;
                case 19:
                    zzgam.zzK(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, false);
                    break;
                case 20:
                    zzgam.zzL(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, false);
                    break;
                case 21:
                    zzgam.zzM(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, false);
                    break;
                case 22:
                    zzgam.zzQ(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, false);
                    break;
                case 23:
                    zzgam.zzO(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, false);
                    break;
                case 24:
                    zzgam.zzT(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, false);
                    break;
                case 25:
                    zzgam.zzW(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, false);
                    break;
                case 26:
                    zzgam.zzX(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar);
                    break;
                case 27:
                    zzgam.zzZ(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, zzw(i));
                    break;
                case 28:
                    zzgam.zzY(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar);
                    break;
                case 29:
                    zzgam.zzR(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, false);
                    break;
                case 30:
                    zzgam.zzV(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, false);
                    break;
                case 31:
                    zzgam.zzU(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, false);
                    break;
                case 32:
                    zzgam.zzP(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, false);
                    break;
                case 33:
                    zzgam.zzS(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, false);
                    break;
                case 34:
                    zzgam.zzN(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, false);
                    break;
                case 35:
                    zzgam.zzJ(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, true);
                    break;
                case 36:
                    zzgam.zzK(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, true);
                    break;
                case 37:
                    zzgam.zzL(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, true);
                    break;
                case 38:
                    zzgam.zzM(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, true);
                    break;
                case 39:
                    zzgam.zzQ(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, true);
                    break;
                case 40:
                    zzgam.zzO(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, true);
                    break;
                case 41:
                    zzgam.zzT(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, true);
                    break;
                case 42:
                    zzgam.zzW(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, true);
                    break;
                case 43:
                    zzgam.zzR(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, true);
                    break;
                case 44:
                    zzgam.zzV(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, true);
                    break;
                case 45:
                    zzgam.zzU(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, true);
                    break;
                case 46:
                    zzgam.zzP(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, true);
                    break;
                case 47:
                    zzgam.zzS(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, true);
                    break;
                case 48:
                    zzgam.zzN(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, true);
                    break;
                case 49:
                    zzgam.zzaa(this.zzc[i], (List) zzgbi.zzn(t, iZzD & 1048575), zzfxuVar, zzw(i));
                    break;
                case 50:
                    zzW(zzfxuVar, i2, zzgbi.zzn(t, iZzD & 1048575), i);
                    break;
                case 51:
                    if (zzQ(t, i2, i)) {
                        zzfxuVar.zzf(i2, zzH(t, iZzD & 1048575));
                    }
                    break;
                case 52:
                    if (zzQ(t, i2, i)) {
                        zzfxuVar.zze(i2, zzI(t, iZzD & 1048575));
                    }
                    break;
                case 53:
                    if (zzQ(t, i2, i)) {
                        zzfxuVar.zzc(i2, zzK(t, iZzD & 1048575));
                    }
                    break;
                case 54:
                    if (zzQ(t, i2, i)) {
                        zzfxuVar.zzh(i2, zzK(t, iZzD & 1048575));
                    }
                    break;
                case 55:
                    if (zzQ(t, i2, i)) {
                        zzfxuVar.zzi(i2, zzJ(t, iZzD & 1048575));
                    }
                    break;
                case 56:
                    if (zzQ(t, i2, i)) {
                        zzfxuVar.zzj(i2, zzK(t, iZzD & 1048575));
                    }
                    break;
                case 57:
                    if (zzQ(t, i2, i)) {
                        zzfxuVar.zzk(i2, zzJ(t, iZzD & 1048575));
                    }
                    break;
                case 58:
                    if (zzQ(t, i2, i)) {
                        zzfxuVar.zzl(i2, zzL(t, iZzD & 1048575));
                    }
                    break;
                case 59:
                    if (zzQ(t, i2, i)) {
                        zzX(i2, zzgbi.zzn(t, iZzD & 1048575), zzfxuVar);
                    }
                    break;
                case 60:
                    if (zzQ(t, i2, i)) {
                        zzfxuVar.zzr(i2, zzgbi.zzn(t, iZzD & 1048575), zzw(i));
                    }
                    break;
                case 61:
                    if (zzQ(t, i2, i)) {
                        zzfxuVar.zzn(i2, (zzfxj) zzgbi.zzn(t, iZzD & 1048575));
                    }
                    break;
                case 62:
                    if (zzQ(t, i2, i)) {
                        zzfxuVar.zzo(i2, zzJ(t, iZzD & 1048575));
                    }
                    break;
                case 63:
                    if (zzQ(t, i2, i)) {
                        zzfxuVar.zzg(i2, zzJ(t, iZzD & 1048575));
                    }
                    break;
                case 64:
                    if (zzQ(t, i2, i)) {
                        zzfxuVar.zzb(i2, zzJ(t, iZzD & 1048575));
                    }
                    break;
                case 65:
                    if (zzQ(t, i2, i)) {
                        zzfxuVar.zzd(i2, zzK(t, iZzD & 1048575));
                    }
                    break;
                case 66:
                    if (zzQ(t, i2, i)) {
                        zzfxuVar.zzp(i2, zzJ(t, iZzD & 1048575));
                    }
                    break;
                case 67:
                    if (zzQ(t, i2, i)) {
                        zzfxuVar.zzq(i2, zzK(t, iZzD & 1048575));
                    }
                    break;
                case 68:
                    if (zzQ(t, i2, i)) {
                        zzfxuVar.zzs(i2, zzgbi.zzn(t, iZzD & 1048575), zzw(i));
                    }
                    break;
            }
        }
        zzgay<?, ?> zzgayVar = this.zzo;
        zzgayVar.zzr(zzgayVar.zzj(t), zzfxuVar);
    }
}
