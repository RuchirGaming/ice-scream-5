package com.google.android.gms.internal.ads;

import android.util.Log;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzug extends zzue {
    private zzuf zza;
    private int zzb;
    private boolean zzc;
    private zzqu zzd;
    private zzqs zze;

    zzug() {
    }

    @Override // com.google.android.gms.internal.ads.zzue
    protected final void zza(boolean z) {
        super.zza(z);
        if (z) {
            this.zza = null;
            this.zzd = null;
            this.zze = null;
        }
        this.zzb = 0;
        this.zzc = false;
    }

    @Override // com.google.android.gms.internal.ads.zzue
    protected final long zzb(zzahd zzahdVar) {
        if ((zzahdVar.zzi()[0] & 1) == 1) {
            return -1L;
        }
        byte b = zzahdVar.zzi()[0];
        zzuf zzufVar = this.zza;
        zzafs.zzf(zzufVar);
        int i = !zzufVar.zzd[(b >> 1) & (255 >>> (8 - zzufVar.zze))].zza ? zzufVar.zza.zze : zzufVar.zza.zzf;
        long j = this.zzc ? (this.zzb + i) / 4 : 0;
        if (zzahdVar.zzj() < zzahdVar.zze() + 4) {
            byte[] bArrCopyOf = Arrays.copyOf(zzahdVar.zzi(), zzahdVar.zze() + 4);
            zzahdVar.zzb(bArrCopyOf, bArrCopyOf.length);
        } else {
            zzahdVar.zzf(zzahdVar.zze() + 4);
        }
        byte[] bArrZzi = zzahdVar.zzi();
        bArrZzi[zzahdVar.zze() - 4] = (byte) (j & 255);
        bArrZzi[zzahdVar.zze() - 3] = (byte) ((j >>> 8) & 255);
        bArrZzi[zzahdVar.zze() - 2] = (byte) ((j >>> 16) & 255);
        bArrZzi[zzahdVar.zze() - 1] = (byte) ((j >>> 24) & 255);
        this.zzc = true;
        this.zzb = i;
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzue
    protected final void zzj(long j) {
        super.zzj(j);
        this.zzc = j != 0;
        zzqu zzquVar = this.zzd;
        this.zzb = zzquVar != null ? zzquVar.zze : 0;
    }

    /* JADX WARN: Code duplicated, block: B:173:0x040d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:175:0x040f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0178 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x017a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0191  */
    @Override // com.google.android.gms.internal.ads.zzue
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    protected final boolean zzc(zzahd zzahdVar, long j, zzuc zzucVar) throws IOException {
        zzuf zzufVar;
        int i;
        zzqr zzqrVar;
        zzqr zzqrVar2;
        if (this.zza != null) {
            if (zzucVar.zza != null) {
                return false;
            }
            throw null;
        }
        zzqu zzquVar = this.zzd;
        if (zzquVar != null) {
            zzqs zzqsVar = this.zze;
            if (zzqsVar == null) {
                this.zze = zzqv.zzb(zzahdVar, true, true);
            } else {
                byte[] bArr = new byte[zzahdVar.zze()];
                System.arraycopy(zzahdVar.zzi(), 0, bArr, 0, zzahdVar.zze());
                int i2 = zzquVar.zza;
                int i3 = 5;
                zzqv.zzc(5, zzahdVar, false);
                int iZzn = zzahdVar.zzn() + 1;
                zzqr zzqrVar3 = new zzqr(zzahdVar.zzi());
                zzqrVar3.zzc(zzahdVar.zzg() * 8);
                int i4 = 0;
                while (i4 < iZzn) {
                    if (zzqrVar3.zzb(24) != 5653314) {
                        int iZzd = zzqrVar3.zzd();
                        StringBuilder sb = new StringBuilder(66);
                        sb.append("expected code book to start with [0x56, 0x43, 0x42] at ");
                        sb.append(iZzd);
                        throw new zzkr(sb.toString());
                    }
                    int iZzb = zzqrVar3.zzb(16);
                    int iZzb2 = zzqrVar3.zzb(24);
                    long[] jArr = new long[iZzb2];
                    long jFloor = 0;
                    if (zzqrVar3.zza()) {
                        zzqrVar = zzqrVar3;
                        int iZzb3 = zzqrVar.zzb(5) + 1;
                        int i5 = 0;
                        while (i5 < iZzb2) {
                            int iZzb4 = zzqrVar.zzb(zzqv.zza(iZzb2 - i5));
                            int i6 = 0;
                            while (i6 < iZzb4 && i5 < iZzb2) {
                                jArr[i5] = iZzb3;
                                i5++;
                                i6++;
                                zzqsVar = zzqsVar;
                                bArr = bArr;
                            }
                            iZzb3++;
                            zzqsVar = zzqsVar;
                            bArr = bArr;
                        }
                    } else {
                        boolean zZza = zzqrVar3.zza();
                        int i7 = 0;
                        while (i7 < iZzb2) {
                            if (zZza) {
                                if (zzqrVar3.zza()) {
                                    jArr[i7] = zzqrVar3.zzb(i3) + 1;
                                } else {
                                    jArr[i7] = 0;
                                }
                                zzqrVar2 = zzqrVar3;
                            } else {
                                zzqrVar2 = zzqrVar3;
                                jArr[i7] = zzqrVar2.zzb(5) + 1;
                            }
                            i7++;
                            zzqrVar3 = zzqrVar2;
                            i3 = 5;
                        }
                        zzqrVar = zzqrVar3;
                    }
                    zzqs zzqsVar2 = zzqsVar;
                    byte[] bArr2 = bArr;
                    int iZzb5 = zzqrVar.zzb(4);
                    if (iZzb5 > 2) {
                        StringBuilder sb2 = new StringBuilder(53);
                        sb2.append("lookup type greater than 2 not decodable: ");
                        sb2.append(iZzb5);
                        throw new zzkr(sb2.toString());
                    }
                    if (iZzb5 == 1) {
                        zzqrVar.zzc(32);
                        zzqrVar.zzc(32);
                        int iZzb6 = zzqrVar.zzb(4) + 1;
                        zzqrVar.zzc(1);
                        if (iZzb5 == 1) {
                            jFloor = ((long) iZzb2) * ((long) iZzb);
                        } else if (iZzb != 0) {
                            double d = iZzb;
                            Double.isNaN(d);
                            jFloor = (long) Math.floor(Math.pow(iZzb2, 1.0d / d));
                        }
                        zzqrVar.zzc((int) (((long) iZzb6) * jFloor));
                    } else if (iZzb5 == 2) {
                        iZzb5 = 2;
                        zzqrVar.zzc(32);
                        zzqrVar.zzc(32);
                        int iZzb7 = zzqrVar.zzb(4) + 1;
                        zzqrVar.zzc(1);
                        if (iZzb5 == 1) {
                            jFloor = ((long) iZzb2) * ((long) iZzb);
                        } else if (iZzb != 0) {
                            double d2 = iZzb;
                            Double.isNaN(d2);
                            jFloor = (long) Math.floor(Math.pow(iZzb2, 1.0d / d2));
                        }
                        zzqrVar.zzc((int) (((long) iZzb7) * jFloor));
                    }
                    i4++;
                    zzqrVar3 = zzqrVar;
                    zzqsVar = zzqsVar2;
                    bArr = bArr2;
                    i3 = 5;
                }
                zzqs zzqsVar3 = zzqsVar;
                byte[] bArr3 = bArr;
                zzqr zzqrVar4 = zzqrVar3;
                int i8 = 6;
                int iZzb8 = zzqrVar4.zzb(6) + 1;
                for (int i9 = 0; i9 < iZzb8; i9++) {
                    if (zzqrVar4.zzb(16) != 0) {
                        throw new zzkr("placeholder of time domain transforms not zeroed out");
                    }
                }
                int i10 = 1;
                int iZzb9 = zzqrVar4.zzb(6) + 1;
                int i11 = 0;
                while (true) {
                    int i12 = 3;
                    if (i11 >= iZzb9) {
                        int i13 = 1;
                        int iZzb10 = zzqrVar4.zzb(i8) + 1;
                        int i14 = 0;
                        while (i14 < iZzb10) {
                            if (zzqrVar4.zzb(16) > 2) {
                                throw new zzkr("residueType greater than 2 is not decodable");
                            }
                            zzqrVar4.zzc(24);
                            zzqrVar4.zzc(24);
                            zzqrVar4.zzc(24);
                            int iZzb11 = zzqrVar4.zzb(i8) + i13;
                            int i15 = 8;
                            zzqrVar4.zzc(8);
                            int[] iArr = new int[iZzb11];
                            for (int i16 = 0; i16 < iZzb11; i16++) {
                                iArr[i16] = ((zzqrVar4.zza() ? zzqrVar4.zzb(5) : 0) * 8) + zzqrVar4.zzb(3);
                            }
                            int i17 = 0;
                            while (i17 < iZzb11) {
                                int i18 = 0;
                                while (i18 < i15) {
                                    if ((iArr[i17] & (1 << i18)) != 0) {
                                        zzqrVar4.zzc(i15);
                                    }
                                    i18++;
                                    i15 = 8;
                                }
                                i17++;
                                i15 = 8;
                            }
                            i14++;
                            i8 = 6;
                            i13 = 1;
                        }
                        int iZzb12 = zzqrVar4.zzb(i8) + 1;
                        for (int i19 = 0; i19 < iZzb12; i19++) {
                            int iZzb13 = zzqrVar4.zzb(16);
                            if (iZzb13 != 0) {
                                StringBuilder sb3 = new StringBuilder(52);
                                sb3.append("mapping type other than 0 not supported: ");
                                sb3.append(iZzb13);
                                Log.e("VorbisUtil", sb3.toString());
                            } else {
                                int iZzb14 = zzqrVar4.zza() ? zzqrVar4.zzb(4) + 1 : 1;
                                if (zzqrVar4.zza()) {
                                    int iZzb15 = zzqrVar4.zzb(8) + 1;
                                    for (int i20 = 0; i20 < iZzb15; i20++) {
                                        int i21 = i2 - 1;
                                        zzqrVar4.zzc(zzqv.zza(i21));
                                        zzqrVar4.zzc(zzqv.zza(i21));
                                    }
                                }
                                if (zzqrVar4.zzb(2) != 0) {
                                    throw new zzkr("to reserved bits must be zero after mapping coupling steps");
                                }
                                if (iZzb14 > 1) {
                                    for (int i22 = 0; i22 < i2; i22++) {
                                        zzqrVar4.zzc(4);
                                    }
                                }
                                for (int i23 = 0; i23 < iZzb14; i23++) {
                                    zzqrVar4.zzc(8);
                                    zzqrVar4.zzc(8);
                                    zzqrVar4.zzc(8);
                                }
                            }
                        }
                        int iZzb16 = zzqrVar4.zzb(6) + 1;
                        zzqt[] zzqtVarArr = new zzqt[iZzb16];
                        for (int i24 = 0; i24 < iZzb16; i24++) {
                            zzqtVarArr[i24] = new zzqt(zzqrVar4.zza(), zzqrVar4.zzb(16), zzqrVar4.zzb(16), zzqrVar4.zzb(8));
                        }
                        if (!zzqrVar4.zza()) {
                            throw new zzkr("framing bit after modes not set as expected");
                        }
                        zzufVar = new zzuf(zzquVar, zzqsVar3, bArr3, zzqtVarArr, zzqv.zza(iZzb16 - 1));
                        break;
                    }
                    int iZzb17 = zzqrVar4.zzb(16);
                    if (iZzb17 == 0) {
                        int i25 = 8;
                        zzqrVar4.zzc(8);
                        zzqrVar4.zzc(16);
                        zzqrVar4.zzc(16);
                        zzqrVar4.zzc(6);
                        zzqrVar4.zzc(8);
                        int iZzb18 = zzqrVar4.zzb(4) + 1;
                        int i26 = 0;
                        while (i26 < iZzb18) {
                            zzqrVar4.zzc(i25);
                            i26++;
                            i25 = 8;
                        }
                    } else {
                        if (iZzb17 != i10) {
                            StringBuilder sb4 = new StringBuilder(52);
                            sb4.append("floor type greater than 1 not decodable: ");
                            sb4.append(iZzb17);
                            throw new zzkr(sb4.toString());
                        }
                        int iZzb19 = zzqrVar4.zzb(5);
                        int[] iArr2 = new int[iZzb19];
                        int i27 = -1;
                        for (int i28 = 0; i28 < iZzb19; i28++) {
                            int iZzb20 = zzqrVar4.zzb(4);
                            iArr2[i28] = iZzb20;
                            if (iZzb20 > i27) {
                                i27 = iZzb20;
                            }
                        }
                        int i29 = i27 + 1;
                        int[] iArr3 = new int[i29];
                        int i30 = 0;
                        while (i30 < i29) {
                            iArr3[i30] = zzqrVar4.zzb(i12) + 1;
                            int iZzb21 = zzqrVar4.zzb(2);
                            if (iZzb21 > 0) {
                                i = 8;
                                zzqrVar4.zzc(8);
                            } else {
                                i = 8;
                            }
                            int i31 = 0;
                            for (int i32 = 1; i31 < (i32 << iZzb21); i32 = 1) {
                                zzqrVar4.zzc(i);
                                i31++;
                                i = 8;
                            }
                            i30++;
                            i12 = 3;
                        }
                        zzqrVar4.zzc(2);
                        int iZzb22 = zzqrVar4.zzb(4);
                        int i33 = 0;
                        int i34 = 0;
                        for (int i35 = 0; i35 < iZzb19; i35++) {
                            i33 += iArr3[iArr2[i35]];
                            while (i34 < i33) {
                                zzqrVar4.zzc(iZzb22);
                                i34++;
                            }
                        }
                    }
                    i11++;
                    i8 = 6;
                    i10 = 1;
                }
            }
            this.zza = zzufVar;
            if (zzufVar == null) {
                return true;
            }
            zzqu zzquVar2 = zzufVar.zza;
            ArrayList arrayList = new ArrayList();
            arrayList.add(zzquVar2.zzg);
            arrayList.add(zzufVar.zzc);
            zzjp zzjpVar = new zzjp();
            zzjpVar.zzj(MimeTypes.AUDIO_VORBIS);
            zzjpVar.zzf(zzquVar2.zzd);
            zzjpVar.zzg(zzquVar2.zzc);
            zzjpVar.zzw(zzquVar2.zza);
            zzjpVar.zzx(zzquVar2.zzb);
            zzjpVar.zzl(arrayList);
            zzucVar.zza = zzjpVar.zzD();
            return true;
        }
        zzqv.zzc(1, zzahdVar, false);
        int iZzC = zzahdVar.zzC();
        int iZzn2 = zzahdVar.zzn();
        int iZzC2 = zzahdVar.zzC();
        int iZzw = zzahdVar.zzw();
        int i36 = iZzw <= 0 ? -1 : iZzw;
        int iZzw2 = zzahdVar.zzw();
        int i37 = iZzw2 <= 0 ? -1 : iZzw2;
        int iZzw3 = zzahdVar.zzw();
        int i38 = iZzw3 <= 0 ? -1 : iZzw3;
        int iZzn3 = zzahdVar.zzn();
        this.zzd = new zzqu(iZzC, iZzn2, iZzC2, i36, i37, i38, (int) Math.pow(2.0d, iZzn3 & 15), (int) Math.pow(2.0d, (iZzn3 & PsExtractor.VIDEO_STREAM_MASK) >> 4), 1 == (zzahdVar.zzn() & 1), Arrays.copyOf(zzahdVar.zzi(), zzahdVar.zze()));
        zzufVar = null;
        this.zza = zzufVar;
        if (zzufVar == null) {
            return true;
        }
        zzqu zzquVar3 = zzufVar.zza;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(zzquVar3.zzg);
        arrayList2.add(zzufVar.zzc);
        zzjp zzjpVar2 = new zzjp();
        zzjpVar2.zzj(MimeTypes.AUDIO_VORBIS);
        zzjpVar2.zzf(zzquVar3.zzd);
        zzjpVar2.zzg(zzquVar3.zzc);
        zzjpVar2.zzw(zzquVar3.zza);
        zzjpVar2.zzx(zzquVar3.zzb);
        zzjpVar2.zzl(arrayList2);
        zzucVar.zza = zzjpVar2.zzD();
        return true;
    }
}
