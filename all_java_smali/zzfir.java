package com.google.android.gms.internal.ads;

import com.ironsource.sdk.constants.Constants;
import java.util.Arrays;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzfir<K, V> extends zzfhd<K, V> {
    static final zzfhd<Object, Object> zza = new zzfir(null, new Object[0], 0);
    final transient Object[] zzb;
    private final transient Object zzc;
    private final transient int zzd;

    private zzfir(Object obj, Object[] objArr, int i) {
        this.zzc = obj;
        this.zzb = objArr;
        this.zzd = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int[]] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v0, types: [int] */
    static <K, V> zzfir<K, V> zzj(int i, Object[] objArr) {
        byte[] bArr;
        int i2;
        int i3;
        int i4;
        if (i == 0) {
            return (zzfir) zza;
        }
        ?? r0 = 0;
        int i5 = 0;
        if (i == 1) {
            zzfga.zza(objArr[0], objArr[1]);
            return new zzfir<>(null, objArr, 1);
        }
        zzfes.zzf(i, objArr.length >> 1, "index");
        int iZzj = zzfhj.zzj(i);
        if (i == 1) {
            zzfga.zza(objArr[0], objArr[1]);
        } else {
            int i6 = iZzj - 1;
            if (iZzj <= 128) {
                bArr = new byte[iZzj];
                Arrays.fill(bArr, (byte) -1);
                while (i5 < i) {
                    int i7 = i5 + i5;
                    Object obj = objArr[i7];
                    Object obj2 = objArr[i7 ^ 1];
                    zzfga.zza(obj, obj2);
                    int iZza = zzfgr.zza(obj.hashCode());
                    while (true) {
                        i4 = iZza & i6;
                        int i8 = bArr[i4] & 255;
                        if (i8 == 255) {
                            break;
                        }
                        if (objArr[i8].equals(obj)) {
                            throw zzk(obj, obj2, objArr, i8);
                        }
                        iZza = i4 + 1;
                    }
                    bArr[i4] = (byte) i7;
                    i5++;
                }
            } else if (iZzj <= 32768) {
                bArr = new short[iZzj];
                Arrays.fill(bArr, (short) -1);
                while (i5 < i) {
                    int i9 = i5 + i5;
                    Object obj3 = objArr[i9];
                    Object obj4 = objArr[i9 ^ 1];
                    zzfga.zza(obj3, obj4);
                    int iZza2 = zzfgr.zza(obj3.hashCode());
                    while (true) {
                        i3 = iZza2 & i6;
                        char c = (char) bArr[i3];
                        if (c == 65535) {
                            break;
                        }
                        if (objArr[c].equals(obj3)) {
                            throw zzk(obj3, obj4, objArr, c);
                        }
                        iZza2 = i3 + 1;
                    }
                    bArr[i3] = (short) i9;
                    i5++;
                }
            } else {
                bArr = new int[iZzj];
                Arrays.fill((int[]) bArr, -1);
                while (i5 < i) {
                    int i10 = i5 + i5;
                    Object obj5 = objArr[i10];
                    Object obj6 = objArr[i10 ^ 1];
                    zzfga.zza(obj5, obj6);
                    int iZza3 = zzfgr.zza(obj5.hashCode());
                    while (true) {
                        i2 = iZza3 & i6;
                        ?? r8 = bArr[i2];
                        if (r8 == -1) {
                            break;
                        }
                        if (objArr[r8].equals(obj5)) {
                            throw zzk(obj5, obj6, objArr, r8);
                        }
                        iZza3 = i2 + 1;
                    }
                    bArr[i2] = i10;
                    i5++;
                }
            }
            r0 = bArr;
        }
        return new zzfir<>(r0, objArr, i);
    }

    private static IllegalArgumentException zzk(Object obj, Object obj2, Object[] objArr, int i) {
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(obj2);
        String strValueOf3 = String.valueOf(objArr[i]);
        String strValueOf4 = String.valueOf(objArr[i ^ 1]);
        int length = String.valueOf(strValueOf).length();
        int length2 = String.valueOf(strValueOf2).length();
        StringBuilder sb = new StringBuilder(length + 39 + length2 + String.valueOf(strValueOf3).length() + String.valueOf(strValueOf4).length());
        sb.append("Multiple entries with same key: ");
        sb.append(strValueOf);
        sb.append(Constants.RequestParameters.EQUAL);
        sb.append(strValueOf2);
        sb.append(" and ");
        sb.append(strValueOf3);
        sb.append(Constants.RequestParameters.EQUAL);
        sb.append(strValueOf4);
        return new IllegalArgumentException(sb.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzfhd, java.util.Map
    @NullableDecl
    public final V get(@NullableDecl Object obj) {
        Object obj2 = this.zzc;
        Object[] objArr = this.zzb;
        int i = this.zzd;
        if (obj == null) {
            return null;
        }
        if (i == 1) {
            if (objArr[0].equals(obj)) {
                return (V) objArr[1];
            }
            return null;
        }
        if (obj2 == null) {
            return null;
        }
        if (obj2 instanceof byte[]) {
            byte[] bArr = (byte[]) obj2;
            int length = bArr.length - 1;
            int iZza = zzfgr.zza(obj.hashCode());
            while (true) {
                int i2 = iZza & length;
                int i3 = bArr[i2] & 255;
                if (i3 == 255) {
                    return null;
                }
                if (objArr[i3].equals(obj)) {
                    return (V) objArr[i3 ^ 1];
                }
                iZza = i2 + 1;
            }
        } else if (obj2 instanceof short[]) {
            short[] sArr = (short[]) obj2;
            int length2 = sArr.length - 1;
            int iZza2 = zzfgr.zza(obj.hashCode());
            while (true) {
                int i4 = iZza2 & length2;
                char c = (char) sArr[i4];
                if (c == 65535) {
                    return null;
                }
                if (objArr[c].equals(obj)) {
                    return (V) objArr[c ^ 1];
                }
                iZza2 = i4 + 1;
            }
        } else {
            int[] iArr = (int[]) obj2;
            int length3 = iArr.length - 1;
            int iZza3 = zzfgr.zza(obj.hashCode());
            while (true) {
                int i5 = iZza3 & length3;
                int i6 = iArr[i5];
                if (i6 == -1) {
                    return null;
                }
                if (objArr[i6].equals(obj)) {
                    return (V) objArr[i6 ^ 1];
                }
                iZza3 = i5 + 1;
            }
        }
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzfhd
    final zzfhj<Map.Entry<K, V>> zzf() {
        return new zzfio(this, this.zzb, 0, this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzfhd
    final zzfhj<K> zzg() {
        return new zzfip(this, new zzfiq(this.zzb, 0, this.zzd));
    }

    @Override // com.google.android.gms.internal.ads.zzfhd
    final zzfgu<V> zzi() {
        return new zzfiq(this.zzb, 1, this.zzd);
    }
}
