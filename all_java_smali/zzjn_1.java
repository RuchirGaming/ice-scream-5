package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzjn<T> implements zzkb<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzkz.zzc();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzjj zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final boolean zzk;
    private final int[] zzl;
    private final int zzm;
    private final int zzn;
    private final zzjr zzo;
    private final zzit zzp;
    private final zzkt<?, ?> zzq;
    private final zzhn<?> zzr;
    private final zzjc zzs;

    private zzjn(int[] iArr, Object[] objArr, int i, int i2, zzjj zzjjVar, boolean z, boolean z2, int[] iArr2, int i3, int i4, zzjr zzjrVar, zzit zzitVar, zzkt<?, ?> zzktVar, zzhn<?> zzhnVar, zzjc zzjcVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzjjVar instanceof zzhy;
        this.zzj = z;
        this.zzh = zzhnVar != null && zzhnVar.zza(zzjjVar);
        this.zzk = false;
        this.zzl = iArr2;
        this.zzm = i3;
        this.zzn = i4;
        this.zzo = zzjrVar;
        this.zzp = zzitVar;
        this.zzq = zzktVar;
        this.zzr = zzhnVar;
        this.zzg = zzjjVar;
        this.zzs = zzjcVar;
    }

    private static boolean zzf(int i) {
        return (i & 536870912) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:163:0x033a  */
    /* JADX WARN: Code duplicated, block: B:177:0x038c  */
    /* JADX WARN: Code duplicated, block: B:180:0x039c  */
    static <T> zzjn<T> zza(Class<T> cls, zzjh zzjhVar, zzjr zzjrVar, zzit zzitVar, zzkt<?, ?> zzktVar, zzhn<?> zzhnVar, zzjc zzjcVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int iCharAt5;
        int i2;
        int[] iArr;
        int i3;
        char cCharAt;
        int i4;
        char cCharAt2;
        int i5;
        char cCharAt3;
        int i6;
        char cCharAt4;
        int i7;
        char cCharAt5;
        int i8;
        char cCharAt6;
        int i9;
        char cCharAt7;
        int i10;
        char cCharAt8;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i16;
        int i17;
        Field fieldZza;
        int i18;
        char cCharAt9;
        int i19;
        int i20;
        Field fieldZza2;
        Field fieldZza3;
        int i21;
        char cCharAt10;
        int i22;
        char cCharAt11;
        int i23;
        char cCharAt12;
        int i24;
        char cCharAt13;
        if (zzjhVar instanceof zzjz) {
            zzjz zzjzVar = (zzjz) zzjhVar;
            int i25 = 0;
            boolean z = zzjzVar.zza() == zzju.zzb;
            String strZzd = zzjzVar.zzd();
            int length = strZzd.length();
            if (strZzd.charAt(0) >= 55296) {
                int i26 = 1;
                while (true) {
                    i = i26 + 1;
                    if (strZzd.charAt(i26) < 55296) {
                        break;
                    }
                    i26 = i;
                }
            } else {
                i = 1;
            }
            int i27 = i + 1;
            int iCharAt6 = strZzd.charAt(i);
            if (iCharAt6 >= 55296) {
                int i28 = iCharAt6 & 8191;
                int i29 = 13;
                while (true) {
                    i24 = i27 + 1;
                    cCharAt13 = strZzd.charAt(i27);
                    if (cCharAt13 < 55296) {
                        break;
                    }
                    i28 |= (cCharAt13 & 8191) << i29;
                    i29 += 13;
                    i27 = i24;
                }
                iCharAt6 = i28 | (cCharAt13 << i29);
                i27 = i24;
            }
            if (iCharAt6 == 0) {
                iArr = zza;
                i2 = 0;
                iCharAt = 0;
                iCharAt2 = 0;
                iCharAt3 = 0;
                iCharAt4 = 0;
                iCharAt5 = 0;
            } else {
                int i30 = i27 + 1;
                int iCharAt7 = strZzd.charAt(i27);
                if (iCharAt7 >= 55296) {
                    int i31 = iCharAt7 & 8191;
                    int i32 = 13;
                    while (true) {
                        i10 = i30 + 1;
                        cCharAt8 = strZzd.charAt(i30);
                        if (cCharAt8 < 55296) {
                            break;
                        }
                        i31 |= (cCharAt8 & 8191) << i32;
                        i32 += 13;
                        i30 = i10;
                    }
                    iCharAt7 = i31 | (cCharAt8 << i32);
                    i30 = i10;
                }
                int i33 = i30 + 1;
                int iCharAt8 = strZzd.charAt(i30);
                if (iCharAt8 >= 55296) {
                    int i34 = iCharAt8 & 8191;
                    int i35 = 13;
                    while (true) {
                        i9 = i33 + 1;
                        cCharAt7 = strZzd.charAt(i33);
                        if (cCharAt7 < 55296) {
                            break;
                        }
                        i34 |= (cCharAt7 & 8191) << i35;
                        i35 += 13;
                        i33 = i9;
                    }
                    iCharAt8 = i34 | (cCharAt7 << i35);
                    i33 = i9;
                }
                int i36 = i33 + 1;
                iCharAt = strZzd.charAt(i33);
                if (iCharAt >= 55296) {
                    int i37 = iCharAt & 8191;
                    int i38 = 13;
                    while (true) {
                        i8 = i36 + 1;
                        cCharAt6 = strZzd.charAt(i36);
                        if (cCharAt6 < 55296) {
                            break;
                        }
                        i37 |= (cCharAt6 & 8191) << i38;
                        i38 += 13;
                        i36 = i8;
                    }
                    iCharAt = i37 | (cCharAt6 << i38);
                    i36 = i8;
                }
                int i39 = i36 + 1;
                iCharAt2 = strZzd.charAt(i36);
                if (iCharAt2 >= 55296) {
                    int i40 = iCharAt2 & 8191;
                    int i41 = 13;
                    while (true) {
                        i7 = i39 + 1;
                        cCharAt5 = strZzd.charAt(i39);
                        if (cCharAt5 < 55296) {
                            break;
                        }
                        i40 |= (cCharAt5 & 8191) << i41;
                        i41 += 13;
                        i39 = i7;
                    }
                    iCharAt2 = i40 | (cCharAt5 << i41);
                    i39 = i7;
                }
                int i42 = i39 + 1;
                iCharAt3 = strZzd.charAt(i39);
                if (iCharAt3 >= 55296) {
                    int i43 = iCharAt3 & 8191;
                    int i44 = 13;
                    while (true) {
                        i6 = i42 + 1;
                        cCharAt4 = strZzd.charAt(i42);
                        if (cCharAt4 < 55296) {
                            break;
                        }
                        i43 |= (cCharAt4 & 8191) << i44;
                        i44 += 13;
                        i42 = i6;
                    }
                    iCharAt3 = i43 | (cCharAt4 << i44);
                    i42 = i6;
                }
                int i45 = i42 + 1;
                iCharAt4 = strZzd.charAt(i42);
                if (iCharAt4 >= 55296) {
                    int i46 = iCharAt4 & 8191;
                    int i47 = 13;
                    while (true) {
                        i5 = i45 + 1;
                        cCharAt3 = strZzd.charAt(i45);
                        if (cCharAt3 < 55296) {
                            break;
                        }
                        i46 |= (cCharAt3 & 8191) << i47;
                        i47 += 13;
                        i45 = i5;
                    }
                    iCharAt4 = i46 | (cCharAt3 << i47);
                    i45 = i5;
                }
                int i48 = i45 + 1;
                int iCharAt9 = strZzd.charAt(i45);
                if (iCharAt9 >= 55296) {
                    int i49 = iCharAt9 & 8191;
                    int i50 = 13;
                    while (true) {
                        i4 = i48 + 1;
                        cCharAt2 = strZzd.charAt(i48);
                        if (cCharAt2 < 55296) {
                            break;
                        }
                        i49 |= (cCharAt2 & 8191) << i50;
                        i50 += 13;
                        i48 = i4;
                    }
                    iCharAt9 = i49 | (cCharAt2 << i50);
                    i48 = i4;
                }
                int i51 = i48 + 1;
                iCharAt5 = strZzd.charAt(i48);
                if (iCharAt5 >= 55296) {
                    int i52 = iCharAt5 & 8191;
                    int i53 = i51;
                    int i54 = 13;
                    while (true) {
                        i3 = i53 + 1;
                        cCharAt = strZzd.charAt(i53);
                        if (cCharAt < 55296) {
                            break;
                        }
                        i52 |= (cCharAt & 8191) << i54;
                        i54 += 13;
                        i53 = i3;
                    }
                    iCharAt5 = i52 | (cCharAt << i54);
                    i51 = i3;
                }
                i2 = (iCharAt7 << 1) + iCharAt8;
                iArr = new int[iCharAt5 + iCharAt4 + iCharAt9];
                i25 = iCharAt7;
                i27 = i51;
            }
            Unsafe unsafe = zzb;
            Object[] objArrZze = zzjzVar.zze();
            Class<?> cls2 = zzjzVar.zzc().getClass();
            int i55 = i27;
            int[] iArr2 = new int[iCharAt3 * 3];
            Object[] objArr = new Object[iCharAt3 << 1];
            int i56 = iCharAt5 + iCharAt4;
            int i57 = i2;
            int i58 = iCharAt5;
            int i59 = i55;
            int i60 = i56;
            int i61 = 0;
            int i62 = 0;
            while (i59 < length) {
                int i63 = i59 + 1;
                int iCharAt10 = strZzd.charAt(i59);
                if (iCharAt10 >= 55296) {
                    int i64 = iCharAt10 & 8191;
                    int i65 = i63;
                    int i66 = 13;
                    while (true) {
                        i23 = i65 + 1;
                        cCharAt12 = strZzd.charAt(i65);
                        i11 = length;
                        if (cCharAt12 < 55296) {
                            break;
                        }
                        i64 |= (cCharAt12 & 8191) << i66;
                        i66 += 13;
                        i65 = i23;
                        length = i11;
                    }
                    iCharAt10 = i64 | (cCharAt12 << i66);
                    i12 = i23;
                } else {
                    i11 = length;
                    i12 = i63;
                }
                int i67 = i12 + 1;
                int iCharAt11 = strZzd.charAt(i12);
                if (iCharAt11 >= 55296) {
                    int i68 = iCharAt11 & 8191;
                    int i69 = i67;
                    int i70 = 13;
                    while (true) {
                        i22 = i69 + 1;
                        cCharAt11 = strZzd.charAt(i69);
                        i13 = iCharAt5;
                        if (cCharAt11 < 55296) {
                            break;
                        }
                        i68 |= (cCharAt11 & 8191) << i70;
                        i70 += 13;
                        i69 = i22;
                        iCharAt5 = i13;
                    }
                    iCharAt11 = i68 | (cCharAt11 << i70);
                    i14 = i22;
                } else {
                    i13 = iCharAt5;
                    i14 = i67;
                }
                int i71 = iCharAt11 & 255;
                int i72 = iCharAt2;
                if ((iCharAt11 & 1024) != 0) {
                    iArr[i61] = i62;
                    i61++;
                }
                int i73 = iCharAt;
                if (i71 >= 51) {
                    int i74 = i14 + 1;
                    int iCharAt12 = strZzd.charAt(i14);
                    char c = 55296;
                    if (iCharAt12 >= 55296) {
                        int i75 = iCharAt12 & 8191;
                        int i76 = 13;
                        while (true) {
                            i21 = i74 + 1;
                            cCharAt10 = strZzd.charAt(i74);
                            if (cCharAt10 < c) {
                                break;
                            }
                            i75 |= (cCharAt10 & 8191) << i76;
                            i76 += 13;
                            i74 = i21;
                            c = 55296;
                        }
                        iCharAt12 = i75 | (cCharAt10 << i76);
                        i74 = i21;
                    }
                    int i77 = i71 - 51;
                    int i78 = i74;
                    if (i77 == 9 || i77 == 17) {
                        i20 = 1;
                        objArr[((i62 / 3) << 1) + 1] = objArrZze[i57];
                        i57++;
                    } else {
                        if (i77 == 12 && !z) {
                            objArr[((i62 / 3) << 1) + 1] = objArrZze[i57];
                            i57++;
                        }
                        i20 = 1;
                    }
                    int i79 = iCharAt12 << i20;
                    Object obj = objArrZze[i79];
                    if (obj instanceof Field) {
                        fieldZza2 = (Field) obj;
                    } else {
                        fieldZza2 = zza(cls2, (String) obj);
                        objArrZze[i79] = fieldZza2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZza2);
                    int i80 = i79 + 1;
                    Object obj2 = objArrZze[i80];
                    if (obj2 instanceof Field) {
                        fieldZza3 = (Field) obj2;
                    } else {
                        fieldZza3 = zza(cls2, (String) obj2);
                        objArrZze[i80] = fieldZza3;
                    }
                    strZzd = strZzd;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza3);
                    z = z;
                    objArr = objArr;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i16 = i78;
                    i17 = 0;
                } else {
                    int i81 = i57 + 1;
                    Field fieldZza4 = zza(cls2, (String) objArrZze[i57]);
                    if (i71 == 9 || i71 == 17) {
                        objArr[((i62 / 3) << 1) + 1] = fieldZza4.getType();
                    } else {
                        if (i71 == 27 || i71 == 49) {
                            i19 = i81 + 1;
                            objArr[((i62 / 3) << 1) + 1] = objArrZze[i81];
                        } else {
                            if (i71 == 12 || i71 == 30 || i71 == 44) {
                                if (!z) {
                                    i19 = i81 + 1;
                                    objArr[((i62 / 3) << 1) + 1] = objArrZze[i81];
                                }
                            } else if (i71 == 50) {
                                int i82 = i58 + 1;
                                iArr[i58] = i62;
                                int i83 = (i62 / 3) << 1;
                                i19 = i81 + 1;
                                objArr[i83] = objArrZze[i81];
                                if ((iCharAt11 & 2048) != 0) {
                                    i81 = i19 + 1;
                                    objArr[i83 + 1] = objArrZze[i19];
                                    i58 = i82;
                                } else {
                                    i58 = i82;
                                }
                            }
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                            int i84 = i15;
                            if ((iCharAt11 & 4096) == 4096 || i71 > 17) {
                                iObjectFieldOffset2 = 1048575;
                                i16 = i14;
                                i17 = 0;
                            } else {
                                int i85 = i14 + 1;
                                int iCharAt13 = strZzd.charAt(i14);
                                if (iCharAt13 >= 55296) {
                                    int i86 = iCharAt13 & 8191;
                                    int i87 = 13;
                                    while (true) {
                                        i18 = i85 + 1;
                                        cCharAt9 = strZzd.charAt(i85);
                                        if (cCharAt9 < 55296) {
                                            break;
                                        }
                                        i86 |= (cCharAt9 & 8191) << i87;
                                        i87 += 13;
                                        i85 = i18;
                                    }
                                    iCharAt13 = i86 | (cCharAt9 << i87);
                                    i85 = i18;
                                }
                                int i88 = (i25 << 1) + (iCharAt13 / 32);
                                Object obj3 = objArrZze[i88];
                                if (obj3 instanceof Field) {
                                    fieldZza = (Field) obj3;
                                } else {
                                    fieldZza = zza(cls2, (String) obj3);
                                    objArrZze[i88] = fieldZza;
                                }
                                i17 = iCharAt13 % 32;
                                i16 = i85;
                                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza);
                            }
                            if (i71 >= 18 && i71 <= 49) {
                                iArr[i60] = iObjectFieldOffset;
                                i60++;
                            }
                            i57 = i84;
                        }
                        i15 = i19;
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                        int i89 = i15;
                        if ((iCharAt11 & 4096) == 4096) {
                            iObjectFieldOffset2 = 1048575;
                            i16 = i14;
                            i17 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i16 = i14;
                            i17 = 0;
                        }
                        if (i71 >= 18) {
                            iArr[i60] = iObjectFieldOffset;
                            i60++;
                        }
                        i57 = i89;
                    }
                    i15 = i81;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                    int i810 = i15;
                    if ((iCharAt11 & 4096) == 4096) {
                        iObjectFieldOffset2 = 1048575;
                        i16 = i14;
                        i17 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i16 = i14;
                        i17 = 0;
                    }
                    if (i71 >= 18) {
                        iArr[i60] = iObjectFieldOffset;
                        i60++;
                    }
                    i57 = i810;
                }
                int i90 = i62 + 1;
                iArr2[i62] = iCharAt10;
                int i91 = i90 + 1;
                int i92 = i25;
                iArr2[i90] = ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | (i71 << 20) | iObjectFieldOffset;
                int i93 = i91 + 1;
                iArr2[i91] = (i17 << 20) | iObjectFieldOffset2;
                i59 = i16;
                i25 = i92;
                iCharAt2 = i72;
                objArr = objArr;
                iCharAt5 = i13;
                iCharAt = i73;
                z = z;
                i62 = i93;
                length = i11;
                strZzd = strZzd;
            }
            return new zzjn<>(iArr2, objArr, iCharAt, iCharAt2, zzjzVar.zzc(), z, false, iArr, iCharAt5, i56, zzjrVar, zzitVar, zzktVar, zzhnVar, zzjcVar);
        }
        ((zzkm) zzjhVar).zza();
        int i94 = zzju.zzb;
        throw new NoSuchMethodError();
    }

    private static Field zza(Class<?> cls, String str) {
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

    @Override // com.google.android.gms.internal.measurement.zzkb
    public final T zza() {
        return (T) this.zzo.zza(this.zzg);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01c1  */
    @Override // com.google.android.gms.internal.measurement.zzkb
    public final boolean zza(T t, T t2) {
        int length = this.zzc.length;
        int i = 0;
        while (true) {
            boolean zZza = true;
            if (i < length) {
                int iZzd = zzd(i);
                long j = iZzd & 1048575;
                switch ((iZzd & 267386880) >>> 20) {
                    case 0:
                        if (!zzc(t, t2, i) || Double.doubleToLongBits(zzkz.zze(t, j)) != Double.doubleToLongBits(zzkz.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 1:
                        if (!zzc(t, t2, i) || Float.floatToIntBits(zzkz.zzd(t, j)) != Float.floatToIntBits(zzkz.zzd(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 2:
                        if (!zzc(t, t2, i) || zzkz.zzb(t, j) != zzkz.zzb(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 3:
                        if (!zzc(t, t2, i) || zzkz.zzb(t, j) != zzkz.zzb(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 4:
                        if (!zzc(t, t2, i) || zzkz.zza(t, j) != zzkz.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 5:
                        if (!zzc(t, t2, i) || zzkz.zzb(t, j) != zzkz.zzb(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 6:
                        if (!zzc(t, t2, i) || zzkz.zza(t, j) != zzkz.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 7:
                        if (!zzc(t, t2, i) || zzkz.zzc(t, j) != zzkz.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 8:
                        if (!zzc(t, t2, i) || !zzkd.zza(zzkz.zzf(t, j), zzkz.zzf(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 9:
                        if (!zzc(t, t2, i) || !zzkd.zza(zzkz.zzf(t, j), zzkz.zzf(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 10:
                        if (!zzc(t, t2, i) || !zzkd.zza(zzkz.zzf(t, j), zzkz.zzf(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 11:
                        if (!zzc(t, t2, i) || zzkz.zza(t, j) != zzkz.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 12:
                        if (!zzc(t, t2, i) || zzkz.zza(t, j) != zzkz.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 13:
                        if (!zzc(t, t2, i) || zzkz.zza(t, j) != zzkz.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 14:
                        if (!zzc(t, t2, i) || zzkz.zzb(t, j) != zzkz.zzb(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 15:
                        if (!zzc(t, t2, i) || zzkz.zza(t, j) != zzkz.zza(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 16:
                        if (!zzc(t, t2, i) || zzkz.zzb(t, j) != zzkz.zzb(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 17:
                        if (!zzc(t, t2, i) || !zzkd.zza(zzkz.zzf(t, j), zzkz.zzf(t2, j))) {
                            zZza = false;
                        }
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
                        zZza = zzkd.zza(zzkz.zzf(t, j), zzkz.zzf(t2, j));
                        break;
                    case 50:
                        zZza = zzkd.zza(zzkz.zzf(t, j), zzkz.zzf(t2, j));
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
                        long jZze = zze(i) & 1048575;
                        if (zzkz.zza(t, jZze) != zzkz.zza(t2, jZze) || !zzkd.zza(zzkz.zzf(t, j), zzkz.zzf(t2, j))) {
                            zZza = false;
                        }
                        break;
                }
                if (!zZza) {
                    return false;
                }
                i += 3;
            } else {
                if (!this.zzq.zzb(t).equals(this.zzq.zzb(t2))) {
                    return false;
                }
                if (this.zzh) {
                    return this.zzr.zza(t).equals(this.zzr.zza(t2));
                }
                return true;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzkb
    public final int zza(T t) {
        int i;
        int iZza;
        int length = this.zzc.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iZzd = zzd(i3);
            int i4 = this.zzc[i3];
            long j = 1048575 & iZzd;
            int iHashCode = 37;
            switch ((iZzd & 267386880) >>> 20) {
                case 0:
                    i = i2 * 53;
                    iZza = zzia.zza(Double.doubleToLongBits(zzkz.zze(t, j)));
                    i2 = i + iZza;
                    break;
                case 1:
                    i = i2 * 53;
                    iZza = Float.floatToIntBits(zzkz.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 2:
                    i = i2 * 53;
                    iZza = zzia.zza(zzkz.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 3:
                    i = i2 * 53;
                    iZza = zzia.zza(zzkz.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 4:
                    i = i2 * 53;
                    iZza = zzkz.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 5:
                    i = i2 * 53;
                    iZza = zzia.zza(zzkz.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 6:
                    i = i2 * 53;
                    iZza = zzkz.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 7:
                    i = i2 * 53;
                    iZza = zzia.zza(zzkz.zzc(t, j));
                    i2 = i + iZza;
                    break;
                case 8:
                    i = i2 * 53;
                    iZza = ((String) zzkz.zzf(t, j)).hashCode();
                    i2 = i + iZza;
                    break;
                case 9:
                    Object objZzf = zzkz.zzf(t, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iZza = zzkz.zzf(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 11:
                    i = i2 * 53;
                    iZza = zzkz.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 12:
                    i = i2 * 53;
                    iZza = zzkz.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 13:
                    i = i2 * 53;
                    iZza = zzkz.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 14:
                    i = i2 * 53;
                    iZza = zzia.zza(zzkz.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 15:
                    i = i2 * 53;
                    iZza = zzkz.zza(t, j);
                    i2 = i + iZza;
                    break;
                case 16:
                    i = i2 * 53;
                    iZza = zzia.zza(zzkz.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 17:
                    Object objZzf2 = zzkz.zzf(t, j);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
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
                    iZza = zzkz.zzf(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 50:
                    i = i2 * 53;
                    iZza = zzkz.zzf(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 51:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzia.zza(Double.doubleToLongBits(zzb(t, j)));
                        i2 = i + iZza;
                    }
                    break;
                case 52:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = Float.floatToIntBits(zzc(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 53:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzia.zza(zze(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 54:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzia.zza(zze(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 55:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 56:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzia.zza(zze(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 57:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 58:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzia.zza(zzf(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 59:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = ((String) zzkz.zzf(t, j)).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 60:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzkz.zzf(t, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 61:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzkz.zzf(t, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 62:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 63:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 64:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 65:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzia.zza(zze(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 66:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzd(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 67:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzia.zza(zze(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 68:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzkz.zzf(t, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.zzq.zzb(t).hashCode();
        return this.zzh ? (iHashCode2 * 53) + this.zzr.zza(t).hashCode() : iHashCode2;
    }

    @Override // com.google.android.gms.internal.measurement.zzkb
    public final void zzb(T t, T t2) {
        if (t2 == null) {
            throw null;
        }
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzd = zzd(i);
            long j = 1048575 & iZzd;
            int i2 = this.zzc[i];
            switch ((iZzd & 267386880) >>> 20) {
                case 0:
                    if (zza((Object) t2, i)) {
                        zzkz.zza(t, j, zzkz.zze(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 1:
                    if (zza((Object) t2, i)) {
                        zzkz.zza((Object) t, j, zzkz.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 2:
                    if (zza((Object) t2, i)) {
                        zzkz.zza((Object) t, j, zzkz.zzb(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 3:
                    if (zza((Object) t2, i)) {
                        zzkz.zza((Object) t, j, zzkz.zzb(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 4:
                    if (zza((Object) t2, i)) {
                        zzkz.zza((Object) t, j, zzkz.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 5:
                    if (zza((Object) t2, i)) {
                        zzkz.zza((Object) t, j, zzkz.zzb(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 6:
                    if (zza((Object) t2, i)) {
                        zzkz.zza((Object) t, j, zzkz.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 7:
                    if (zza((Object) t2, i)) {
                        zzkz.zza(t, j, zzkz.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 8:
                    if (zza((Object) t2, i)) {
                        zzkz.zza(t, j, zzkz.zzf(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 9:
                    zza(t, t2, i);
                    break;
                case 10:
                    if (zza((Object) t2, i)) {
                        zzkz.zza(t, j, zzkz.zzf(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 11:
                    if (zza((Object) t2, i)) {
                        zzkz.zza((Object) t, j, zzkz.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 12:
                    if (zza((Object) t2, i)) {
                        zzkz.zza((Object) t, j, zzkz.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 13:
                    if (zza((Object) t2, i)) {
                        zzkz.zza((Object) t, j, zzkz.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 14:
                    if (zza((Object) t2, i)) {
                        zzkz.zza((Object) t, j, zzkz.zzb(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 15:
                    if (zza((Object) t2, i)) {
                        zzkz.zza((Object) t, j, zzkz.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 16:
                    if (zza((Object) t2, i)) {
                        zzkz.zza((Object) t, j, zzkz.zzb(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 17:
                    zza(t, t2, i);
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
                    this.zzp.zza(t, t2, j);
                    break;
                case 50:
                    zzkd.zza(this.zzs, t, t2, j);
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
                    if (zza(t2, i2, i)) {
                        zzkz.zza(t, j, zzkz.zzf(t2, j));
                        zzb(t, i2, i);
                    }
                    break;
                case 60:
                    zzb(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zza(t2, i2, i)) {
                        zzkz.zza(t, j, zzkz.zzf(t2, j));
                        zzb(t, i2, i);
                    }
                    break;
                case 68:
                    zzb(t, t2, i);
                    break;
            }
        }
        zzkd.zza(this.zzq, t, t2);
        if (this.zzh) {
            zzkd.zza(this.zzr, t, t2);
        }
    }

    private final void zza(T t, T t2, int i) {
        long jZzd = zzd(i) & 1048575;
        if (zza((Object) t2, i)) {
            Object objZzf = zzkz.zzf(t, jZzd);
            Object objZzf2 = zzkz.zzf(t2, jZzd);
            if (objZzf != null && objZzf2 != null) {
                zzkz.zza(t, jZzd, zzia.zza(objZzf, objZzf2));
                zzb((Object) t, i);
            } else if (objZzf2 != null) {
                zzkz.zza(t, jZzd, objZzf2);
                zzb((Object) t, i);
            }
        }
    }

    private final void zzb(T t, T t2, int i) {
        int iZzd = zzd(i);
        int i2 = this.zzc[i];
        long j = iZzd & 1048575;
        if (zza(t2, i2, i)) {
            Object objZzf = zza(t, i2, i) ? zzkz.zzf(t, j) : null;
            Object objZzf2 = zzkz.zzf(t2, j);
            if (objZzf != null && objZzf2 != null) {
                zzkz.zza(t, j, zzia.zza(objZzf, objZzf2));
                zzb(t, i2, i);
            } else if (objZzf2 != null) {
                zzkz.zza(t, j, objZzf2);
                zzb(t, i2, i);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:328:0x080b A[PHI: r5
      0x080b: PHI (r5v4 int) = 
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v16 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v17 int)
      (r5v1 int)
     binds: [B:204:0x04b4, B:366:0x08af, B:360:0x0893, B:357:0x0881, B:354:0x0872, B:351:0x0865, B:348:0x0858, B:344:0x084d, B:341:0x0842, B:338:0x0835, B:335:0x0828, B:332:0x0815, B:305:0x0724, B:302:0x070f, B:299:0x06fa, B:296:0x06e5, B:293:0x06d0, B:290:0x06bb, B:287:0x06a5, B:284:0x068f, B:281:0x0679, B:278:0x0663, B:275:0x064d, B:272:0x0637, B:269:0x0621, B:266:0x060b, B:261:0x05d7, B:258:0x05ca, B:255:0x05ba, B:252:0x05aa, B:249:0x059a, B:246:0x058c, B:243:0x057f, B:240:0x0572, B:234:0x0554, B:231:0x0540, B:228:0x052e, B:225:0x051e, B:222:0x050e, B:346:0x0854, B:219:0x0501, B:216:0x04f3, B:213:0x04e3, B:210:0x04d3, B:327:0x080a, B:207:0x04bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.measurement.zzkb
    public final int zzb(T t) {
        int i;
        long j;
        int iZzd;
        int iZzb;
        int iZzj;
        int iZzh;
        int iZzi;
        int iZze;
        int iZzg;
        int iZzb2;
        int iZzi2;
        int iZze2;
        int iZzg2;
        int i2 = 267386880;
        int i3 = 1048575;
        int i4 = 1;
        if (this.zzj) {
            Unsafe unsafe = zzb;
            int i5 = 0;
            int i6 = 0;
            while (i5 < this.zzc.length) {
                int iZzd2 = zzd(i5);
                int i7 = (iZzd2 & i2) >>> 20;
                int i8 = this.zzc[i5];
                long j2 = iZzd2 & 1048575;
                if (i7 >= zzhs.DOUBLE_LIST_PACKED.zza() && i7 <= zzhs.SINT64_LIST_PACKED.zza()) {
                    int i9 = this.zzc[i5 + 2];
                }
                switch (i7) {
                    case 0:
                        if (zza((Object) t, i5)) {
                            iZzb2 = zzhi.zzb(i8, 0.0d);
                            i6 += iZzb2;
                        }
                        break;
                    case 1:
                        if (zza((Object) t, i5)) {
                            iZzb2 = zzhi.zzb(i8, 0.0f);
                            i6 += iZzb2;
                        }
                        break;
                    case 2:
                        if (zza((Object) t, i5)) {
                            iZzb2 = zzhi.zzd(i8, zzkz.zzb(t, j2));
                            i6 += iZzb2;
                        }
                        break;
                    case 3:
                        if (zza((Object) t, i5)) {
                            iZzb2 = zzhi.zze(i8, zzkz.zzb(t, j2));
                            i6 += iZzb2;
                        }
                        break;
                    case 4:
                        if (zza((Object) t, i5)) {
                            iZzb2 = zzhi.zzf(i8, zzkz.zza(t, j2));
                            i6 += iZzb2;
                        }
                        break;
                    case 5:
                        if (zza((Object) t, i5)) {
                            iZzb2 = zzhi.zzg(i8, 0L);
                            i6 += iZzb2;
                        }
                        break;
                    case 6:
                        if (zza((Object) t, i5)) {
                            iZzb2 = zzhi.zzi(i8, 0);
                            i6 += iZzb2;
                        }
                        break;
                    case 7:
                        if (zza((Object) t, i5)) {
                            iZzb2 = zzhi.zzb(i8, true);
                            i6 += iZzb2;
                        }
                        break;
                    case 8:
                        if (zza((Object) t, i5)) {
                            Object objZzf = zzkz.zzf(t, j2);
                            if (objZzf instanceof zzgp) {
                                iZzb2 = zzhi.zzc(i8, (zzgp) objZzf);
                            } else {
                                iZzb2 = zzhi.zzb(i8, (String) objZzf);
                            }
                            i6 += iZzb2;
                        }
                        break;
                    case 9:
                        if (zza((Object) t, i5)) {
                            iZzb2 = zzkd.zza(i8, zzkz.zzf(t, j2), zza(i5));
                            i6 += iZzb2;
                        }
                        break;
                    case 10:
                        if (zza((Object) t, i5)) {
                            iZzb2 = zzhi.zzc(i8, (zzgp) zzkz.zzf(t, j2));
                            i6 += iZzb2;
                        }
                        break;
                    case 11:
                        if (zza((Object) t, i5)) {
                            iZzb2 = zzhi.zzg(i8, zzkz.zza(t, j2));
                            i6 += iZzb2;
                        }
                        break;
                    case 12:
                        if (zza((Object) t, i5)) {
                            iZzb2 = zzhi.zzk(i8, zzkz.zza(t, j2));
                            i6 += iZzb2;
                        }
                        break;
                    case 13:
                        if (zza((Object) t, i5)) {
                            iZzb2 = zzhi.zzj(i8, 0);
                            i6 += iZzb2;
                        }
                        break;
                    case 14:
                        if (zza((Object) t, i5)) {
                            iZzb2 = zzhi.zzh(i8, 0L);
                            i6 += iZzb2;
                        }
                        break;
                    case 15:
                        if (zza((Object) t, i5)) {
                            iZzb2 = zzhi.zzh(i8, zzkz.zza(t, j2));
                            i6 += iZzb2;
                        }
                        break;
                    case 16:
                        if (zza((Object) t, i5)) {
                            iZzb2 = zzhi.zzf(i8, zzkz.zzb(t, j2));
                            i6 += iZzb2;
                        }
                        break;
                    case 17:
                        if (zza((Object) t, i5)) {
                            iZzb2 = zzhi.zzc(i8, (zzjj) zzkz.zzf(t, j2), zza(i5));
                            i6 += iZzb2;
                        }
                        break;
                    case 18:
                        iZzb2 = zzkd.zzi(i8, zza(t, j2), false);
                        i6 += iZzb2;
                        break;
                    case 19:
                        iZzb2 = zzkd.zzh(i8, zza(t, j2), false);
                        i6 += iZzb2;
                        break;
                    case 20:
                        iZzb2 = zzkd.zza(i8, (List<Long>) zza(t, j2), false);
                        i6 += iZzb2;
                        break;
                    case 21:
                        iZzb2 = zzkd.zzb(i8, (List<Long>) zza(t, j2), false);
                        i6 += iZzb2;
                        break;
                    case 22:
                        iZzb2 = zzkd.zze(i8, zza(t, j2), false);
                        i6 += iZzb2;
                        break;
                    case 23:
                        iZzb2 = zzkd.zzi(i8, zza(t, j2), false);
                        i6 += iZzb2;
                        break;
                    case 24:
                        iZzb2 = zzkd.zzh(i8, zza(t, j2), false);
                        i6 += iZzb2;
                        break;
                    case 25:
                        iZzb2 = zzkd.zzj(i8, zza(t, j2), false);
                        i6 += iZzb2;
                        break;
                    case 26:
                        iZzb2 = zzkd.zza(i8, zza(t, j2));
                        i6 += iZzb2;
                        break;
                    case 27:
                        iZzb2 = zzkd.zza(i8, zza(t, j2), zza(i5));
                        i6 += iZzb2;
                        break;
                    case 28:
                        iZzb2 = zzkd.zzb(i8, zza(t, j2));
                        i6 += iZzb2;
                        break;
                    case 29:
                        iZzb2 = zzkd.zzf(i8, zza(t, j2), false);
                        i6 += iZzb2;
                        break;
                    case 30:
                        iZzb2 = zzkd.zzd(i8, zza(t, j2), false);
                        i6 += iZzb2;
                        break;
                    case 31:
                        iZzb2 = zzkd.zzh(i8, zza(t, j2), false);
                        i6 += iZzb2;
                        break;
                    case 32:
                        iZzb2 = zzkd.zzi(i8, zza(t, j2), false);
                        i6 += iZzb2;
                        break;
                    case 33:
                        iZzb2 = zzkd.zzg(i8, zza(t, j2), false);
                        i6 += iZzb2;
                        break;
                    case 34:
                        iZzb2 = zzkd.zzc(i8, zza(t, j2), false);
                        i6 += iZzb2;
                        break;
                    case 35:
                        iZzi2 = zzkd.zzi((List) unsafe.getObject(t, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzhi.zze(i8);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i6 += iZzb2;
                        }
                        break;
                    case 36:
                        iZzi2 = zzkd.zzh((List) unsafe.getObject(t, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzhi.zze(i8);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i6 += iZzb2;
                        }
                        break;
                    case 37:
                        iZzi2 = zzkd.zza((List<Long>) unsafe.getObject(t, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzhi.zze(i8);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i6 += iZzb2;
                        }
                        break;
                    case 38:
                        iZzi2 = zzkd.zzb((List) unsafe.getObject(t, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzhi.zze(i8);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i6 += iZzb2;
                        }
                        break;
                    case 39:
                        iZzi2 = zzkd.zze((List) unsafe.getObject(t, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzhi.zze(i8);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i6 += iZzb2;
                        }
                        break;
                    case 40:
                        iZzi2 = zzkd.zzi((List) unsafe.getObject(t, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzhi.zze(i8);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i6 += iZzb2;
                        }
                        break;
                    case 41:
                        iZzi2 = zzkd.zzh((List) unsafe.getObject(t, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzhi.zze(i8);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i6 += iZzb2;
                        }
                        break;
                    case 42:
                        iZzi2 = zzkd.zzj((List) unsafe.getObject(t, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzhi.zze(i8);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i6 += iZzb2;
                        }
                        break;
                    case 43:
                        iZzi2 = zzkd.zzf((List) unsafe.getObject(t, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzhi.zze(i8);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i6 += iZzb2;
                        }
                        break;
                    case 44:
                        iZzi2 = zzkd.zzd((List) unsafe.getObject(t, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzhi.zze(i8);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i6 += iZzb2;
                        }
                        break;
                    case 45:
                        iZzi2 = zzkd.zzh((List) unsafe.getObject(t, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzhi.zze(i8);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i6 += iZzb2;
                        }
                        break;
                    case 46:
                        iZzi2 = zzkd.zzi((List) unsafe.getObject(t, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzhi.zze(i8);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i6 += iZzb2;
                        }
                        break;
                    case 47:
                        iZzi2 = zzkd.zzg((List) unsafe.getObject(t, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzhi.zze(i8);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i6 += iZzb2;
                        }
                        break;
                    case 48:
                        iZzi2 = zzkd.zzc((List) unsafe.getObject(t, j2));
                        if (iZzi2 > 0) {
                            iZze2 = zzhi.zze(i8);
                            iZzg2 = zzhi.zzg(iZzi2);
                            iZzb2 = iZze2 + iZzg2 + iZzi2;
                            i6 += iZzb2;
                        }
                        break;
                    case 49:
                        iZzb2 = zzkd.zzb(i8, (List<zzjj>) zza(t, j2), zza(i5));
                        i6 += iZzb2;
                        break;
                    case 50:
                        iZzb2 = this.zzs.zza(i8, zzkz.zzf(t, j2), zzb(i5));
                        i6 += iZzb2;
                        break;
                    case 51:
                        if (zza(t, i8, i5)) {
                            iZzb2 = zzhi.zzb(i8, 0.0d);
                            i6 += iZzb2;
                        }
                        break;
                    case 52:
                        if (zza(t, i8, i5)) {
                            iZzb2 = zzhi.zzb(i8, 0.0f);
                            i6 += iZzb2;
                        }
                        break;
                    case 53:
                        if (zza(t, i8, i5)) {
                            iZzb2 = zzhi.zzd(i8, zze(t, j2));
                            i6 += iZzb2;
                        }
                        break;
                    case 54:
                        if (zza(t, i8, i5)) {
                            iZzb2 = zzhi.zze(i8, zze(t, j2));
                            i6 += iZzb2;
                        }
                        break;
                    case 55:
                        if (zza(t, i8, i5)) {
                            iZzb2 = zzhi.zzf(i8, zzd(t, j2));
                            i6 += iZzb2;
                        }
                        break;
                    case 56:
                        if (zza(t, i8, i5)) {
                            iZzb2 = zzhi.zzg(i8, 0L);
                            i6 += iZzb2;
                        }
                        break;
                    case 57:
                        if (zza(t, i8, i5)) {
                            iZzb2 = zzhi.zzi(i8, 0);
                            i6 += iZzb2;
                        }
                        break;
                    case 58:
                        if (zza(t, i8, i5)) {
                            iZzb2 = zzhi.zzb(i8, true);
                            i6 += iZzb2;
                        }
                        break;
                    case 59:
                        if (zza(t, i8, i5)) {
                            Object objZzf2 = zzkz.zzf(t, j2);
                            if (objZzf2 instanceof zzgp) {
                                iZzb2 = zzhi.zzc(i8, (zzgp) objZzf2);
                            } else {
                                iZzb2 = zzhi.zzb(i8, (String) objZzf2);
                            }
                            i6 += iZzb2;
                        }
                        break;
                    case 60:
                        if (zza(t, i8, i5)) {
                            iZzb2 = zzkd.zza(i8, zzkz.zzf(t, j2), zza(i5));
                            i6 += iZzb2;
                        }
                        break;
                    case 61:
                        if (zza(t, i8, i5)) {
                            iZzb2 = zzhi.zzc(i8, (zzgp) zzkz.zzf(t, j2));
                            i6 += iZzb2;
                        }
                        break;
                    case 62:
                        if (zza(t, i8, i5)) {
                            iZzb2 = zzhi.zzg(i8, zzd(t, j2));
                            i6 += iZzb2;
                        }
                        break;
                    case 63:
                        if (zza(t, i8, i5)) {
                            iZzb2 = zzhi.zzk(i8, zzd(t, j2));
                            i6 += iZzb2;
                        }
                        break;
                    case 64:
                        if (zza(t, i8, i5)) {
                            iZzb2 = zzhi.zzj(i8, 0);
                            i6 += iZzb2;
                        }
                        break;
                    case 65:
                        if (zza(t, i8, i5)) {
                            iZzb2 = zzhi.zzh(i8, 0L);
                            i6 += iZzb2;
                        }
                        break;
                    case 66:
                        if (zza(t, i8, i5)) {
                            iZzb2 = zzhi.zzh(i8, zzd(t, j2));
                            i6 += iZzb2;
                        }
                        break;
                    case 67:
                        if (zza(t, i8, i5)) {
                            iZzb2 = zzhi.zzf(i8, zze(t, j2));
                            i6 += iZzb2;
                        }
                        break;
                    case 68:
                        if (zza(t, i8, i5)) {
                            iZzb2 = zzhi.zzc(i8, (zzjj) zzkz.zzf(t, j2), zza(i5));
                            i6 += iZzb2;
                        }
                        break;
                }
                i5 += 3;
                i2 = 267386880;
            }
            return i6 + zza((zzkt) this.zzq, (Object) t);
        }
        Unsafe unsafe2 = zzb;
        int i10 = 0;
        int iZzb3 = 0;
        int i11 = 1048575;
        int i12 = 0;
        while (i10 < this.zzc.length) {
            int iZzd3 = zzd(i10);
            int[] iArr = this.zzc;
            int i13 = iArr[i10];
            int i14 = (iZzd3 & 267386880) >>> 20;
            if (i14 <= 17) {
                int i15 = iArr[i10 + 2];
                int i16 = i15 & i3;
                i = i4 << (i15 >>> 20);
                if (i16 != i11) {
                    i12 = unsafe2.getInt(t, i16);
                    i11 = i16;
                }
            } else {
                i = 0;
            }
            long j3 = iZzd3 & i3;
            switch (i14) {
                case 0:
                    j = 0;
                    if ((i12 & i) != 0) {
                        iZzb3 += zzhi.zzb(i13, 0.0d);
                    }
                    break;
                case 1:
                    j = 0;
                    if ((i12 & i) != 0) {
                        iZzb3 += zzhi.zzb(i13, 0.0f);
                    }
                    break;
                case 2:
                    j = 0;
                    if ((i & i12) != 0) {
                        iZzd = zzhi.zzd(i13, unsafe2.getLong(t, j3));
                        iZzb3 += iZzd;
                    }
                    break;
                case 3:
                    j = 0;
                    if ((i & i12) != 0) {
                        iZzd = zzhi.zze(i13, unsafe2.getLong(t, j3));
                        iZzb3 += iZzd;
                    }
                    break;
                case 4:
                    j = 0;
                    if ((i & i12) != 0) {
                        iZzd = zzhi.zzf(i13, unsafe2.getInt(t, j3));
                        iZzb3 += iZzd;
                    }
                    break;
                case 5:
                    j = 0;
                    if ((i12 & i) != 0) {
                        iZzd = zzhi.zzg(i13, 0L);
                        iZzb3 += iZzd;
                    }
                    break;
                case 6:
                    if ((i12 & i) != 0) {
                        iZzb3 += zzhi.zzi(i13, 0);
                    }
                    j = 0;
                    break;
                case 7:
                    if ((i12 & i) != 0) {
                        iZzb3 += zzhi.zzb(i13, true);
                    }
                    j = 0;
                    break;
                case 8:
                    if ((i12 & i) != 0) {
                        Object object = unsafe2.getObject(t, j3);
                        if (object instanceof zzgp) {
                            iZzb = zzhi.zzc(i13, (zzgp) object);
                        } else {
                            iZzb = zzhi.zzb(i13, (String) object);
                        }
                        iZzb3 += iZzb;
                    }
                    j = 0;
                    break;
                case 9:
                    if ((i12 & i) != 0) {
                        iZzb = zzkd.zza(i13, unsafe2.getObject(t, j3), zza(i10));
                        iZzb3 += iZzb;
                    }
                    j = 0;
                    break;
                case 10:
                    if ((i12 & i) != 0) {
                        iZzb = zzhi.zzc(i13, (zzgp) unsafe2.getObject(t, j3));
                        iZzb3 += iZzb;
                    }
                    j = 0;
                    break;
                case 11:
                    if ((i12 & i) != 0) {
                        iZzb = zzhi.zzg(i13, unsafe2.getInt(t, j3));
                        iZzb3 += iZzb;
                    }
                    j = 0;
                    break;
                case 12:
                    if ((i12 & i) != 0) {
                        iZzb = zzhi.zzk(i13, unsafe2.getInt(t, j3));
                        iZzb3 += iZzb;
                    }
                    j = 0;
                    break;
                case 13:
                    if ((i12 & i) != 0) {
                        iZzj = zzhi.zzj(i13, 0);
                        iZzb3 += iZzj;
                    }
                    j = 0;
                    break;
                case 14:
                    if ((i12 & i) != 0) {
                        iZzb = zzhi.zzh(i13, 0L);
                        iZzb3 += iZzb;
                    }
                    j = 0;
                    break;
                case 15:
                    if ((i12 & i) != 0) {
                        iZzb = zzhi.zzh(i13, unsafe2.getInt(t, j3));
                        iZzb3 += iZzb;
                    }
                    j = 0;
                    break;
                case 16:
                    if ((i12 & i) != 0) {
                        iZzb = zzhi.zzf(i13, unsafe2.getLong(t, j3));
                        iZzb3 += iZzb;
                    }
                    j = 0;
                    break;
                case 17:
                    if ((i12 & i) != 0) {
                        iZzb = zzhi.zzc(i13, (zzjj) unsafe2.getObject(t, j3), zza(i10));
                        iZzb3 += iZzb;
                    }
                    j = 0;
                    break;
                case 18:
                    iZzb = zzkd.zzi(i13, (List) unsafe2.getObject(t, j3), false);
                    iZzb3 += iZzb;
                    j = 0;
                    break;
                case 19:
                    iZzh = zzkd.zzh(i13, (List) unsafe2.getObject(t, j3), false);
                    iZzb3 += iZzh;
                    j = 0;
                    break;
                case 20:
                    iZzh = zzkd.zza(i13, (List<Long>) unsafe2.getObject(t, j3), false);
                    iZzb3 += iZzh;
                    j = 0;
                    break;
                case 21:
                    iZzh = zzkd.zzb(i13, (List<Long>) unsafe2.getObject(t, j3), false);
                    iZzb3 += iZzh;
                    j = 0;
                    break;
                case 22:
                    iZzh = zzkd.zze(i13, (List) unsafe2.getObject(t, j3), false);
                    iZzb3 += iZzh;
                    j = 0;
                    break;
                case 23:
                    iZzh = zzkd.zzi(i13, (List) unsafe2.getObject(t, j3), false);
                    iZzb3 += iZzh;
                    j = 0;
                    break;
                case 24:
                    iZzh = zzkd.zzh(i13, (List) unsafe2.getObject(t, j3), false);
                    iZzb3 += iZzh;
                    j = 0;
                    break;
                case 25:
                    iZzh = zzkd.zzj(i13, (List) unsafe2.getObject(t, j3), false);
                    iZzb3 += iZzh;
                    j = 0;
                    break;
                case 26:
                    iZzb = zzkd.zza(i13, (List<?>) unsafe2.getObject(t, j3));
                    iZzb3 += iZzb;
                    j = 0;
                    break;
                case 27:
                    iZzb = zzkd.zza(i13, (List<?>) unsafe2.getObject(t, j3), zza(i10));
                    iZzb3 += iZzb;
                    j = 0;
                    break;
                case 28:
                    iZzb = zzkd.zzb(i13, (List) unsafe2.getObject(t, j3));
                    iZzb3 += iZzb;
                    j = 0;
                    break;
                case 29:
                    iZzb = zzkd.zzf(i13, (List) unsafe2.getObject(t, j3), false);
                    iZzb3 += iZzb;
                    j = 0;
                    break;
                case 30:
                    iZzh = zzkd.zzd(i13, (List) unsafe2.getObject(t, j3), false);
                    iZzb3 += iZzh;
                    j = 0;
                    break;
                case 31:
                    iZzh = zzkd.zzh(i13, (List) unsafe2.getObject(t, j3), false);
                    iZzb3 += iZzh;
                    j = 0;
                    break;
                case 32:
                    iZzh = zzkd.zzi(i13, (List) unsafe2.getObject(t, j3), false);
                    iZzb3 += iZzh;
                    j = 0;
                    break;
                case 33:
                    iZzh = zzkd.zzg(i13, (List) unsafe2.getObject(t, j3), false);
                    iZzb3 += iZzh;
                    j = 0;
                    break;
                case 34:
                    iZzh = zzkd.zzc(i13, (List) unsafe2.getObject(t, j3), false);
                    iZzb3 += iZzh;
                    j = 0;
                    break;
                case 35:
                    iZzi = zzkd.zzi((List) unsafe2.getObject(t, j3));
                    if (iZzi > 0) {
                        iZze = zzhi.zze(i13);
                        iZzg = zzhi.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    j = 0;
                    break;
                case 36:
                    iZzi = zzkd.zzh((List) unsafe2.getObject(t, j3));
                    if (iZzi > 0) {
                        iZze = zzhi.zze(i13);
                        iZzg = zzhi.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    j = 0;
                    break;
                case 37:
                    iZzi = zzkd.zza((List<Long>) unsafe2.getObject(t, j3));
                    if (iZzi > 0) {
                        iZze = zzhi.zze(i13);
                        iZzg = zzhi.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    j = 0;
                    break;
                case 38:
                    iZzi = zzkd.zzb((List) unsafe2.getObject(t, j3));
                    if (iZzi > 0) {
                        iZze = zzhi.zze(i13);
                        iZzg = zzhi.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    j = 0;
                    break;
                case 39:
                    iZzi = zzkd.zze((List) unsafe2.getObject(t, j3));
                    if (iZzi > 0) {
                        iZze = zzhi.zze(i13);
                        iZzg = zzhi.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    j = 0;
                    break;
                case 40:
                    iZzi = zzkd.zzi((List) unsafe2.getObject(t, j3));
                    if (iZzi > 0) {
                        iZze = zzhi.zze(i13);
                        iZzg = zzhi.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    j = 0;
                    break;
                case 41:
                    iZzi = zzkd.zzh((List) unsafe2.getObject(t, j3));
                    if (iZzi > 0) {
                        iZze = zzhi.zze(i13);
                        iZzg = zzhi.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    j = 0;
                    break;
                case 42:
                    iZzi = zzkd.zzj((List) unsafe2.getObject(t, j3));
                    if (iZzi > 0) {
                        iZze = zzhi.zze(i13);
                        iZzg = zzhi.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    j = 0;
                    break;
                case 43:
                    iZzi = zzkd.zzf((List) unsafe2.getObject(t, j3));
                    if (iZzi > 0) {
                        iZze = zzhi.zze(i13);
                        iZzg = zzhi.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    j = 0;
                    break;
                case 44:
                    iZzi = zzkd.zzd((List) unsafe2.getObject(t, j3));
                    if (iZzi > 0) {
                        iZze = zzhi.zze(i13);
                        iZzg = zzhi.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    j = 0;
                    break;
                case 45:
                    iZzi = zzkd.zzh((List) unsafe2.getObject(t, j3));
                    if (iZzi > 0) {
                        iZze = zzhi.zze(i13);
                        iZzg = zzhi.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    j = 0;
                    break;
                case 46:
                    iZzi = zzkd.zzi((List) unsafe2.getObject(t, j3));
                    if (iZzi > 0) {
                        iZze = zzhi.zze(i13);
                        iZzg = zzhi.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    j = 0;
                    break;
                case 47:
                    iZzi = zzkd.zzg((List) unsafe2.getObject(t, j3));
                    if (iZzi > 0) {
                        iZze = zzhi.zze(i13);
                        iZzg = zzhi.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    j = 0;
                    break;
                case 48:
                    iZzi = zzkd.zzc((List) unsafe2.getObject(t, j3));
                    if (iZzi > 0) {
                        iZze = zzhi.zze(i13);
                        iZzg = zzhi.zzg(iZzi);
                        iZzj = iZze + iZzg + iZzi;
                        iZzb3 += iZzj;
                    }
                    j = 0;
                    break;
                case 49:
                    iZzb = zzkd.zzb(i13, (List<zzjj>) unsafe2.getObject(t, j3), zza(i10));
                    iZzb3 += iZzb;
                    j = 0;
                    break;
                case 50:
                    iZzb = this.zzs.zza(i13, unsafe2.getObject(t, j3), zzb(i10));
                    iZzb3 += iZzb;
                    j = 0;
                    break;
                case 51:
                    if (zza(t, i13, i10)) {
                        iZzb = zzhi.zzb(i13, 0.0d);
                        iZzb3 += iZzb;
                    }
                    j = 0;
                    break;
                case 52:
                    if (zza(t, i13, i10)) {
                        iZzj = zzhi.zzb(i13, 0.0f);
                        iZzb3 += iZzj;
                    }
                    j = 0;
                    break;
                case 53:
                    if (zza(t, i13, i10)) {
                        iZzb = zzhi.zzd(i13, zze(t, j3));
                        iZzb3 += iZzb;
                    }
                    j = 0;
                    break;
                case 54:
                    if (zza(t, i13, i10)) {
                        iZzb = zzhi.zze(i13, zze(t, j3));
                        iZzb3 += iZzb;
                    }
                    j = 0;
                    break;
                case 55:
                    if (zza(t, i13, i10)) {
                        iZzb = zzhi.zzf(i13, zzd(t, j3));
                        iZzb3 += iZzb;
                    }
                    j = 0;
                    break;
                case 56:
                    if (zza(t, i13, i10)) {
                        iZzb = zzhi.zzg(i13, 0L);
                        iZzb3 += iZzb;
                    }
                    j = 0;
                    break;
                case 57:
                    if (zza(t, i13, i10)) {
                        iZzj = zzhi.zzi(i13, 0);
                        iZzb3 += iZzj;
                    }
                    j = 0;
                    break;
                case 58:
                    if (zza(t, i13, i10)) {
                        iZzj = zzhi.zzb(i13, true);
                        iZzb3 += iZzj;
                    }
                    j = 0;
                    break;
                case 59:
                    if (zza(t, i13, i10)) {
                        Object object2 = unsafe2.getObject(t, j3);
                        if (object2 instanceof zzgp) {
                            iZzb = zzhi.zzc(i13, (zzgp) object2);
                        } else {
                            iZzb = zzhi.zzb(i13, (String) object2);
                        }
                        iZzb3 += iZzb;
                    }
                    j = 0;
                    break;
                case 60:
                    if (zza(t, i13, i10)) {
                        iZzb = zzkd.zza(i13, unsafe2.getObject(t, j3), zza(i10));
                        iZzb3 += iZzb;
                    }
                    j = 0;
                    break;
                case 61:
                    if (zza(t, i13, i10)) {
                        iZzb = zzhi.zzc(i13, (zzgp) unsafe2.getObject(t, j3));
                        iZzb3 += iZzb;
                    }
                    j = 0;
                    break;
                case 62:
                    if (zza(t, i13, i10)) {
                        iZzb = zzhi.zzg(i13, zzd(t, j3));
                        iZzb3 += iZzb;
                    }
                    j = 0;
                    break;
                case 63:
                    if (zza(t, i13, i10)) {
                        iZzb = zzhi.zzk(i13, zzd(t, j3));
                        iZzb3 += iZzb;
                    }
                    j = 0;
                    break;
                case 64:
                    if (zza(t, i13, i10)) {
                        iZzj = zzhi.zzj(i13, 0);
                        iZzb3 += iZzj;
                    }
                    j = 0;
                    break;
                case 65:
                    if (zza(t, i13, i10)) {
                        iZzb = zzhi.zzh(i13, 0L);
                        iZzb3 += iZzb;
                    }
                    j = 0;
                    break;
                case 66:
                    if (zza(t, i13, i10)) {
                        iZzb = zzhi.zzh(i13, zzd(t, j3));
                        iZzb3 += iZzb;
                    }
                    j = 0;
                    break;
                case 67:
                    if (zza(t, i13, i10)) {
                        iZzb = zzhi.zzf(i13, zze(t, j3));
                        iZzb3 += iZzb;
                    }
                    j = 0;
                    break;
                case 68:
                    if (zza(t, i13, i10)) {
                        iZzb = zzhi.zzc(i13, (zzjj) unsafe2.getObject(t, j3), zza(i10));
                        iZzb3 += iZzb;
                    }
                    j = 0;
                    break;
                default:
                    j = 0;
                    break;
            }
            i10 += 3;
            i3 = 1048575;
            i4 = 1;
        }
        int iZza = 0;
        int iZza2 = iZzb3 + zza((zzkt) this.zzq, (Object) t);
        if (!this.zzh) {
            return iZza2;
        }
        zzhr<T> zzhrVarZza = this.zzr.zza(t);
        for (int i17 = 0; i17 < zzhrVarZza.zza.zzc(); i17++) {
            Map.Entry entryZzb = zzhrVarZza.zza.zzb(i17);
            iZza += zzhr.zza((zzht<?>) entryZzb.getKey(), entryZzb.getValue());
        }
        for (Map.Entry entry : zzhrVarZza.zza.zzd()) {
            iZza += zzhr.zza((zzht<?>) entry.getKey(), entry.getValue());
        }
        return iZza2 + iZza;
    }

    private static <UT, UB> int zza(zzkt<UT, UB> zzktVar, T t) {
        return zzktVar.zzf(zzktVar.zzb(t));
    }

    private static List<?> zza(Object obj, long j) {
        return (List) zzkz.zzf(obj, j);
    }

    /* JADX WARN: Code duplicated, block: B:178:0x054a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0032  */
    @Override // com.google.android.gms.internal.measurement.zzkb
    public final void zza(T t, zzlm zzlmVar) throws IOException {
        Iterator itZzd;
        Map.Entry<?, ?> entry;
        Iterator itZze;
        Map.Entry<?, ?> entry2;
        if (zzlmVar.zza() == zzlp.zzb) {
            zza(this.zzq, t, zzlmVar);
            if (this.zzh) {
                zzhr<T> zzhrVarZza = this.zzr.zza(t);
                if (zzhrVarZza.zza.isEmpty()) {
                    itZze = null;
                    entry2 = null;
                } else {
                    itZze = zzhrVarZza.zze();
                    entry2 = (Map.Entry) itZze.next();
                }
            } else {
                itZze = null;
                entry2 = null;
            }
            for (int length = this.zzc.length - 3; length >= 0; length -= 3) {
                int iZzd = zzd(length);
                int i = this.zzc[length];
                while (entry2 != null && this.zzr.zza(entry2) > i) {
                    this.zzr.zza(zzlmVar, entry2);
                    entry2 = itZze.hasNext() ? (Map.Entry) itZze.next() : null;
                }
                switch ((iZzd & 267386880) >>> 20) {
                    case 0:
                        if (zza((Object) t, length)) {
                            zzlmVar.zza(i, zzkz.zze(t, iZzd & 1048575));
                        }
                        break;
                    case 1:
                        if (zza((Object) t, length)) {
                            zzlmVar.zza(i, zzkz.zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 2:
                        if (zza((Object) t, length)) {
                            zzlmVar.zza(i, zzkz.zzb(t, iZzd & 1048575));
                        }
                        break;
                    case 3:
                        if (zza((Object) t, length)) {
                            zzlmVar.zzc(i, zzkz.zzb(t, iZzd & 1048575));
                        }
                        break;
                    case 4:
                        if (zza((Object) t, length)) {
                            zzlmVar.zzc(i, zzkz.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 5:
                        if (zza((Object) t, length)) {
                            zzlmVar.zzd(i, zzkz.zzb(t, iZzd & 1048575));
                        }
                        break;
                    case 6:
                        if (zza((Object) t, length)) {
                            zzlmVar.zzd(i, zzkz.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 7:
                        if (zza((Object) t, length)) {
                            zzlmVar.zza(i, zzkz.zzc(t, iZzd & 1048575));
                        }
                        break;
                    case 8:
                        if (zza((Object) t, length)) {
                            zza(i, zzkz.zzf(t, iZzd & 1048575), zzlmVar);
                        }
                        break;
                    case 9:
                        if (zza((Object) t, length)) {
                            zzlmVar.zza(i, zzkz.zzf(t, iZzd & 1048575), zza(length));
                        }
                        break;
                    case 10:
                        if (zza((Object) t, length)) {
                            zzlmVar.zza(i, (zzgp) zzkz.zzf(t, iZzd & 1048575));
                        }
                        break;
                    case 11:
                        if (zza((Object) t, length)) {
                            zzlmVar.zze(i, zzkz.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 12:
                        if (zza((Object) t, length)) {
                            zzlmVar.zzb(i, zzkz.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 13:
                        if (zza((Object) t, length)) {
                            zzlmVar.zza(i, zzkz.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 14:
                        if (zza((Object) t, length)) {
                            zzlmVar.zzb(i, zzkz.zzb(t, iZzd & 1048575));
                        }
                        break;
                    case 15:
                        if (zza((Object) t, length)) {
                            zzlmVar.zzf(i, zzkz.zza(t, iZzd & 1048575));
                        }
                        break;
                    case 16:
                        if (zza((Object) t, length)) {
                            zzlmVar.zze(i, zzkz.zzb(t, iZzd & 1048575));
                        }
                        break;
                    case 17:
                        if (zza((Object) t, length)) {
                            zzlmVar.zzb(i, zzkz.zzf(t, iZzd & 1048575), zza(length));
                        }
                        break;
                    case 18:
                        zzkd.zza(this.zzc[length], (List<Double>) zzkz.zzf(t, iZzd & 1048575), zzlmVar, false);
                        break;
                    case 19:
                        zzkd.zzb(this.zzc[length], (List<Float>) zzkz.zzf(t, iZzd & 1048575), zzlmVar, false);
                        break;
                    case 20:
                        zzkd.zzc(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, false);
                        break;
                    case 21:
                        zzkd.zzd(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, false);
                        break;
                    case 22:
                        zzkd.zzh(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, false);
                        break;
                    case 23:
                        zzkd.zzf(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, false);
                        break;
                    case 24:
                        zzkd.zzk(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, false);
                        break;
                    case 25:
                        zzkd.zzn(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, false);
                        break;
                    case 26:
                        zzkd.zza(this.zzc[length], (List<String>) zzkz.zzf(t, iZzd & 1048575), zzlmVar);
                        break;
                    case 27:
                        zzkd.zza(this.zzc[length], (List<?>) zzkz.zzf(t, iZzd & 1048575), zzlmVar, zza(length));
                        break;
                    case 28:
                        zzkd.zzb(this.zzc[length], (List<zzgp>) zzkz.zzf(t, iZzd & 1048575), zzlmVar);
                        break;
                    case 29:
                        zzkd.zzi(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, false);
                        break;
                    case 30:
                        zzkd.zzm(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, false);
                        break;
                    case 31:
                        zzkd.zzl(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, false);
                        break;
                    case 32:
                        zzkd.zzg(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, false);
                        break;
                    case 33:
                        zzkd.zzj(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, false);
                        break;
                    case 34:
                        zzkd.zze(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, false);
                        break;
                    case 35:
                        zzkd.zza(this.zzc[length], (List<Double>) zzkz.zzf(t, iZzd & 1048575), zzlmVar, true);
                        break;
                    case 36:
                        zzkd.zzb(this.zzc[length], (List<Float>) zzkz.zzf(t, iZzd & 1048575), zzlmVar, true);
                        break;
                    case 37:
                        zzkd.zzc(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, true);
                        break;
                    case 38:
                        zzkd.zzd(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, true);
                        break;
                    case 39:
                        zzkd.zzh(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, true);
                        break;
                    case 40:
                        zzkd.zzf(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, true);
                        break;
                    case 41:
                        zzkd.zzk(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, true);
                        break;
                    case 42:
                        zzkd.zzn(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, true);
                        break;
                    case 43:
                        zzkd.zzi(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, true);
                        break;
                    case 44:
                        zzkd.zzm(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, true);
                        break;
                    case 45:
                        zzkd.zzl(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, true);
                        break;
                    case 46:
                        zzkd.zzg(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, true);
                        break;
                    case 47:
                        zzkd.zzj(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, true);
                        break;
                    case 48:
                        zzkd.zze(this.zzc[length], (List) zzkz.zzf(t, iZzd & 1048575), zzlmVar, true);
                        break;
                    case 49:
                        zzkd.zzb(this.zzc[length], (List<?>) zzkz.zzf(t, iZzd & 1048575), zzlmVar, zza(length));
                        break;
                    case 50:
                        zza(zzlmVar, i, zzkz.zzf(t, iZzd & 1048575), length);
                        break;
                    case 51:
                        if (zza(t, i, length)) {
                            zzlmVar.zza(i, zzb(t, iZzd & 1048575));
                        }
                        break;
                    case 52:
                        if (zza(t, i, length)) {
                            zzlmVar.zza(i, zzc(t, iZzd & 1048575));
                        }
                        break;
                    case 53:
                        if (zza(t, i, length)) {
                            zzlmVar.zza(i, zze(t, iZzd & 1048575));
                        }
                        break;
                    case 54:
                        if (zza(t, i, length)) {
                            zzlmVar.zzc(i, zze(t, iZzd & 1048575));
                        }
                        break;
                    case 55:
                        if (zza(t, i, length)) {
                            zzlmVar.zzc(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 56:
                        if (zza(t, i, length)) {
                            zzlmVar.zzd(i, zze(t, iZzd & 1048575));
                        }
                        break;
                    case 57:
                        if (zza(t, i, length)) {
                            zzlmVar.zzd(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 58:
                        if (zza(t, i, length)) {
                            zzlmVar.zza(i, zzf(t, iZzd & 1048575));
                        }
                        break;
                    case 59:
                        if (zza(t, i, length)) {
                            zza(i, zzkz.zzf(t, iZzd & 1048575), zzlmVar);
                        }
                        break;
                    case 60:
                        if (zza(t, i, length)) {
                            zzlmVar.zza(i, zzkz.zzf(t, iZzd & 1048575), zza(length));
                        }
                        break;
                    case 61:
                        if (zza(t, i, length)) {
                            zzlmVar.zza(i, (zzgp) zzkz.zzf(t, iZzd & 1048575));
                        }
                        break;
                    case 62:
                        if (zza(t, i, length)) {
                            zzlmVar.zze(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 63:
                        if (zza(t, i, length)) {
                            zzlmVar.zzb(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 64:
                        if (zza(t, i, length)) {
                            zzlmVar.zza(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 65:
                        if (zza(t, i, length)) {
                            zzlmVar.zzb(i, zze(t, iZzd & 1048575));
                        }
                        break;
                    case 66:
                        if (zza(t, i, length)) {
                            zzlmVar.zzf(i, zzd(t, iZzd & 1048575));
                        }
                        break;
                    case 67:
                        if (zza(t, i, length)) {
                            zzlmVar.zze(i, zze(t, iZzd & 1048575));
                        }
                        break;
                    case 68:
                        if (zza(t, i, length)) {
                            zzlmVar.zzb(i, zzkz.zzf(t, iZzd & 1048575), zza(length));
                        }
                        break;
                }
            }
            while (entry2 != null) {
                this.zzr.zza(zzlmVar, entry2);
                entry2 = itZze.hasNext() ? (Map.Entry) itZze.next() : null;
            }
            return;
        }
        if (this.zzj) {
            if (this.zzh) {
                zzhr<T> zzhrVarZza2 = this.zzr.zza(t);
                if (zzhrVarZza2.zza.isEmpty()) {
                    itZzd = null;
                    entry = null;
                } else {
                    itZzd = zzhrVarZza2.zzd();
                    entry = (Map.Entry) itZzd.next();
                }
            } else {
                itZzd = null;
                entry = null;
            }
            int length2 = this.zzc.length;
            for (int i2 = 0; i2 < length2; i2 += 3) {
                int iZzd2 = zzd(i2);
                int i3 = this.zzc[i2];
                while (entry != null && this.zzr.zza(entry) <= i3) {
                    this.zzr.zza(zzlmVar, entry);
                    entry = itZzd.hasNext() ? (Map.Entry) itZzd.next() : null;
                }
                switch ((iZzd2 & 267386880) >>> 20) {
                    case 0:
                        if (zza((Object) t, i2)) {
                            zzlmVar.zza(i3, zzkz.zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 1:
                        if (zza((Object) t, i2)) {
                            zzlmVar.zza(i3, zzkz.zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 2:
                        if (zza((Object) t, i2)) {
                            zzlmVar.zza(i3, zzkz.zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case 3:
                        if (zza((Object) t, i2)) {
                            zzlmVar.zzc(i3, zzkz.zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case 4:
                        if (zza((Object) t, i2)) {
                            zzlmVar.zzc(i3, zzkz.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 5:
                        if (zza((Object) t, i2)) {
                            zzlmVar.zzd(i3, zzkz.zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case 6:
                        if (zza((Object) t, i2)) {
                            zzlmVar.zzd(i3, zzkz.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 7:
                        if (zza((Object) t, i2)) {
                            zzlmVar.zza(i3, zzkz.zzc(t, iZzd2 & 1048575));
                        }
                        break;
                    case 8:
                        if (zza((Object) t, i2)) {
                            zza(i3, zzkz.zzf(t, iZzd2 & 1048575), zzlmVar);
                        }
                        break;
                    case 9:
                        if (zza((Object) t, i2)) {
                            zzlmVar.zza(i3, zzkz.zzf(t, iZzd2 & 1048575), zza(i2));
                        }
                        break;
                    case 10:
                        if (zza((Object) t, i2)) {
                            zzlmVar.zza(i3, (zzgp) zzkz.zzf(t, iZzd2 & 1048575));
                        }
                        break;
                    case 11:
                        if (zza((Object) t, i2)) {
                            zzlmVar.zze(i3, zzkz.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 12:
                        if (zza((Object) t, i2)) {
                            zzlmVar.zzb(i3, zzkz.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 13:
                        if (zza((Object) t, i2)) {
                            zzlmVar.zza(i3, zzkz.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 14:
                        if (zza((Object) t, i2)) {
                            zzlmVar.zzb(i3, zzkz.zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case 15:
                        if (zza((Object) t, i2)) {
                            zzlmVar.zzf(i3, zzkz.zza(t, iZzd2 & 1048575));
                        }
                        break;
                    case 16:
                        if (zza((Object) t, i2)) {
                            zzlmVar.zze(i3, zzkz.zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case 17:
                        if (zza((Object) t, i2)) {
                            zzlmVar.zzb(i3, zzkz.zzf(t, iZzd2 & 1048575), zza(i2));
                        }
                        break;
                    case 18:
                        zzkd.zza(this.zzc[i2], (List<Double>) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, false);
                        break;
                    case 19:
                        zzkd.zzb(this.zzc[i2], (List<Float>) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, false);
                        break;
                    case 20:
                        zzkd.zzc(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, false);
                        break;
                    case 21:
                        zzkd.zzd(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, false);
                        break;
                    case 22:
                        zzkd.zzh(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, false);
                        break;
                    case 23:
                        zzkd.zzf(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, false);
                        break;
                    case 24:
                        zzkd.zzk(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, false);
                        break;
                    case 25:
                        zzkd.zzn(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, false);
                        break;
                    case 26:
                        zzkd.zza(this.zzc[i2], (List<String>) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar);
                        break;
                    case 27:
                        zzkd.zza(this.zzc[i2], (List<?>) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, zza(i2));
                        break;
                    case 28:
                        zzkd.zzb(this.zzc[i2], (List<zzgp>) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar);
                        break;
                    case 29:
                        zzkd.zzi(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, false);
                        break;
                    case 30:
                        zzkd.zzm(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, false);
                        break;
                    case 31:
                        zzkd.zzl(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, false);
                        break;
                    case 32:
                        zzkd.zzg(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, false);
                        break;
                    case 33:
                        zzkd.zzj(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, false);
                        break;
                    case 34:
                        zzkd.zze(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, false);
                        break;
                    case 35:
                        zzkd.zza(this.zzc[i2], (List<Double>) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, true);
                        break;
                    case 36:
                        zzkd.zzb(this.zzc[i2], (List<Float>) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, true);
                        break;
                    case 37:
                        zzkd.zzc(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, true);
                        break;
                    case 38:
                        zzkd.zzd(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, true);
                        break;
                    case 39:
                        zzkd.zzh(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, true);
                        break;
                    case 40:
                        zzkd.zzf(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, true);
                        break;
                    case 41:
                        zzkd.zzk(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, true);
                        break;
                    case 42:
                        zzkd.zzn(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, true);
                        break;
                    case 43:
                        zzkd.zzi(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, true);
                        break;
                    case 44:
                        zzkd.zzm(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, true);
                        break;
                    case 45:
                        zzkd.zzl(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, true);
                        break;
                    case 46:
                        zzkd.zzg(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, true);
                        break;
                    case 47:
                        zzkd.zzj(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, true);
                        break;
                    case 48:
                        zzkd.zze(this.zzc[i2], (List) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, true);
                        break;
                    case 49:
                        zzkd.zzb(this.zzc[i2], (List<?>) zzkz.zzf(t, iZzd2 & 1048575), zzlmVar, zza(i2));
                        break;
                    case 50:
                        zza(zzlmVar, i3, zzkz.zzf(t, iZzd2 & 1048575), i2);
                        break;
                    case 51:
                        if (zza(t, i3, i2)) {
                            zzlmVar.zza(i3, zzb(t, iZzd2 & 1048575));
                        }
                        break;
                    case 52:
                        if (zza(t, i3, i2)) {
                            zzlmVar.zza(i3, zzc(t, iZzd2 & 1048575));
                        }
                        break;
                    case 53:
                        if (zza(t, i3, i2)) {
                            zzlmVar.zza(i3, zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 54:
                        if (zza(t, i3, i2)) {
                            zzlmVar.zzc(i3, zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 55:
                        if (zza(t, i3, i2)) {
                            zzlmVar.zzc(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 56:
                        if (zza(t, i3, i2)) {
                            zzlmVar.zzd(i3, zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 57:
                        if (zza(t, i3, i2)) {
                            zzlmVar.zzd(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 58:
                        if (zza(t, i3, i2)) {
                            zzlmVar.zza(i3, zzf(t, iZzd2 & 1048575));
                        }
                        break;
                    case 59:
                        if (zza(t, i3, i2)) {
                            zza(i3, zzkz.zzf(t, iZzd2 & 1048575), zzlmVar);
                        }
                        break;
                    case 60:
                        if (zza(t, i3, i2)) {
                            zzlmVar.zza(i3, zzkz.zzf(t, iZzd2 & 1048575), zza(i2));
                        }
                        break;
                    case 61:
                        if (zza(t, i3, i2)) {
                            zzlmVar.zza(i3, (zzgp) zzkz.zzf(t, iZzd2 & 1048575));
                        }
                        break;
                    case 62:
                        if (zza(t, i3, i2)) {
                            zzlmVar.zze(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 63:
                        if (zza(t, i3, i2)) {
                            zzlmVar.zzb(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 64:
                        if (zza(t, i3, i2)) {
                            zzlmVar.zza(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 65:
                        if (zza(t, i3, i2)) {
                            zzlmVar.zzb(i3, zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 66:
                        if (zza(t, i3, i2)) {
                            zzlmVar.zzf(i3, zzd(t, iZzd2 & 1048575));
                        }
                        break;
                    case 67:
                        if (zza(t, i3, i2)) {
                            zzlmVar.zze(i3, zze(t, iZzd2 & 1048575));
                        }
                        break;
                    case 68:
                        if (zza(t, i3, i2)) {
                            zzlmVar.zzb(i3, zzkz.zzf(t, iZzd2 & 1048575), zza(i2));
                        }
                        break;
                }
            }
            while (entry != null) {
                this.zzr.zza(zzlmVar, entry);
                entry = itZzd.hasNext() ? (Map.Entry) itZzd.next() : null;
            }
            zza(this.zzq, t, zzlmVar);
            return;
        }
        zzb((Object) t, zzlmVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    private final void zzb(T t, zzlm zzlmVar) throws IOException {
        Iterator itZzd;
        Map.Entry<?, ?> entry;
        int i;
        if (this.zzh) {
            zzhr<T> zzhrVarZza = this.zzr.zza(t);
            if (zzhrVarZza.zza.isEmpty()) {
                itZzd = null;
                entry = null;
            } else {
                itZzd = zzhrVarZza.zzd();
                entry = (Map.Entry) itZzd.next();
            }
        } else {
            itZzd = null;
            entry = null;
        }
        int length = this.zzc.length;
        Unsafe unsafe = zzb;
        int i2 = 1048575;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iZzd = zzd(i4);
            int[] iArr = this.zzc;
            int i5 = iArr[i4];
            int i6 = (iZzd & 267386880) >>> 20;
            if (i6 <= 17) {
                int i7 = iArr[i4 + 2];
                int i8 = i7 & 1048575;
                if (i8 != i2) {
                    i3 = unsafe.getInt(t, i8);
                    i2 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            while (entry != null && this.zzr.zza(entry) <= i5) {
                this.zzr.zza(zzlmVar, entry);
                entry = itZzd.hasNext() ? (Map.Entry) itZzd.next() : null;
            }
            long j = iZzd & 1048575;
            switch (i6) {
                case 0:
                    if ((i & i3) != 0) {
                        zzlmVar.zza(i5, zzkz.zze(t, j));
                        continue;
                    }
                    break;
                case 1:
                    if ((i & i3) != 0) {
                        zzlmVar.zza(i5, zzkz.zzd(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 2:
                    if ((i & i3) != 0) {
                        zzlmVar.zza(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 3:
                    if ((i & i3) != 0) {
                        zzlmVar.zzc(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 4:
                    if ((i & i3) != 0) {
                        zzlmVar.zzc(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 5:
                    if ((i & i3) != 0) {
                        zzlmVar.zzd(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 6:
                    if ((i & i3) != 0) {
                        zzlmVar.zzd(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 7:
                    if ((i & i3) != 0) {
                        zzlmVar.zza(i5, zzkz.zzc(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 8:
                    if ((i & i3) != 0) {
                        zza(i5, unsafe.getObject(t, j), zzlmVar);
                    } else {
                        continue;
                    }
                    break;
                case 9:
                    if ((i & i3) != 0) {
                        zzlmVar.zza(i5, unsafe.getObject(t, j), zza(i4));
                    } else {
                        continue;
                    }
                    break;
                case 10:
                    if ((i & i3) != 0) {
                        zzlmVar.zza(i5, (zzgp) unsafe.getObject(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 11:
                    if ((i & i3) != 0) {
                        zzlmVar.zze(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 12:
                    if ((i & i3) != 0) {
                        zzlmVar.zzb(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 13:
                    if ((i & i3) != 0) {
                        zzlmVar.zza(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 14:
                    if ((i & i3) != 0) {
                        zzlmVar.zzb(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 15:
                    if ((i & i3) != 0) {
                        zzlmVar.zzf(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 16:
                    if ((i & i3) != 0) {
                        zzlmVar.zze(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 17:
                    if ((i & i3) != 0) {
                        zzlmVar.zzb(i5, unsafe.getObject(t, j), zza(i4));
                    } else {
                        continue;
                    }
                    break;
                case 18:
                    zzkd.zza(this.zzc[i4], (List<Double>) unsafe.getObject(t, j), zzlmVar, false);
                    break;
                case 19:
                    zzkd.zzb(this.zzc[i4], (List<Float>) unsafe.getObject(t, j), zzlmVar, false);
                    break;
                case 20:
                    zzkd.zzc(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, false);
                    break;
                case 21:
                    zzkd.zzd(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, false);
                    break;
                case 22:
                    zzkd.zzh(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, false);
                    break;
                case 23:
                    zzkd.zzf(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, false);
                    break;
                case 24:
                    zzkd.zzk(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, false);
                    break;
                case 25:
                    zzkd.zzn(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, false);
                    break;
                case 26:
                    zzkd.zza(this.zzc[i4], (List<String>) unsafe.getObject(t, j), zzlmVar);
                    break;
                case 27:
                    zzkd.zza(this.zzc[i4], (List<?>) unsafe.getObject(t, j), zzlmVar, zza(i4));
                    break;
                case 28:
                    zzkd.zzb(this.zzc[i4], (List<zzgp>) unsafe.getObject(t, j), zzlmVar);
                    break;
                case 29:
                    zzkd.zzi(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, false);
                    break;
                case 30:
                    zzkd.zzm(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, false);
                    break;
                case 31:
                    zzkd.zzl(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, false);
                    break;
                case 32:
                    zzkd.zzg(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, false);
                    break;
                case 33:
                    zzkd.zzj(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, false);
                    break;
                case 34:
                    zzkd.zze(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, false);
                    break;
                case 35:
                    zzkd.zza(this.zzc[i4], (List<Double>) unsafe.getObject(t, j), zzlmVar, true);
                    break;
                case 36:
                    zzkd.zzb(this.zzc[i4], (List<Float>) unsafe.getObject(t, j), zzlmVar, true);
                    break;
                case 37:
                    zzkd.zzc(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, true);
                    break;
                case 38:
                    zzkd.zzd(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, true);
                    break;
                case 39:
                    zzkd.zzh(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, true);
                    break;
                case 40:
                    zzkd.zzf(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, true);
                    break;
                case 41:
                    zzkd.zzk(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, true);
                    break;
                case 42:
                    zzkd.zzn(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, true);
                    break;
                case 43:
                    zzkd.zzi(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, true);
                    break;
                case 44:
                    zzkd.zzm(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, true);
                    break;
                case 45:
                    zzkd.zzl(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, true);
                    break;
                case 46:
                    zzkd.zzg(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, true);
                    break;
                case 47:
                    zzkd.zzj(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, true);
                    break;
                case 48:
                    zzkd.zze(this.zzc[i4], (List) unsafe.getObject(t, j), zzlmVar, true);
                    break;
                case 49:
                    zzkd.zzb(this.zzc[i4], (List<?>) unsafe.getObject(t, j), zzlmVar, zza(i4));
                    break;
                case 50:
                    zza(zzlmVar, i5, unsafe.getObject(t, j), i4);
                    break;
                case 51:
                    if (zza(t, i5, i4)) {
                        zzlmVar.zza(i5, zzb(t, j));
                    }
                    break;
                case 52:
                    if (zza(t, i5, i4)) {
                        zzlmVar.zza(i5, zzc(t, j));
                    }
                    break;
                case 53:
                    if (zza(t, i5, i4)) {
                        zzlmVar.zza(i5, zze(t, j));
                    }
                    break;
                case 54:
                    if (zza(t, i5, i4)) {
                        zzlmVar.zzc(i5, zze(t, j));
                    }
                    break;
                case 55:
                    if (zza(t, i5, i4)) {
                        zzlmVar.zzc(i5, zzd(t, j));
                    }
                    break;
                case 56:
                    if (zza(t, i5, i4)) {
                        zzlmVar.zzd(i5, zze(t, j));
                    }
                    break;
                case 57:
                    if (zza(t, i5, i4)) {
                        zzlmVar.zzd(i5, zzd(t, j));
                    }
                    break;
                case 58:
                    if (zza(t, i5, i4)) {
                        zzlmVar.zza(i5, zzf(t, j));
                    }
                    break;
                case 59:
                    if (zza(t, i5, i4)) {
                        zza(i5, unsafe.getObject(t, j), zzlmVar);
                    }
                    break;
                case 60:
                    if (zza(t, i5, i4)) {
                        zzlmVar.zza(i5, unsafe.getObject(t, j), zza(i4));
                    }
                    break;
                case 61:
                    if (zza(t, i5, i4)) {
                        zzlmVar.zza(i5, (zzgp) unsafe.getObject(t, j));
                    }
                    break;
                case 62:
                    if (zza(t, i5, i4)) {
                        zzlmVar.zze(i5, zzd(t, j));
                    }
                    break;
                case 63:
                    if (zza(t, i5, i4)) {
                        zzlmVar.zzb(i5, zzd(t, j));
                    }
                    break;
                case 64:
                    if (zza(t, i5, i4)) {
                        zzlmVar.zza(i5, zzd(t, j));
                    }
                    break;
                case 65:
                    if (zza(t, i5, i4)) {
                        zzlmVar.zzb(i5, zze(t, j));
                    }
                    break;
                case 66:
                    if (zza(t, i5, i4)) {
                        zzlmVar.zzf(i5, zzd(t, j));
                    }
                    break;
                case 67:
                    if (zza(t, i5, i4)) {
                        zzlmVar.zze(i5, zze(t, j));
                    }
                    break;
                case 68:
                    if (zza(t, i5, i4)) {
                        zzlmVar.zzb(i5, unsafe.getObject(t, j), zza(i4));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.zzr.zza(zzlmVar, entry);
            entry = itZzd.hasNext() ? (Map.Entry) itZzd.next() : null;
        }
        zza(this.zzq, t, zzlmVar);
    }

    private final <K, V> void zza(zzlm zzlmVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zzlmVar.zza(i, this.zzs.zzf(zzb(i2)), this.zzs.zzb(obj));
        }
    }

    private static <UT, UB> void zza(zzkt<UT, UB> zzktVar, T t, zzlm zzlmVar) throws IOException {
        zzktVar.zza(zzktVar.zzb(t), zzlmVar);
    }

    /* JADX WARN: Code duplicated, block: B:166:0x05cb A[LOOP:5: B:164:0x05c7->B:166:0x05cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:168:0x05d8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.gms.internal.measurement.zzkb
    public final void zza(T t, zzjy zzjyVar, zzhl zzhlVar) throws IOException {
        int i;
        if (zzhlVar == null) {
            throw null;
        }
        zzkt<?, ?> zzktVar = this.zzq;
        zzhn<?> zzhnVar = this.zzr;
        zzhr zzhrVarZzb = null;
        Object objZza = null;
        while (true) {
            try {
                int iZza = zzjyVar.zza();
                int iZzg = zzg(iZza);
                if (iZzg >= 0) {
                    int iZzd = zzd(iZzg);
                    switch ((267386880 & iZzd) >>> 20) {
                        case 0:
                            zzkz.zza(t, iZzd & 1048575, zzjyVar.zzd());
                            zzb((Object) t, iZzg);
                            continue;
                        case 1:
                            zzkz.zza((Object) t, iZzd & 1048575, zzjyVar.zze());
                            zzb((Object) t, iZzg);
                            continue;
                        case 2:
                            zzkz.zza((Object) t, iZzd & 1048575, zzjyVar.zzg());
                            zzb((Object) t, iZzg);
                            continue;
                        case 3:
                            zzkz.zza((Object) t, iZzd & 1048575, zzjyVar.zzf());
                            zzb((Object) t, iZzg);
                            continue;
                        case 4:
                            zzkz.zza((Object) t, iZzd & 1048575, zzjyVar.zzh());
                            zzb((Object) t, iZzg);
                            continue;
                        case 5:
                            zzkz.zza((Object) t, iZzd & 1048575, zzjyVar.zzi());
                            zzb((Object) t, iZzg);
                            continue;
                        case 6:
                            zzkz.zza((Object) t, iZzd & 1048575, zzjyVar.zzj());
                            zzb((Object) t, iZzg);
                            continue;
                        case 7:
                            zzkz.zza(t, iZzd & 1048575, zzjyVar.zzk());
                            zzb((Object) t, iZzg);
                            continue;
                        case 8:
                            zza(t, iZzd, zzjyVar);
                            zzb((Object) t, iZzg);
                            continue;
                        case 9:
                            if (zza((Object) t, iZzg)) {
                                long j = iZzd & 1048575;
                                zzkz.zza(t, j, zzia.zza(zzkz.zzf(t, j), zzjyVar.zza(zza(iZzg), zzhlVar)));
                            } else {
                                zzkz.zza(t, iZzd & 1048575, zzjyVar.zza(zza(iZzg), zzhlVar));
                                zzb((Object) t, iZzg);
                                continue;
                            }
                            break;
                        case 10:
                            zzkz.zza(t, iZzd & 1048575, zzjyVar.zzn());
                            zzb((Object) t, iZzg);
                            continue;
                        case 11:
                            zzkz.zza((Object) t, iZzd & 1048575, zzjyVar.zzo());
                            zzb((Object) t, iZzg);
                            continue;
                        case 12:
                            int iZzp = zzjyVar.zzp();
                            zzif zzifVarZzc = zzc(iZzg);
                            if (zzifVarZzc == null || zzifVarZzc.zza(iZzp)) {
                                zzkz.zza((Object) t, iZzd & 1048575, iZzp);
                                zzb((Object) t, iZzg);
                                continue;
                            } else {
                                objZza = zzkd.zza(iZza, iZzp, objZza, (zzkt<UT, Object>) zzktVar);
                            }
                            break;
                        case 13:
                            zzkz.zza((Object) t, iZzd & 1048575, zzjyVar.zzq());
                            zzb((Object) t, iZzg);
                            continue;
                        case 14:
                            zzkz.zza((Object) t, iZzd & 1048575, zzjyVar.zzr());
                            zzb((Object) t, iZzg);
                            continue;
                        case 15:
                            zzkz.zza((Object) t, iZzd & 1048575, zzjyVar.zzs());
                            zzb((Object) t, iZzg);
                            continue;
                        case 16:
                            zzkz.zza((Object) t, iZzd & 1048575, zzjyVar.zzt());
                            zzb((Object) t, iZzg);
                            continue;
                        case 17:
                            if (zza((Object) t, iZzg)) {
                                long j2 = iZzd & 1048575;
                                zzkz.zza(t, j2, zzia.zza(zzkz.zzf(t, j2), zzjyVar.zzb(zza(iZzg), zzhlVar)));
                            } else {
                                zzkz.zza(t, iZzd & 1048575, zzjyVar.zzb(zza(iZzg), zzhlVar));
                                zzb((Object) t, iZzg);
                                continue;
                            }
                            break;
                        case 18:
                            zzjyVar.zza(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 19:
                            zzjyVar.zzb(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 20:
                            zzjyVar.zzd(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 21:
                            zzjyVar.zzc(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 22:
                            zzjyVar.zze(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 23:
                            zzjyVar.zzf(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 24:
                            zzjyVar.zzg(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 25:
                            zzjyVar.zzh(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 26:
                            if (zzf(iZzd)) {
                                zzjyVar.zzj(this.zzp.zza(t, iZzd & 1048575));
                            } else {
                                zzjyVar.zzi(this.zzp.zza(t, iZzd & 1048575));
                                continue;
                            }
                            break;
                        case 27:
                            zzjyVar.zza(this.zzp.zza(t, iZzd & 1048575), zza(iZzg), zzhlVar);
                            continue;
                        case 28:
                            zzjyVar.zzk(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 29:
                            zzjyVar.zzl(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 30:
                            List<Integer> listZza = this.zzp.zza(t, iZzd & 1048575);
                            zzjyVar.zzm(listZza);
                            objZza = zzkd.zza(iZza, listZza, zzc(iZzg), objZza, zzktVar);
                            continue;
                        case 31:
                            zzjyVar.zzn(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 32:
                            zzjyVar.zzo(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 33:
                            zzjyVar.zzp(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 34:
                            zzjyVar.zzq(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 35:
                            zzjyVar.zza(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 36:
                            zzjyVar.zzb(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 37:
                            zzjyVar.zzd(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 38:
                            zzjyVar.zzc(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 39:
                            zzjyVar.zze(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 40:
                            zzjyVar.zzf(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 41:
                            zzjyVar.zzg(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 42:
                            zzjyVar.zzh(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 43:
                            zzjyVar.zzl(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 44:
                            List<Integer> listZza2 = this.zzp.zza(t, iZzd & 1048575);
                            zzjyVar.zzm(listZza2);
                            objZza = zzkd.zza(iZza, listZza2, zzc(iZzg), objZza, zzktVar);
                            continue;
                        case 45:
                            zzjyVar.zzn(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 46:
                            zzjyVar.zzo(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 47:
                            zzjyVar.zzp(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 48:
                            zzjyVar.zzq(this.zzp.zza(t, iZzd & 1048575));
                            continue;
                        case 49:
                            zzjyVar.zzb(this.zzp.zza(t, iZzd & 1048575), zza(iZzg), zzhlVar);
                            continue;
                        case 50:
                            Object objZzb = zzb(iZzg);
                            long jZzd = zzd(iZzg) & 1048575;
                            Object objZzf = zzkz.zzf(t, jZzd);
                            if (objZzf == null) {
                                objZzf = this.zzs.zze(objZzb);
                                zzkz.zza(t, jZzd, objZzf);
                            } else if (this.zzs.zzc(objZzf)) {
                                Object objZze = this.zzs.zze(objZzb);
                                this.zzs.zza(objZze, objZzf);
                                zzkz.zza(t, jZzd, objZze);
                                objZzf = objZze;
                            }
                            zzjyVar.zza(this.zzs.zza(objZzf), this.zzs.zzf(objZzb), zzhlVar);
                            continue;
                        case 51:
                            zzkz.zza(t, iZzd & 1048575, Double.valueOf(zzjyVar.zzd()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 52:
                            zzkz.zza(t, iZzd & 1048575, Float.valueOf(zzjyVar.zze()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 53:
                            zzkz.zza(t, iZzd & 1048575, Long.valueOf(zzjyVar.zzg()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 54:
                            zzkz.zza(t, iZzd & 1048575, Long.valueOf(zzjyVar.zzf()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 55:
                            zzkz.zza(t, iZzd & 1048575, Integer.valueOf(zzjyVar.zzh()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 56:
                            zzkz.zza(t, iZzd & 1048575, Long.valueOf(zzjyVar.zzi()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 57:
                            zzkz.zza(t, iZzd & 1048575, Integer.valueOf(zzjyVar.zzj()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 58:
                            zzkz.zza(t, iZzd & 1048575, Boolean.valueOf(zzjyVar.zzk()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 59:
                            zza(t, iZzd, zzjyVar);
                            zzb(t, iZza, iZzg);
                            continue;
                        case 60:
                            if (zza(t, iZza, iZzg)) {
                                long j3 = iZzd & 1048575;
                                zzkz.zza(t, j3, zzia.zza(zzkz.zzf(t, j3), zzjyVar.zza(zza(iZzg), zzhlVar)));
                            } else {
                                zzkz.zza(t, iZzd & 1048575, zzjyVar.zza(zza(iZzg), zzhlVar));
                                zzb((Object) t, iZzg);
                            }
                            zzb(t, iZza, iZzg);
                            continue;
                        case 61:
                            zzkz.zza(t, iZzd & 1048575, zzjyVar.zzn());
                            zzb(t, iZza, iZzg);
                            continue;
                        case 62:
                            zzkz.zza(t, iZzd & 1048575, Integer.valueOf(zzjyVar.zzo()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 63:
                            int iZzp2 = zzjyVar.zzp();
                            zzif zzifVarZzc2 = zzc(iZzg);
                            if (zzifVarZzc2 == null || zzifVarZzc2.zza(iZzp2)) {
                                zzkz.zza(t, iZzd & 1048575, Integer.valueOf(iZzp2));
                                zzb(t, iZza, iZzg);
                                continue;
                            } else {
                                objZza = zzkd.zza(iZza, iZzp2, objZza, (zzkt<UT, Object>) zzktVar);
                            }
                            break;
                        case 64:
                            zzkz.zza(t, iZzd & 1048575, Integer.valueOf(zzjyVar.zzq()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 65:
                            zzkz.zza(t, iZzd & 1048575, Long.valueOf(zzjyVar.zzr()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 66:
                            zzkz.zza(t, iZzd & 1048575, Integer.valueOf(zzjyVar.zzs()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 67:
                            zzkz.zza(t, iZzd & 1048575, Long.valueOf(zzjyVar.zzt()));
                            zzb(t, iZza, iZzg);
                            continue;
                        case 68:
                            zzkz.zza(t, iZzd & 1048575, zzjyVar.zzb(zza(iZzg), zzhlVar));
                            zzb(t, iZza, iZzg);
                            continue;
                        default:
                            if (objZza == null) {
                                try {
                                    objZza = zzktVar.zza();
                                } catch (zzii unused) {
                                    zzktVar.zza(zzjyVar);
                                    if (objZza == null) {
                                        objZza = zzktVar.zzc(t);
                                    }
                                    if (!zzktVar.zza((Object) objZza, zzjyVar)) {
                                        for (int i2 = this.zzm; i2 < this.zzn; i2++) {
                                            objZza = zza((Object) t, this.zzl[i2], objZza, (zzkt<UT, Object>) zzktVar);
                                        }
                                        if (objZza != null) {
                                            zzktVar.zzb(t, (Object) objZza);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                break;
                            }
                            if (!zzktVar.zza((Object) objZza, zzjyVar)) {
                                for (int i3 = this.zzm; i3 < this.zzn; i3++) {
                                    objZza = zza((Object) t, this.zzl[i3], objZza, (zzkt<UT, Object>) zzktVar);
                                }
                                if (objZza != null) {
                                    zzktVar.zzb(t, (Object) objZza);
                                    return;
                                }
                                return;
                            }
                            break;
                            break;
                    }
                    for (i = this.zzm; i < this.zzn; i++) {
                        objZza = zza((Object) t, this.zzl[i], objZza, (zzkt<UT, Object>) zzktVar);
                    }
                    if (objZza != null) {
                        zzktVar.zzb(t, (Object) objZza);
                    }
                    throw th;
                }
                if (iZza == Integer.MAX_VALUE) {
                    for (int i4 = this.zzm; i4 < this.zzn; i4++) {
                        objZza = zza((Object) t, this.zzl[i4], objZza, (zzkt<UT, Object>) zzktVar);
                    }
                    if (objZza != null) {
                        zzktVar.zzb(t, (Object) objZza);
                        return;
                    }
                    return;
                }
                Object objZza2 = !this.zzh ? null : zzhnVar.zza(zzhlVar, this.zzg, iZza);
                if (objZza2 != null) {
                    if (zzhrVarZzb == null) {
                        zzhrVarZzb = zzhnVar.zzb(t);
                    }
                    zzhr zzhrVar = zzhrVarZzb;
                    objZza = zzhnVar.zza(zzjyVar, objZza2, zzhlVar, zzhrVar, objZza, zzktVar);
                    zzhrVarZzb = zzhrVar;
                } else {
                    zzktVar.zza(zzjyVar);
                    if (objZza == null) {
                        objZza = zzktVar.zzc(t);
                    }
                    if (!zzktVar.zza((Object) objZza, zzjyVar)) {
                        for (int i5 = this.zzm; i5 < this.zzn; i5++) {
                            objZza = zza((Object) t, this.zzl[i5], objZza, (zzkt<UT, Object>) zzktVar);
                        }
                        if (objZza != null) {
                            zzktVar.zzb(t, (Object) objZza);
                            return;
                        }
                        return;
                    }
                }
            } catch (Throwable th) {
                while (i < this.zzn) {
                    objZza = zza((Object) t, this.zzl[i], objZza, (zzkt<UT, Object>) zzktVar);
                }
                if (objZza != null) {
                    zzktVar.zzb(t, (Object) objZza);
                }
                throw th;
            }
        }
    }

    private static zzks zze(Object obj) {
        zzhy zzhyVar = (zzhy) obj;
        zzks zzksVar = zzhyVar.zzb;
        if (zzksVar != zzks.zza()) {
            return zzksVar;
        }
        zzks zzksVarZzb = zzks.zzb();
        zzhyVar.zzb = zzksVarZzb;
        return zzksVarZzb;
    }

    private static int zza(byte[] bArr, int i, int i2, zzlg zzlgVar, Class<?> cls, zzgo zzgoVar) throws IOException {
        switch (zzjm.zza[zzlgVar.ordinal()]) {
            case 1:
                int iZzb = zzgl.zzb(bArr, i, zzgoVar);
                zzgoVar.zzc = Boolean.valueOf(zzgoVar.zzb != 0);
                return iZzb;
            case 2:
                return zzgl.zze(bArr, i, zzgoVar);
            case 3:
                zzgoVar.zzc = Double.valueOf(zzgl.zzc(bArr, i));
                return i + 8;
            case 4:
            case 5:
                zzgoVar.zzc = Integer.valueOf(zzgl.zza(bArr, i));
                return i + 4;
            case 6:
            case 7:
                zzgoVar.zzc = Long.valueOf(zzgl.zzb(bArr, i));
                return i + 8;
            case 8:
                zzgoVar.zzc = Float.valueOf(zzgl.zzd(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int iZza = zzgl.zza(bArr, i, zzgoVar);
                zzgoVar.zzc = Integer.valueOf(zzgoVar.zza);
                return iZza;
            case 12:
            case 13:
                int iZzb2 = zzgl.zzb(bArr, i, zzgoVar);
                zzgoVar.zzc = Long.valueOf(zzgoVar.zzb);
                return iZzb2;
            case 14:
                return zzgl.zza(zzjx.zza().zza((Class) cls), bArr, i, i2, zzgoVar);
            case 15:
                int iZza2 = zzgl.zza(bArr, i, zzgoVar);
                zzgoVar.zzc = Integer.valueOf(zzhb.zze(zzgoVar.zza));
                return iZza2;
            case 16:
                int iZzb3 = zzgl.zzb(bArr, i, zzgoVar);
                zzgoVar.zzc = Long.valueOf(zzhb.zza(zzgoVar.zzb));
                return iZzb3;
            case 17:
                return zzgl.zzd(bArr, i, zzgoVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    private final int zza(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, zzgo zzgoVar) throws IOException {
        int iZza;
        int iZza2 = i;
        zzig zzigVarZza = (zzig) zzb.getObject(t, j2);
        if (!zzigVarZza.zza()) {
            int size = zzigVarZza.size();
            zzigVarZza = zzigVarZza.zza(size == 0 ? 10 : size << 1);
            zzb.putObject(t, j2, zzigVarZza);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    zzhj zzhjVar = (zzhj) zzigVarZza;
                    int iZza3 = zzgl.zza(bArr, iZza2, zzgoVar);
                    int i8 = zzgoVar.zza + iZza3;
                    while (iZza3 < i8) {
                        zzhjVar.zza(zzgl.zzc(bArr, iZza3));
                        iZza3 += 8;
                    }
                    if (iZza3 == i8) {
                        return iZza3;
                    }
                    throw zzij.zza();
                }
                if (i5 == 1) {
                    zzhj zzhjVar2 = (zzhj) zzigVarZza;
                    zzhjVar2.zza(zzgl.zzc(bArr, i));
                    while (true) {
                        int i9 = iZza2 + 8;
                        if (i9 >= i2) {
                            return i9;
                        }
                        iZza2 = zzgl.zza(bArr, i9, zzgoVar);
                        if (i3 != zzgoVar.zza) {
                            return i9;
                        }
                        zzhjVar2.zza(zzgl.zzc(bArr, iZza2));
                    }
                }
                return iZza2;
            case 19:
            case 36:
                if (i5 == 2) {
                    zzhx zzhxVar = (zzhx) zzigVarZza;
                    int iZza4 = zzgl.zza(bArr, iZza2, zzgoVar);
                    int i10 = zzgoVar.zza + iZza4;
                    while (iZza4 < i10) {
                        zzhxVar.zza(zzgl.zzd(bArr, iZza4));
                        iZza4 += 4;
                    }
                    if (iZza4 == i10) {
                        return iZza4;
                    }
                    throw zzij.zza();
                }
                if (i5 == 5) {
                    zzhx zzhxVar2 = (zzhx) zzigVarZza;
                    zzhxVar2.zza(zzgl.zzd(bArr, i));
                    while (true) {
                        int i11 = iZza2 + 4;
                        if (i11 >= i2) {
                            return i11;
                        }
                        iZza2 = zzgl.zza(bArr, i11, zzgoVar);
                        if (i3 != zzgoVar.zza) {
                            return i11;
                        }
                        zzhxVar2.zza(zzgl.zzd(bArr, iZza2));
                    }
                }
                return iZza2;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    zzix zzixVar = (zzix) zzigVarZza;
                    int iZza5 = zzgl.zza(bArr, iZza2, zzgoVar);
                    int i12 = zzgoVar.zza + iZza5;
                    while (iZza5 < i12) {
                        iZza5 = zzgl.zzb(bArr, iZza5, zzgoVar);
                        zzixVar.zza(zzgoVar.zzb);
                    }
                    if (iZza5 == i12) {
                        return iZza5;
                    }
                    throw zzij.zza();
                }
                if (i5 == 0) {
                    zzix zzixVar2 = (zzix) zzigVarZza;
                    int iZzb = zzgl.zzb(bArr, iZza2, zzgoVar);
                    zzixVar2.zza(zzgoVar.zzb);
                    while (iZzb < i2) {
                        int iZza6 = zzgl.zza(bArr, iZzb, zzgoVar);
                        if (i3 != zzgoVar.zza) {
                            return iZzb;
                        }
                        iZzb = zzgl.zzb(bArr, iZza6, zzgoVar);
                        zzixVar2.zza(zzgoVar.zzb);
                    }
                    return iZzb;
                }
                return iZza2;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return zzgl.zza(bArr, iZza2, (zzig<?>) zzigVarZza, zzgoVar);
                }
                if (i5 == 0) {
                    return zzgl.zza(i3, bArr, i, i2, (zzig<?>) zzigVarZza, zzgoVar);
                }
                return iZza2;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    zzix zzixVar3 = (zzix) zzigVarZza;
                    int iZza7 = zzgl.zza(bArr, iZza2, zzgoVar);
                    int i13 = zzgoVar.zza + iZza7;
                    while (iZza7 < i13) {
                        zzixVar3.zza(zzgl.zzb(bArr, iZza7));
                        iZza7 += 8;
                    }
                    if (iZza7 == i13) {
                        return iZza7;
                    }
                    throw zzij.zza();
                }
                if (i5 == 1) {
                    zzix zzixVar4 = (zzix) zzigVarZza;
                    zzixVar4.zza(zzgl.zzb(bArr, i));
                    while (true) {
                        int i14 = iZza2 + 8;
                        if (i14 >= i2) {
                            return i14;
                        }
                        iZza2 = zzgl.zza(bArr, i14, zzgoVar);
                        if (i3 != zzgoVar.zza) {
                            return i14;
                        }
                        zzixVar4.zza(zzgl.zzb(bArr, iZza2));
                    }
                }
                return iZza2;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    zzib zzibVar = (zzib) zzigVarZza;
                    int iZza8 = zzgl.zza(bArr, iZza2, zzgoVar);
                    int i15 = zzgoVar.zza + iZza8;
                    while (iZza8 < i15) {
                        zzibVar.zzd(zzgl.zza(bArr, iZza8));
                        iZza8 += 4;
                    }
                    if (iZza8 == i15) {
                        return iZza8;
                    }
                    throw zzij.zza();
                }
                if (i5 == 5) {
                    zzib zzibVar2 = (zzib) zzigVarZza;
                    zzibVar2.zzd(zzgl.zza(bArr, i));
                    while (true) {
                        int i16 = iZza2 + 4;
                        if (i16 >= i2) {
                            return i16;
                        }
                        iZza2 = zzgl.zza(bArr, i16, zzgoVar);
                        if (i3 != zzgoVar.zza) {
                            return i16;
                        }
                        zzibVar2.zzd(zzgl.zza(bArr, iZza2));
                    }
                }
                return iZza2;
            case 25:
            case 42:
                if (i5 == 2) {
                    zzgn zzgnVar = (zzgn) zzigVarZza;
                    iZza = zzgl.zza(bArr, iZza2, zzgoVar);
                    int i17 = zzgoVar.zza + iZza;
                    while (iZza < i17) {
                        iZza = zzgl.zzb(bArr, iZza, zzgoVar);
                        zzgnVar.zza(zzgoVar.zzb != 0);
                    }
                    if (iZza != i17) {
                        throw zzij.zza();
                    }
                    return iZza;
                }
                if (i5 == 0) {
                    zzgn zzgnVar2 = (zzgn) zzigVarZza;
                    iZza2 = zzgl.zzb(bArr, iZza2, zzgoVar);
                    zzgnVar2.zza(zzgoVar.zzb != 0);
                    while (iZza2 < i2) {
                        int iZza9 = zzgl.zza(bArr, iZza2, zzgoVar);
                        if (i3 == zzgoVar.zza) {
                            iZza2 = zzgl.zzb(bArr, iZza9, zzgoVar);
                            zzgnVar2.zza(zzgoVar.zzb != 0);
                        }
                    }
                }
                return iZza2;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        iZza2 = zzgl.zza(bArr, iZza2, zzgoVar);
                        int i18 = zzgoVar.zza;
                        if (i18 < 0) {
                            throw zzij.zzb();
                        }
                        if (i18 == 0) {
                            zzigVarZza.add("");
                        } else {
                            zzigVarZza.add(new String(bArr, iZza2, i18, zzia.zza));
                            iZza2 += i18;
                        }
                        while (iZza2 < i2) {
                            int iZza10 = zzgl.zza(bArr, iZza2, zzgoVar);
                            if (i3 == zzgoVar.zza) {
                                iZza2 = zzgl.zza(bArr, iZza10, zzgoVar);
                                int i19 = zzgoVar.zza;
                                if (i19 < 0) {
                                    throw zzij.zzb();
                                }
                                if (i19 == 0) {
                                    zzigVarZza.add("");
                                } else {
                                    zzigVarZza.add(new String(bArr, iZza2, i19, zzia.zza));
                                    iZza2 += i19;
                                }
                            }
                        }
                    } else {
                        iZza2 = zzgl.zza(bArr, iZza2, zzgoVar);
                        int i20 = zzgoVar.zza;
                        if (i20 < 0) {
                            throw zzij.zzb();
                        }
                        if (i20 == 0) {
                            zzigVarZza.add("");
                        } else {
                            int i21 = iZza2 + i20;
                            if (!zzlb.zza(bArr, iZza2, i21)) {
                                throw zzij.zzh();
                            }
                            zzigVarZza.add(new String(bArr, iZza2, i20, zzia.zza));
                            iZza2 = i21;
                        }
                        while (iZza2 < i2) {
                            int iZza11 = zzgl.zza(bArr, iZza2, zzgoVar);
                            if (i3 == zzgoVar.zza) {
                                iZza2 = zzgl.zza(bArr, iZza11, zzgoVar);
                                int i22 = zzgoVar.zza;
                                if (i22 < 0) {
                                    throw zzij.zzb();
                                }
                                if (i22 == 0) {
                                    zzigVarZza.add("");
                                } else {
                                    int i23 = iZza2 + i22;
                                    if (!zzlb.zza(bArr, iZza2, i23)) {
                                        throw zzij.zzh();
                                    }
                                    zzigVarZza.add(new String(bArr, iZza2, i22, zzia.zza));
                                    iZza2 = i23;
                                }
                            }
                        }
                    }
                }
                return iZza2;
            case 27:
                if (i5 == 2) {
                    return zzgl.zza(zza(i6), i3, bArr, i, i2, zzigVarZza, zzgoVar);
                }
                return iZza2;
            case 28:
                if (i5 == 2) {
                    int iZza12 = zzgl.zza(bArr, iZza2, zzgoVar);
                    int i24 = zzgoVar.zza;
                    if (i24 < 0) {
                        throw zzij.zzb();
                    }
                    if (i24 > bArr.length - iZza12) {
                        throw zzij.zza();
                    }
                    if (i24 == 0) {
                        zzigVarZza.add(zzgp.zza);
                    } else {
                        zzigVarZza.add(zzgp.zza(bArr, iZza12, i24));
                        iZza12 += i24;
                    }
                    while (iZza12 < i2) {
                        int iZza13 = zzgl.zza(bArr, iZza12, zzgoVar);
                        if (i3 != zzgoVar.zza) {
                            return iZza12;
                        }
                        iZza12 = zzgl.zza(bArr, iZza13, zzgoVar);
                        int i25 = zzgoVar.zza;
                        if (i25 < 0) {
                            throw zzij.zzb();
                        }
                        if (i25 > bArr.length - iZza12) {
                            throw zzij.zza();
                        }
                        if (i25 == 0) {
                            zzigVarZza.add(zzgp.zza);
                        } else {
                            zzigVarZza.add(zzgp.zza(bArr, iZza12, i25));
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
                        iZza = zzgl.zza(i3, bArr, i, i2, (zzig<?>) zzigVarZza, zzgoVar);
                    }
                    return iZza2;
                }
                iZza = zzgl.zza(bArr, iZza2, (zzig<?>) zzigVarZza, zzgoVar);
                zzhy zzhyVar = (zzhy) t;
                zzks zzksVar = zzhyVar.zzb;
                if (zzksVar == zzks.zza()) {
                    zzksVar = null;
                }
                zzks zzksVar2 = (zzks) zzkd.zza(i4, zzigVarZza, zzc(i6), zzksVar, this.zzq);
                if (zzksVar2 != null) {
                    zzhyVar.zzb = zzksVar2;
                }
                return iZza;
            case 33:
            case 47:
                if (i5 == 2) {
                    zzib zzibVar3 = (zzib) zzigVarZza;
                    int iZza14 = zzgl.zza(bArr, iZza2, zzgoVar);
                    int i26 = zzgoVar.zza + iZza14;
                    while (iZza14 < i26) {
                        iZza14 = zzgl.zza(bArr, iZza14, zzgoVar);
                        zzibVar3.zzd(zzhb.zze(zzgoVar.zza));
                    }
                    if (iZza14 == i26) {
                        return iZza14;
                    }
                    throw zzij.zza();
                }
                if (i5 == 0) {
                    zzib zzibVar4 = (zzib) zzigVarZza;
                    int iZza15 = zzgl.zza(bArr, iZza2, zzgoVar);
                    zzibVar4.zzd(zzhb.zze(zzgoVar.zza));
                    while (iZza15 < i2) {
                        int iZza16 = zzgl.zza(bArr, iZza15, zzgoVar);
                        if (i3 != zzgoVar.zza) {
                            return iZza15;
                        }
                        iZza15 = zzgl.zza(bArr, iZza16, zzgoVar);
                        zzibVar4.zzd(zzhb.zze(zzgoVar.zza));
                    }
                    return iZza15;
                }
                return iZza2;
            case 34:
            case 48:
                if (i5 == 2) {
                    zzix zzixVar5 = (zzix) zzigVarZza;
                    int iZza17 = zzgl.zza(bArr, iZza2, zzgoVar);
                    int i27 = zzgoVar.zza + iZza17;
                    while (iZza17 < i27) {
                        iZza17 = zzgl.zzb(bArr, iZza17, zzgoVar);
                        zzixVar5.zza(zzhb.zza(zzgoVar.zzb));
                    }
                    if (iZza17 == i27) {
                        return iZza17;
                    }
                    throw zzij.zza();
                }
                if (i5 == 0) {
                    zzix zzixVar6 = (zzix) zzigVarZza;
                    int iZzb2 = zzgl.zzb(bArr, iZza2, zzgoVar);
                    zzixVar6.zza(zzhb.zza(zzgoVar.zzb));
                    while (iZzb2 < i2) {
                        int iZza18 = zzgl.zza(bArr, iZzb2, zzgoVar);
                        if (i3 != zzgoVar.zza) {
                            return iZzb2;
                        }
                        iZzb2 = zzgl.zzb(bArr, iZza18, zzgoVar);
                        zzixVar6.zza(zzhb.zza(zzgoVar.zzb));
                    }
                    return iZzb2;
                }
                return iZza2;
            case 49:
                if (i5 == 3) {
                    zzkb zzkbVarZza = zza(i6);
                    int i28 = (i3 & (-8)) | 4;
                    iZza2 = zzgl.zza(zzkbVarZza, bArr, i, i2, i28, zzgoVar);
                    zzigVarZza.add(zzgoVar.zzc);
                    while (iZza2 < i2) {
                        int iZza19 = zzgl.zza(bArr, iZza2, zzgoVar);
                        if (i3 == zzgoVar.zza) {
                            iZza2 = zzgl.zza(zzkbVarZza, bArr, iZza19, i2, i28, zzgoVar);
                            zzigVarZza.add(zzgoVar.zzc);
                        }
                    }
                }
                return iZza2;
            default:
                return iZza2;
        }
    }

    private final <K, V> int zza(T t, byte[] bArr, int i, int i2, int i3, long j, zzgo zzgoVar) throws IOException {
        Unsafe unsafe = zzb;
        Object objZzb = zzb(i3);
        Object object = unsafe.getObject(t, j);
        if (this.zzs.zzc(object)) {
            Object objZze = this.zzs.zze(objZzb);
            this.zzs.zza(objZze, object);
            unsafe.putObject(t, j, objZze);
            object = objZze;
        }
        zzja<?, ?> zzjaVarZzf = this.zzs.zzf(objZzb);
        Map<?, ?> mapZza = this.zzs.zza(object);
        int iZza = zzgl.zza(bArr, i, zzgoVar);
        int i4 = zzgoVar.zza;
        if (i4 < 0 || i4 > i2 - iZza) {
            throw zzij.zza();
        }
        int i5 = i4 + iZza;
        K k = zzjaVarZzf.zzb;
        V v = zzjaVarZzf.zzd;
        while (iZza < i5) {
            int iZza2 = iZza + 1;
            int i6 = bArr[iZza];
            if (i6 < 0) {
                iZza2 = zzgl.zza(i6, bArr, iZza2, zzgoVar);
                i6 = zzgoVar.zza;
            }
            int i7 = iZza2;
            int i8 = i6 >>> 3;
            int i9 = i6 & 7;
            if (i8 == 1) {
                if (i9 == zzjaVarZzf.zza.zzb()) {
                    iZza = zza(bArr, i7, i2, zzjaVarZzf.zza, (Class<?>) null, zzgoVar);
                    k = (K) zzgoVar.zzc;
                } else {
                    iZza = zzgl.zza(i6, bArr, i7, i2, zzgoVar);
                }
            } else if (i8 == 2 && i9 == zzjaVarZzf.zzc.zzb()) {
                iZza = zza(bArr, i7, i2, zzjaVarZzf.zzc, zzjaVarZzf.zzd.getClass(), zzgoVar);
                v = zzgoVar.zzc;
            } else {
                iZza = zzgl.zza(i6, bArr, i7, i2, zzgoVar);
            }
        }
        if (iZza != i5) {
            throw zzij.zzg();
        }
        mapZza.put(k, v);
        return i5;
    }

    private final int zza(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzgo zzgoVar) throws IOException {
        int iZzb;
        Unsafe unsafe = zzb;
        long j2 = this.zzc[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Double.valueOf(zzgl.zzc(bArr, i)));
                iZzb = i + 8;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Float.valueOf(zzgl.zzd(bArr, i)));
                iZzb = i + 4;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzgl.zzb(bArr, i, zzgoVar);
                unsafe.putObject(t, j, Long.valueOf(zzgoVar.zzb));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzgl.zza(bArr, i, zzgoVar);
                unsafe.putObject(t, j, Integer.valueOf(zzgoVar.zza));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Long.valueOf(zzgl.zzb(bArr, i)));
                iZzb = i + 8;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Integer.valueOf(zzgl.zza(bArr, i)));
                iZzb = i + 4;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzgl.zzb(bArr, i, zzgoVar);
                unsafe.putObject(t, j, Boolean.valueOf(zzgoVar.zzb != 0));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iZza = zzgl.zza(bArr, i, zzgoVar);
                int i9 = zzgoVar.zza;
                if (i9 == 0) {
                    unsafe.putObject(t, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !zzlb.zza(bArr, iZza, iZza + i9)) {
                        throw zzij.zzh();
                    }
                    unsafe.putObject(t, j, new String(bArr, iZza, i9, zzia.zza));
                    iZza += i9;
                }
                unsafe.putInt(t, j2, i4);
                return iZza;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int iZza2 = zzgl.zza(zza(i8), bArr, i, i2, zzgoVar);
                Object object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                if (object == null) {
                    unsafe.putObject(t, j, zzgoVar.zzc);
                } else {
                    unsafe.putObject(t, j, zzia.zza(object, zzgoVar.zzc));
                }
                unsafe.putInt(t, j2, i4);
                return iZza2;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                iZzb = zzgl.zze(bArr, i, zzgoVar);
                unsafe.putObject(t, j, zzgoVar.zzc);
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iZza3 = zzgl.zza(bArr, i, zzgoVar);
                int i10 = zzgoVar.zza;
                zzif zzifVarZzc = zzc(i8);
                if (zzifVarZzc == null || zzifVarZzc.zza(i10)) {
                    unsafe.putObject(t, j, Integer.valueOf(i10));
                    iZzb = iZza3;
                    unsafe.putInt(t, j2, i4);
                    return iZzb;
                }
                zze(t).zza(i3, Long.valueOf(i10));
                return iZza3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzgl.zza(bArr, i, zzgoVar);
                unsafe.putObject(t, j, Integer.valueOf(zzhb.zze(zzgoVar.zza)));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzgl.zzb(bArr, i, zzgoVar);
                unsafe.putObject(t, j, Long.valueOf(zzhb.zza(zzgoVar.zzb)));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 68:
                if (i5 != 3) {
                    return i;
                }
                iZzb = zzgl.zza(zza(i8), bArr, i, i2, (i3 & (-8)) | 4, zzgoVar);
                Object object2 = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                if (object2 == null) {
                    unsafe.putObject(t, j, zzgoVar.zzc);
                } else {
                    unsafe.putObject(t, j, zzia.zza(object2, zzgoVar.zzc));
                }
                unsafe.putInt(t, j2, i4);
                return iZzb;
            default:
                return i;
        }
    }

    private final zzkb zza(int i) {
        int i2 = (i / 3) << 1;
        zzkb zzkbVar = (zzkb) this.zzd[i2];
        if (zzkbVar != null) {
            return zzkbVar;
        }
        zzkb<T> zzkbVarZza = zzjx.zza().zza((Class) this.zzd[i2 + 1]);
        this.zzd[i2] = zzkbVarZza;
        return zzkbVarZza;
    }

    private final Object zzb(int i) {
        return this.zzd[(i / 3) << 1];
    }

    private final zzif zzc(int i) {
        return (zzif) this.zzd[((i / 3) << 1) + 1];
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 13461. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    final int zza(T r28, byte[] r29, int r30, int r31, int r32, com.google.android.gms.internal.measurement.zzgo r33) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjn.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.zzgo):int");
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02e0 A[PHI: r0 r27 r28 r29
      0x02e0: PHI (r0v18 int) = (r0v13 int), (r0v16 int), (r0v20 int) binds: [B:115:0x0346, B:110:0x0323, B:102:0x02dc] A[DONT_GENERATE, DONT_INLINE]
      0x02e0: PHI (r27v3 int) = (r27v1 int), (r27v1 int), (r27v4 int) binds: [B:115:0x0346, B:110:0x0323, B:102:0x02dc] A[DONT_GENERATE, DONT_INLINE]
      0x02e0: PHI (r28v2 int) = (r28v0 int), (r28v0 int), (r28v3 int) binds: [B:115:0x0346, B:110:0x0323, B:102:0x02dc] A[DONT_GENERATE, DONT_INLINE]
      0x02e0: PHI (r29v3 sun.misc.Unsafe) = (r29v1 sun.misc.Unsafe), (r29v1 sun.misc.Unsafe), (r29v4 sun.misc.Unsafe) binds: [B:115:0x0346, B:110:0x0323, B:102:0x02dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:116:0x0348 A[PHI: r0 r27 r28 r29
      0x0348: PHI (r0v17 int) = (r0v13 int), (r0v16 int), (r0v20 int) binds: [B:115:0x0346, B:110:0x0323, B:102:0x02dc] A[DONT_GENERATE, DONT_INLINE]
      0x0348: PHI (r27v2 int) = (r27v1 int), (r27v1 int), (r27v4 int) binds: [B:115:0x0346, B:110:0x0323, B:102:0x02dc] A[DONT_GENERATE, DONT_INLINE]
      0x0348: PHI (r28v1 int) = (r28v0 int), (r28v0 int), (r28v3 int) binds: [B:115:0x0346, B:110:0x0323, B:102:0x02dc] A[DONT_GENERATE, DONT_INLINE]
      0x0348: PHI (r29v2 sun.misc.Unsafe) = (r29v1 sun.misc.Unsafe), (r29v1 sun.misc.Unsafe), (r29v4 sun.misc.Unsafe) binds: [B:115:0x0346, B:110:0x0323, B:102:0x02dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x0095. Please report as an issue. */
    @Override // com.google.android.gms.internal.measurement.zzkb
    public final void zza(T t, byte[] bArr, int i, int i2, zzgo zzgoVar) throws IOException {
        int i3;
        int iZza;
        int iZzg;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Unsafe unsafe;
        int i9;
        int i10;
        Unsafe unsafe2;
        int i11;
        int i12;
        Unsafe unsafe3;
        Unsafe unsafe4;
        this = this;
        t = t;
        bArr = bArr;
        i2 = i2;
        zzgoVar = zzgoVar;
        if (this.zzj) {
            Unsafe unsafe5 = zzb;
            int i13 = -1;
            int i14 = 1048575;
            int iZza2 = i;
            int i15 = -1;
            int i16 = 0;
            int i17 = 0;
            int i18 = 1048575;
            while (iZza2 < i2) {
                int i19 = iZza2 + 1;
                byte b = bArr[iZza2];
                if (b < 0) {
                    iZza = zzgl.zza(b, bArr, i19, zzgoVar);
                    i3 = zzgoVar.zza;
                } else {
                    i3 = b;
                    iZza = i19;
                }
                int i20 = i3 >>> 3;
                int i21 = i3 & 7;
                if (i20 > i15) {
                    iZzg = this.zza(i20, i16 / 3);
                } else {
                    iZzg = this.zzg(i20);
                }
                int i22 = iZzg;
                if (i22 == i13) {
                    i10 = iZza;
                    i4 = i20;
                    unsafe = unsafe5;
                    i6 = 0;
                } else {
                    int[] iArr = this.zzc;
                    int i23 = iArr[i22 + 1];
                    int i24 = (i23 & 267386880) >>> 20;
                    Unsafe unsafe6 = unsafe5;
                    long j = i23 & i14;
                    if (i24 <= 17) {
                        int i25 = iArr[i22 + 2];
                        int i26 = 1 << (i25 >>> 20);
                        int i27 = i25 & 1048575;
                        if (i27 != i18) {
                            if (i18 != 1048575) {
                                long j2 = i18;
                                unsafe4 = unsafe6;
                                unsafe4.putInt(t, j2, i17);
                            } else {
                                unsafe4 = unsafe6;
                            }
                            if (i27 != 1048575) {
                                i17 = unsafe4.getInt(t, i27);
                            }
                            unsafe2 = unsafe4;
                            i18 = i27;
                        } else {
                            unsafe2 = unsafe6;
                        }
                        switch (i24) {
                            case 0:
                                i4 = i20;
                                i11 = iZza;
                                i12 = i22;
                                i5 = i18;
                                unsafe3 = unsafe2;
                                if (i21 == 1) {
                                    zzkz.zza(t, j, zzgl.zzc(bArr, i11));
                                    iZza2 = i11 + 8;
                                    i17 |= i26;
                                    unsafe5 = unsafe3;
                                    i16 = i12;
                                }
                                i10 = i11;
                                unsafe = unsafe3;
                                i6 = i12;
                                i18 = i5;
                                break;
                            case 1:
                                i4 = i20;
                                i11 = iZza;
                                i12 = i22;
                                i5 = i18;
                                unsafe3 = unsafe2;
                                if (i21 == 5) {
                                    zzkz.zza((Object) t, j, zzgl.zzd(bArr, i11));
                                    iZza2 = i11 + 4;
                                    i17 |= i26;
                                    unsafe5 = unsafe3;
                                    i16 = i12;
                                }
                                i10 = i11;
                                unsafe = unsafe3;
                                i6 = i12;
                                i18 = i5;
                                break;
                            case 2:
                            case 3:
                                i4 = i20;
                                i11 = iZza;
                                i12 = i22;
                                i5 = i18;
                                unsafe3 = unsafe2;
                                if (i21 == 0) {
                                    int iZzb = zzgl.zzb(bArr, i11, zzgoVar);
                                    unsafe3.putLong(t, j, zzgoVar.zzb);
                                    i17 |= i26;
                                    unsafe5 = unsafe3;
                                    i16 = i12;
                                    iZza2 = iZzb;
                                }
                                i10 = i11;
                                unsafe = unsafe3;
                                i6 = i12;
                                i18 = i5;
                                break;
                            case 4:
                            case 11:
                                i4 = i20;
                                i11 = iZza;
                                i12 = i22;
                                i5 = i18;
                                unsafe3 = unsafe2;
                                if (i21 == 0) {
                                    iZza2 = zzgl.zza(bArr, i11, zzgoVar);
                                    unsafe3.putInt(t, j, zzgoVar.zza);
                                    i17 |= i26;
                                    unsafe5 = unsafe3;
                                    i16 = i12;
                                }
                                i10 = i11;
                                unsafe = unsafe3;
                                i6 = i12;
                                i18 = i5;
                                break;
                            case 5:
                            case 14:
                                i4 = i20;
                                i12 = i22;
                                i5 = i18;
                                unsafe3 = unsafe2;
                                if (i21 == 1) {
                                    unsafe3.putLong(t, j, zzgl.zzb(bArr, iZza));
                                    iZza2 = iZza + 8;
                                    i17 |= i26;
                                    unsafe5 = unsafe3;
                                    i16 = i12;
                                }
                                i11 = iZza;
                                i10 = i11;
                                unsafe = unsafe3;
                                i6 = i12;
                                i18 = i5;
                                break;
                            case 6:
                            case 13:
                                i4 = i20;
                                i12 = i22;
                                i5 = i18;
                                unsafe3 = unsafe2;
                                if (i21 == 5) {
                                    unsafe3.putInt(t, j, zzgl.zza(bArr, iZza));
                                    iZza2 = iZza + 4;
                                    i17 |= i26;
                                    unsafe5 = unsafe3;
                                    i16 = i12;
                                }
                                i11 = iZza;
                                i10 = i11;
                                unsafe = unsafe3;
                                i6 = i12;
                                i18 = i5;
                                break;
                            case 7:
                                i4 = i20;
                                i12 = i22;
                                i5 = i18;
                                unsafe3 = unsafe2;
                                if (i21 == 0) {
                                    iZza2 = zzgl.zzb(bArr, iZza, zzgoVar);
                                    zzkz.zza(t, j, zzgoVar.zzb != 0);
                                    i17 |= i26;
                                    unsafe5 = unsafe3;
                                    i16 = i12;
                                }
                                i11 = iZza;
                                i10 = i11;
                                unsafe = unsafe3;
                                i6 = i12;
                                i18 = i5;
                                break;
                            case 8:
                                i4 = i20;
                                i12 = i22;
                                i5 = i18;
                                unsafe3 = unsafe2;
                                if (i21 == 2) {
                                    if ((i23 & 536870912) == 0) {
                                        iZza2 = zzgl.zzc(bArr, iZza, zzgoVar);
                                    } else {
                                        iZza2 = zzgl.zzd(bArr, iZza, zzgoVar);
                                    }
                                    unsafe3.putObject(t, j, zzgoVar.zzc);
                                    i17 |= i26;
                                    unsafe5 = unsafe3;
                                    i16 = i12;
                                }
                                i11 = iZza;
                                i10 = i11;
                                unsafe = unsafe3;
                                i6 = i12;
                                i18 = i5;
                                break;
                            case 9:
                                i4 = i20;
                                i12 = i22;
                                i5 = i18;
                                unsafe3 = unsafe2;
                                if (i21 == 2) {
                                    iZza2 = zzgl.zza(this.zza(i12), bArr, iZza, i2, zzgoVar);
                                    Object object = unsafe3.getObject(t, j);
                                    if (object == null) {
                                        unsafe3.putObject(t, j, zzgoVar.zzc);
                                    } else {
                                        unsafe3.putObject(t, j, zzia.zza(object, zzgoVar.zzc));
                                    }
                                    i17 |= i26;
                                    unsafe5 = unsafe3;
                                    i16 = i12;
                                }
                                i11 = iZza;
                                i10 = i11;
                                unsafe = unsafe3;
                                i6 = i12;
                                i18 = i5;
                                break;
                            case 10:
                                i4 = i20;
                                i12 = i22;
                                i5 = i18;
                                unsafe3 = unsafe2;
                                if (i21 == 2) {
                                    iZza2 = zzgl.zze(bArr, iZza, zzgoVar);
                                    unsafe3.putObject(t, j, zzgoVar.zzc);
                                    i17 |= i26;
                                    unsafe5 = unsafe3;
                                    i16 = i12;
                                }
                                i11 = iZza;
                                i10 = i11;
                                unsafe = unsafe3;
                                i6 = i12;
                                i18 = i5;
                                break;
                            case 12:
                                i4 = i20;
                                i12 = i22;
                                i5 = i18;
                                unsafe3 = unsafe2;
                                if (i21 == 0) {
                                    iZza2 = zzgl.zza(bArr, iZza, zzgoVar);
                                    unsafe3.putInt(t, j, zzgoVar.zza);
                                    i17 |= i26;
                                    unsafe5 = unsafe3;
                                    i16 = i12;
                                }
                                i11 = iZza;
                                i10 = i11;
                                unsafe = unsafe3;
                                i6 = i12;
                                i18 = i5;
                                break;
                            case 15:
                                i4 = i20;
                                i12 = i22;
                                i5 = i18;
                                unsafe3 = unsafe2;
                                if (i21 == 0) {
                                    iZza2 = zzgl.zza(bArr, iZza, zzgoVar);
                                    unsafe3.putInt(t, j, zzhb.zze(zzgoVar.zza));
                                    i17 |= i26;
                                    unsafe5 = unsafe3;
                                    i16 = i12;
                                }
                                i11 = iZza;
                                i10 = i11;
                                unsafe = unsafe3;
                                i6 = i12;
                                i18 = i5;
                                break;
                            case 16:
                                if (i21 != 0) {
                                    i4 = i20;
                                    i5 = i18;
                                    unsafe3 = unsafe2;
                                    i11 = iZza;
                                    i12 = i22;
                                    i10 = i11;
                                    unsafe = unsafe3;
                                    i6 = i12;
                                    i18 = i5;
                                } else {
                                    int iZzb2 = zzgl.zzb(bArr, iZza, zzgoVar);
                                    i5 = i18;
                                    i4 = i20;
                                    unsafe2.putLong(t, j, zzhb.zza(zzgoVar.zzb));
                                    i17 |= i26;
                                    unsafe5 = unsafe2;
                                    i16 = i22;
                                    iZza2 = iZzb2;
                                }
                                break;
                            default:
                                i4 = i20;
                                i11 = iZza;
                                i12 = i22;
                                i5 = i18;
                                unsafe3 = unsafe2;
                                i10 = i11;
                                unsafe = unsafe3;
                                i6 = i12;
                                i18 = i5;
                                break;
                        }
                        i14 = 1048575;
                        i13 = -1;
                    } else {
                        i4 = i20;
                        int i28 = iZza;
                        i5 = i18;
                        if (i24 != 27) {
                            i6 = i22;
                            if (i24 <= 49) {
                                i8 = i17;
                                i9 = i5;
                                unsafe = unsafe6;
                                iZza2 = zza(t, bArr, i28, i2, i3, i4, i21, i6, i23, i24, j, zzgoVar);
                                if (iZza2 == i28) {
                                    i10 = iZza2;
                                    i17 = i8;
                                    i18 = i9;
                                    iZza2 = zzgl.zza(i3, bArr, i10, i2, zze(t), zzgoVar);
                                    i16 = i6;
                                    i15 = i4;
                                } else {
                                    i16 = i6;
                                    i15 = i4;
                                    i17 = i8;
                                    i18 = i9;
                                }
                            } else {
                                i7 = i28;
                                i8 = i17;
                                unsafe = unsafe6;
                                i9 = i5;
                                if (i24 != 50) {
                                    iZza2 = zza(t, bArr, i7, i2, i3, i4, i21, i23, i24, j, i6, zzgoVar);
                                    if (iZza2 == i7) {
                                        i10 = iZza2;
                                        i17 = i8;
                                        i18 = i9;
                                        iZza2 = zzgl.zza(i3, bArr, i10, i2, zze(t), zzgoVar);
                                        i16 = i6;
                                        i15 = i4;
                                    } else {
                                        i16 = i6;
                                        i15 = i4;
                                        i17 = i8;
                                        i18 = i9;
                                    }
                                } else {
                                    if (i21 == 2) {
                                        iZza2 = zza(t, bArr, i7, i2, i6, j, zzgoVar);
                                        if (iZza2 == i7) {
                                            i10 = iZza2;
                                        } else {
                                            i16 = i6;
                                            i15 = i4;
                                            i17 = i8;
                                            i18 = i9;
                                        }
                                    }
                                    i17 = i8;
                                    i18 = i9;
                                    iZza2 = zzgl.zza(i3, bArr, i10, i2, zze(t), zzgoVar);
                                    i16 = i6;
                                    i15 = i4;
                                }
                            }
                            unsafe5 = unsafe;
                            i14 = 1048575;
                            i13 = -1;
                        } else if (i21 == 2) {
                            zzig zzigVarZza = (zzig) unsafe6.getObject(t, j);
                            if (!zzigVarZza.zza()) {
                                int size = zzigVarZza.size();
                                zzigVarZza = zzigVarZza.zza(size == 0 ? 10 : size << 1);
                                unsafe6.putObject(t, j, zzigVarZza);
                            }
                            iZza2 = zzgl.zza(this.zza(i22), i3, bArr, i28, i2, zzigVarZza, zzgoVar);
                            unsafe5 = unsafe6;
                            i17 = i17;
                            i16 = i22;
                        } else {
                            i6 = i22;
                            i7 = i28;
                            i8 = i17;
                            unsafe = unsafe6;
                            i9 = i5;
                        }
                        i10 = i7;
                        i17 = i8;
                        i18 = i9;
                        iZza2 = zzgl.zza(i3, bArr, i10, i2, zze(t), zzgoVar);
                        i16 = i6;
                        i15 = i4;
                        unsafe5 = unsafe;
                        i14 = 1048575;
                        i13 = -1;
                    }
                    i18 = i5;
                    i15 = i4;
                    i14 = 1048575;
                    i13 = -1;
                }
                iZza2 = zzgl.zza(i3, bArr, i10, i2, zze(t), zzgoVar);
                i16 = i6;
                i15 = i4;
                unsafe5 = unsafe;
                i14 = 1048575;
                i13 = -1;
            }
            int i29 = i17;
            Unsafe unsafe7 = unsafe5;
            if (i18 != 1048575) {
                unsafe7.putInt(t, i18, i29);
            }
            if (iZza2 != i2) {
                throw zzij.zzg();
            }
            return;
        }
        zza(t, bArr, i, i2, 0, zzgoVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzkb
    public final void zzc(T t) {
        int i;
        int i2 = this.zzm;
        while (true) {
            i = this.zzn;
            if (i2 >= i) {
                break;
            }
            long jZzd = zzd(this.zzl[i2]) & 1048575;
            Object objZzf = zzkz.zzf(t, jZzd);
            if (objZzf != null) {
                zzkz.zza(t, jZzd, this.zzs.zzd(objZzf));
            }
            i2++;
        }
        int length = this.zzl.length;
        while (i < length) {
            this.zzp.zzb(t, this.zzl[i]);
            i++;
        }
        this.zzq.zzd(t);
        if (this.zzh) {
            this.zzr.zzc(t);
        }
    }

    private final <UT, UB> UB zza(Object obj, int i, UB ub, zzkt<UT, UB> zzktVar) {
        zzif zzifVarZzc;
        int i2 = this.zzc[i];
        Object objZzf = zzkz.zzf(obj, zzd(i) & 1048575);
        return (objZzf == null || (zzifVarZzc = zzc(i)) == null) ? ub : (UB) zza(i, i2, this.zzs.zza(objZzf), zzifVarZzc, ub, zzktVar);
    }

    private final <K, V, UT, UB> UB zza(int i, int i2, Map<K, V> map, zzif zzifVar, UB ub, zzkt<UT, UB> zzktVar) {
        zzja<?, ?> zzjaVarZzf = this.zzs.zzf(zzb(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzifVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzktVar.zza();
                }
                zzgx zzgxVarZzc = zzgp.zzc(zzjb.zza(zzjaVarZzf, next.getKey(), next.getValue()));
                try {
                    zzjb.zza(zzgxVarZzc.zzb(), zzjaVarZzf, next.getKey(), next.getValue());
                    zzktVar.zza(ub, i2, zzgxVarZzc.zza());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00df  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:62:0x0105 A[LOOP:2: B:57:0x00f3->B:62:0x0105, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x010a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.google.android.gms.internal.measurement.zzkb] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.google.android.gms.internal.measurement.zzkb] */
    @Override // com.google.android.gms.internal.measurement.zzkb
    public final boolean zzd(T t) {
        int i;
        int i2;
        List list;
        ?? Zza;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            boolean z = true;
            if (i6 >= this.zzm) {
                return !this.zzh || this.zzr.zza(t).zzf();
            }
            int i7 = this.zzl[i6];
            int i8 = this.zzc[i7];
            int iZzd = zzd(i7);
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
            if (((268435456 & iZzd) != 0) && !zza(t, i7, i, i2, i11)) {
                return false;
            }
            int i12 = (267386880 & iZzd) >>> 20;
            if (i12 == 9 || i12 == 17) {
                if (zza(t, i7, i, i2, i11) && !zza(t, iZzd, zza(i7))) {
                    return false;
                }
            } else if (i12 == 27) {
                list = (List) zzkz.zzf(t, iZzd & 1048575);
                if (!list.isEmpty()) {
                    Zza = zza(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!Zza.zzd(list.get(i3))) {
                            z = false;
                            break;
                        }
                    }
                }
                if (!z) {
                    return false;
                }
            } else if (i12 == 60 || i12 == 68) {
                if (zza(t, i8, i7) && !zza(t, iZzd, zza(i7))) {
                    return false;
                }
            } else if (i12 == 49) {
                list = (List) zzkz.zzf(t, iZzd & 1048575);
                if (!list.isEmpty()) {
                    Zza = zza(i7);
                    while (i3 < list.size()) {
                        if (!Zza.zzd(list.get(i3))) {
                            z = false;
                            break;
                        }
                    }
                }
                if (!z) {
                    return false;
                }
            } else if (i12 != 50) {
                continue;
            } else {
                Map<?, ?> mapZzb = this.zzs.zzb(zzkz.zzf(t, iZzd & 1048575));
                if (!mapZzb.isEmpty()) {
                    if (this.zzs.zzf(zzb(i7)).zzc.zza() == zzln.MESSAGE) {
                        ?? Zza2 = 0;
                        for (Object obj : mapZzb.values()) {
                            Zza2 = Zza2;
                            if (Zza2 == 0) {
                                Zza2 = zzjx.zza().zza((Class) obj.getClass());
                            }
                            if (!Zza2.zzd(obj)) {
                                z = false;
                                break;
                            }
                        }
                    }
                }
                if (!z) {
                    return false;
                }
            }
            i6++;
            i4 = i;
            i5 = i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i, zzkb zzkbVar) {
        return zzkbVar.zzd(zzkz.zzf(obj, i & 1048575));
    }

    private static void zza(int i, Object obj, zzlm zzlmVar) throws IOException {
        if (obj instanceof String) {
            zzlmVar.zza(i, (String) obj);
        } else {
            zzlmVar.zza(i, (zzgp) obj);
        }
    }

    private final void zza(Object obj, int i, zzjy zzjyVar) throws IOException {
        if (zzf(i)) {
            zzkz.zza(obj, i & 1048575, zzjyVar.zzm());
        } else if (this.zzi) {
            zzkz.zza(obj, i & 1048575, zzjyVar.zzl());
        } else {
            zzkz.zza(obj, i & 1048575, zzjyVar.zzn());
        }
    }

    private final int zzd(int i) {
        return this.zzc[i + 1];
    }

    private final int zze(int i) {
        return this.zzc[i + 2];
    }

    private static <T> double zzb(T t, long j) {
        return ((Double) zzkz.zzf(t, j)).doubleValue();
    }

    private static <T> float zzc(T t, long j) {
        return ((Float) zzkz.zzf(t, j)).floatValue();
    }

    private static <T> int zzd(T t, long j) {
        return ((Integer) zzkz.zzf(t, j)).intValue();
    }

    private static <T> long zze(T t, long j) {
        return ((Long) zzkz.zzf(t, j)).longValue();
    }

    private static <T> boolean zzf(T t, long j) {
        return ((Boolean) zzkz.zzf(t, j)).booleanValue();
    }

    private final boolean zzc(T t, T t2, int i) {
        return zza((Object) t, i) == zza((Object) t2, i);
    }

    private final boolean zza(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zza((Object) t, i);
        }
        return (i3 & i4) != 0;
    }

    private final boolean zza(T t, int i) {
        int iZze = zze(i);
        long j = iZze & 1048575;
        if (j != 1048575) {
            return (zzkz.zza(t, j) & (1 << (iZze >>> 20))) != 0;
        }
        int iZzd = zzd(i);
        long j2 = iZzd & 1048575;
        switch ((iZzd & 267386880) >>> 20) {
            case 0:
                return zzkz.zze(t, j2) != 0.0d;
            case 1:
                return zzkz.zzd(t, j2) != 0.0f;
            case 2:
                return zzkz.zzb(t, j2) != 0;
            case 3:
                return zzkz.zzb(t, j2) != 0;
            case 4:
                return zzkz.zza(t, j2) != 0;
            case 5:
                return zzkz.zzb(t, j2) != 0;
            case 6:
                return zzkz.zza(t, j2) != 0;
            case 7:
                return zzkz.zzc(t, j2);
            case 8:
                Object objZzf = zzkz.zzf(t, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzgp) {
                    return !zzgp.zza.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzkz.zzf(t, j2) != null;
            case 10:
                return !zzgp.zza.equals(zzkz.zzf(t, j2));
            case 11:
                return zzkz.zza(t, j2) != 0;
            case 12:
                return zzkz.zza(t, j2) != 0;
            case 13:
                return zzkz.zza(t, j2) != 0;
            case 14:
                return zzkz.zzb(t, j2) != 0;
            case 15:
                return zzkz.zza(t, j2) != 0;
            case 16:
                return zzkz.zzb(t, j2) != 0;
            case 17:
                return zzkz.zzf(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final void zzb(T t, int i) {
        int iZze = zze(i);
        long j = 1048575 & iZze;
        if (j == 1048575) {
            return;
        }
        zzkz.zza((Object) t, j, (1 << (iZze >>> 20)) | zzkz.zza(t, j));
    }

    private final boolean zza(T t, int i, int i2) {
        return zzkz.zza(t, (long) (zze(i2) & 1048575)) == i;
    }

    private final void zzb(T t, int i, int i2) {
        zzkz.zza((Object) t, zze(i2) & 1048575, i);
    }

    private final int zzg(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzb(i, 0);
    }

    private final int zza(int i, int i2) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzb(i, i2);
    }

    private final int zzb(int i, int i2) {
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
}
