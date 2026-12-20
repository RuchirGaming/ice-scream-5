package com.google.android.gms.internal.ads;

import android.util.Log;
import android.util.SparseArray;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class zzsb implements zzpr {
    public static final zzpx zza = zzrw.zza;
    private static final byte[] zzb = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] zzc = zzaht.zzr("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    private static final byte[] zzd = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    private static final UUID zze = new UUID(72057594037932032L, -9223371306706625679L);
    private static final Map<String, Integer> zzf;
    private boolean zzA;
    private int zzB;
    private long zzC;
    private boolean zzD;
    private long zzE;
    private long zzF;
    private long zzG;
    private zzagn zzH;
    private zzagn zzI;
    private boolean zzJ;
    private boolean zzK;
    private int zzL;
    private long zzM;
    private long zzN;
    private int zzO;
    private int zzP;
    private int[] zzQ;
    private int zzR;
    private int zzS;
    private int zzT;
    private int zzU;
    private boolean zzV;
    private int zzW;
    private int zzX;
    private int zzY;
    private boolean zzZ;
    private boolean zzaa;
    private boolean zzab;
    private int zzac;
    private byte zzad;
    private boolean zzae;
    private zzpu zzaf;
    private final zzru zzag;
    private final zzsd zzg;
    private final SparseArray<zzrz> zzh;
    private final boolean zzi;
    private final zzahd zzj;
    private final zzahd zzk;
    private final zzahd zzl;
    private final zzahd zzm;
    private final zzahd zzn;
    private final zzahd zzo;
    private final zzahd zzp;
    private final zzahd zzq;
    private final zzahd zzr;
    private final zzahd zzs;
    private ByteBuffer zzt;
    private long zzu;
    private long zzv;
    private long zzw;
    private long zzx;
    private long zzy;
    private zzrz zzz;

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        zzf = Collections.unmodifiableMap(map);
    }

    public zzsb() {
        this(0);
    }

    protected static final int zzn(int i) {
        switch (i) {
            case 131:
            case 136:
            case 155:
            case 159:
            case 176:
            case 179:
            case 186:
            case 215:
            case 231:
            case 238:
            case 241:
            case 251:
            case 16871:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 21998:
            case 22186:
            case 22203:
            case 25188:
            case 30321:
            case 2352003:
            case 2807729:
                return 2;
            case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
            case 17026:
            case 21358:
            case 2274716:
                return 3;
            case 160:
            case 166:
            case 174:
            case 183:
            case 187:
            case 224:
            case 225:
            case 16868:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30113:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case 161:
            case 163:
            case 165:
            case 16877:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case 181:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
            case 30323:
            case 30324:
            case 30325:
                return 5;
            default:
                return 0;
        }
    }

    protected static final boolean zzo(int i) {
        return i == 357149030 || i == 524531317 || i == 475249515 || i == 374648427;
    }

    @EnsuresNonNull({"currentTrack"})
    private final void zzp(int i) throws zzkr {
        if (this.zzz != null) {
            return;
        }
        StringBuilder sb = new StringBuilder(43);
        sb.append("Element ");
        sb.append(i);
        sb.append(" must be in a TrackEntry");
        throw new zzkr(sb.toString());
    }

    @EnsuresNonNull({"cueTimesUs", "cueClusterPositions"})
    private final void zzq(int i) throws zzkr {
        if (this.zzH == null || this.zzI == null) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Element ");
            sb.append(i);
            sb.append(" must be in a Cues");
            throw new zzkr(sb.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    @RequiresNonNull({"#1.output"})
    private final void zzr(zzrz zzrzVar, long j, int i, int i2, int i3) {
        byte b;
        byte[] bArrZzw;
        int i4;
        int iZze;
        int i5;
        int i6;
        zzsa zzsaVar = zzrzVar.zzS;
        if (zzsaVar != null) {
            zzsaVar.zzc(zzrzVar, j, i, i2, i3);
        } else {
            if ("S_TEXT/UTF8".equals(zzrzVar.zzb) || "S_TEXT/ASS".equals(zzrzVar.zzb)) {
                if (this.zzP > 1) {
                    Log.w("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j2 = this.zzN;
                    if (j2 == C.TIME_UNSET) {
                        Log.w("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = zzrzVar.zzb;
                        byte[] bArrZzi = this.zzp.zzi();
                        int iHashCode = str.hashCode();
                        if (iHashCode != 738597099) {
                            if (iHashCode == 1422270023 && str.equals("S_TEXT/UTF8")) {
                                b = 0;
                            } else {
                                b = -1;
                            }
                        } else if (str.equals("S_TEXT/ASS")) {
                            b = 1;
                        } else {
                            b = -1;
                        }
                        if (b == 0) {
                            bArrZzw = zzw(j2, "%02d:%02d:%02d,%03d", 1000L);
                            i4 = 19;
                        } else {
                            if (b != 1) {
                                throw new IllegalArgumentException();
                            }
                            bArrZzw = zzw(j2, "%01d:%02d:%02d:%02d", 10000L);
                            i4 = 21;
                        }
                        System.arraycopy(bArrZzw, 0, bArrZzi, i4, bArrZzw.length);
                        for (int iZzg = this.zzp.zzg(); iZzg < this.zzp.zze(); iZzg++) {
                            if (this.zzp.zzi()[iZzg] == 0) {
                                this.zzp.zzf(iZzg);
                                break;
                            }
                        }
                        zzqq zzqqVar = zzrzVar.zzV;
                        zzahd zzahdVar = this.zzp;
                        zzqo.zzb(zzqqVar, zzahdVar, zzahdVar.zze());
                        iZze = i2 + this.zzp.zze();
                    }
                }
                iZze = i2;
            } else {
                iZze = i2;
            }
            if ((i & 268435456) == 0) {
                i5 = i;
                i6 = iZze;
            } else if (this.zzP > 1) {
                i6 = iZze;
                i5 = i & (-268435457);
            } else {
                int iZze2 = this.zzs.zze();
                zzrzVar.zzV.zzc(this.zzs, iZze2, 2);
                iZze += iZze2;
                i5 = i;
                i6 = iZze;
            }
            zzrzVar.zzV.zzd(j, i5, i6, i3, zzrzVar.zzi);
        }
        this.zzK = true;
    }

    private final void zzs(zzps zzpsVar, int i) throws IOException {
        if (this.zzl.zze() >= i) {
            return;
        }
        if (this.zzl.zzj() < i) {
            zzahd zzahdVar = this.zzl;
            int iZzj = zzahdVar.zzj();
            zzahdVar.zzc(Math.max(iZzj + iZzj, i));
        }
        ((zzpo) zzpsVar).zzb(this.zzl.zzi(), this.zzl.zze(), i - this.zzl.zze(), false);
        this.zzl.zzf(i);
    }

    @RequiresNonNull({"#2.output"})
    private final int zzt(zzps zzpsVar, zzrz zzrzVar, int i) throws IOException {
        int i2;
        if ("S_TEXT/UTF8".equals(zzrzVar.zzb)) {
            zzv(zzpsVar, zzb, i);
            int i3 = this.zzX;
            zzu();
            return i3;
        }
        if ("S_TEXT/ASS".equals(zzrzVar.zzb)) {
            zzv(zzpsVar, zzd, i);
            int i4 = this.zzX;
            zzu();
            return i4;
        }
        zzqq zzqqVar = zzrzVar.zzV;
        if (!this.zzZ) {
            if (zzrzVar.zzg) {
                this.zzT &= -1073741825;
                if (!this.zzaa) {
                    ((zzpo) zzpsVar).zzb(this.zzl.zzi(), 0, 1, false);
                    this.zzW++;
                    if ((this.zzl.zzi()[0] & 128) == 128) {
                        throw new zzkr("Extension bit is set in signal byte");
                    }
                    this.zzad = this.zzl.zzi()[0];
                    this.zzaa = true;
                }
                byte b = this.zzad;
                if ((b & 1) == 1) {
                    int i5 = b & 2;
                    this.zzT |= 1073741824;
                    if (!this.zzae) {
                        ((zzpo) zzpsVar).zzb(this.zzq.zzi(), 0, 8, false);
                        this.zzW += 8;
                        this.zzae = true;
                        this.zzl.zzi()[0] = (byte) ((i5 != 2 ? 0 : 128) | 8);
                        this.zzl.zzh(0);
                        zzqqVar.zzc(this.zzl, 1, 1);
                        this.zzX++;
                        this.zzq.zzh(0);
                        zzqqVar.zzc(this.zzq, 8, 1);
                        this.zzX += 8;
                    }
                    if (i5 == 2) {
                        if (!this.zzab) {
                            ((zzpo) zzpsVar).zzb(this.zzl.zzi(), 0, 1, false);
                            this.zzW++;
                            this.zzl.zzh(0);
                            this.zzac = this.zzl.zzn();
                            this.zzab = true;
                        }
                        int i6 = this.zzac * 4;
                        this.zzl.zza(i6);
                        ((zzpo) zzpsVar).zzb(this.zzl.zzi(), 0, i6, false);
                        this.zzW += i6;
                        int i7 = (this.zzac >> 1) + 1;
                        int i8 = (i7 * 6) + 2;
                        ByteBuffer byteBuffer = this.zzt;
                        if (byteBuffer == null || byteBuffer.capacity() < i8) {
                            this.zzt = ByteBuffer.allocate(i8);
                        }
                        this.zzt.position(0);
                        this.zzt.putShort((short) i7);
                        int i9 = 0;
                        int i10 = 0;
                        while (true) {
                            i2 = this.zzac;
                            if (i9 >= i2) {
                                break;
                            }
                            int iZzB = this.zzl.zzB();
                            if (i9 % 2 == 0) {
                                this.zzt.putShort((short) (iZzB - i10));
                            } else {
                                this.zzt.putInt(iZzB - i10);
                            }
                            i9++;
                            i10 = iZzB;
                        }
                        int i11 = (i - this.zzW) - i10;
                        if ((i2 & 1) == 1) {
                            this.zzt.putInt(i11);
                        } else {
                            this.zzt.putShort((short) i11);
                            this.zzt.putInt(0);
                        }
                        this.zzr.zzb(this.zzt.array(), i8);
                        zzqqVar.zzc(this.zzr, i8, 1);
                        this.zzX += i8;
                    }
                }
            } else {
                byte[] bArr = zzrzVar.zzh;
                if (bArr != null) {
                    this.zzo.zzb(bArr, bArr.length);
                }
            }
            if (zzrzVar.zzf > 0) {
                this.zzT |= 268435456;
                this.zzs.zza(0);
                this.zzl.zza(4);
                this.zzl.zzi()[0] = (byte) ((i >> 24) & 255);
                this.zzl.zzi()[1] = (byte) ((i >> 16) & 255);
                this.zzl.zzi()[2] = (byte) ((i >> 8) & 255);
                this.zzl.zzi()[3] = (byte) (i & 255);
                zzqqVar.zzc(this.zzl, 4, 2);
                this.zzX += 4;
            }
            this.zzZ = true;
        }
        int iZze = i + this.zzo.zze();
        if (!"V_MPEG4/ISO/AVC".equals(zzrzVar.zzb) && !"V_MPEGH/ISO/HEVC".equals(zzrzVar.zzb)) {
            if (zzrzVar.zzS != null) {
                zzafs.zzd(this.zzo.zze() == 0);
                zzrzVar.zzS.zzb(zzpsVar);
            }
            while (true) {
                int i12 = this.zzW;
                if (i12 >= iZze) {
                    break;
                }
                int iZzx = zzx(zzpsVar, zzqqVar, iZze - i12);
                this.zzW += iZzx;
                this.zzX += iZzx;
            }
        } else {
            byte[] bArrZzi = this.zzk.zzi();
            bArrZzi[0] = 0;
            bArrZzi[1] = 0;
            bArrZzi[2] = 0;
            int i13 = zzrzVar.zzW;
            int i14 = 4 - i13;
            while (this.zzW < iZze) {
                int i15 = this.zzY;
                if (i15 == 0) {
                    int iMin = Math.min(i13, this.zzo.zzd());
                    ((zzpo) zzpsVar).zzb(bArrZzi, i14 + iMin, i13 - iMin, false);
                    if (iMin > 0) {
                        this.zzo.zzm(bArrZzi, i14, iMin);
                    }
                    this.zzW += i13;
                    this.zzk.zzh(0);
                    this.zzY = this.zzk.zzB();
                    this.zzj.zzh(0);
                    zzqo.zzb(zzqqVar, this.zzj, 4);
                    this.zzX += 4;
                } else {
                    int iZzx2 = zzx(zzpsVar, zzqqVar, i15);
                    this.zzW += iZzx2;
                    this.zzX += iZzx2;
                    this.zzY -= iZzx2;
                }
            }
        }
        if ("A_VORBIS".equals(zzrzVar.zzb)) {
            this.zzm.zzh(0);
            zzqo.zzb(zzqqVar, this.zzm, 4);
            this.zzX += 4;
        }
        int i16 = this.zzX;
        zzu();
        return i16;
    }

    private final void zzu() {
        this.zzW = 0;
        this.zzX = 0;
        this.zzY = 0;
        this.zzZ = false;
        this.zzaa = false;
        this.zzab = false;
        this.zzac = 0;
        this.zzad = (byte) 0;
        this.zzae = false;
        this.zzo.zza(0);
    }

    private final void zzv(zzps zzpsVar, byte[] bArr, int i) throws IOException {
        int length = bArr.length;
        int i2 = length + i;
        if (this.zzp.zzj() < i2) {
            zzahd zzahdVar = this.zzp;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i2 + i);
            zzahdVar.zzb(bArrCopyOf, bArrCopyOf.length);
        } else {
            System.arraycopy(bArr, 0, this.zzp.zzi(), 0, length);
        }
        ((zzpo) zzpsVar).zzb(this.zzp.zzi(), length, i, false);
        this.zzp.zzh(0);
        this.zzp.zzf(i2);
    }

    private static byte[] zzw(long j, String str, long j2) {
        zzafs.zza(j != C.TIME_UNSET);
        int i = (int) (j / 3600000000L);
        long j3 = j - (((long) (i * 3600)) * 1000000);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (((long) (i2 * 60)) * 1000000);
        int i3 = (int) (j4 / 1000000);
        return zzaht.zzr(String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (((long) i3) * 1000000)) / j2))));
    }

    private final int zzx(zzps zzpsVar, zzqq zzqqVar, int i) throws IOException {
        int iZzd = this.zzo.zzd();
        if (iZzd <= 0) {
            return zzqo.zza(zzqqVar, zzpsVar, i, false);
        }
        int iMin = Math.min(i, iZzd);
        zzqo.zzb(zzqqVar, this.zzo, iMin);
        return iMin;
    }

    private static int[] zzz(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        int length = iArr.length;
        return length >= i ? iArr : new int[Math.max(length + length, i)];
    }

    protected final void zza(int i, long j, long j2) throws zzkr {
        zzafs.zzf(this.zzaf);
        if (i == 160) {
            this.zzV = false;
            return;
        }
        if (i == 174) {
            this.zzz = new zzrz(null);
            return;
        }
        if (i == 187) {
            this.zzJ = false;
            return;
        }
        if (i == 19899) {
            this.zzB = -1;
            this.zzC = -1L;
            return;
        }
        if (i == 20533) {
            zzp(i);
            this.zzz.zzg = true;
            return;
        }
        if (i == 21968) {
            zzp(i);
            this.zzz.zzw = true;
            return;
        }
        if (i == 408125543) {
            long j3 = this.zzv;
            if (j3 != -1 && j3 != j) {
                throw new zzkr("Multiple Segment elements not supported");
            }
            this.zzv = j;
            this.zzu = j2;
            return;
        }
        if (i == 475249515) {
            this.zzH = new zzagn(32);
            this.zzI = new zzagn(32);
        } else if (i == 524531317 && !this.zzA) {
            if (this.zzi && this.zzE != -1) {
                this.zzD = true;
            } else {
                this.zzaf.zzbk(new zzql(this.zzy, 0L));
                this.zzA = true;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:184:0x0309  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    protected final void zzb(int i) throws zzkr {
        int i2;
        int i3;
        zzqm zzqlVar;
        int i4;
        zzafs.zzf(this.zzaf);
        byte b = 2;
        if (i == 160) {
            if (this.zzL == 2) {
                int i5 = 0;
                for (int i6 = 0; i6 < this.zzP; i6++) {
                    i5 += this.zzQ[i6];
                }
                zzrz zzrzVar = this.zzh.get(this.zzR);
                zzrz.zzb(zzrzVar);
                int i7 = 0;
                while (i7 < this.zzP) {
                    long j = ((long) ((zzrzVar.zze * i7) / 1000)) + this.zzM;
                    int i8 = this.zzT;
                    if (i7 == 0) {
                        if (!this.zzV) {
                            i8 |= 1;
                        }
                        i3 = i8;
                        i2 = 0;
                    } else {
                        i2 = i7;
                        i3 = i8;
                    }
                    int i9 = this.zzQ[i2];
                    int i10 = i5 - i9;
                    zzr(zzrzVar, j, i3, i9, i10);
                    i7 = i2 + 1;
                    i5 = i10;
                }
                this.zzL = 0;
                return;
            }
            return;
        }
        if (i != 174) {
            if (i == 19899) {
                int i11 = this.zzB;
                if (i11 != -1) {
                    long j2 = this.zzC;
                    if (j2 != -1) {
                        if (i11 == 475249515) {
                            this.zzE = j2;
                            return;
                        }
                        return;
                    }
                }
                throw new zzkr("Mandatory element SeekID or SeekPosition not found");
            }
            if (i == 25152) {
                zzp(i);
                zzrz zzrzVar2 = this.zzz;
                if (zzrzVar2.zzg) {
                    if (zzrzVar2.zzi == null) {
                        throw new zzkr("Encrypted Track found but ContentEncKeyID was not found");
                    }
                    zzrzVar2.zzk = new zzor(null, new zzoq(zzhx.zza, null, MimeTypes.VIDEO_WEBM, this.zzz.zzi.zzb));
                    return;
                }
                return;
            }
            if (i == 28032) {
                zzp(i);
                zzrz zzrzVar3 = this.zzz;
                if (zzrzVar3.zzg && zzrzVar3.zzh != null) {
                    throw new zzkr("Combining encryption and compression is not supported");
                }
                return;
            }
            if (i == 357149030) {
                if (this.zzw == C.TIME_UNSET) {
                    this.zzw = 1000000L;
                }
                long j3 = this.zzx;
                if (j3 != C.TIME_UNSET) {
                    this.zzy = zzy(j3);
                    return;
                }
                return;
            }
            if (i == 374648427) {
                if (this.zzh.size() == 0) {
                    throw new zzkr("No valid tracks were found");
                }
                this.zzaf.zzbj();
                return;
            }
            if (i != 475249515) {
                return;
            }
            if (!this.zzA) {
                zzpu zzpuVar = this.zzaf;
                zzagn zzagnVar = this.zzH;
                zzagn zzagnVar2 = this.zzI;
                if (this.zzv == -1 || this.zzy == C.TIME_UNSET || zzagnVar == null || zzagnVar.zzc() == 0 || zzagnVar2 == null || zzagnVar2.zzc() != zzagnVar.zzc()) {
                    zzqlVar = new zzql(this.zzy, 0L);
                } else {
                    int iZzc = zzagnVar.zzc();
                    int[] iArrCopyOf = new int[iZzc];
                    long[] jArrCopyOf = new long[iZzc];
                    long[] jArrCopyOf2 = new long[iZzc];
                    long[] jArrCopyOf3 = new long[iZzc];
                    for (int i12 = 0; i12 < iZzc; i12++) {
                        jArrCopyOf3[i12] = zzagnVar.zzb(i12);
                        jArrCopyOf[i12] = this.zzv + zzagnVar2.zzb(i12);
                    }
                    int i13 = 0;
                    while (true) {
                        i4 = iZzc - 1;
                        if (i13 >= i4) {
                            break;
                        }
                        int i14 = i13 + 1;
                        iArrCopyOf[i13] = (int) (jArrCopyOf[i14] - jArrCopyOf[i13]);
                        jArrCopyOf2[i13] = jArrCopyOf3[i14] - jArrCopyOf3[i13];
                        i13 = i14;
                    }
                    iArrCopyOf[i4] = (int) ((this.zzv + this.zzu) - jArrCopyOf[i4]);
                    long j4 = this.zzy - jArrCopyOf3[i4];
                    jArrCopyOf2[i4] = j4;
                    if (j4 <= 0) {
                        StringBuilder sb = new StringBuilder(72);
                        sb.append("Discarding last cue point with unexpected duration: ");
                        sb.append(j4);
                        Log.w("MatroskaExtractor", sb.toString());
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i4);
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i4);
                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i4);
                        jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i4);
                    }
                    zzqlVar = new zzpm(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
                }
                zzpuVar.zzbk(zzqlVar);
                this.zzA = true;
            }
            this.zzH = null;
            this.zzI = null;
            return;
        }
        zzrz zzrzVar4 = this.zzz;
        zzafs.zzf(zzrzVar4);
        String str = zzrzVar4.zzb;
        if (str == null) {
            throw new zzkr("CodecId is missing in TrackEntry element");
        }
        switch (str.hashCode()) {
            case -2095576542:
                if (str.equals("V_MPEG4/ISO/AP")) {
                    b = 6;
                } else {
                    b = -1;
                }
                break;
            case -2095575984:
                if (str.equals("V_MPEG4/ISO/SP")) {
                    b = 4;
                } else {
                    b = -1;
                }
                break;
            case -1985379776:
                if (str.equals("A_MS/ACM")) {
                    b = Ascii.ETB;
                } else {
                    b = -1;
                }
                break;
            case -1784763192:
                if (str.equals("A_TRUEHD")) {
                    b = Ascii.DC2;
                } else {
                    b = -1;
                }
                break;
            case -1730367663:
                if (str.equals("A_VORBIS")) {
                    b = Ascii.FF;
                } else {
                    b = -1;
                }
                break;
            case -1482641358:
                if (str.equals("A_MPEG/L2")) {
                    b = Ascii.SO;
                } else {
                    b = -1;
                }
                break;
            case -1482641357:
                if (str.equals("A_MPEG/L3")) {
                    b = Ascii.SI;
                } else {
                    b = -1;
                }
                break;
            case -1373388978:
                if (str.equals("V_MS/VFW/FOURCC")) {
                    b = 9;
                } else {
                    b = -1;
                }
                break;
            case -933872740:
                if (str.equals("S_DVBSUB")) {
                    b = Ascii.US;
                } else {
                    b = -1;
                }
                break;
            case -538363189:
                if (str.equals("V_MPEG4/ISO/ASP")) {
                    b = 5;
                } else {
                    b = -1;
                }
                break;
            case -538363109:
                if (str.equals("V_MPEG4/ISO/AVC")) {
                    b = 7;
                } else {
                    b = -1;
                }
                break;
            case -425012669:
                if (str.equals("S_VOBSUB")) {
                    b = Ascii.GS;
                } else {
                    b = -1;
                }
                break;
            case -356037306:
                if (str.equals("A_DTS/LOSSLESS")) {
                    b = Ascii.NAK;
                } else {
                    b = -1;
                }
                break;
            case 62923557:
                if (str.equals("A_AAC")) {
                    b = Ascii.CR;
                } else {
                    b = -1;
                }
                break;
            case 62923603:
                if (str.equals("A_AC3")) {
                    b = Ascii.DLE;
                } else {
                    b = -1;
                }
                break;
            case 62927045:
                if (str.equals("A_DTS")) {
                    b = 19;
                } else {
                    b = -1;
                }
                break;
            case 82318131:
                if (!str.equals("V_AV1")) {
                    b = -1;
                }
                break;
            case 82338133:
                if (str.equals("V_VP8")) {
                    b = 0;
                } else {
                    b = -1;
                }
                break;
            case 82338134:
                if (str.equals("V_VP9")) {
                    b = 1;
                } else {
                    b = -1;
                }
                break;
            case 99146302:
                if (str.equals("S_HDMV/PGS")) {
                    b = Ascii.RS;
                } else {
                    b = -1;
                }
                break;
            case 444813526:
                if (str.equals("V_THEORA")) {
                    b = 10;
                } else {
                    b = -1;
                }
                break;
            case 542569478:
                if (str.equals("A_DTS/EXPRESS")) {
                    b = Ascii.DC4;
                } else {
                    b = -1;
                }
                break;
            case 635596514:
                if (str.equals("A_PCM/FLOAT/IEEE")) {
                    b = Ascii.SUB;
                } else {
                    b = -1;
                }
                break;
            case 725948237:
                if (str.equals("A_PCM/INT/BIG")) {
                    b = Ascii.EM;
                } else {
                    b = -1;
                }
                break;
            case 725957860:
                if (str.equals("A_PCM/INT/LIT")) {
                    b = Ascii.CAN;
                } else {
                    b = -1;
                }
                break;
            case 738597099:
                if (str.equals("S_TEXT/ASS")) {
                    b = Ascii.FS;
                } else {
                    b = -1;
                }
                break;
            case 855502857:
                if (str.equals("V_MPEGH/ISO/HEVC")) {
                    b = 8;
                } else {
                    b = -1;
                }
                break;
            case 1422270023:
                if (str.equals("S_TEXT/UTF8")) {
                    b = Ascii.ESC;
                } else {
                    b = -1;
                }
                break;
            case 1809237540:
                if (str.equals("V_MPEG2")) {
                    b = 3;
                } else {
                    b = -1;
                }
                break;
            case 1950749482:
                if (str.equals("A_EAC3")) {
                    b = 17;
                } else {
                    b = -1;
                }
                break;
            case 1950789798:
                if (str.equals("A_FLAC")) {
                    b = Ascii.SYN;
                } else {
                    b = -1;
                }
                break;
            case 1951062397:
                if (str.equals("A_OPUS")) {
                    b = Ascii.VT;
                } else {
                    b = -1;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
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
                zzrzVar4.zza(this.zzaf, zzrzVar4.zzc);
                this.zzh.put(zzrzVar4.zzc, zzrzVar4);
                break;
        }
        this.zzz = null;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final boolean zzd(zzps zzpsVar) throws IOException {
        return new zzsc().zza(zzpsVar);
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zze(zzpu zzpuVar) {
        this.zzaf = zzpuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final int zzf(zzps zzpsVar, zzqj zzqjVar) throws IOException {
        this.zzK = false;
        while (!this.zzK) {
            if (!this.zzag.zzc(zzpsVar)) {
                for (int i = 0; i < this.zzh.size(); i++) {
                    zzrz zzrzVarValueAt = this.zzh.valueAt(i);
                    zzrz.zzb(zzrzVarValueAt);
                    zzsa zzsaVar = zzrzVarValueAt.zzS;
                    if (zzsaVar != null) {
                        zzsaVar.zzd(zzrzVarValueAt);
                    }
                }
                return -1;
            }
            long jZzn = zzpsVar.zzn();
            if (this.zzD) {
                this.zzF = jZzn;
                zzqjVar.zza = this.zzE;
                this.zzD = false;
                return 1;
            }
            if (this.zzA) {
                long j = this.zzF;
                if (j != -1) {
                    zzqjVar.zza = j;
                    this.zzF = -1L;
                    return 1;
                }
            }
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zzg(long j, long j2) {
        this.zzG = C.TIME_UNSET;
        this.zzL = 0;
        this.zzag.zzb();
        this.zzg.zza();
        zzu();
        for (int i = 0; i < this.zzh.size(); i++) {
            zzsa zzsaVar = this.zzh.valueAt(i).zzS;
            if (zzsaVar != null) {
                zzsaVar.zza();
            }
        }
    }

    public zzsb(int i) {
        zzru zzruVar = new zzru();
        this.zzv = -1L;
        this.zzw = C.TIME_UNSET;
        this.zzx = C.TIME_UNSET;
        this.zzy = C.TIME_UNSET;
        this.zzE = -1L;
        this.zzF = -1L;
        this.zzG = C.TIME_UNSET;
        this.zzag = zzruVar;
        zzruVar.zza(new zzry(this, null));
        this.zzi = true;
        this.zzg = new zzsd();
        this.zzh = new SparseArray<>();
        this.zzl = new zzahd(4);
        this.zzm = new zzahd(ByteBuffer.allocate(4).putInt(-1).array());
        this.zzn = new zzahd(4);
        this.zzj = new zzahd(zzagv.zza);
        this.zzk = new zzahd(4);
        this.zzo = new zzahd();
        this.zzp = new zzahd();
        this.zzq = new zzahd(8);
        this.zzr = new zzahd();
        this.zzs = new zzahd();
        this.zzQ = new int[1];
    }

    private final long zzy(long j) throws zzkr {
        long j2 = this.zzw;
        if (j2 != C.TIME_UNSET) {
            return zzaht.zzG(j, j2, 1000L);
        }
        throw new zzkr("Can't scale timecode prior to timecodeScale being set.");
    }

    protected final void zzi(int i, String str) throws zzkr {
        if (i == 134) {
            zzp(i);
            this.zzz.zzb = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                return;
            }
            StringBuilder sb = new StringBuilder(str.length() + 22);
            sb.append("DocType ");
            sb.append(str);
            sb.append(" not supported");
            throw new zzkr(sb.toString());
        }
        if (i == 21358) {
            zzp(i);
            this.zzz.zza = str;
        } else {
            if (i != 2274716) {
                return;
            }
            zzp(i);
            this.zzz.zzY = str;
        }
    }

    protected final void zzj(int i, int i2, zzps zzpsVar) throws IOException {
        long j;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = i;
        int i8 = 4;
        int i9 = 1;
        int i10 = 0;
        if (i7 != 161 && i7 != 163) {
            if (i7 == 165) {
                if (this.zzL != 2) {
                    return;
                }
                zzrz zzrzVar = this.zzh.get(this.zzR);
                if (this.zzU != 4 || !"V_VP9".equals(zzrzVar.zzb)) {
                    ((zzpo) zzpsVar).zze(i2, false);
                    return;
                }
                this.zzs.zza(i2);
                ((zzpo) zzpsVar).zzb(this.zzs.zzi(), 0, i2, false);
                return;
            }
            if (i7 == 16877) {
                zzp(i);
                zzrz zzrzVar2 = this.zzz;
                if (zzrzVar2.zzX != 1685485123 && zzrzVar2.zzX != 1685480259) {
                    ((zzpo) zzpsVar).zze(i2, false);
                    return;
                }
                zzrzVar2.zzM = new byte[i2];
                ((zzpo) zzpsVar).zzb(zzrzVar2.zzM, 0, i2, false);
                return;
            }
            if (i7 == 16981) {
                zzp(i);
                zzrz zzrzVar3 = this.zzz;
                zzrzVar3.zzh = new byte[i2];
                ((zzpo) zzpsVar).zzb(zzrzVar3.zzh, 0, i2, false);
                return;
            }
            if (i7 == 18402) {
                byte[] bArr = new byte[i2];
                ((zzpo) zzpsVar).zzb(bArr, 0, i2, false);
                zzp(i);
                this.zzz.zzi = new zzqp(1, bArr, 0, 0);
                return;
            }
            if (i7 == 21419) {
                Arrays.fill(this.zzn.zzi(), (byte) 0);
                ((zzpo) zzpsVar).zzb(this.zzn.zzi(), 4 - i2, i2, false);
                this.zzn.zzh(0);
                this.zzB = (int) this.zzn.zzt();
                return;
            }
            if (i7 == 25506) {
                zzp(i);
                zzrz zzrzVar4 = this.zzz;
                zzrzVar4.zzj = new byte[i2];
                ((zzpo) zzpsVar).zzb(zzrzVar4.zzj, 0, i2, false);
                return;
            }
            if (i7 != 30322) {
                StringBuilder sb = new StringBuilder(26);
                sb.append("Unexpected id: ");
                sb.append(i7);
                throw new zzkr(sb.toString());
            }
            zzp(i);
            zzrz zzrzVar5 = this.zzz;
            zzrzVar5.zzu = new byte[i2];
            ((zzpo) zzpsVar).zzb(zzrzVar5.zzu, 0, i2, false);
            return;
        }
        if (this.zzL == 0) {
            this.zzR = (int) this.zzg.zzb(zzpsVar, false, true, 8);
            this.zzS = this.zzg.zzc();
            this.zzN = C.TIME_UNSET;
            this.zzL = 1;
            this.zzl.zza(0);
        }
        zzrz zzrzVar6 = this.zzh.get(this.zzR);
        if (zzrzVar6 == null) {
            ((zzpo) zzpsVar).zze(i2 - this.zzS, false);
            this.zzL = 0;
            return;
        }
        zzrz.zzb(zzrzVar6);
        if (this.zzL == 1) {
            zzs(zzpsVar, 3);
            int i11 = (this.zzl.zzi()[2] & 6) >> 1;
            byte b = 255;
            if (i11 == 0) {
                this.zzP = 1;
                int[] iArrZzz = zzz(this.zzQ, 1);
                this.zzQ = iArrZzz;
                iArrZzz[0] = (i2 - this.zzS) - 3;
            } else {
                zzs(zzpsVar, 4);
                int i12 = (this.zzl.zzi()[3] & 255) + 1;
                this.zzP = i12;
                int[] iArrZzz2 = zzz(this.zzQ, i12);
                this.zzQ = iArrZzz2;
                if (i11 == 2) {
                    int i13 = this.zzS;
                    int i14 = this.zzP;
                    Arrays.fill(iArrZzz2, 0, i14, ((i2 - i13) - 4) / i14);
                } else if (i11 == 1) {
                    int i15 = 0;
                    int i16 = 0;
                    while (true) {
                        i3 = this.zzP - 1;
                        if (i15 >= i3) {
                            break;
                        }
                        this.zzQ[i15] = 0;
                        do {
                            i8++;
                            zzs(zzpsVar, i8);
                            i4 = this.zzl.zzi()[i8 - 1] & 255;
                            int[] iArr = this.zzQ;
                            i5 = iArr[i15] + i4;
                            iArr[i15] = i5;
                        } while (i4 == 255);
                        i16 += i5;
                        i15++;
                    }
                    this.zzQ[i3] = ((i2 - this.zzS) - i8) - i16;
                } else {
                    if (i11 != 3) {
                        throw new zzkr("Unexpected lacing value: 2");
                    }
                    int i17 = 0;
                    int i18 = 0;
                    while (true) {
                        int i19 = this.zzP - 1;
                        if (i17 >= i19) {
                            this.zzQ[i19] = ((i2 - this.zzS) - i8) - i18;
                            break;
                        }
                        this.zzQ[i17] = i10;
                        i8++;
                        zzs(zzpsVar, i8);
                        int i20 = i8 - 1;
                        if (this.zzl.zzi()[i20] == 0) {
                            throw new zzkr("No valid varint length mask found");
                        }
                        int i21 = 0;
                        while (true) {
                            if (i21 >= 8) {
                                j = 0;
                                break;
                            }
                            int i22 = i9 << (7 - i21);
                            if ((this.zzl.zzi()[i20] & i22) != 0) {
                                i8 += i21;
                                zzs(zzpsVar, i8);
                                int i23 = i20 + 1;
                                j = this.zzl.zzi()[i20] & b & (i22 ^ (-1));
                                while (i23 < i8) {
                                    j = (j << 8) | ((long) (this.zzl.zzi()[i23] & b));
                                    i23++;
                                    b = 255;
                                }
                                if (i17 <= 0) {
                                    break;
                                }
                                j -= (1 << ((i21 * 7) + 6)) - 1;
                                break;
                            }
                            i21++;
                            i9 = 1;
                            b = 255;
                        }
                        if (j < -2147483648L || j > 2147483647L) {
                            throw new zzkr("EBML lacing sample size out of range.");
                        }
                        int i24 = (int) j;
                        int[] iArr2 = this.zzQ;
                        if (i17 != 0) {
                            i24 += iArr2[i17 - 1];
                        }
                        iArr2[i17] = i24;
                        i18 += i24;
                        i17++;
                        i9 = 1;
                        i10 = 0;
                        b = 255;
                    }
                }
            }
            this.zzM = this.zzG + zzy((this.zzl.zzi()[0] << 8) | (this.zzl.zzi()[1] & 255));
            if (zzrzVar6.zzd == 2) {
                i6 = 1;
            } else {
                if (i7 == 163) {
                    if ((this.zzl.zzi()[2] & 128) == 128) {
                        i7 = 163;
                        i6 = 1;
                    } else {
                        i7 = 163;
                    }
                }
                i6 = 0;
            }
            this.zzT = i6;
            this.zzL = 2;
            this.zzO = 0;
        }
        if (i7 == 163) {
            while (true) {
                int i25 = this.zzO;
                if (i25 >= this.zzP) {
                    this.zzL = 0;
                    return;
                }
                zzr(zzrzVar6, ((long) ((this.zzO * zzrzVar6.zze) / 1000)) + this.zzM, this.zzT, zzt(zzpsVar, zzrzVar6, this.zzQ[i25]), 0);
                this.zzO++;
            }
        } else {
            while (true) {
                int i26 = this.zzO;
                if (i26 >= this.zzP) {
                    return;
                }
                int[] iArr3 = this.zzQ;
                iArr3[i26] = zzt(zzpsVar, zzrzVar6, iArr3[i26]);
                this.zzO++;
            }
        }
    }

    protected final void zzc(int i, long j) throws zzkr {
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            StringBuilder sb = new StringBuilder(55);
            sb.append("ContentEncodingOrder ");
            sb.append(j);
            sb.append(" not supported");
            throw new zzkr(sb.toString());
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            StringBuilder sb2 = new StringBuilder(55);
            sb2.append("ContentEncodingScope ");
            sb2.append(j);
            sb2.append(" not supported");
            throw new zzkr(sb2.toString());
        }
        switch (i) {
            case 131:
                zzp(i);
                this.zzz.zzd = (int) j;
                return;
            case 136:
                zzp(i);
                this.zzz.zzU = j == 1;
                return;
            case 155:
                this.zzN = zzy(j);
                return;
            case 159:
                zzp(i);
                this.zzz.zzN = (int) j;
                return;
            case 176:
                zzp(i);
                this.zzz.zzl = (int) j;
                return;
            case 179:
                zzq(i);
                this.zzH.zza(zzy(j));
                return;
            case 186:
                zzp(i);
                this.zzz.zzm = (int) j;
                return;
            case 215:
                zzp(i);
                this.zzz.zzc = (int) j;
                return;
            case 231:
                this.zzG = zzy(j);
                return;
            case 238:
                this.zzU = (int) j;
                return;
            case 241:
                if (this.zzJ) {
                    return;
                }
                zzq(i);
                this.zzI.zza(j);
                this.zzJ = true;
                return;
            case 251:
                this.zzV = true;
                return;
            case 16871:
                zzp(i);
                this.zzz.zzX = (int) j;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                StringBuilder sb3 = new StringBuilder(50);
                sb3.append("ContentCompAlgo ");
                sb3.append(j);
                sb3.append(" not supported");
                throw new zzkr(sb3.toString());
            case 17029:
                if (j < 1 || j > 2) {
                    StringBuilder sb4 = new StringBuilder(53);
                    sb4.append("DocTypeReadVersion ");
                    sb4.append(j);
                    sb4.append(" not supported");
                    throw new zzkr(sb4.toString());
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                StringBuilder sb5 = new StringBuilder(50);
                sb5.append("EBMLReadVersion ");
                sb5.append(j);
                sb5.append(" not supported");
                throw new zzkr(sb5.toString());
            case 18401:
                if (j == 5) {
                    return;
                }
                StringBuilder sb6 = new StringBuilder(49);
                sb6.append("ContentEncAlgo ");
                sb6.append(j);
                sb6.append(" not supported");
                throw new zzkr(sb6.toString());
            case 18408:
                if (j == 1) {
                    return;
                }
                StringBuilder sb7 = new StringBuilder(56);
                sb7.append("AESSettingsCipherMode ");
                sb7.append(j);
                sb7.append(" not supported");
                throw new zzkr(sb7.toString());
            case 21420:
                this.zzC = j + this.zzv;
                return;
            case 21432:
                zzp(i);
                int i2 = (int) j;
                if (i2 == 0) {
                    this.zzz.zzv = 0;
                    return;
                }
                if (i2 == 1) {
                    this.zzz.zzv = 2;
                    return;
                } else if (i2 == 3) {
                    this.zzz.zzv = 1;
                    return;
                } else {
                    if (i2 != 15) {
                        return;
                    }
                    this.zzz.zzv = 3;
                    return;
                }
            case 21680:
                zzp(i);
                this.zzz.zzn = (int) j;
                return;
            case 21682:
                zzp(i);
                this.zzz.zzp = (int) j;
                return;
            case 21690:
                zzp(i);
                this.zzz.zzo = (int) j;
                return;
            case 21930:
                zzp(i);
                this.zzz.zzT = j == 1;
                return;
            case 21998:
                zzp(i);
                this.zzz.zzf = (int) j;
                return;
            case 22186:
                zzp(i);
                this.zzz.zzQ = j;
                return;
            case 22203:
                zzp(i);
                this.zzz.zzR = j;
                return;
            case 25188:
                zzp(i);
                this.zzz.zzO = (int) j;
                return;
            case 30321:
                zzp(i);
                int i3 = (int) j;
                if (i3 == 0) {
                    this.zzz.zzq = 0;
                    return;
                }
                if (i3 == 1) {
                    this.zzz.zzq = 1;
                    return;
                } else if (i3 == 2) {
                    this.zzz.zzq = 2;
                    return;
                } else {
                    if (i3 != 3) {
                        return;
                    }
                    this.zzz.zzq = 3;
                    return;
                }
            case 2352003:
                zzp(i);
                this.zzz.zze = (int) j;
                return;
            case 2807729:
                this.zzw = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        zzp(i);
                        int i4 = (int) j;
                        if (i4 == 1) {
                            this.zzz.zzz = 2;
                            return;
                        } else {
                            if (i4 != 2) {
                                return;
                            }
                            this.zzz.zzz = 1;
                            return;
                        }
                    case 21946:
                        zzp(i);
                        int i5 = (int) j;
                        if (i5 != 1) {
                            if (i5 == 16) {
                                this.zzz.zzy = 6;
                                return;
                            } else if (i5 == 18) {
                                this.zzz.zzy = 7;
                                return;
                            } else if (i5 != 6 && i5 != 7) {
                                return;
                            }
                        }
                        this.zzz.zzy = 3;
                        return;
                    case 21947:
                        zzp(i);
                        zzrz zzrzVar = this.zzz;
                        zzrzVar.zzw = true;
                        int i6 = (int) j;
                        if (i6 == 1) {
                            zzrzVar.zzx = 1;
                            return;
                        }
                        if (i6 == 9) {
                            zzrzVar.zzx = 6;
                            return;
                        } else {
                            if (i6 == 4 || i6 == 5 || i6 == 6 || i6 == 7) {
                                zzrzVar.zzx = 2;
                                return;
                            }
                            return;
                        }
                    case 21948:
                        zzp(i);
                        this.zzz.zzA = (int) j;
                        return;
                    case 21949:
                        zzp(i);
                        this.zzz.zzB = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    protected final void zzh(int i, double d) throws zzkr {
        if (i == 181) {
            zzp(i);
            this.zzz.zzP = (int) d;
            return;
        }
        if (i == 17545) {
            this.zzx = (long) d;
            return;
        }
        switch (i) {
            case 21969:
                zzp(i);
                this.zzz.zzC = (float) d;
                break;
            case 21970:
                zzp(i);
                this.zzz.zzD = (float) d;
                break;
            case 21971:
                zzp(i);
                this.zzz.zzE = (float) d;
                break;
            case 21972:
                zzp(i);
                this.zzz.zzF = (float) d;
                break;
            case 21973:
                zzp(i);
                this.zzz.zzG = (float) d;
                break;
            case 21974:
                zzp(i);
                this.zzz.zzH = (float) d;
                break;
            case 21975:
                zzp(i);
                this.zzz.zzI = (float) d;
                break;
            case 21976:
                zzp(i);
                this.zzz.zzJ = (float) d;
                break;
            case 21977:
                zzp(i);
                this.zzz.zzK = (float) d;
                break;
            case 21978:
                zzp(i);
                this.zzz.zzL = (float) d;
                break;
            default:
                switch (i) {
                    case 30323:
                        zzp(i);
                        this.zzz.zzr = (float) d;
                        break;
                    case 30324:
                        zzp(i);
                        this.zzz.zzs = (float) d;
                        break;
                    case 30325:
                        zzp(i);
                        this.zzz.zzt = (float) d;
                        break;
                }
                break;
        }
    }
}
