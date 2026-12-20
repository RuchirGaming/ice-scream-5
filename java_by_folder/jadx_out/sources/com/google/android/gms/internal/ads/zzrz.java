package com.google.android.gms.internal.ads;

import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.base.Ascii;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzrz {
    public byte[] zzM;
    public zzsa zzS;
    public boolean zzT;
    public zzqq zzV;
    public int zzW;
    private int zzX;
    public String zza;
    public String zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public boolean zzg;
    public byte[] zzh;
    public zzqp zzi;
    public byte[] zzj;
    public zzor zzk;
    public int zzl = -1;
    public int zzm = -1;
    public int zzn = -1;
    public int zzo = -1;
    public int zzp = 0;
    public int zzq = -1;
    public float zzr = 0.0f;
    public float zzs = 0.0f;
    public float zzt = 0.0f;
    public byte[] zzu = null;
    public int zzv = -1;
    public boolean zzw = false;
    public int zzx = -1;
    public int zzy = -1;
    public int zzz = -1;
    public int zzA = 1000;
    public int zzB = 200;
    public float zzC = -1.0f;
    public float zzD = -1.0f;
    public float zzE = -1.0f;
    public float zzF = -1.0f;
    public float zzG = -1.0f;
    public float zzH = -1.0f;
    public float zzI = -1.0f;
    public float zzJ = -1.0f;
    public float zzK = -1.0f;
    public float zzL = -1.0f;
    public int zzN = 1;
    public int zzO = -1;
    public int zzP = 8000;
    public long zzQ = 0;
    public long zzR = 0;
    public boolean zzU = true;
    private String zzY = "eng";

    private zzrz() {
    }

    /* synthetic */ zzrz(zzrx zzrxVar) {
    }

    static /* synthetic */ void zzb(zzrz zzrzVar) {
        if (zzrzVar.zzV == null) {
            throw null;
        }
    }

    private static Pair<String, List<byte[]>> zzf(zzahd zzahdVar) throws zzkr {
        try {
            zzahdVar.zzk(16);
            long jZzu = zzahdVar.zzu();
            if (jZzu == 1482049860) {
                return new Pair<>(MimeTypes.VIDEO_DIVX, null);
            }
            if (jZzu == 859189832) {
                return new Pair<>(MimeTypes.VIDEO_H263, null);
            }
            if (jZzu != 826496599) {
                Log.w("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair<>(MimeTypes.VIDEO_UNKNOWN, null);
            }
            int iZzg = zzahdVar.zzg() + 20;
            byte[] bArrZzi = zzahdVar.zzi();
            while (true) {
                int length = bArrZzi.length;
                if (iZzg >= length - 4) {
                    throw new zzkr("Failed to find FourCC VC1 initialization data");
                }
                if (bArrZzi[iZzg] == 0 && bArrZzi[iZzg + 1] == 0 && bArrZzi[iZzg + 2] == 1 && bArrZzi[iZzg + 3] == 15) {
                    return new Pair<>(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(bArrZzi, iZzg, length)));
                }
                iZzg++;
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new zzkr("Error parsing FourCC private data");
        }
    }

    private static List<byte[]> zzg(byte[] bArr) throws zzkr {
        int i;
        int i2;
        try {
            if (bArr[0] != 2) {
                throw new zzkr("Error parsing vorbis codec private");
            }
            int i3 = 1;
            int i4 = 0;
            while (true) {
                i = bArr[i3] & 255;
                if (i != 255) {
                    break;
                }
                i4 += 255;
                i3++;
            }
            int i5 = i3 + 1;
            int i6 = i4 + i;
            int i7 = 0;
            while (true) {
                i2 = bArr[i5] & 255;
                if (i2 != 255) {
                    break;
                }
                i7 += 255;
                i5++;
            }
            int i8 = i5 + 1;
            int i9 = i7 + i2;
            if (bArr[i8] != 1) {
                throw new zzkr("Error parsing vorbis codec private");
            }
            byte[] bArr2 = new byte[i6];
            System.arraycopy(bArr, i8, bArr2, 0, i6);
            int i10 = i8 + i6;
            if (bArr[i10] != 3) {
                throw new zzkr("Error parsing vorbis codec private");
            }
            int i11 = i10 + i9;
            if (bArr[i11] != 5) {
                throw new zzkr("Error parsing vorbis codec private");
            }
            int length = bArr.length - i11;
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr, i11, bArr3, 0, length);
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(bArr2);
            arrayList.add(bArr3);
            return arrayList;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new zzkr("Error parsing vorbis codec private");
        }
    }

    private static boolean zzh(zzahd zzahdVar) throws zzkr {
        try {
            int iZzp = zzahdVar.zzp();
            if (iZzp == 1) {
                return true;
            }
            if (iZzp == 65534) {
                zzahdVar.zzh(24);
                if (zzahdVar.zzx() == zzsb.zze.getMostSignificantBits() && zzahdVar.zzx() == zzsb.zze.getLeastSignificantBits()) {
                    return true;
                }
            }
            return false;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new zzkr("Error parsing MS/ACM codec private");
        }
    }

    @EnsuresNonNull({"codecPrivate"})
    private final byte[] zzi(String str) throws zzkr {
        byte[] bArr = this.zzj;
        if (bArr != null) {
            return bArr;
        }
        String strValueOf = String.valueOf(str);
        throw new zzkr(strValueOf.length() != 0 ? "Missing CodecPrivate for codec ".concat(strValueOf) : new String("Missing CodecPrivate for codec "));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x0185  */
    /* JADX WARN: Code duplicated, block: B:124:0x024c A[PHI: r8
      0x024c: PHI (r8v6 int) = (r8v2 int), (r8v3 int), (r8v4 int), (r8v0 int) binds: [B:128:0x0267, B:122:0x022e, B:119:0x020b, B:112:0x01e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:164:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:169:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:170:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:173:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:174:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:176:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:178:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:180:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:183:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:187:0x0401  */
    /* JADX WARN: Code duplicated, block: B:190:0x0411  */
    /* JADX WARN: Code duplicated, block: B:193:0x0417  */
    /* JADX WARN: Code duplicated, block: B:195:0x041d  */
    /* JADX WARN: Code duplicated, block: B:215:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:217:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:220:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:225:0x050c  */
    /* JADX WARN: Code duplicated, block: B:244:0x0558  */
    /* JADX WARN: Code duplicated, block: B:246:0x0578  */
    /* JADX WARN: Code duplicated, block: B:248:0x057e  */
    /* JADX WARN: Code duplicated, block: B:262:0x05a6  */
    @EnsuresNonNull({"this.output"})
    @RequiresNonNull({"codecId"})
    public final void zza(zzpu zzpuVar, int i) throws zzkr {
        byte b;
        List<byte[]> listSingletonList;
        List<byte[]> list;
        String str;
        int i2;
        String str2;
        byte[] bArr;
        String str3;
        int i3;
        zzjp zzjpVar;
        int i4;
        float f;
        zzahx zzahxVar;
        byte[] bArr2;
        int i5;
        int i6;
        int i7;
        zzahy zzahyVarZza;
        String str4 = this.zzb;
        int i8 = 1;
        int iZzN = 4;
        int i9 = 0;
        int iIntValue = -1;
        switch (str4) {
            case "V_MPEG4/ISO/AP":
                b = 6;
                break;
            case "V_MPEG4/ISO/SP":
                b = 4;
                break;
            case "A_MS/ACM":
                b = Ascii.ETB;
                break;
            case "A_TRUEHD":
                b = Ascii.DC2;
                break;
            case "A_VORBIS":
                b = Ascii.VT;
                break;
            case "A_MPEG/L2":
                b = Ascii.SO;
                break;
            case "A_MPEG/L3":
                b = Ascii.SI;
                break;
            case "V_MS/VFW/FOURCC":
                b = 9;
                break;
            case "S_DVBSUB":
                b = Ascii.US;
                break;
            case "V_MPEG4/ISO/ASP":
                b = 5;
                break;
            case "V_MPEG4/ISO/AVC":
                b = 7;
                break;
            case "S_VOBSUB":
                b = Ascii.GS;
                break;
            case "A_DTS/LOSSLESS":
                b = Ascii.NAK;
                break;
            case "A_AAC":
                b = Ascii.CR;
                break;
            case "A_AC3":
                b = Ascii.DLE;
                break;
            case "A_DTS":
                b = 19;
                break;
            case "V_AV1":
                b = 2;
                break;
            case "V_VP8":
                b = 0;
                break;
            case "V_VP9":
                b = 1;
                break;
            case "S_HDMV/PGS":
                b = Ascii.RS;
                break;
            case "V_THEORA":
                b = 10;
                break;
            case "A_DTS/EXPRESS":
                b = Ascii.DC4;
                break;
            case "A_PCM/FLOAT/IEEE":
                b = Ascii.SUB;
                break;
            case "A_PCM/INT/BIG":
                b = Ascii.EM;
                break;
            case "A_PCM/INT/LIT":
                b = Ascii.CAN;
                break;
            case "S_TEXT/ASS":
                b = Ascii.FS;
                break;
            case "V_MPEGH/ISO/HEVC":
                b = 8;
                break;
            case "S_TEXT/UTF8":
                b = Ascii.ESC;
                break;
            case "V_MPEG2":
                b = 3;
                break;
            case "A_EAC3":
                b = 17;
                break;
            case "A_FLAC":
                b = Ascii.SYN;
                break;
            case "A_OPUS":
                b = Ascii.FF;
                break;
            default:
                b = -1;
                break;
        }
        String str5 = MimeTypes.AUDIO_RAW;
        switch (b) {
            case 0:
                str5 = MimeTypes.VIDEO_VP8;
                listSingletonList = null;
                str2 = null;
                i2 = -1;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null && (zzahyVarZza = zzahy.zza(new zzahd(bArr))) != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i10 = (z ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                } else if (zzags.zzb(str3)) {
                    if (this.zzp == 0) {
                        i6 = this.zzn;
                        if (i6 == -1) {
                            i6 = this.zzl;
                        }
                        this.zzn = i6;
                        i7 = this.zzo;
                        if (i7 == -1) {
                            i7 = this.zzm;
                        }
                        this.zzo = i7;
                    }
                    i4 = this.zzn;
                    if (i4 != -1 || (i5 = this.zzo) == -1) {
                        f = -1.0f;
                    } else {
                        f = (this.zzm * i4) / (this.zzl * i5);
                    }
                    if (this.zzw) {
                        if (this.zzC != -1.0f || this.zzD == -1.0f || this.zzE == -1.0f || this.zzF == -1.0f || this.zzG == -1.0f || this.zzH == -1.0f || this.zzI == -1.0f || this.zzJ == -1.0f || this.zzK == -1.0f || this.zzL == -1.0f) {
                            bArr2 = null;
                        } else {
                            bArr2 = new byte[25];
                            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr2).order(ByteOrder.LITTLE_ENDIAN);
                            byteBufferOrder.put((byte) 0);
                            byteBufferOrder.putShort((short) ((this.zzC * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzD * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                            byteBufferOrder.putShort((short) (this.zzK + 0.5f));
                            byteBufferOrder.putShort((short) (this.zzL + 0.5f));
                            byteBufferOrder.putShort((short) this.zzA);
                            byteBufferOrder.putShort((short) this.zzB);
                        }
                        zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                    } else {
                        zzahxVar = null;
                    }
                    if (this.zza != null && zzsb.zzf.containsKey(this.zza)) {
                        iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                    }
                    if (this.zzq == 0 || Float.compare(this.zzr, 0.0f) != 0 || Float.compare(this.zzs, 0.0f) != 0) {
                        i9 = iIntValue;
                    } else if (Float.compare(this.zzt, 0.0f) != 0) {
                        if (Float.compare(this.zzs, 90.0f) == 0) {
                            i9 = 90;
                        } else if (Float.compare(this.zzs, -180.0f) == 0 || Float.compare(this.zzs, 180.0f) == 0) {
                            i9 = 180;
                        } else if (Float.compare(this.zzs, -90.0f) == 0) {
                            i9 = 270;
                        } else {
                            i9 = iIntValue;
                        }
                    }
                    zzjpVar.zzo(this.zzl);
                    zzjpVar.zzp(this.zzm);
                    zzjpVar.zzs(f);
                    zzjpVar.zzr(i9);
                    zzjpVar.zzt(this.zzu);
                    zzjpVar.zzu(this.zzv);
                    zzjpVar.zzv(zzahxVar);
                    i8 = 2;
                } else {
                    if (MimeTypes.APPLICATION_SUBRIP.equals(str3) && !MimeTypes.TEXT_SSA.equals(str3) && !MimeTypes.APPLICATION_VOBSUB.equals(str3) && !MimeTypes.APPLICATION_PGS.equals(str3) && !MimeTypes.APPLICATION_DVBSUBS.equals(str3)) {
                        throw new zzkr("Unexpected MIME type.");
                    }
                    i8 = 3;
                }
                if (this.zza != null && !zzsb.zzf.containsKey(this.zza)) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i10);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD = zzjpVar.zzD();
                zzqq zzqqVarZzbi = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi;
                zzqqVarZzbi.zza(zzjqVarZzD);
                return;
            case 1:
                str5 = MimeTypes.VIDEO_VP9;
                listSingletonList = null;
                str2 = null;
                i2 = -1;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z2 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i11 = (z2 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i11);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD2 = zzjpVar.zzD();
                zzqq zzqqVarZzbi2 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi2;
                zzqqVarZzbi2.zza(zzjqVarZzD2);
                return;
            case 2:
                str5 = MimeTypes.VIDEO_AV1;
                listSingletonList = null;
                str2 = null;
                i2 = -1;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z3 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i12 = (z3 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i12);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD3 = zzjpVar.zzD();
                zzqq zzqqVarZzbi3 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi3;
                zzqqVarZzbi3.zza(zzjqVarZzD3);
                return;
            case 3:
                str5 = MimeTypes.VIDEO_MPEG2;
                listSingletonList = null;
                str2 = null;
                i2 = -1;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z4 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i13 = (z4 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i13);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD4 = zzjpVar.zzD();
                zzqq zzqqVarZzbi4 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi4;
                zzqqVarZzbi4.zza(zzjqVarZzD4);
                return;
            case 4:
            case 5:
            case 6:
                byte[] bArr3 = this.zzj;
                listSingletonList = bArr3 == null ? null : Collections.singletonList(bArr3);
                str5 = MimeTypes.VIDEO_MP4V;
                str2 = null;
                i2 = -1;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z5 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i14 = (z5 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i14);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD5 = zzjpVar.zzD();
                zzqq zzqqVarZzbi5 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi5;
                zzqqVarZzbi5.zza(zzjqVarZzD5);
                return;
            case 7:
                zzahv zzahvVarZza = zzahv.zza(new zzahd(zzi(str4)));
                list = zzahvVarZza.zza;
                this.zzW = zzahvVarZza.zzb;
                str = zzahvVarZza.zzf;
                str5 = MimeTypes.VIDEO_H264;
                i2 = -1;
                iZzN = -1;
                List<byte[]> list2 = list;
                str2 = str;
                listSingletonList = list2;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z6 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i15 = (z6 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i15);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD6 = zzjpVar.zzD();
                zzqq zzqqVarZzbi6 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi6;
                zzqqVarZzbi6.zza(zzjqVarZzD6);
                return;
            case 8:
                zzaie zzaieVarZza = zzaie.zza(new zzahd(zzi(str4)));
                list = zzaieVarZza.zza;
                this.zzW = zzaieVarZza.zzb;
                str = zzaieVarZza.zzc;
                str5 = MimeTypes.VIDEO_H265;
                i2 = -1;
                iZzN = -1;
                List<byte[]> list3 = list;
                str2 = str;
                listSingletonList = list3;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z7 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i16 = (z7 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i16);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD7 = zzjpVar.zzD();
                zzqq zzqqVarZzbi7 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi7;
                zzqqVarZzbi7.zza(zzjqVarZzD7);
                return;
            case 9:
                Pair<String, List<byte[]>> pairZzf = zzf(new zzahd(zzi(str4)));
                str5 = (String) pairZzf.first;
                listSingletonList = (List) pairZzf.second;
                str2 = null;
                i2 = -1;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z8 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i17 = (z8 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i17);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD8 = zzjpVar.zzD();
                zzqq zzqqVarZzbi8 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi8;
                zzqqVarZzbi8.zza(zzjqVarZzD8);
                return;
            case 10:
                str5 = MimeTypes.VIDEO_UNKNOWN;
                listSingletonList = null;
                str2 = null;
                i2 = -1;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z9 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i18 = (z9 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i18);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD9 = zzjpVar.zzD();
                zzqq zzqqVarZzbi9 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi9;
                zzqqVarZzbi9.zza(zzjqVarZzD9);
                return;
            case 11:
                listSingletonList = zzg(zzi(str4));
                str5 = MimeTypes.AUDIO_VORBIS;
                str2 = null;
                i2 = 8192;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z10 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i19 = (z10 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i19);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD10 = zzjpVar.zzD();
                zzqq zzqqVarZzbi10 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi10;
                zzqqVarZzbi10.zza(zzjqVarZzD10);
                return;
            case 12:
                listSingletonList = new ArrayList<>(3);
                listSingletonList.add(zzi(this.zzb));
                listSingletonList.add(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.zzQ).array());
                listSingletonList.add(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.zzR).array());
                str5 = MimeTypes.AUDIO_OPUS;
                str2 = null;
                i2 = 5760;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z11 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i110 = (z11 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i110);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD11 = zzjpVar.zzD();
                zzqq zzqqVarZzbi11 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi11;
                zzqqVarZzbi11.zza(zzjqVarZzD11);
                return;
            case 13:
                listSingletonList = Collections.singletonList(zzi(str4));
                zzlt zzltVarZza = zzlu.zza(this.zzj);
                this.zzP = zzltVarZza.zza;
                this.zzN = zzltVarZza.zzb;
                str2 = zzltVarZza.zzc;
                str5 = MimeTypes.AUDIO_AAC;
                i2 = -1;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z12 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i111 = (z12 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i111);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD12 = zzjpVar.zzD();
                zzqq zzqqVarZzbi12 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi12;
                zzqqVarZzbi12.zza(zzjqVarZzD12);
                return;
            case 14:
                str5 = MimeTypes.AUDIO_MPEG_L2;
                listSingletonList = null;
                str2 = null;
                i2 = 4096;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z13 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i112 = (z13 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i112);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD13 = zzjpVar.zzD();
                zzqq zzqqVarZzbi13 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi13;
                zzqqVarZzbi13.zza(zzjqVarZzD13);
                return;
            case 15:
                str5 = MimeTypes.AUDIO_MPEG;
                listSingletonList = null;
                str2 = null;
                i2 = 4096;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z14 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i113 = (z14 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i113);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD14 = zzjpVar.zzD();
                zzqq zzqqVarZzbi14 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi14;
                zzqqVarZzbi14.zza(zzjqVarZzD14);
                return;
            case 16:
                str5 = MimeTypes.AUDIO_AC3;
                listSingletonList = null;
                str2 = null;
                i2 = -1;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z15 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i114 = (z15 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i114);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD15 = zzjpVar.zzD();
                zzqq zzqqVarZzbi15 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi15;
                zzqqVarZzbi15.zza(zzjqVarZzD15);
                return;
            case 17:
                str5 = MimeTypes.AUDIO_E_AC3;
                listSingletonList = null;
                str2 = null;
                i2 = -1;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z16 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i115 = (z16 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i115);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD16 = zzjpVar.zzD();
                zzqq zzqqVarZzbi16 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi16;
                zzqqVarZzbi16.zza(zzjqVarZzD16);
                return;
            case 18:
                this.zzS = new zzsa();
                str5 = MimeTypes.AUDIO_TRUEHD;
                listSingletonList = null;
                str2 = null;
                i2 = -1;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z17 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i116 = (z17 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i116);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD17 = zzjpVar.zzD();
                zzqq zzqqVarZzbi17 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi17;
                zzqqVarZzbi17.zza(zzjqVarZzD17);
                return;
            case 19:
            case 20:
                str5 = MimeTypes.AUDIO_DTS;
                listSingletonList = null;
                str2 = null;
                i2 = -1;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z18 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i117 = (z18 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i117);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD18 = zzjpVar.zzD();
                zzqq zzqqVarZzbi18 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi18;
                zzqqVarZzbi18.zza(zzjqVarZzD18);
                return;
            case 21:
                str5 = MimeTypes.AUDIO_DTS_HD;
                listSingletonList = null;
                str2 = null;
                i2 = -1;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z19 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i118 = (z19 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i118);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD19 = zzjpVar.zzD();
                zzqq zzqqVarZzbi19 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi19;
                zzqqVarZzbi19.zza(zzjqVarZzD19);
                return;
            case 22:
                listSingletonList = Collections.singletonList(zzi(str4));
                str5 = MimeTypes.AUDIO_FLAC;
                str2 = null;
                i2 = -1;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z110 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i119 = (z110 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i119);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD110 = zzjpVar.zzD();
                zzqq zzqqVarZzbi110 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi110;
                zzqqVarZzbi110.zza(zzjqVarZzD110);
                return;
            case 23:
                if (zzh(new zzahd(zzi(str4)))) {
                    iZzN = zzaht.zzN(this.zzO);
                    if (iZzN == 0) {
                        int i20 = this.zzO;
                        StringBuilder sb = new StringBuilder(75);
                        sb.append("Unsupported PCM bit depth: ");
                        sb.append(i20);
                        sb.append(". Setting mimeType to audio/x-unknown");
                        Log.w("MatroskaExtractor", sb.toString());
                    } else {
                        listSingletonList = null;
                        str2 = null;
                        i2 = -1;
                    }
                    bArr = this.zzM;
                    if (bArr != null) {
                        str2 = zzahyVarZza.zza;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z111 = this.zzU;
                    if (true != this.zzT) {
                        i3 = 0;
                    } else {
                        i3 = 2;
                    }
                    int i1110 = (z111 ? 1 : 0) | i3;
                    zzjpVar = new zzjp();
                    if (!zzags.zza(str3)) {
                        if (zzags.zzb(str3)) {
                            if (this.zzp == 0) {
                                i6 = this.zzn;
                                if (i6 == -1) {
                                    i6 = this.zzl;
                                }
                                this.zzn = i6;
                                i7 = this.zzo;
                                if (i7 == -1) {
                                    i7 = this.zzm;
                                }
                                this.zzo = i7;
                            }
                            i4 = this.zzn;
                            if (i4 != -1) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.zzw) {
                                if (this.zzC != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                            } else {
                                zzahxVar = null;
                            }
                            if (this.zza != null) {
                                iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                            }
                            if (this.zzq == 0) {
                                i9 = iIntValue;
                            } else {
                                i9 = iIntValue;
                            }
                            zzjpVar.zzo(this.zzl);
                            zzjpVar.zzp(this.zzm);
                            zzjpVar.zzs(f);
                            zzjpVar.zzr(i9);
                            zzjpVar.zzt(this.zzu);
                            zzjpVar.zzu(this.zzv);
                            zzjpVar.zzv(zzahxVar);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        zzjpVar.zzw(this.zzN);
                        zzjpVar.zzx(this.zzP);
                        zzjpVar.zzy(iZzN);
                    }
                    if (this.zza != null) {
                        zzjpVar.zzc(this.zza);
                    }
                    zzjpVar.zzb(i);
                    zzjpVar.zzj(str3);
                    zzjpVar.zzk(i2);
                    zzjpVar.zzd(this.zzY);
                    zzjpVar.zze(i1110);
                    zzjpVar.zzl(listSingletonList);
                    zzjpVar.zzh(str2);
                    zzjpVar.zzm(this.zzk);
                    zzjq zzjqVarZzD111 = zzjpVar.zzD();
                    zzqq zzqqVarZzbi111 = zzpuVar.zzbi(this.zzc, i8);
                    this.zzV = zzqqVarZzbi111;
                    zzqqVarZzbi111.zza(zzjqVarZzD111);
                    return;
                }
                Log.w("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                str5 = MimeTypes.AUDIO_UNKNOWN;
                listSingletonList = null;
                str2 = null;
                i2 = -1;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z112 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1111 = (z112 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i1111);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD112 = zzjpVar.zzD();
                zzqq zzqqVarZzbi112 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi112;
                zzqqVarZzbi112.zza(zzjqVarZzD112);
                return;
            case 24:
                iZzN = zzaht.zzN(this.zzO);
                if (iZzN == 0) {
                    int i21 = this.zzO;
                    StringBuilder sb2 = new StringBuilder(89);
                    sb2.append("Unsupported little endian PCM bit depth: ");
                    sb2.append(i21);
                    sb2.append(". Setting mimeType to audio/x-unknown");
                    Log.w("MatroskaExtractor", sb2.toString());
                    str5 = MimeTypes.AUDIO_UNKNOWN;
                    listSingletonList = null;
                    str2 = null;
                    i2 = -1;
                    iZzN = -1;
                } else {
                    listSingletonList = null;
                    str2 = null;
                    i2 = -1;
                }
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z113 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1112 = (z113 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i1112);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD113 = zzjpVar.zzD();
                zzqq zzqqVarZzbi113 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi113;
                zzqqVarZzbi113.zza(zzjqVarZzD113);
                return;
            case 25:
                int i22 = this.zzO;
                if (i22 == 8) {
                    listSingletonList = null;
                    str2 = null;
                    i2 = -1;
                    iZzN = 3;
                } else if (i22 == 16) {
                    iZzN = 268435456;
                    listSingletonList = null;
                    str2 = null;
                    i2 = -1;
                } else {
                    StringBuilder sb3 = new StringBuilder(86);
                    sb3.append("Unsupported big endian PCM bit depth: ");
                    sb3.append(i22);
                    sb3.append(". Setting mimeType to audio/x-unknown");
                    Log.w("MatroskaExtractor", sb3.toString());
                    str5 = MimeTypes.AUDIO_UNKNOWN;
                    listSingletonList = null;
                    str2 = null;
                    i2 = -1;
                    iZzN = -1;
                }
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z114 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1113 = (z114 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i1113);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD114 = zzjpVar.zzD();
                zzqq zzqqVarZzbi114 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi114;
                zzqqVarZzbi114.zza(zzjqVarZzD114);
                return;
            case 26:
                int i23 = this.zzO;
                if (i23 == 32) {
                    listSingletonList = null;
                    str2 = null;
                    i2 = -1;
                } else {
                    StringBuilder sb4 = new StringBuilder(90);
                    sb4.append("Unsupported floating point PCM bit depth: ");
                    sb4.append(i23);
                    sb4.append(". Setting mimeType to audio/x-unknown");
                    Log.w("MatroskaExtractor", sb4.toString());
                    str5 = MimeTypes.AUDIO_UNKNOWN;
                    listSingletonList = null;
                    str2 = null;
                    i2 = -1;
                    iZzN = -1;
                }
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z115 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1114 = (z115 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i1114);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD115 = zzjpVar.zzD();
                zzqq zzqqVarZzbi115 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi115;
                zzqqVarZzbi115.zza(zzjqVarZzD115);
                return;
            case 27:
                str5 = MimeTypes.APPLICATION_SUBRIP;
                listSingletonList = null;
                str2 = null;
                i2 = -1;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z116 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1115 = (z116 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i1115);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD116 = zzjpVar.zzD();
                zzqq zzqqVarZzbi116 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi116;
                zzqqVarZzbi116.zza(zzjqVarZzD116);
                return;
            case 28:
                listSingletonList = zzfgz.zzk(zzsb.zzc, zzi(this.zzb));
                str5 = MimeTypes.TEXT_SSA;
                str2 = null;
                i2 = -1;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z117 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1116 = (z117 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i1116);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD117 = zzjpVar.zzD();
                zzqq zzqqVarZzbi117 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi117;
                zzqqVarZzbi117.zza(zzjqVarZzD117);
                return;
            case 29:
                listSingletonList = zzfgz.zzj(zzi(str4));
                str5 = MimeTypes.APPLICATION_VOBSUB;
                str2 = null;
                i2 = -1;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z118 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1117 = (z118 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i1117);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD118 = zzjpVar.zzD();
                zzqq zzqqVarZzbi118 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi118;
                zzqqVarZzbi118.zza(zzjqVarZzD118);
                return;
            case 30:
                str5 = MimeTypes.APPLICATION_PGS;
                listSingletonList = null;
                str2 = null;
                i2 = -1;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z119 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1118 = (z119 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i1118);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD119 = zzjpVar.zzD();
                zzqq zzqqVarZzbi119 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi119;
                zzqqVarZzbi119.zza(zzjqVarZzD119);
                return;
            case 31:
                byte[] bArr4 = new byte[4];
                System.arraycopy(zzi(str4), 0, bArr4, 0, 4);
                listSingletonList = zzfgz.zzj(bArr4);
                str5 = MimeTypes.APPLICATION_DVBSUBS;
                str2 = null;
                i2 = -1;
                iZzN = -1;
                bArr = this.zzM;
                if (bArr != null) {
                    str2 = zzahyVarZza.zza;
                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                }
                str3 = str5;
                boolean z1110 = this.zzU;
                if (true != this.zzT) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                int i1119 = (z1110 ? 1 : 0) | i3;
                zzjpVar = new zzjp();
                if (!zzags.zza(str3)) {
                    if (zzags.zzb(str3)) {
                        if (this.zzp == 0) {
                            i6 = this.zzn;
                            if (i6 == -1) {
                                i6 = this.zzl;
                            }
                            this.zzn = i6;
                            i7 = this.zzo;
                            if (i7 == -1) {
                                i7 = this.zzm;
                            }
                            this.zzo = i7;
                        }
                        i4 = this.zzn;
                        if (i4 != -1) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzw) {
                            if (this.zzC != -1.0f) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            zzahxVar = new zzahx(this.zzx, this.zzz, this.zzy, bArr2);
                        } else {
                            zzahxVar = null;
                        }
                        if (this.zza != null) {
                            iIntValue = ((Integer) zzsb.zzf.get(this.zza)).intValue();
                        }
                        if (this.zzq == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        zzjpVar.zzo(this.zzl);
                        zzjpVar.zzp(this.zzm);
                        zzjpVar.zzs(f);
                        zzjpVar.zzr(i9);
                        zzjpVar.zzt(this.zzu);
                        zzjpVar.zzu(this.zzv);
                        zzjpVar.zzv(zzahxVar);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        }
                        i8 = 3;
                    }
                    break;
                } else {
                    zzjpVar.zzw(this.zzN);
                    zzjpVar.zzx(this.zzP);
                    zzjpVar.zzy(iZzN);
                }
                if (this.zza != null) {
                    zzjpVar.zzc(this.zza);
                }
                zzjpVar.zzb(i);
                zzjpVar.zzj(str3);
                zzjpVar.zzk(i2);
                zzjpVar.zzd(this.zzY);
                zzjpVar.zze(i1119);
                zzjpVar.zzl(listSingletonList);
                zzjpVar.zzh(str2);
                zzjpVar.zzm(this.zzk);
                zzjq zzjqVarZzD1110 = zzjpVar.zzD();
                zzqq zzqqVarZzbi1110 = zzpuVar.zzbi(this.zzc, i8);
                this.zzV = zzqqVarZzbi1110;
                zzqqVarZzbi1110.zza(zzjqVarZzD1110);
                return;
            default:
                throw new zzkr("Unrecognized codec identifier.");
        }
    }
}
