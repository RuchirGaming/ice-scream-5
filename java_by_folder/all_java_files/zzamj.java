package com.google.android.gms.internal.ads;

import android.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.base.Ascii;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzamj {
    public boolean zzL;
    public zzamd zzN;
    public int zzO;
    public String zza;
    public int zzb;
    public int zzc;
    public int zzd;
    public boolean zze;
    public byte[] zzf;
    public zzamc zzg;
    public byte[] zzh;
    public zzalq zzi;
    public int zzj = -1;
    public int zzk = -1;
    public int zzl = -1;
    public int zzm = -1;
    public int zzn = 0;
    public byte[] zzo = null;
    public int zzp = -1;
    public boolean zzq = false;
    public int zzr = -1;
    public int zzs = -1;
    public int zzt = -1;
    public int zzu = 1000;
    public int zzv = 200;
    public float zzw = -1.0f;
    public float zzx = -1.0f;
    public float zzy = -1.0f;
    public float zzz = -1.0f;
    public float zzA = -1.0f;
    public float zzB = -1.0f;
    public float zzC = -1.0f;
    public float zzD = -1.0f;
    public float zzE = -1.0f;
    public float zzF = -1.0f;
    public int zzG = 1;
    public int zzH = -1;
    public int zzI = 8000;
    public long zzJ = 0;
    public long zzK = 0;
    public boolean zzM = true;
    private String zzP = "eng";

    private zzamj() {
    }

    /* synthetic */ zzamj(zzamh zzamhVar) {
    }

    private static List<byte[]> zzc(zzarc zzarcVar) throws zzajw {
        try {
            zzarcVar.zzj(16);
            if (zzarcVar.zzq() != 826496599) {
                return null;
            }
            int iZzg = zzarcVar.zzg() + 20;
            byte[] bArr = zzarcVar.zza;
            while (true) {
                int length = bArr.length;
                if (iZzg >= length - 4) {
                    throw new zzajw("Failed to find FourCC VC1 initialization data");
                }
                if (bArr[iZzg] == 0 && bArr[iZzg + 1] == 0 && bArr[iZzg + 2] == 1 && bArr[iZzg + 3] == 15) {
                    return Collections.singletonList(Arrays.copyOfRange(bArr, iZzg, length));
                }
                iZzg++;
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new zzajw("Error parsing FourCC VC1 codec private");
        }
    }

    private static List<byte[]> zzd(byte[] bArr) throws zzajw {
        int i;
        int i2;
        try {
            if (bArr[0] != 2) {
                throw new zzajw("Error parsing vorbis codec private");
            }
            int i3 = 1;
            int i4 = 0;
            while (true) {
                i = bArr[i3];
                if (i != -1) {
                    break;
                }
                i4 += 255;
                i3++;
            }
            int i5 = i3 + 1;
            int i6 = i4 + i;
            int i7 = 0;
            while (true) {
                i2 = bArr[i5];
                if (i2 != -1) {
                    break;
                }
                i7 += 255;
                i5++;
            }
            int i8 = i5 + 1;
            int i9 = i7 + i2;
            if (bArr[i8] != 1) {
                throw new zzajw("Error parsing vorbis codec private");
            }
            byte[] bArr2 = new byte[i6];
            System.arraycopy(bArr, i8, bArr2, 0, i6);
            int i10 = i8 + i6;
            if (bArr[i10] != 3) {
                throw new zzajw("Error parsing vorbis codec private");
            }
            int i11 = i10 + i9;
            if (bArr[i11] != 5) {
                throw new zzajw("Error parsing vorbis codec private");
            }
            int length = bArr.length - i11;
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr, i11, bArr3, 0, length);
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(bArr2);
            arrayList.add(bArr3);
            return arrayList;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new zzajw("Error parsing vorbis codec private");
        }
    }

    private static boolean zze(zzarc zzarcVar) throws zzajw {
        try {
            int iZzn = zzarcVar.zzn();
            if (iZzn == 1) {
                return true;
            }
            if (iZzn == 65534) {
                zzarcVar.zzi(24);
                if (zzarcVar.zzs() == zzamk.zzd.getMostSignificantBits() && zzarcVar.zzs() == zzamk.zzd.getLeastSignificantBits()) {
                    return true;
                }
            }
            return false;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new zzajw("Error parsing MS/ACM codec private");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x01c3 A[PHI: r1
      0x01c3: PHI (r1v85 int) = (r1v82 int), (r1v88 int) binds: [B:105:0x01dc, B:99:0x01a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:142:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:143:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:146:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:147:0x0328  */
    /* JADX WARN: Code duplicated, block: B:149:0x032e  */
    /* JADX WARN: Code duplicated, block: B:151:0x0332  */
    /* JADX WARN: Code duplicated, block: B:153:0x0337  */
    /* JADX WARN: Code duplicated, block: B:156:0x033f  */
    /* JADX WARN: Code duplicated, block: B:158:0x0344  */
    /* JADX WARN: Code duplicated, block: B:161:0x034b  */
    /* JADX WARN: Code duplicated, block: B:164:0x035d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0363  */
    /* JADX WARN: Code duplicated, block: B:169:0x0369  */
    /* JADX WARN: Code duplicated, block: B:189:0x041e  */
    /* JADX WARN: Code duplicated, block: B:191:0x042e  */
    /* JADX WARN: Code duplicated, block: B:193:0x0459  */
    /* JADX WARN: Code duplicated, block: B:195:0x045f  */
    /* JADX WARN: Code duplicated, block: B:197:0x0484  */
    /* JADX WARN: Code duplicated, block: B:199:0x048a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0153  */
    public final void zza(zzalv zzalvVar, int i) throws zzajw {
        byte b;
        List<byte[]> listSingletonList;
        List<byte[]> list;
        int i2;
        int i3;
        int iZzo;
        int i4;
        int i5;
        zzajt zzajtVarZze;
        int i6;
        int i7;
        float f;
        zzarm zzarmVar;
        byte[] bArr;
        int i8;
        int i9;
        int i10;
        int i11 = 2;
        switch (this.zza) {
            case "V_MPEG4/ISO/AP":
                b = 5;
                break;
            case "V_MPEG4/ISO/SP":
                b = 3;
                break;
            case "A_MS/ACM":
                b = Ascii.SYN;
                break;
            case "A_TRUEHD":
                b = 17;
                break;
            case "A_VORBIS":
                b = 10;
                break;
            case "A_MPEG/L2":
                b = Ascii.CR;
                break;
            case "A_MPEG/L3":
                b = Ascii.SO;
                break;
            case "V_MS/VFW/FOURCC":
                b = 8;
                break;
            case "S_DVBSUB":
                b = Ascii.ESC;
                break;
            case "V_MPEG4/ISO/ASP":
                b = 4;
                break;
            case "V_MPEG4/ISO/AVC":
                b = 6;
                break;
            case "S_VOBSUB":
                b = Ascii.EM;
                break;
            case "A_DTS/LOSSLESS":
                b = Ascii.DC4;
                break;
            case "A_AAC":
                b = Ascii.FF;
                break;
            case "A_AC3":
                b = Ascii.SI;
                break;
            case "A_DTS":
                b = Ascii.DC2;
                break;
            case "V_VP8":
                b = 0;
                break;
            case "V_VP9":
                b = 1;
                break;
            case "S_HDMV/PGS":
                b = Ascii.SUB;
                break;
            case "V_THEORA":
                b = 9;
                break;
            case "A_DTS/EXPRESS":
                b = 19;
                break;
            case "A_PCM/INT/LIT":
                b = Ascii.ETB;
                break;
            case "V_MPEGH/ISO/HEVC":
                b = 7;
                break;
            case "S_TEXT/UTF8":
                b = Ascii.CAN;
                break;
            case "V_MPEG2":
                b = 2;
                break;
            case "A_EAC3":
                b = Ascii.DLE;
                break;
            case "A_FLAC":
                b = Ascii.NAK;
                break;
            case "A_OPUS":
                b = Ascii.VT;
                break;
            default:
                b = -1;
                break;
        }
        String str = MimeTypes.AUDIO_RAW;
        switch (b) {
            case 0:
                str = MimeTypes.VIDEO_VP8;
                listSingletonList = null;
                i2 = -1;
                i3 = -1;
                boolean z = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                } else if (zzaqz.zzb(str)) {
                    if (this.zzn == 0) {
                        i9 = this.zzl;
                        i6 = -1;
                        if (i9 == -1) {
                            i9 = this.zzj;
                        }
                        this.zzl = i9;
                        i10 = this.zzm;
                        if (i10 == -1) {
                            i10 = this.zzk;
                        }
                        this.zzm = i10;
                    } else {
                        i6 = -1;
                    }
                    i7 = this.zzl;
                    if (i7 != i6 || (i8 = this.zzm) == i6) {
                        f = -1.0f;
                    } else {
                        f = (this.zzk * i7) / (this.zzj * i8);
                    }
                    if (this.zzq) {
                        if (this.zzw != -1.0f || this.zzx == -1.0f || this.zzy == -1.0f || this.zzz == -1.0f || this.zzA == -1.0f || this.zzB == -1.0f || this.zzC == -1.0f || this.zzD == -1.0f || this.zzE == -1.0f || this.zzF == -1.0f) {
                            bArr = null;
                        } else {
                            bArr = new byte[25];
                            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                            byteBufferWrap.put((byte) 0);
                            byteBufferWrap.putShort((short) ((this.zzw * 50000.0f) + 0.5f));
                            byteBufferWrap.putShort((short) ((this.zzx * 50000.0f) + 0.5f));
                            byteBufferWrap.putShort((short) ((this.zzy * 50000.0f) + 0.5f));
                            byteBufferWrap.putShort((short) ((this.zzz * 50000.0f) + 0.5f));
                            byteBufferWrap.putShort((short) ((this.zzA * 50000.0f) + 0.5f));
                            byteBufferWrap.putShort((short) ((this.zzB * 50000.0f) + 0.5f));
                            byteBufferWrap.putShort((short) ((this.zzC * 50000.0f) + 0.5f));
                            byteBufferWrap.putShort((short) ((this.zzD * 50000.0f) + 0.5f));
                            byteBufferWrap.putShort((short) (this.zzE + 0.5f));
                            byteBufferWrap.putShort((short) (this.zzF + 0.5f));
                            byteBufferWrap.putShort((short) this.zzu);
                            byteBufferWrap.putShort((short) this.zzv);
                        }
                        zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                    } else {
                        zzarmVar = null;
                    }
                    zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                } else {
                    if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                        zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                    } else {
                        if (MimeTypes.APPLICATION_VOBSUB.equals(str) && !MimeTypes.APPLICATION_PGS.equals(str) && !MimeTypes.APPLICATION_DVBSUBS.equals(str)) {
                            throw new zzajw("Unexpected MIME type.");
                        }
                        zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                    }
                    i11 = 3;
                }
                zzamd zzamdVarZzbl = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl;
                zzamdVarZzbl.zza(zzajtVarZze);
                return;
            case 1:
                str = MimeTypes.VIDEO_VP9;
                listSingletonList = null;
                i2 = -1;
                i3 = -1;
                boolean z2 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z2 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl2 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl2;
                zzamdVarZzbl2.zza(zzajtVarZze);
                return;
            case 2:
                str = MimeTypes.VIDEO_MPEG2;
                listSingletonList = null;
                i2 = -1;
                i3 = -1;
                boolean z3 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z3 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl3 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl3;
                zzamdVarZzbl3.zza(zzajtVarZze);
                return;
            case 3:
            case 4:
            case 5:
                byte[] bArr2 = this.zzh;
                listSingletonList = bArr2 == null ? null : Collections.singletonList(bArr2);
                str = MimeTypes.VIDEO_MP4V;
                i2 = -1;
                i3 = -1;
                boolean z4 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z4 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl4 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl4;
                zzamdVarZzbl4.zza(zzajtVarZze);
                return;
            case 6:
                zzark zzarkVarZza = zzark.zza(new zzarc(this.zzh));
                list = zzarkVarZza.zza;
                this.zzO = zzarkVarZza.zzb;
                str = MimeTypes.VIDEO_H264;
                listSingletonList = list;
                i2 = -1;
                i3 = -1;
                boolean z5 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z5 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl5 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl5;
                zzamdVarZzbl5.zza(zzajtVarZze);
                return;
            case 7:
                zzarq zzarqVarZza = zzarq.zza(new zzarc(this.zzh));
                list = zzarqVarZza.zza;
                this.zzO = zzarqVarZza.zzb;
                str = MimeTypes.VIDEO_H265;
                listSingletonList = list;
                i2 = -1;
                i3 = -1;
                boolean z6 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z6 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl6 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl6;
                zzamdVarZzbl6.zza(zzajtVarZze);
                return;
            case 8:
                listSingletonList = zzc(new zzarc(this.zzh));
                if (listSingletonList != null) {
                    str = MimeTypes.VIDEO_VC1;
                } else {
                    Log.w("MatroskaExtractor", "Unsupported FourCC. Setting mimeType to video/x-unknown");
                    str = MimeTypes.VIDEO_UNKNOWN;
                }
                i2 = -1;
                i3 = -1;
                boolean z7 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z7 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl7 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl7;
                zzamdVarZzbl7.zza(zzajtVarZze);
                return;
            case 9:
                str = MimeTypes.VIDEO_UNKNOWN;
                listSingletonList = null;
                i2 = -1;
                i3 = -1;
                boolean z8 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z8 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl8 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl8;
                zzamdVarZzbl8.zza(zzajtVarZze);
                return;
            case 10:
                listSingletonList = zzd(this.zzh);
                str = MimeTypes.AUDIO_VORBIS;
                i2 = -1;
                i3 = 8192;
                boolean z9 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z9 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl9 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl9;
                zzamdVarZzbl9.zza(zzajtVarZze);
                return;
            case 11:
                listSingletonList = new ArrayList<>(3);
                listSingletonList.add(this.zzh);
                listSingletonList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(this.zzJ).array());
                listSingletonList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(this.zzK).array());
                str = MimeTypes.AUDIO_OPUS;
                i2 = -1;
                i3 = 5760;
                boolean z10 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z10 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl10 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl10;
                zzamdVarZzbl10.zza(zzajtVarZze);
                return;
            case 12:
                listSingletonList = Collections.singletonList(this.zzh);
                str = MimeTypes.AUDIO_AAC;
                i2 = -1;
                i3 = -1;
                boolean z11 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z11 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl11 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl11;
                zzamdVarZzbl11.zza(zzajtVarZze);
                return;
            case 13:
                str = MimeTypes.AUDIO_MPEG_L2;
                listSingletonList = null;
                i2 = -1;
                i3 = 4096;
                boolean z12 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z12 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl12 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl12;
                zzamdVarZzbl12.zza(zzajtVarZze);
                return;
            case 14:
                str = MimeTypes.AUDIO_MPEG;
                listSingletonList = null;
                i2 = -1;
                i3 = 4096;
                boolean z13 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z13 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl13 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl13;
                zzamdVarZzbl13.zza(zzajtVarZze);
                return;
            case 15:
                str = MimeTypes.AUDIO_AC3;
                listSingletonList = null;
                i2 = -1;
                i3 = -1;
                boolean z14 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z14 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl14 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl14;
                zzamdVarZzbl14.zza(zzajtVarZze);
                return;
            case 16:
                str = MimeTypes.AUDIO_E_AC3;
                listSingletonList = null;
                i2 = -1;
                i3 = -1;
                boolean z15 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z15 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl15 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl15;
                zzamdVarZzbl15.zza(zzajtVarZze);
                return;
            case 17:
                str = MimeTypes.AUDIO_TRUEHD;
                listSingletonList = null;
                i2 = -1;
                i3 = -1;
                boolean z16 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z16 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl16 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl16;
                zzamdVarZzbl16.zza(zzajtVarZze);
                return;
            case 18:
            case 19:
                str = MimeTypes.AUDIO_DTS;
                listSingletonList = null;
                i2 = -1;
                i3 = -1;
                boolean z17 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z17 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl17 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl17;
                zzamdVarZzbl17.zza(zzajtVarZze);
                return;
            case 20:
                str = MimeTypes.AUDIO_DTS_HD;
                listSingletonList = null;
                i2 = -1;
                i3 = -1;
                boolean z18 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z18 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl18 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl18;
                zzamdVarZzbl18.zza(zzajtVarZze);
                return;
            case 21:
                listSingletonList = Collections.singletonList(this.zzh);
                str = "audio/x-flac";
                i2 = -1;
                i3 = -1;
                boolean z19 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z19 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl19 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl19;
                zzamdVarZzbl19.zza(zzajtVarZze);
                return;
            case 22:
                if (zze(new zzarc(this.zzh))) {
                    iZzo = zzarj.zzo(this.zzH);
                    if (iZzo == 0) {
                        int i12 = this.zzH;
                        StringBuilder sb = new StringBuilder(75);
                        sb.append("Unsupported PCM bit depth: ");
                        sb.append(i12);
                        sb.append(". Setting mimeType to audio/x-unknown");
                        Log.w("MatroskaExtractor", sb.toString());
                    } else {
                        i2 = iZzo;
                        listSingletonList = null;
                    }
                    i3 = -1;
                    boolean z110 = this.zzM;
                    if (true != this.zzL) {
                        i4 = 0;
                    } else {
                        i4 = 2;
                    }
                    i5 = (z110 ? 1 : 0) | i4;
                    if (!zzaqz.zza(str)) {
                        if (zzaqz.zzb(str)) {
                            if (this.zzn == 0) {
                                i9 = this.zzl;
                                i6 = -1;
                                if (i9 == -1) {
                                    i9 = this.zzj;
                                }
                                this.zzl = i9;
                                i10 = this.zzm;
                                if (i10 == -1) {
                                    i10 = this.zzk;
                                }
                                this.zzm = i10;
                            } else {
                                i6 = -1;
                            }
                            i7 = this.zzl;
                            if (i7 != i6) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.zzq) {
                                if (this.zzw != -1.0f) {
                                    bArr = null;
                                } else {
                                    bArr = null;
                                }
                                zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                            } else {
                                zzarmVar = null;
                            }
                            zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                                zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                                }
                                zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                            }
                            i11 = 3;
                        }
                        break;
                    } else {
                        zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                        i11 = 1;
                    }
                    zzamd zzamdVarZzbl110 = zzalvVar.zzbl(this.zzb, i11);
                    this.zzN = zzamdVarZzbl110;
                    zzamdVarZzbl110.zza(zzajtVarZze);
                    return;
                }
                Log.w("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                str = MimeTypes.AUDIO_UNKNOWN;
                listSingletonList = null;
                i2 = -1;
                i3 = -1;
                boolean z111 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z111 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl111 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl111;
                zzamdVarZzbl111.zza(zzajtVarZze);
                return;
            case 23:
                iZzo = zzarj.zzo(this.zzH);
                if (iZzo == 0) {
                    int i13 = this.zzH;
                    StringBuilder sb2 = new StringBuilder(75);
                    sb2.append("Unsupported PCM bit depth: ");
                    sb2.append(i13);
                    sb2.append(". Setting mimeType to audio/x-unknown");
                    Log.w("MatroskaExtractor", sb2.toString());
                    str = MimeTypes.AUDIO_UNKNOWN;
                    listSingletonList = null;
                    i2 = -1;
                } else {
                    i2 = iZzo;
                    listSingletonList = null;
                }
                i3 = -1;
                boolean z112 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z112 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl112 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl112;
                zzamdVarZzbl112.zza(zzajtVarZze);
                return;
            case 24:
                str = MimeTypes.APPLICATION_SUBRIP;
                listSingletonList = null;
                i2 = -1;
                i3 = -1;
                boolean z113 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z113 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl113 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl113;
                zzamdVarZzbl113.zza(zzajtVarZze);
                return;
            case 25:
                listSingletonList = Collections.singletonList(this.zzh);
                str = MimeTypes.APPLICATION_VOBSUB;
                i2 = -1;
                i3 = -1;
                boolean z114 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z114 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl114 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl114;
                zzamdVarZzbl114.zza(zzajtVarZze);
                return;
            case 26:
                str = MimeTypes.APPLICATION_PGS;
                listSingletonList = null;
                i2 = -1;
                i3 = -1;
                boolean z115 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z115 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl115 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl115;
                zzamdVarZzbl115.zza(zzajtVarZze);
                return;
            case 27:
                byte[] bArr3 = this.zzh;
                listSingletonList = Collections.singletonList(new byte[]{bArr3[0], bArr3[1], bArr3[2], bArr3[3]});
                str = MimeTypes.APPLICATION_DVBSUBS;
                i2 = -1;
                i3 = -1;
                boolean z116 = this.zzM;
                if (true != this.zzL) {
                    i4 = 0;
                } else {
                    i4 = 2;
                }
                i5 = (z116 ? 1 : 0) | i4;
                if (!zzaqz.zza(str)) {
                    if (zzaqz.zzb(str)) {
                        if (this.zzn == 0) {
                            i9 = this.zzl;
                            i6 = -1;
                            if (i9 == -1) {
                                i9 = this.zzj;
                            }
                            this.zzl = i9;
                            i10 = this.zzm;
                            if (i10 == -1) {
                                i10 = this.zzk;
                            }
                            this.zzm = i10;
                        } else {
                            i6 = -1;
                        }
                        i7 = this.zzl;
                        if (i7 != i6) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.zzq) {
                            if (this.zzw != -1.0f) {
                                bArr = null;
                            } else {
                                bArr = null;
                            }
                            zzarmVar = new zzarm(this.zzr, this.zzt, this.zzs, bArr);
                        } else {
                            zzarmVar = null;
                        }
                        zzajtVarZze = zzajt.zza(Integer.toString(i), str, null, -1, i3, this.zzj, this.zzk, -1.0f, listSingletonList, -1, f, this.zzo, this.zzp, zzarmVar, this.zzi);
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            zzajtVarZze = zzajt.zzd(Integer.toString(i), str, null, -1, i5, this.zzP, -1, this.zzi, Long.MAX_VALUE, Collections.emptyList());
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            zzajtVarZze = zzajt.zze(Integer.toString(i), str, null, -1, listSingletonList, this.zzP, this.zzi);
                        }
                        i11 = 3;
                    }
                    break;
                } else {
                    zzajtVarZze = zzajt.zzc(Integer.toString(i), str, null, -1, i3, this.zzG, this.zzI, i2, -1, -1, listSingletonList, this.zzi, i5, this.zzP, null);
                    i11 = 1;
                }
                zzamd zzamdVarZzbl116 = zzalvVar.zzbl(this.zzb, i11);
                this.zzN = zzamdVarZzbl116;
                zzamdVarZzbl116.zza(zzajtVarZze);
                return;
            default:
                throw new zzajw("Unrecognized codec identifier.");
        }
    }
}
