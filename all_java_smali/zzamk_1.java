package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzamk implements zzalu {
    public static final zzalw zza = new zzamh();
    private static final byte[] zzb = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] zzc = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
    private static final UUID zzd = new UUID(72057594037932032L, -9223371306706625679L);
    private boolean zzA;
    private long zzB;
    private long zzC;
    private long zzD;
    private zzaqx zzE;
    private zzaqx zzF;
    private boolean zzG;
    private int zzH;
    private long zzI;
    private long zzJ;
    private int zzK;
    private int zzL;
    private int[] zzM;
    private int zzN;
    private int zzO;
    private int zzP;
    private int zzQ;
    private boolean zzR;
    private boolean zzS;
    private boolean zzT;
    private boolean zzU;
    private byte zzV;
    private int zzW;
    private int zzX;
    private int zzY;
    private boolean zzZ;
    private boolean zzaa;
    private zzalv zzab;
    private final zzamg zzac;
    private final zzamm zze;
    private final SparseArray<zzamj> zzf;
    private final boolean zzg;
    private final zzarc zzh;
    private final zzarc zzi;
    private final zzarc zzj;
    private final zzarc zzk;
    private final zzarc zzl;
    private final zzarc zzm;
    private final zzarc zzn;
    private final zzarc zzo;
    private final zzarc zzp;
    private ByteBuffer zzq;
    private long zzr;
    private long zzs;
    private long zzt;
    private long zzu;
    private long zzv;
    private zzamj zzw;
    private boolean zzx;
    private int zzy;
    private long zzz;

    public zzamk() {
        this(0);
    }

    static final int zzl(int i) {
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
            case 241:
            case 251:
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
            case 22186:
            case 22203:
            case 25188:
            case 2352003:
            case 2807729:
                return 2;
            case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
            case 17026:
            case 2274716:
                return 3;
            case 160:
            case 174:
            case 183:
            case 187:
            case 224:
            case 225:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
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
                return 5;
            default:
                return 0;
        }
    }

    static final boolean zzm(int i) {
        return i == 357149030 || i == 524531317 || i == 475249515 || i == 374648427;
    }

    private final void zzn(zzamj zzamjVar, long j) {
        byte[] bArrZzd;
        if ("S_TEXT/UTF8".equals(zzamjVar.zza)) {
            byte[] bArr = this.zzn.zza;
            long j2 = this.zzJ;
            if (j2 == C.TIME_UNSET) {
                bArrZzd = zzc;
            } else {
                int i = (int) (j2 / 3600000000L);
                long j3 = j2 - (((long) i) * 3600000000L);
                int i2 = (int) (j3 / 60000000);
                long j4 = j3 - ((long) (60000000 * i2));
                int i3 = (int) (j4 / 1000000);
                bArrZzd = zzarj.zzd(String.format(Locale.US, "%02d:%02d:%02d,%03d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - ((long) (i3 * 1000000))) / 1000))));
            }
            System.arraycopy(bArrZzd, 0, bArr, 19, 12);
            zzamd zzamdVar = zzamjVar.zzN;
            zzarc zzarcVar = this.zzn;
            zzamdVar.zzb(zzarcVar, zzarcVar.zze());
            this.zzY += this.zzn.zze();
        }
        zzamjVar.zzN.zzc(j, this.zzP, this.zzY, 0, zzamjVar.zzg);
        this.zzZ = true;
        zzo();
    }

    private final void zzo() {
        this.zzQ = 0;
        this.zzY = 0;
        this.zzX = 0;
        this.zzR = false;
        this.zzS = false;
        this.zzU = false;
        this.zzW = 0;
        this.zzV = (byte) 0;
        this.zzT = false;
        this.zzm.zzc();
    }

    private static int[] zzq(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        int length = iArr.length;
        return length >= i ? iArr : new int[Math.max(length + length, i)];
    }

    private final void zzr(zzalt zzaltVar, int i) throws InterruptedException, IOException {
        if (this.zzj.zze() >= i) {
            return;
        }
        if (this.zzj.zzh() < i) {
            zzarc zzarcVar = this.zzj;
            byte[] bArr = zzarcVar.zza;
            int length = bArr.length;
            zzarcVar.zzb(Arrays.copyOf(bArr, Math.max(length + length, i)), this.zzj.zze());
        }
        zzarc zzarcVar2 = this.zzj;
        zzaltVar.zzb(zzarcVar2.zza, zzarcVar2.zze(), i - this.zzj.zze(), false);
        this.zzj.zzf(i);
    }

    private final void zzs(zzalt zzaltVar, zzamj zzamjVar, int i) throws InterruptedException, IOException {
        int i2;
        if ("S_TEXT/UTF8".equals(zzamjVar.zza)) {
            int length = zzb.length;
            int i3 = i + 32;
            if (this.zzn.zzh() < i3) {
                this.zzn.zza = Arrays.copyOf(zzb, i3 + i);
            }
            byte[] bArr = this.zzn.zza;
            int length2 = zzb.length;
            zzaltVar.zzb(bArr, 32, i, false);
            this.zzn.zzi(0);
            this.zzn.zzf(i3);
            return;
        }
        zzamd zzamdVar = zzamjVar.zzN;
        if (!this.zzR) {
            if (zzamjVar.zze) {
                this.zzP &= -1073741825;
                if (!this.zzS) {
                    zzaltVar.zzb(this.zzj.zza, 0, 1, false);
                    this.zzQ++;
                    byte b = this.zzj.zza[0];
                    if ((b & 128) == 128) {
                        throw new zzajw("Extension bit is set in signal byte");
                    }
                    this.zzV = b;
                    this.zzS = true;
                }
                byte b2 = this.zzV;
                if ((b2 & 1) == 1) {
                    int i4 = b2 & 2;
                    this.zzP |= 1073741824;
                    if (!this.zzT) {
                        zzaltVar.zzb(this.zzo.zza, 0, 8, false);
                        this.zzQ += 8;
                        this.zzT = true;
                        zzarc zzarcVar = this.zzj;
                        zzarcVar.zza[0] = (byte) ((i4 != 2 ? 0 : 128) | 8);
                        zzarcVar.zzi(0);
                        zzamdVar.zzb(this.zzj, 1);
                        this.zzY++;
                        this.zzo.zzi(0);
                        zzamdVar.zzb(this.zzo, 8);
                        this.zzY += 8;
                    }
                    if (i4 == 2) {
                        if (!this.zzU) {
                            zzaltVar.zzb(this.zzj.zza, 0, 1, false);
                            this.zzQ++;
                            this.zzj.zzi(0);
                            this.zzW = this.zzj.zzl();
                            this.zzU = true;
                        }
                        int i5 = this.zzW * 4;
                        this.zzj.zza(i5);
                        zzaltVar.zzb(this.zzj.zza, 0, i5, false);
                        this.zzQ += i5;
                        int i6 = (this.zzW >> 1) + 1;
                        int i7 = (i6 * 6) + 2;
                        ByteBuffer byteBuffer = this.zzq;
                        if (byteBuffer == null || byteBuffer.capacity() < i7) {
                            this.zzq = ByteBuffer.allocate(i7);
                        }
                        this.zzq.position(0);
                        this.zzq.putShort((short) i6);
                        int i8 = 0;
                        int i9 = 0;
                        while (true) {
                            i2 = this.zzW;
                            if (i8 >= i2) {
                                break;
                            }
                            int iZzu = this.zzj.zzu();
                            if (i8 % 2 == 0) {
                                this.zzq.putShort((short) (iZzu - i9));
                            } else {
                                this.zzq.putInt(iZzu - i9);
                            }
                            i8++;
                            i9 = iZzu;
                        }
                        int i10 = (i - this.zzQ) - i9;
                        if ((i2 & 1) == 1) {
                            this.zzq.putInt(i10);
                        } else {
                            this.zzq.putShort((short) i10);
                            this.zzq.putInt(0);
                        }
                        this.zzp.zzb(this.zzq.array(), i7);
                        zzamdVar.zzb(this.zzp, i7);
                        this.zzY += i7;
                    }
                }
            } else {
                byte[] bArr2 = zzamjVar.zzf;
                if (bArr2 != null) {
                    this.zzm.zzb(bArr2, bArr2.length);
                }
            }
            this.zzR = true;
        }
        int iZze = i + this.zzm.zze();
        if (!"V_MPEG4/ISO/AVC".equals(zzamjVar.zza) && !"V_MPEGH/ISO/HEVC".equals(zzamjVar.zza)) {
            while (true) {
                int i11 = this.zzQ;
                if (i11 >= iZze) {
                    break;
                } else {
                    zzt(zzaltVar, zzamdVar, iZze - i11);
                }
            }
        } else {
            byte[] bArr3 = this.zzi.zza;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i12 = zzamjVar.zzO;
            int i13 = 4 - i12;
            while (this.zzQ < iZze) {
                int i14 = this.zzX;
                if (i14 == 0) {
                    int iMin = Math.min(i12, this.zzm.zzd());
                    zzaltVar.zzb(bArr3, i13 + iMin, i12 - iMin, false);
                    if (iMin > 0) {
                        this.zzm.zzk(bArr3, i13, iMin);
                    }
                    this.zzQ += i12;
                    this.zzi.zzi(0);
                    this.zzX = this.zzi.zzu();
                    this.zzh.zzi(0);
                    zzamdVar.zzb(this.zzh, 4);
                    this.zzY += 4;
                } else {
                    this.zzX = i14 - zzt(zzaltVar, zzamdVar, i14);
                }
            }
        }
        if ("A_VORBIS".equals(zzamjVar.zza)) {
            this.zzk.zzi(0);
            zzamdVar.zzb(this.zzk, 4);
            this.zzY += 4;
        }
    }

    private final int zzt(zzalt zzaltVar, zzamd zzamdVar, int i) throws InterruptedException, IOException {
        int iZzd;
        int iZzd2 = this.zzm.zzd();
        if (iZzd2 > 0) {
            iZzd = Math.min(i, iZzd2);
            zzamdVar.zzb(this.zzm, iZzd);
        } else {
            iZzd = zzamdVar.zzd(zzaltVar, i, false);
        }
        this.zzQ += iZzd;
        this.zzY += iZzd;
        return iZzd;
    }

    final void zza(int i, long j, long j2) throws zzajw {
        if (i == 160) {
            this.zzaa = false;
            return;
        }
        if (i == 174) {
            this.zzw = new zzamj(null);
            return;
        }
        if (i == 187) {
            this.zzG = false;
            return;
        }
        if (i == 19899) {
            this.zzy = -1;
            this.zzz = -1L;
            return;
        }
        if (i == 20533) {
            this.zzw.zze = true;
            return;
        }
        if (i == 21968) {
            this.zzw.zzq = true;
            return;
        }
        if (i == 408125543) {
            long j3 = this.zzs;
            if (j3 != -1 && j3 != j) {
                throw new zzajw("Multiple Segment elements not supported");
            }
            this.zzs = j;
            this.zzr = j2;
            return;
        }
        if (i == 475249515) {
            this.zzE = new zzaqx(32);
            this.zzF = new zzaqx(32);
        } else if (i == 524531317 && !this.zzx) {
            if (this.zzg && this.zzB != -1) {
                this.zzA = true;
            } else {
                this.zzab.zzc(new zzama(this.zzv));
                this.zzx = true;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzalu
    public final void zzd(zzalv zzalvVar) {
        this.zzab = zzalvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzalu
    public final void zze(long j, long j2) {
        this.zzD = C.TIME_UNSET;
        this.zzH = 0;
        this.zzac.zza();
        this.zze.zza();
        zzo();
    }

    @Override // com.google.android.gms.internal.ads.zzalu
    public final boolean zzf(zzalt zzaltVar) throws InterruptedException, IOException {
        return new zzaml().zza(zzaltVar);
    }

    @Override // com.google.android.gms.internal.ads.zzalu
    public final int zzg(zzalt zzaltVar, zzalz zzalzVar) throws InterruptedException, IOException {
        this.zzZ = false;
        while (!this.zzZ) {
            if (!this.zzac.zzc(zzaltVar)) {
                return -1;
            }
            long jZzh = zzaltVar.zzh();
            if (this.zzA) {
                this.zzC = jZzh;
                zzalzVar.zza = this.zzB;
                this.zzA = false;
                return 1;
            }
            if (this.zzx) {
                long j = this.zzC;
                if (j != -1) {
                    zzalzVar.zza = j;
                    this.zzC = -1L;
                    return 1;
                }
            }
        }
        return 0;
    }

    final void zzh(int i, double d) {
        if (i == 181) {
            this.zzw.zzI = (int) d;
            return;
        }
        if (i == 17545) {
            this.zzu = (long) d;
            return;
        }
        switch (i) {
            case 21969:
                this.zzw.zzw = (float) d;
                break;
            case 21970:
                this.zzw.zzx = (float) d;
                break;
            case 21971:
                this.zzw.zzy = (float) d;
                break;
            case 21972:
                this.zzw.zzz = (float) d;
                break;
            case 21973:
                this.zzw.zzA = (float) d;
                break;
            case 21974:
                this.zzw.zzB = (float) d;
                break;
            case 21975:
                this.zzw.zzC = (float) d;
                break;
            case 21976:
                this.zzw.zzD = (float) d;
                break;
            case 21977:
                this.zzw.zzE = (float) d;
                break;
            case 21978:
                this.zzw.zzF = (float) d;
                break;
        }
    }

    final void zzi(int i, String str) throws zzajw {
        if (i == 134) {
            this.zzw.zza = str;
            return;
        }
        if (i != 17026) {
            if (i != 2274716) {
                return;
            }
            this.zzw.zzP = str;
        } else {
            if ("webm".equals(str) || "matroska".equals(str)) {
                return;
            }
            StringBuilder sb = new StringBuilder(str.length() + 22);
            sb.append("DocType ");
            sb.append(str);
            sb.append(" not supported");
            throw new zzajw(sb.toString());
        }
    }

    public zzamk(int i) {
        zzamg zzamgVar = new zzamg();
        this.zzs = -1L;
        this.zzt = C.TIME_UNSET;
        this.zzu = C.TIME_UNSET;
        this.zzv = C.TIME_UNSET;
        this.zzB = -1L;
        this.zzC = -1L;
        this.zzD = C.TIME_UNSET;
        this.zzac = zzamgVar;
        zzamgVar.zzb(new zzami(this, null));
        this.zzg = true;
        this.zze = new zzamm();
        this.zzf = new SparseArray<>();
        this.zzj = new zzarc(4);
        this.zzk = new zzarc(ByteBuffer.allocate(4).putInt(-1).array());
        this.zzl = new zzarc(4);
        this.zzh = new zzarc(zzara.zza);
        this.zzi = new zzarc(4);
        this.zzm = new zzarc();
        this.zzn = new zzarc();
        this.zzo = new zzarc(8);
        this.zzp = new zzarc();
    }

    private final long zzp(long j) throws zzajw {
        long j2 = this.zzt;
        if (j2 != C.TIME_UNSET) {
            return zzarj.zzj(j, j2, 1000L);
        }
        throw new zzajw("Can't scale timecode prior to timecodeScale being set.");
    }

    final void zzc(int i, long j) throws zzajw {
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            StringBuilder sb = new StringBuilder(55);
            sb.append("ContentEncodingOrder ");
            sb.append(j);
            sb.append(" not supported");
            throw new zzajw(sb.toString());
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            StringBuilder sb2 = new StringBuilder(55);
            sb2.append("ContentEncodingScope ");
            sb2.append(j);
            sb2.append(" not supported");
            throw new zzajw(sb2.toString());
        }
        switch (i) {
            case 131:
                this.zzw.zzc = (int) j;
                return;
            case 136:
                this.zzw.zzL = j == 1;
                return;
            case 155:
                this.zzJ = zzp(j);
                return;
            case 159:
                this.zzw.zzG = (int) j;
                return;
            case 176:
                this.zzw.zzj = (int) j;
                return;
            case 179:
                this.zzE.zza(zzp(j));
                return;
            case 186:
                this.zzw.zzk = (int) j;
                return;
            case 215:
                this.zzw.zzb = (int) j;
                return;
            case 231:
                this.zzD = zzp(j);
                return;
            case 241:
                if (this.zzG) {
                    return;
                }
                this.zzF.zza(j);
                this.zzG = true;
                return;
            case 251:
                this.zzaa = true;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                StringBuilder sb3 = new StringBuilder(50);
                sb3.append("ContentCompAlgo ");
                sb3.append(j);
                sb3.append(" not supported");
                throw new zzajw(sb3.toString());
            case 17029:
                if (j < 1 || j > 2) {
                    StringBuilder sb4 = new StringBuilder(53);
                    sb4.append("DocTypeReadVersion ");
                    sb4.append(j);
                    sb4.append(" not supported");
                    throw new zzajw(sb4.toString());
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
                throw new zzajw(sb5.toString());
            case 18401:
                if (j == 5) {
                    return;
                }
                StringBuilder sb6 = new StringBuilder(49);
                sb6.append("ContentEncAlgo ");
                sb6.append(j);
                sb6.append(" not supported");
                throw new zzajw(sb6.toString());
            case 18408:
                if (j == 1) {
                    return;
                }
                StringBuilder sb7 = new StringBuilder(56);
                sb7.append("AESSettingsCipherMode ");
                sb7.append(j);
                sb7.append(" not supported");
                throw new zzajw(sb7.toString());
            case 21420:
                this.zzz = j + this.zzs;
                return;
            case 21432:
                int i2 = (int) j;
                if (i2 == 0) {
                    this.zzw.zzp = 0;
                    return;
                }
                if (i2 == 1) {
                    this.zzw.zzp = 2;
                    return;
                } else if (i2 == 3) {
                    this.zzw.zzp = 1;
                    return;
                } else {
                    if (i2 != 15) {
                        return;
                    }
                    this.zzw.zzp = 3;
                    return;
                }
            case 21680:
                this.zzw.zzl = (int) j;
                return;
            case 21682:
                this.zzw.zzn = (int) j;
                return;
            case 21690:
                this.zzw.zzm = (int) j;
                return;
            case 21930:
                this.zzw.zzM = j == 1;
                return;
            case 22186:
                this.zzw.zzJ = j;
                return;
            case 22203:
                this.zzw.zzK = j;
                return;
            case 25188:
                this.zzw.zzH = (int) j;
                return;
            case 2352003:
                this.zzw.zzd = (int) j;
                return;
            case 2807729:
                this.zzt = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        int i3 = (int) j;
                        if (i3 == 1) {
                            this.zzw.zzt = 2;
                            return;
                        } else {
                            if (i3 != 2) {
                                return;
                            }
                            this.zzw.zzt = 1;
                            return;
                        }
                    case 21946:
                        int i4 = (int) j;
                        if (i4 != 1) {
                            if (i4 == 16) {
                                this.zzw.zzs = 6;
                                return;
                            } else if (i4 == 18) {
                                this.zzw.zzs = 7;
                                return;
                            } else if (i4 != 6 && i4 != 7) {
                                return;
                            }
                        }
                        this.zzw.zzs = 3;
                        return;
                    case 21947:
                        zzamj zzamjVar = this.zzw;
                        zzamjVar.zzq = true;
                        int i5 = (int) j;
                        if (i5 == 1) {
                            zzamjVar.zzr = 1;
                            return;
                        }
                        if (i5 == 9) {
                            zzamjVar.zzr = 6;
                            return;
                        } else {
                            if (i5 == 4 || i5 == 5 || i5 == 6 || i5 == 7) {
                                zzamjVar.zzr = 2;
                                return;
                            }
                            return;
                        }
                    case 21948:
                        this.zzw.zzu = (int) j;
                        return;
                    case 21949:
                        this.zzw.zzv = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    final void zzk(int i, int i2, zzalt zzaltVar) throws InterruptedException, IOException {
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
            if (i7 == 16981) {
                zzamj zzamjVar = this.zzw;
                zzamjVar.zzf = new byte[i2];
                zzaltVar.zzb(zzamjVar.zzf, 0, i2, false);
                return;
            }
            if (i7 == 18402) {
                byte[] bArr = new byte[i2];
                zzaltVar.zzb(bArr, 0, i2, false);
                this.zzw.zzg = new zzamc(1, bArr);
                return;
            }
            if (i7 == 21419) {
                Arrays.fill(this.zzl.zza, (byte) 0);
                zzaltVar.zzb(this.zzl.zza, 4 - i2, i2, false);
                this.zzl.zzi(0);
                this.zzy = (int) this.zzl.zzp();
                return;
            }
            if (i7 == 25506) {
                zzamj zzamjVar2 = this.zzw;
                zzamjVar2.zzh = new byte[i2];
                zzaltVar.zzb(zzamjVar2.zzh, 0, i2, false);
                return;
            } else if (i7 == 30322) {
                zzamj zzamjVar3 = this.zzw;
                zzamjVar3.zzo = new byte[i2];
                zzaltVar.zzb(zzamjVar3.zzo, 0, i2, false);
                return;
            } else {
                StringBuilder sb = new StringBuilder(26);
                sb.append("Unexpected id: ");
                sb.append(i7);
                throw new zzajw(sb.toString());
            }
        }
        if (this.zzH == 0) {
            this.zzN = (int) this.zze.zze(zzaltVar, false, true, 8);
            this.zzO = this.zze.zzb();
            this.zzJ = C.TIME_UNSET;
            this.zzH = 1;
            this.zzj.zzc();
        }
        zzamj zzamjVar4 = this.zzf.get(this.zzN);
        if (zzamjVar4 == null) {
            zzaltVar.zzd(i2 - this.zzO, false);
            this.zzH = 0;
            return;
        }
        if (this.zzH == 1) {
            zzr(zzaltVar, 3);
            int i11 = (this.zzj.zza[2] & 6) >> 1;
            byte b = 255;
            if (i11 == 0) {
                this.zzL = 1;
                int[] iArrZzq = zzq(this.zzM, 1);
                this.zzM = iArrZzq;
                iArrZzq[0] = (i2 - this.zzO) - 3;
            } else {
                if (i7 != 163) {
                    throw new zzajw("Lacing only supported in SimpleBlocks.");
                }
                zzr(zzaltVar, 4);
                int i12 = (this.zzj.zza[3] & 255) + 1;
                this.zzL = i12;
                int[] iArrZzq2 = zzq(this.zzM, i12);
                this.zzM = iArrZzq2;
                if (i11 == 2) {
                    int i13 = this.zzO;
                    int i14 = this.zzL;
                    Arrays.fill(iArrZzq2, 0, i14, ((i2 - i13) - 4) / i14);
                } else if (i11 == 1) {
                    int i15 = 0;
                    int i16 = 0;
                    while (true) {
                        i3 = this.zzL - 1;
                        if (i15 >= i3) {
                            break;
                        }
                        this.zzM[i15] = 0;
                        do {
                            i8++;
                            zzr(zzaltVar, i8);
                            i4 = this.zzj.zza[i8 - 1] & 255;
                            int[] iArr = this.zzM;
                            i5 = iArr[i15] + i4;
                            iArr[i15] = i5;
                        } while (i4 == 255);
                        i16 += i5;
                        i15++;
                    }
                    this.zzM[i3] = ((i2 - this.zzO) - i8) - i16;
                } else {
                    if (i11 != 3) {
                        throw new zzajw("Unexpected lacing value: 2");
                    }
                    int i17 = 0;
                    int i18 = 0;
                    while (true) {
                        int i19 = this.zzL - 1;
                        if (i17 >= i19) {
                            this.zzM[i19] = ((i2 - this.zzO) - i8) - i18;
                            break;
                        }
                        this.zzM[i17] = i10;
                        i8++;
                        zzr(zzaltVar, i8);
                        int i20 = i8 - 1;
                        if (this.zzj.zza[i20] == 0) {
                            throw new zzajw("No valid varint length mask found");
                        }
                        int i21 = 0;
                        while (true) {
                            if (i21 >= 8) {
                                j = 0;
                                break;
                            }
                            int i22 = i9 << (7 - i21);
                            if ((this.zzj.zza[i20] & i22) != 0) {
                                i8 += i21;
                                zzr(zzaltVar, i8);
                                int i23 = i20 + 1;
                                j = this.zzj.zza[i20] & b & (i22 ^ (-1));
                                while (i23 < i8) {
                                    j = (j << 8) | ((long) (this.zzj.zza[i23] & b));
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
                            throw new zzajw("EBML lacing sample size out of range.");
                        }
                        int i24 = (int) j;
                        int[] iArr2 = this.zzM;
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
            byte[] bArr2 = this.zzj.zza;
            this.zzI = this.zzD + zzp((bArr2[1] & 255) | (bArr2[0] << 8));
            byte b2 = this.zzj.zza[2];
            int i25 = b2 & 8;
            if (zzamjVar4.zzc == 2) {
                i6 = 1;
            } else {
                if (i7 == 163) {
                    if ((b2 & 128) == 128) {
                        i7 = 163;
                        i6 = 1;
                    } else {
                        i7 = 163;
                    }
                }
                i6 = 0;
            }
            this.zzP = i6 | (i25 == 8 ? Integer.MIN_VALUE : 0);
            this.zzH = 2;
            this.zzK = 0;
        }
        if (i7 != 163) {
            zzs(zzaltVar, zzamjVar4, this.zzM[0]);
            return;
        }
        while (true) {
            int i26 = this.zzK;
            if (i26 >= this.zzL) {
                this.zzH = 0;
                return;
            } else {
                zzs(zzaltVar, zzamjVar4, this.zzM[i26]);
                zzn(zzamjVar4, this.zzI + ((long) ((this.zzK * zzamjVar4.zzd) / 1000)));
                this.zzK++;
            }
        }
    }

    final void zzb(int i) throws zzajw {
        zzamb zzamaVar;
        zzaqx zzaqxVar;
        zzaqx zzaqxVar2;
        int i2;
        int i3 = 0;
        if (i == 160) {
            if (this.zzH != 2) {
                return;
            }
            if (!this.zzaa) {
                this.zzP |= 1;
            }
            zzn(this.zzf.get(this.zzN), this.zzI);
            this.zzH = 0;
            return;
        }
        if (i == 174) {
            String str = this.zzw.zza;
            if ("V_VP8".equals(str) || "V_VP9".equals(str) || "V_MPEG2".equals(str) || "V_MPEG4/ISO/SP".equals(str) || "V_MPEG4/ISO/ASP".equals(str) || "V_MPEG4/ISO/AP".equals(str) || "V_MPEG4/ISO/AVC".equals(str) || "V_MPEGH/ISO/HEVC".equals(str) || "V_MS/VFW/FOURCC".equals(str) || "V_THEORA".equals(str) || "A_OPUS".equals(str) || "A_VORBIS".equals(str) || "A_AAC".equals(str) || "A_MPEG/L2".equals(str) || "A_MPEG/L3".equals(str) || "A_AC3".equals(str) || "A_EAC3".equals(str) || "A_TRUEHD".equals(str) || "A_DTS".equals(str) || "A_DTS/EXPRESS".equals(str) || "A_DTS/LOSSLESS".equals(str) || "A_FLAC".equals(str) || "A_MS/ACM".equals(str) || "A_PCM/INT/LIT".equals(str) || "S_TEXT/UTF8".equals(str) || "S_VOBSUB".equals(str) || "S_HDMV/PGS".equals(str) || "S_DVBSUB".equals(str)) {
                zzamj zzamjVar = this.zzw;
                zzamjVar.zza(this.zzab, zzamjVar.zzb);
                SparseArray<zzamj> sparseArray = this.zzf;
                zzamj zzamjVar2 = this.zzw;
                sparseArray.put(zzamjVar2.zzb, zzamjVar2);
            }
            this.zzw = null;
            return;
        }
        if (i == 19899) {
            int i4 = this.zzy;
            if (i4 != -1) {
                long j = this.zzz;
                if (j != -1) {
                    if (i4 == 475249515) {
                        this.zzB = j;
                        return;
                    }
                    return;
                }
            }
            throw new zzajw("Mandatory element SeekID or SeekPosition not found");
        }
        if (i == 25152) {
            zzamj zzamjVar3 = this.zzw;
            if (zzamjVar3.zze) {
                if (zzamjVar3.zzg == null) {
                    throw new zzajw("Encrypted Track found but ContentEncKeyID was not found");
                }
                zzamjVar3.zzi = new zzalq(new zzalp(zzaje.zzb, MimeTypes.VIDEO_WEBM, this.zzw.zzg.zzb, false));
                return;
            }
            return;
        }
        if (i == 28032) {
            zzamj zzamjVar4 = this.zzw;
            if (zzamjVar4.zze && zzamjVar4.zzf != null) {
                throw new zzajw("Combining encryption and compression is not supported");
            }
            return;
        }
        if (i == 357149030) {
            if (this.zzt == C.TIME_UNSET) {
                this.zzt = 1000000L;
            }
            long j2 = this.zzu;
            if (j2 != C.TIME_UNSET) {
                this.zzv = zzp(j2);
                return;
            }
            return;
        }
        if (i == 374648427) {
            if (this.zzf.size() == 0) {
                throw new zzajw("No valid tracks were found");
            }
            this.zzab.zzbm();
            return;
        }
        if (i == 475249515 && !this.zzx) {
            zzalv zzalvVar = this.zzab;
            if (this.zzs == -1 || this.zzv == C.TIME_UNSET || (zzaqxVar = this.zzE) == null || zzaqxVar.zzc() == 0 || (zzaqxVar2 = this.zzF) == null || zzaqxVar2.zzc() != this.zzE.zzc()) {
                this.zzE = null;
                this.zzF = null;
                zzamaVar = new zzama(this.zzv);
            } else {
                int iZzc = this.zzE.zzc();
                int[] iArr = new int[iZzc];
                long[] jArr = new long[iZzc];
                long[] jArr2 = new long[iZzc];
                long[] jArr3 = new long[iZzc];
                for (int i5 = 0; i5 < iZzc; i5++) {
                    jArr3[i5] = this.zzE.zzb(i5);
                    jArr[i5] = this.zzs + this.zzF.zzb(i5);
                }
                while (true) {
                    i2 = iZzc - 1;
                    if (i3 >= i2) {
                        break;
                    }
                    int i6 = i3 + 1;
                    iArr[i3] = (int) (jArr[i6] - jArr[i3]);
                    jArr2[i3] = jArr3[i6] - jArr3[i3];
                    i3 = i6;
                }
                iArr[i2] = (int) ((this.zzs + this.zzr) - jArr[i2]);
                jArr2[i2] = this.zzv - jArr3[i2];
                this.zzE = null;
                this.zzF = null;
                zzamaVar = new zzals(iArr, jArr, jArr2, jArr3);
            }
            zzalvVar.zzc(zzamaVar);
            this.zzx = true;
        }
    }
}
