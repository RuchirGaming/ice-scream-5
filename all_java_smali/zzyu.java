package com.google.android.gms.internal.ads;

import android.util.Log;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzyu {
    public static final zzys zza = zzyr.zza;

    /* JADX WARN: Code duplicated, block: B:34:0x009c  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00be  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:56:0x0118  */
    /* JADX WARN: Code duplicated, block: B:62:0x0122 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0112 A[SYNTHETIC] */
    public static final zzxu zza(byte[] bArr, int i, zzys zzysVar, zzxv zzxvVar) throws Throwable {
        boolean z;
        zzyt zzytVar;
        int i2;
        int iZzd;
        zzyv zzyvVarZzc;
        ArrayList arrayList = new ArrayList();
        zzahd zzahdVar = new zzahd(bArr, i);
        boolean z2 = false;
        if (zzahdVar.zzd() < 10) {
            Log.w("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int iZzr = zzahdVar.zzr();
            if (iZzr == 4801587) {
                int iZzn = zzahdVar.zzn();
                zzahdVar.zzk(1);
                int iZzn2 = zzahdVar.zzn();
                int iZzA = zzahdVar.zzA();
                if (iZzn != 2) {
                    if (iZzn == 3) {
                        if ((iZzn2 & 64) != 0) {
                            int iZzv = zzahdVar.zzv();
                            zzahdVar.zzk(iZzv);
                            iZzA -= iZzv + 4;
                        }
                    } else if (iZzn == 4) {
                        if ((iZzn2 & 64) != 0) {
                            int iZzA2 = zzahdVar.zzA();
                            zzahdVar.zzk(iZzA2 - 4);
                            iZzA -= iZzA2;
                        }
                        if ((iZzn2 & 16) != 0) {
                            iZzA -= 10;
                        }
                    } else {
                        StringBuilder sb = new StringBuilder(57);
                        sb.append("Skipped ID3 tag with unsupported majorVersion=");
                        sb.append(iZzn);
                        Log.w("Id3Decoder", sb.toString());
                    }
                    if (iZzn < 4) {
                        z = false;
                    } else {
                        z = false;
                    }
                    zzytVar = new zzyt(iZzn, z, iZzA);
                } else if ((iZzn2 & 64) != 0) {
                    Log.w("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                } else {
                    if (iZzn < 4 || (iZzn2 & 128) == 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    zzytVar = new zzyt(iZzn, z, iZzA);
                }
                if (zzytVar == null) {
                    return null;
                }
                int iZzg = zzahdVar.zzg();
                i2 = zzytVar.zza == 2 ? 6 : 10;
                iZzd = zzytVar.zzc;
                if (zzytVar.zzb) {
                    iZzd = zzd(zzahdVar, zzytVar.zzc);
                }
                zzahdVar.zzf(iZzg + iZzd);
                if (!zzb(zzahdVar, zzytVar.zza, i2, false)) {
                    if (zzytVar.zza == 4 || !zzb(zzahdVar, 4, i2, true)) {
                        int i3 = zzytVar.zza;
                        StringBuilder sb2 = new StringBuilder(56);
                        sb2.append("Failed to validate ID3 tag with majorVersion=");
                        sb2.append(i3);
                        Log.w("Id3Decoder", sb2.toString());
                        return null;
                    }
                    z2 = true;
                }
                while (zzahdVar.zzd() >= i2) {
                    zzyvVarZzc = zzc(zzytVar.zza, zzahdVar, z2, i2, zzysVar);
                    if (zzyvVarZzc != null) {
                        arrayList.add(zzyvVarZzc);
                    }
                }
                return new zzxu(arrayList);
            }
            String strValueOf = String.valueOf(String.format("%06X", Integer.valueOf(iZzr)));
            Log.w("Id3Decoder", strValueOf.length() != 0 ? "Unexpected first three bytes of ID3 tag header: 0x".concat(strValueOf) : new String("Unexpected first three bytes of ID3 tag header: 0x"));
        }
        zzytVar = null;
        if (zzytVar == null) {
            return null;
        }
        int iZzg2 = zzahdVar.zzg();
        if (zzytVar.zza == 2) {
        }
        iZzd = zzytVar.zzc;
        if (zzytVar.zzb) {
            iZzd = zzd(zzahdVar, zzytVar.zzc);
        }
        zzahdVar.zzf(iZzg2 + iZzd);
        if (!zzb(zzahdVar, zzytVar.zza, i2, false)) {
            if (zzytVar.zza == 4) {
            }
            int i4 = zzytVar.zza;
            StringBuilder sb3 = new StringBuilder(56);
            sb3.append("Failed to validate ID3 tag with majorVersion=");
            sb3.append(i4);
            Log.w("Id3Decoder", sb3.toString());
            return null;
        }
        while (zzahdVar.zzd() >= i2) {
            zzyvVarZzc = zzc(zzytVar.zza, zzahdVar, z2, i2, zzysVar);
            if (zzyvVarZzc != null) {
                arrayList.add(zzyvVarZzc);
            }
        }
        return new zzxu(arrayList);
    }

    private static boolean zzb(zzahd zzahdVar, int i, int i2, boolean z) {
        int iZzr;
        long jZzr;
        int iZzo;
        int i3;
        int iZzg = zzahdVar.zzg();
        while (true) {
            try {
                int i4 = 1;
                if (zzahdVar.zzd() < i2) {
                    zzahdVar.zzh(iZzg);
                    return true;
                }
                if (i >= 3) {
                    iZzr = zzahdVar.zzv();
                    jZzr = zzahdVar.zzt();
                    iZzo = zzahdVar.zzo();
                } else {
                    iZzr = zzahdVar.zzr();
                    jZzr = zzahdVar.zzr();
                    iZzo = 0;
                }
                if (iZzr == 0 && jZzr == 0 && iZzo == 0) {
                    zzahdVar.zzh(iZzg);
                    return true;
                }
                if (i == 4 && !z) {
                    if ((8421504 & jZzr) != 0) {
                        zzahdVar.zzh(iZzg);
                        return false;
                    }
                    jZzr = ((jZzr >> 24) << 21) | ((255 & (jZzr >> 16)) << 14) | (jZzr & 255) | (((jZzr >> 8) & 255) << 7);
                }
                if (i == 4) {
                    i4 = iZzo & 1;
                    i3 = (iZzo & 64) == 0 ? 0 : 1;
                } else {
                    if (i == 3) {
                        i3 = (iZzo & 32) != 0 ? 1 : 0;
                        if ((iZzo & 128) == 0) {
                        }
                    } else {
                        i3 = 0;
                    }
                    i4 = 0;
                }
                if (i4 != 0) {
                    i3 += 4;
                }
                if (jZzr < i3) {
                    zzahdVar.zzh(iZzg);
                    return false;
                }
                if (zzahdVar.zzd() < jZzr) {
                    zzahdVar.zzh(iZzg);
                    return false;
                }
                zzahdVar.zzk((int) jZzr);
            } catch (Throwable th) {
                zzahdVar.zzh(iZzg);
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0288 A[Catch: UnsupportedEncodingException -> 0x0309, all -> 0x0556, TRY_LEAVE, TryCatch #1 {all -> 0x0556, blocks: (B:237:0x0529, B:239:0x0552, B:125:0x0220, B:141:0x0275, B:143:0x0288, B:145:0x028f, B:147:0x02a0, B:149:0x02aa, B:159:0x02e5, B:148:0x02a5, B:153:0x02b6, B:155:0x02cf, B:157:0x02db, B:158:0x02e0, B:172:0x0328, B:182:0x0372, B:185:0x03a5, B:188:0x03b6, B:189:0x03be, B:191:0x03c4, B:193:0x03cb, B:194:0x03cf, B:201:0x03f1, B:205:0x041a, B:207:0x0424, B:208:0x0455, B:209:0x0461, B:211:0x0467, B:213:0x046e, B:214:0x0472, B:218:0x0487, B:227:0x04b3, B:229:0x04ee, B:230:0x04fd, B:233:0x0515), top: B:258:0x00f4 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x02a0 A[Catch: all -> 0x0556, UnsupportedEncodingException -> 0x0565, TryCatch #1 {all -> 0x0556, blocks: (B:237:0x0529, B:239:0x0552, B:125:0x0220, B:141:0x0275, B:143:0x0288, B:145:0x028f, B:147:0x02a0, B:149:0x02aa, B:159:0x02e5, B:148:0x02a5, B:153:0x02b6, B:155:0x02cf, B:157:0x02db, B:158:0x02e0, B:172:0x0328, B:182:0x0372, B:185:0x03a5, B:188:0x03b6, B:189:0x03be, B:191:0x03c4, B:193:0x03cb, B:194:0x03cf, B:201:0x03f1, B:205:0x041a, B:207:0x0424, B:208:0x0455, B:209:0x0461, B:211:0x0467, B:213:0x046e, B:214:0x0472, B:218:0x0487, B:227:0x04b3, B:229:0x04ee, B:230:0x04fd, B:233:0x0515), top: B:258:0x00f4 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x02a5 A[Catch: all -> 0x0556, UnsupportedEncodingException -> 0x0565, TryCatch #1 {all -> 0x0556, blocks: (B:237:0x0529, B:239:0x0552, B:125:0x0220, B:141:0x0275, B:143:0x0288, B:145:0x028f, B:147:0x02a0, B:149:0x02aa, B:159:0x02e5, B:148:0x02a5, B:153:0x02b6, B:155:0x02cf, B:157:0x02db, B:158:0x02e0, B:172:0x0328, B:182:0x0372, B:185:0x03a5, B:188:0x03b6, B:189:0x03be, B:191:0x03c4, B:193:0x03cb, B:194:0x03cf, B:201:0x03f1, B:205:0x041a, B:207:0x0424, B:208:0x0455, B:209:0x0461, B:211:0x0467, B:213:0x046e, B:214:0x0472, B:218:0x0487, B:227:0x04b3, B:229:0x04ee, B:230:0x04fd, B:233:0x0515), top: B:258:0x00f4 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:153:0x02b6 A[Catch: all -> 0x0556, UnsupportedEncodingException -> 0x0565, TryCatch #1 {all -> 0x0556, blocks: (B:237:0x0529, B:239:0x0552, B:125:0x0220, B:141:0x0275, B:143:0x0288, B:145:0x028f, B:147:0x02a0, B:149:0x02aa, B:159:0x02e5, B:148:0x02a5, B:153:0x02b6, B:155:0x02cf, B:157:0x02db, B:158:0x02e0, B:172:0x0328, B:182:0x0372, B:185:0x03a5, B:188:0x03b6, B:189:0x03be, B:191:0x03c4, B:193:0x03cb, B:194:0x03cf, B:201:0x03f1, B:205:0x041a, B:207:0x0424, B:208:0x0455, B:209:0x0461, B:211:0x0467, B:213:0x046e, B:214:0x0472, B:218:0x0487, B:227:0x04b3, B:229:0x04ee, B:230:0x04fd, B:233:0x0515), top: B:258:0x00f4 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x02cf A[Catch: all -> 0x0556, UnsupportedEncodingException -> 0x0565, TryCatch #1 {all -> 0x0556, blocks: (B:237:0x0529, B:239:0x0552, B:125:0x0220, B:141:0x0275, B:143:0x0288, B:145:0x028f, B:147:0x02a0, B:149:0x02aa, B:159:0x02e5, B:148:0x02a5, B:153:0x02b6, B:155:0x02cf, B:157:0x02db, B:158:0x02e0, B:172:0x0328, B:182:0x0372, B:185:0x03a5, B:188:0x03b6, B:189:0x03be, B:191:0x03c4, B:193:0x03cb, B:194:0x03cf, B:201:0x03f1, B:205:0x041a, B:207:0x0424, B:208:0x0455, B:209:0x0461, B:211:0x0467, B:213:0x046e, B:214:0x0472, B:218:0x0487, B:227:0x04b3, B:229:0x04ee, B:230:0x04fd, B:233:0x0515), top: B:258:0x00f4 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x02db A[Catch: all -> 0x0556, UnsupportedEncodingException -> 0x0565, TryCatch #1 {all -> 0x0556, blocks: (B:237:0x0529, B:239:0x0552, B:125:0x0220, B:141:0x0275, B:143:0x0288, B:145:0x028f, B:147:0x02a0, B:149:0x02aa, B:159:0x02e5, B:148:0x02a5, B:153:0x02b6, B:155:0x02cf, B:157:0x02db, B:158:0x02e0, B:172:0x0328, B:182:0x0372, B:185:0x03a5, B:188:0x03b6, B:189:0x03be, B:191:0x03c4, B:193:0x03cb, B:194:0x03cf, B:201:0x03f1, B:205:0x041a, B:207:0x0424, B:208:0x0455, B:209:0x0461, B:211:0x0467, B:213:0x046e, B:214:0x0472, B:218:0x0487, B:227:0x04b3, B:229:0x04ee, B:230:0x04fd, B:233:0x0515), top: B:258:0x00f4 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x02e0 A[Catch: all -> 0x0556, UnsupportedEncodingException -> 0x0565, TryCatch #1 {all -> 0x0556, blocks: (B:237:0x0529, B:239:0x0552, B:125:0x0220, B:141:0x0275, B:143:0x0288, B:145:0x028f, B:147:0x02a0, B:149:0x02aa, B:159:0x02e5, B:148:0x02a5, B:153:0x02b6, B:155:0x02cf, B:157:0x02db, B:158:0x02e0, B:172:0x0328, B:182:0x0372, B:185:0x03a5, B:188:0x03b6, B:189:0x03be, B:191:0x03c4, B:193:0x03cb, B:194:0x03cf, B:201:0x03f1, B:205:0x041a, B:207:0x0424, B:208:0x0455, B:209:0x0461, B:211:0x0467, B:213:0x046e, B:214:0x0472, B:218:0x0487, B:227:0x04b3, B:229:0x04ee, B:230:0x04fd, B:233:0x0515), top: B:258:0x00f4 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x030c  */
    /* JADX WARN: Code duplicated, block: B:175:0x0364 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:176:0x0366  */
    /* JADX WARN: Code duplicated, block: B:196:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:219:0x0499  */
    /* JADX WARN: Code duplicated, block: B:221:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:223:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:225:0x04af  */
    /* JADX WARN: Code duplicated, block: B:231:0x050a  */
    /* JADX WARN: Code duplicated, block: B:232:0x050f  */
    /* JADX WARN: Code duplicated, block: B:236:0x0527  */
    /* JADX WARN: Not initialized variable reg: 22, insn: 0x0567: MOVE (r2 I:??[OBJECT, ARRAY]) = (r22 I:??[OBJECT, ARRAY]), block:B:247:0x0565 */
    private static zzyv zzc(int i, zzahd zzahdVar, boolean z, int i2, zzys zzysVar) throws Throwable {
        int iZzB;
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        boolean z4;
        String str;
        int i5;
        String str2;
        int i6;
        String str3;
        int i7;
        int i8;
        zzyv zzykVar;
        byte[] bArr;
        int iZzh;
        String strZzu;
        String strValueOf;
        String strValueOf2;
        zzyv zzzbVar;
        int iZzn = zzahdVar.zzn();
        int iZzn2 = zzahdVar.zzn();
        int iZzn3 = zzahdVar.zzn();
        int iZzn4 = i >= 3 ? zzahdVar.zzn() : 0;
        if (i == 4) {
            iZzB = zzahdVar.zzB();
            if (!z) {
                iZzB = ((iZzB >> 24) << 21) | (iZzB & 255) | (((iZzB >> 8) & 255) << 7) | (((iZzB >> 16) & 255) << 14);
            }
        } else {
            iZzB = i == 3 ? zzahdVar.zzB() : zzahdVar.zzr();
        }
        int iZzo = i >= 3 ? zzahdVar.zzo() : 0;
        zzyv zzyiVar = null;
        if (iZzn == 0 && iZzn2 == 0 && iZzn3 == 0 && iZzn4 == 0 && iZzB == 0 && iZzo == 0) {
            zzahdVar.zzh(zzahdVar.zze());
            return null;
        }
        int iZzg = zzahdVar.zzg() + iZzB;
        if (iZzg > zzahdVar.zze()) {
            Log.w("Id3Decoder", "Frame size exceeds remaining tag data");
            zzahdVar.zzh(zzahdVar.zze());
            return null;
        }
        if (zzysVar != null) {
            zzahdVar.zzh(iZzg);
            return null;
        }
        if (i == 3) {
            i3 = (iZzo & 128) != 0 ? 1 : 0;
            boolean z5 = (iZzo & 64) != 0;
            z2 = (iZzo & 32) != 0;
            z3 = z5;
            z4 = false;
            i4 = i3;
        } else if (i == 4) {
            boolean z6 = (iZzo & 64) != 0;
            i4 = (iZzo & 8) != 0 ? 1 : 0;
            z3 = (iZzo & 4) != 0;
            z4 = (iZzo & 2) != 0;
            int i9 = iZzo & 1;
            z2 = z6;
            i3 = i9;
        } else {
            i3 = 0;
            z2 = false;
            i4 = 0;
            z3 = false;
            z4 = false;
        }
        if (i4 != 0 || z3) {
            Log.w("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            zzahdVar.zzh(iZzg);
            return null;
        }
        if (z2) {
            iZzB--;
            zzahdVar.zzk(1);
        }
        if (i3 != 0) {
            iZzB -= 4;
            zzahdVar.zzk(4);
        }
        if (z4) {
            iZzB = zzd(zzahdVar, iZzB);
        }
        try {
            try {
                try {
                    if (iZzn == 84 && iZzn2 == 88 && iZzn3 == 88 && (i == 2 || iZzn4 == 88)) {
                        if (iZzB > 0) {
                            int iZzn5 = zzahdVar.zzn();
                            String strZze = zze(iZzn5);
                            int i10 = iZzB - 1;
                            byte[] bArr2 = new byte[i10];
                            zzahdVar.zzm(bArr2, 0, i10);
                            int iZzg2 = zzg(bArr2, 0, iZzn5);
                            String str4 = new String(bArr2, 0, iZzg2, strZze);
                            int iZzi = iZzg2 + zzi(iZzn5);
                            zzzbVar = new zzzd("TXXX", str4, zzk(bArr2, iZzi, zzg(bArr2, iZzi, iZzn5), strZze));
                            zzyiVar = zzzbVar;
                        }
                        i6 = iZzn;
                        iZzn2 = iZzn2;
                        iZzn3 = iZzn3;
                        str3 = "Id3Decoder";
                        i8 = iZzn4;
                        iZzg = iZzg;
                        if (zzyiVar == null) {
                            String strZzf = zzf(i, i6, iZzn2, iZzn3, i8);
                            StringBuilder sb = new StringBuilder(String.valueOf(strZzf).length() + 50);
                            sb.append("Failed to decode frame: id=");
                            sb.append(strZzf);
                            sb.append(", frameSize=");
                            sb.append(iZzB);
                            str = str3;
                            Log.w(str, sb.toString());
                        }
                        zzahdVar.zzh(iZzg);
                        return zzyiVar;
                    }
                    if (iZzn == 84) {
                        String strZzf2 = zzf(i, 84, iZzn2, iZzn3, iZzn4);
                        if (iZzB > 0) {
                            int iZzn6 = zzahdVar.zzn();
                            String strZze2 = zze(iZzn6);
                            int i11 = iZzB - 1;
                            byte[] bArr3 = new byte[i11];
                            zzahdVar.zzm(bArr3, 0, i11);
                            zzzbVar = new zzzd(strZzf2, null, new String(bArr3, 0, zzg(bArr3, 0, iZzn6), strZze2));
                            zzyiVar = zzzbVar;
                        }
                        i6 = iZzn;
                        iZzn2 = iZzn2;
                        iZzn3 = iZzn3;
                        str3 = "Id3Decoder";
                        i8 = iZzn4;
                        iZzg = iZzg;
                        if (zzyiVar == null) {
                            try {
                                String strZzf3 = zzf(i, i6, iZzn2, iZzn3, i8);
                                StringBuilder sb2 = new StringBuilder(String.valueOf(strZzf3).length() + 50);
                                sb2.append("Failed to decode frame: id=");
                                sb2.append(strZzf3);
                                sb2.append(", frameSize=");
                                sb2.append(iZzB);
                                str = str3;
                                try {
                                    Log.w(str, sb2.toString());
                                } catch (UnsupportedEncodingException unused) {
                                }
                            } catch (UnsupportedEncodingException unused2) {
                                str = str3;
                            }
                        }
                        zzahdVar.zzh(iZzg);
                        return zzyiVar;
                    }
                    if (iZzn == 87) {
                        if (iZzn2 != 88 || iZzn3 != 88 || (i != 2 && iZzn4 != 88)) {
                            i5 = 87;
                        } else if (iZzB > 0) {
                            int iZzn7 = zzahdVar.zzn();
                            String strZze3 = zze(iZzn7);
                            int i12 = iZzB - 1;
                            byte[] bArr4 = new byte[i12];
                            zzahdVar.zzm(bArr4, 0, i12);
                            int iZzg3 = zzg(bArr4, 0, iZzn7);
                            String str5 = new String(bArr4, 0, iZzg3, strZze3);
                            int iZzi2 = iZzg3 + zzi(iZzn7);
                            zzzbVar = new zzzf("WXXX", str5, zzk(bArr4, iZzi2, zzh(bArr4, iZzi2), C.ISO88591_NAME));
                            zzyiVar = zzzbVar;
                        }
                        i6 = iZzn;
                        iZzn2 = iZzn2;
                        iZzn3 = iZzn3;
                        str3 = "Id3Decoder";
                        i8 = iZzn4;
                        iZzg = iZzg;
                        if (zzyiVar == null) {
                            String strZzf4 = zzf(i, i6, iZzn2, iZzn3, i8);
                            StringBuilder sb3 = new StringBuilder(String.valueOf(strZzf4).length() + 50);
                            sb3.append("Failed to decode frame: id=");
                            sb3.append(strZzf4);
                            sb3.append(", frameSize=");
                            sb3.append(iZzB);
                            str = str3;
                            Log.w(str, sb3.toString());
                        }
                        zzahdVar.zzh(iZzg);
                        return zzyiVar;
                    }
                    i5 = iZzn;
                    if (i5 == 87) {
                        String strZzf5 = zzf(i, 87, iZzn2, iZzn3, iZzn4);
                        byte[] bArr5 = new byte[iZzB];
                        zzahdVar.zzm(bArr5, 0, iZzB);
                        zzzbVar = new zzzf(strZzf5, null, new String(bArr5, 0, zzh(bArr5, 0), C.ISO88591_NAME));
                    } else {
                        if (i5 == 80) {
                            if (iZzn2 == 82 && iZzn3 == 73 && iZzn4 == 86) {
                                byte[] bArr6 = new byte[iZzB];
                                zzahdVar.zzm(bArr6, 0, iZzB);
                                int iZzh2 = zzh(bArr6, 0);
                                zzzbVar = new zzzb(new String(bArr6, 0, iZzh2, C.ISO88591_NAME), zzj(bArr6, iZzh2 + 1, iZzB));
                            } else {
                                i5 = 80;
                            }
                        }
                        try {
                            try {
                                if (i5 == 71) {
                                    if (iZzn2 == 69 && iZzn3 == 79 && (iZzn4 == 66 || i == 2)) {
                                        int iZzn8 = zzahdVar.zzn();
                                        String strZze4 = zze(iZzn8);
                                        int i13 = iZzB - 1;
                                        byte[] bArr7 = new byte[i13];
                                        zzahdVar.zzm(bArr7, 0, i13);
                                        int iZzh3 = zzh(bArr7, 0);
                                        iZzg = iZzg;
                                        String str6 = new String(bArr7, 0, iZzh3, C.ISO88591_NAME);
                                        int i14 = iZzh3 + 1;
                                        int iZzg4 = zzg(bArr7, i14, iZzn8);
                                        String strZzk = zzk(bArr7, i14, iZzg4, strZze4);
                                        int iZzi3 = iZzg4 + zzi(iZzn8);
                                        int iZzg5 = zzg(bArr7, iZzi3, iZzn8);
                                        i6 = iZzn;
                                        zzyiVar = new zzyq(str6, strZzk, zzk(bArr7, iZzi3, iZzg5, strZze4), zzj(bArr7, iZzg5 + zzi(iZzn8), i13));
                                        str3 = "Id3Decoder";
                                    } else {
                                        i5 = 71;
                                    }
                                    i8 = iZzn4;
                                    if (zzyiVar == null) {
                                        String strZzf6 = zzf(i, i6, iZzn2, iZzn3, i8);
                                        StringBuilder sb4 = new StringBuilder(String.valueOf(strZzf6).length() + 50);
                                        sb4.append("Failed to decode frame: id=");
                                        sb4.append(strZzf6);
                                        sb4.append(", frameSize=");
                                        sb4.append(iZzB);
                                        str = str3;
                                        Log.w(str, sb4.toString());
                                    }
                                    zzahdVar.zzh(iZzg);
                                    return zzyiVar;
                                }
                                if (i != 2) {
                                    if (i5 != 65 || iZzn2 != 80 || iZzn3 != 73 || iZzn4 != 67) {
                                        i6 = iZzn;
                                        str3 = "Id3Decoder";
                                        if (i5 != 67) {
                                            if (i5 != 67) {
                                            }
                                            if (i5 != 67) {
                                                i7 = iZzn4;
                                                if (i5 == 77) {
                                                    iZzn2 = iZzn2;
                                                    if (iZzn2 == 76) {
                                                        iZzn3 = iZzn3;
                                                        i8 = i7;
                                                        if (iZzn3 != 76) {
                                                        }
                                                    } else {
                                                        i8 = i7;
                                                        iZzn3 = iZzn3;
                                                    }
                                                } else {
                                                    i8 = i7;
                                                    iZzn3 = iZzn3;
                                                    iZzn2 = iZzn2;
                                                }
                                                String strZzf7 = zzf(i, i5, iZzn2, iZzn3, i8);
                                                byte[] bArr8 = new byte[iZzB];
                                                zzahdVar.zzm(bArr8, 0, iZzB);
                                                zzyiVar = new zzyi(strZzf7, bArr8);
                                            } else {
                                                i7 = iZzn4;
                                                if (i5 == 77) {
                                                    iZzn2 = iZzn2;
                                                    if (iZzn2 == 76) {
                                                        iZzn3 = iZzn3;
                                                        i8 = i7;
                                                        if (iZzn3 != 76) {
                                                        }
                                                    } else {
                                                        i8 = i7;
                                                        iZzn3 = iZzn3;
                                                    }
                                                } else {
                                                    i8 = i7;
                                                    iZzn3 = iZzn3;
                                                    iZzn2 = iZzn2;
                                                }
                                                String strZzf8 = zzf(i, i5, iZzn2, iZzn3, i8);
                                                byte[] bArr9 = new byte[iZzB];
                                                zzahdVar.zzm(bArr9, 0, iZzB);
                                                zzyiVar = new zzyi(strZzf8, bArr9);
                                            }
                                        } else {
                                            if (i5 != 67) {
                                            }
                                            if (i5 != 67) {
                                                i7 = iZzn4;
                                                if (i5 == 77) {
                                                    iZzn2 = iZzn2;
                                                    if (iZzn2 == 76) {
                                                        iZzn3 = iZzn3;
                                                        i8 = i7;
                                                        if (iZzn3 != 76) {
                                                        }
                                                    } else {
                                                        i8 = i7;
                                                        iZzn3 = iZzn3;
                                                    }
                                                } else {
                                                    i8 = i7;
                                                    iZzn3 = iZzn3;
                                                    iZzn2 = iZzn2;
                                                }
                                                String strZzf9 = zzf(i, i5, iZzn2, iZzn3, i8);
                                                byte[] bArr10 = new byte[iZzB];
                                                zzahdVar.zzm(bArr10, 0, iZzB);
                                                zzyiVar = new zzyi(strZzf9, bArr10);
                                            } else {
                                                i7 = iZzn4;
                                                if (i5 == 77) {
                                                    iZzn2 = iZzn2;
                                                    if (iZzn2 == 76) {
                                                        iZzn3 = iZzn3;
                                                        i8 = i7;
                                                        if (iZzn3 != 76) {
                                                        }
                                                    } else {
                                                        i8 = i7;
                                                        iZzn3 = iZzn3;
                                                    }
                                                } else {
                                                    i8 = i7;
                                                    iZzn3 = iZzn3;
                                                    iZzn2 = iZzn2;
                                                }
                                                String strZzf10 = zzf(i, i5, iZzn2, iZzn3, i8);
                                                byte[] bArr11 = new byte[iZzB];
                                                zzahdVar.zzm(bArr11, 0, iZzB);
                                                zzyiVar = new zzyi(strZzf10, bArr11);
                                            }
                                        }
                                        if (zzyiVar == null) {
                                            String strZzf11 = zzf(i, i6, iZzn2, iZzn3, i8);
                                            StringBuilder sb5 = new StringBuilder(String.valueOf(strZzf11).length() + 50);
                                            sb5.append("Failed to decode frame: id=");
                                            sb5.append(strZzf11);
                                            sb5.append(", frameSize=");
                                            sb5.append(iZzB);
                                            str = str3;
                                            Log.w(str, sb5.toString());
                                        }
                                        zzahdVar.zzh(iZzg);
                                        return zzyiVar;
                                    }
                                    int iZzn9 = zzahdVar.zzn();
                                    String strZze5 = zze(iZzn9);
                                    int i15 = iZzB - 1;
                                    bArr = new byte[i15];
                                    zzahdVar.zzm(bArr, 0, i15);
                                    if (i == 2) {
                                        str3 = "Id3Decoder";
                                        strValueOf2 = String.valueOf(zzaht.zzu(new String(bArr, 0, 3, C.ISO88591_NAME)));
                                        if (strValueOf2.length() != 0) {
                                            strZzu = "image/".concat(strValueOf2);
                                        } else {
                                            strZzu = new String("image/");
                                        }
                                        if ("image/jpg".equals(strZzu)) {
                                            strZzu = MimeTypes.IMAGE_JPEG;
                                        }
                                        iZzh = 2;
                                    } else {
                                        str3 = "Id3Decoder";
                                        iZzh = zzh(bArr, 0);
                                        strZzu = zzaht.zzu(new String(bArr, 0, iZzh, C.ISO88591_NAME));
                                        if (strZzu.indexOf(47) == -1) {
                                            strValueOf = String.valueOf(strZzu);
                                            if (strValueOf.length() != 0) {
                                                strZzu = "image/".concat(strValueOf);
                                            } else {
                                                strZzu = new String("image/");
                                            }
                                        }
                                    }
                                    int i16 = bArr[iZzh + 1] & 255;
                                    int i17 = iZzh + 2;
                                    int iZzg6 = zzg(bArr, i17, iZzn9);
                                    i6 = iZzn;
                                    zzykVar = new zzyg(strZzu, new String(bArr, i17, iZzg6 - i17, strZze5), i16, zzj(bArr, iZzg6 + zzi(iZzn9), i15));
                                    zzyiVar = zzykVar;
                                    i8 = iZzn4;
                                    if (zzyiVar == null) {
                                        String strZzf12 = zzf(i, i6, iZzn2, iZzn3, i8);
                                        StringBuilder sb6 = new StringBuilder(String.valueOf(strZzf12).length() + 50);
                                        sb6.append("Failed to decode frame: id=");
                                        sb6.append(strZzf12);
                                        sb6.append(", frameSize=");
                                        sb6.append(iZzB);
                                        str = str3;
                                        Log.w(str, sb6.toString());
                                    }
                                    zzahdVar.zzh(iZzg);
                                    return zzyiVar;
                                }
                                if (i5 == 80 && iZzn2 == 73 && iZzn3 == 67) {
                                    int iZzn10 = zzahdVar.zzn();
                                    String strZze6 = zze(iZzn10);
                                    int i18 = iZzB - 1;
                                    bArr = new byte[i18];
                                    zzahdVar.zzm(bArr, 0, i18);
                                    if (i == 2) {
                                        str3 = "Id3Decoder";
                                        strValueOf2 = String.valueOf(zzaht.zzu(new String(bArr, 0, 3, C.ISO88591_NAME)));
                                        if (strValueOf2.length() != 0) {
                                            strZzu = "image/".concat(strValueOf2);
                                        } else {
                                            strZzu = new String("image/");
                                        }
                                        if ("image/jpg".equals(strZzu)) {
                                            strZzu = MimeTypes.IMAGE_JPEG;
                                        }
                                        iZzh = 2;
                                    } else {
                                        str3 = "Id3Decoder";
                                        iZzh = zzh(bArr, 0);
                                        strZzu = zzaht.zzu(new String(bArr, 0, iZzh, C.ISO88591_NAME));
                                        if (strZzu.indexOf(47) == -1) {
                                            strValueOf = String.valueOf(strZzu);
                                            if (strValueOf.length() != 0) {
                                                strZzu = "image/".concat(strValueOf);
                                            } else {
                                                strZzu = new String("image/");
                                            }
                                        }
                                    }
                                    int i19 = bArr[iZzh + 1] & 255;
                                    int i110 = iZzh + 2;
                                    int iZzg7 = zzg(bArr, i110, iZzn10);
                                    i6 = iZzn;
                                    zzykVar = new zzyg(strZzu, new String(bArr, i110, iZzg7 - i110, strZze6), i19, zzj(bArr, iZzg7 + zzi(iZzn10), i18));
                                    zzyiVar = zzykVar;
                                    i8 = iZzn4;
                                } else {
                                    i6 = iZzn;
                                    str3 = "Id3Decoder";
                                    if (i5 != 67 && iZzn2 == 79 && iZzn3 == 77 && (iZzn4 == 77 || i == 2)) {
                                        if (iZzB < 4) {
                                            iZzn2 = iZzn2;
                                            iZzn3 = iZzn3;
                                            i8 = iZzn4;
                                            zzyiVar = null;
                                        } else {
                                            int iZzn11 = zzahdVar.zzn();
                                            String strZze7 = zze(iZzn11);
                                            byte[] bArr12 = new byte[3];
                                            zzahdVar.zzm(bArr12, 0, 3);
                                            String str7 = new String(bArr12, 0, 3);
                                            int i20 = iZzB - 4;
                                            byte[] bArr13 = new byte[i20];
                                            zzahdVar.zzm(bArr13, 0, i20);
                                            int iZzg8 = zzg(bArr13, 0, iZzn11);
                                            String str8 = new String(bArr13, 0, iZzg8, strZze7);
                                            int iZzi4 = iZzg8 + zzi(iZzn11);
                                            zzykVar = new zzyo(str7, str8, zzk(bArr13, iZzi4, zzg(bArr13, iZzi4, iZzn11), strZze7));
                                            zzyiVar = zzykVar;
                                            i8 = iZzn4;
                                        }
                                    } else if (i5 != 67 && iZzn2 == 72 && iZzn3 == 65 && iZzn4 == 80) {
                                        int iZzg9 = zzahdVar.zzg();
                                        int iZzh4 = zzh(zzahdVar.zzi(), iZzg9);
                                        String str9 = new String(zzahdVar.zzi(), iZzg9, iZzh4 - iZzg9, C.ISO88591_NAME);
                                        zzahdVar.zzh(iZzh4 + 1);
                                        int iZzv = zzahdVar.zzv();
                                        int iZzv2 = zzahdVar.zzv();
                                        long jZzt = zzahdVar.zzt();
                                        if (jZzt == 4294967295L) {
                                            jZzt = -1;
                                        }
                                        long j = jZzt;
                                        long jZzt2 = zzahdVar.zzt();
                                        if (jZzt2 == 4294967295L) {
                                            jZzt2 = -1;
                                        }
                                        long j2 = jZzt2;
                                        ArrayList arrayList = new ArrayList();
                                        int i21 = iZzg9 + iZzB;
                                        while (zzahdVar.zzg() < i21) {
                                            zzyv zzyvVarZzc = zzc(i, zzahdVar, z, i2, null);
                                            if (zzyvVarZzc != null) {
                                                arrayList.add(zzyvVarZzc);
                                            }
                                        }
                                        zzykVar = new zzyk(str9, iZzv, iZzv2, j, j2, (zzyv[]) arrayList.toArray(new zzyv[0]));
                                        zzyiVar = zzykVar;
                                        i8 = iZzn4;
                                    } else if (i5 != 67 && iZzn2 == 84 && iZzn3 == 79 && iZzn4 == 67) {
                                        int iZzg10 = zzahdVar.zzg();
                                        int iZzh5 = zzh(zzahdVar.zzi(), iZzg10);
                                        String str10 = new String(zzahdVar.zzi(), iZzg10, iZzh5 - iZzg10, C.ISO88591_NAME);
                                        zzahdVar.zzh(iZzh5 + 1);
                                        int iZzn12 = zzahdVar.zzn();
                                        boolean z7 = (iZzn12 & 2) != 0;
                                        int i22 = iZzn12 & 1;
                                        int iZzn13 = zzahdVar.zzn();
                                        String[] strArr = new String[iZzn13];
                                        int i23 = 0;
                                        while (i23 < iZzn13) {
                                            int iZzg11 = zzahdVar.zzg();
                                            int i24 = iZzn13;
                                            int iZzh6 = zzh(zzahdVar.zzi(), iZzg11);
                                            strArr[i23] = new String(zzahdVar.zzi(), iZzg11, iZzh6 - iZzg11, C.ISO88591_NAME);
                                            zzahdVar.zzh(iZzh6 + 1);
                                            i23++;
                                            iZzn13 = i24;
                                            iZzn4 = iZzn4;
                                            iZzn3 = iZzn3;
                                            iZzn2 = iZzn2;
                                        }
                                        int i25 = iZzn2;
                                        int i26 = iZzn3;
                                        int i27 = iZzn4;
                                        ArrayList arrayList2 = new ArrayList();
                                        int i28 = iZzg10 + iZzB;
                                        while (zzahdVar.zzg() < i28) {
                                            zzyv zzyvVarZzc2 = zzc(i, zzahdVar, z, i2, null);
                                            if (zzyvVarZzc2 != null) {
                                                arrayList2.add(zzyvVarZzc2);
                                            }
                                        }
                                        zzyiVar = new zzym(str10, z7, 1 == i22, strArr, (zzyv[]) arrayList2.toArray(new zzyv[0]));
                                        i8 = i27;
                                        iZzn3 = i26;
                                        iZzn2 = i25;
                                    } else {
                                        i7 = iZzn4;
                                        if (i5 == 77) {
                                            iZzn2 = iZzn2;
                                            if (iZzn2 == 76) {
                                                iZzn3 = iZzn3;
                                                i8 = i7;
                                                if (iZzn3 != 76 && i8 == 84) {
                                                    int iZzo2 = zzahdVar.zzo();
                                                    int iZzr = zzahdVar.zzr();
                                                    int iZzr2 = zzahdVar.zzr();
                                                    int iZzn14 = zzahdVar.zzn();
                                                    int iZzn15 = zzahdVar.zzn();
                                                    zzahc zzahcVar = new zzahc();
                                                    zzahcVar.zza(zzahdVar.zzi(), zzahdVar.zze());
                                                    zzahcVar.zzd(zzahdVar.zzg() * 8);
                                                    int i29 = ((iZzB - 10) * 8) / (iZzn14 + iZzn15);
                                                    int[] iArr = new int[i29];
                                                    int[] iArr2 = new int[i29];
                                                    for (int i30 = 0; i30 < i29; i30++) {
                                                        int iZzh7 = zzahcVar.zzh(iZzn14);
                                                        int iZzh8 = zzahcVar.zzh(iZzn15);
                                                        iArr[i30] = iZzh7;
                                                        iArr2[i30] = iZzh8;
                                                    }
                                                    zzyiVar = new zzyz(iZzo2, iZzr, iZzr2, iArr, iArr2);
                                                }
                                            } else {
                                                i8 = i7;
                                                iZzn3 = iZzn3;
                                            }
                                        } else {
                                            i8 = i7;
                                            iZzn3 = iZzn3;
                                            iZzn2 = iZzn2;
                                        }
                                        String strZzf13 = zzf(i, i5, iZzn2, iZzn3, i8);
                                        byte[] bArr14 = new byte[iZzB];
                                        zzahdVar.zzm(bArr14, 0, iZzB);
                                        zzyiVar = new zzyi(strZzf13, bArr14);
                                    }
                                }
                                if (zzyiVar == null) {
                                    String strZzf14 = zzf(i, i6, iZzn2, iZzn3, i8);
                                    StringBuilder sb7 = new StringBuilder(String.valueOf(strZzf14).length() + 50);
                                    sb7.append("Failed to decode frame: id=");
                                    sb7.append(strZzf14);
                                    sb7.append(", frameSize=");
                                    sb7.append(iZzB);
                                    str = str3;
                                    Log.w(str, sb7.toString());
                                }
                                zzahdVar.zzh(iZzg);
                                return zzyiVar;
                            } catch (UnsupportedEncodingException unused3) {
                                iZzg = iZzg;
                                str = str2;
                            }
                        } catch (UnsupportedEncodingException unused4) {
                            str = "Id3Decoder";
                        }
                        iZzg = iZzg;
                    }
                    zzyiVar = zzzbVar;
                    i6 = iZzn;
                    iZzn2 = iZzn2;
                    iZzn3 = iZzn3;
                    str3 = "Id3Decoder";
                    i8 = iZzn4;
                    iZzg = iZzg;
                    if (zzyiVar == null) {
                        String strZzf15 = zzf(i, i6, iZzn2, iZzn3, i8);
                        StringBuilder sb8 = new StringBuilder(String.valueOf(strZzf15).length() + 50);
                        sb8.append("Failed to decode frame: id=");
                        sb8.append(strZzf15);
                        sb8.append(", frameSize=");
                        sb8.append(iZzB);
                        str = str3;
                        Log.w(str, sb8.toString());
                    }
                    zzahdVar.zzh(iZzg);
                    return zzyiVar;
                } catch (Throwable th) {
                    th = th;
                    zzahdVar.zzh(iZzg);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                iZzg = iZzg;
                zzahdVar.zzh(iZzg);
                throw th;
            }
        } catch (UnsupportedEncodingException unused5) {
            str = "Id3Decoder";
        }
        Log.w(str, "Unsupported character encoding");
        zzahdVar.zzh(iZzg);
        return null;
    }

    private static int zzd(zzahd zzahdVar, int i) {
        byte[] bArrZzi = zzahdVar.zzi();
        int iZzg = zzahdVar.zzg();
        int i2 = iZzg;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= iZzg + i) {
                return i;
            }
            if ((bArrZzi[i2] & 255) == 255 && bArrZzi[i3] == 0) {
                System.arraycopy(bArrZzi, i2 + 2, bArrZzi, i3, (i - (i2 - iZzg)) - 2);
                i--;
            }
            i2 = i3;
        }
    }

    private static String zze(int i) {
        if (i == 1) {
            return C.UTF16_NAME;
        }
        if (i != 2) {
            return i != 3 ? C.ISO88591_NAME : C.UTF8_NAME;
        }
        return "UTF-16BE";
    }

    private static String zzf(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    private static int zzg(byte[] bArr, int i, int i2) {
        int iZzh = zzh(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return iZzh;
        }
        while (true) {
            int length = bArr.length;
            if (iZzh >= length - 1) {
                return length;
            }
            if (iZzh % 2 == 0 && bArr[iZzh + 1] == 0) {
                return iZzh;
            }
            iZzh = zzh(bArr, iZzh + 1);
        }
    }

    private static int zzh(byte[] bArr, int i) {
        while (true) {
            int length = bArr.length;
            if (i >= length) {
                return length;
            }
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
    }

    private static int zzi(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    private static byte[] zzj(byte[] bArr, int i, int i2) {
        return i2 <= i ? zzaht.zzf : Arrays.copyOfRange(bArr, i, i2);
    }

    private static String zzk(byte[] bArr, int i, int i2, String str) throws UnsupportedEncodingException {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, str);
    }
}
