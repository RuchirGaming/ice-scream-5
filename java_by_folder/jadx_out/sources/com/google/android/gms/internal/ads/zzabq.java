package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzabq {
    private final zzahd zza = new zzahd(32);
    private zzabp zzb;
    private zzabp zzc;
    private zzabp zzd;
    private long zze;
    private final zzaek zzf;

    public zzabq(zzaek zzaekVar, byte[] bArr) {
        this.zzf = zzaekVar;
        zzabp zzabpVar = new zzabp(0L, 65536);
        this.zzb = zzabpVar;
        this.zzc = zzabpVar;
        this.zzd = zzabpVar;
    }

    private final int zzi(int i) {
        zzabp zzabpVar = this.zzd;
        if (!zzabpVar.zzc) {
            zzadr zzadrVarZzc = this.zzf.zzc();
            zzabp zzabpVar2 = new zzabp(this.zzd.zzb, 65536);
            zzabpVar.zzd = zzadrVarZzc;
            zzabpVar.zze = zzabpVar2;
            zzabpVar.zzc = true;
        }
        return Math.min(i, (int) (this.zzd.zzb - this.zze));
    }

    private final void zzj(int i) {
        long j = this.zze + ((long) i);
        this.zze = j;
        zzabp zzabpVar = this.zzd;
        if (j == zzabpVar.zzb) {
            this.zzd = zzabpVar.zze;
        }
    }

    private static zzabp zzk(zzabp zzabpVar, zzol zzolVar, zzabt zzabtVar, zzahd zzahdVar) {
        zzabp zzabpVarZzm;
        int iZzo;
        if (zzolVar.zzj()) {
            long j = zzabtVar.zzb;
            zzahdVar.zza(1);
            zzabp zzabpVarZzm2 = zzm(zzabpVar, j, zzahdVar.zzi(), 1);
            long j2 = j + 1;
            byte b = zzahdVar.zzi()[0];
            int i = b & 128;
            int i2 = b & 127;
            zzoh zzohVar = zzolVar.zza;
            byte[] bArr = zzohVar.zza;
            if (bArr == null) {
                zzohVar.zza = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            zzabpVarZzm = zzm(zzabpVarZzm2, j2, zzohVar.zza, i2);
            long j3 = j2 + ((long) i2);
            if (i != 0) {
                zzahdVar.zza(2);
                zzabpVarZzm = zzm(zzabpVarZzm, j3, zzahdVar.zzi(), 2);
                j3 += 2;
                iZzo = zzahdVar.zzo();
            } else {
                iZzo = 1;
            }
            int[] iArr = zzohVar.zzc;
            if (iArr == null || iArr.length < iZzo) {
                iArr = new int[iZzo];
            }
            int[] iArr2 = iArr;
            int[] iArr3 = zzohVar.zzd;
            if (iArr3 == null || iArr3.length < iZzo) {
                iArr3 = new int[iZzo];
            }
            int[] iArr4 = iArr3;
            if (i != 0) {
                int i3 = iZzo * 6;
                zzahdVar.zza(i3);
                zzabpVarZzm = zzm(zzabpVarZzm, j3, zzahdVar.zzi(), i3);
                j3 += (long) i3;
                zzahdVar.zzh(0);
                for (int i4 = 0; i4 < iZzo; i4++) {
                    iArr2[i4] = zzahdVar.zzo();
                    iArr4[i4] = zzahdVar.zzB();
                }
            } else {
                iArr2[0] = 0;
                iArr4[0] = zzabtVar.zza - ((int) (j3 - zzabtVar.zzb));
            }
            zzqp zzqpVar = zzabtVar.zzc;
            int i5 = zzaht.zza;
            zzohVar.zza(iZzo, iArr2, iArr4, zzqpVar.zzb, zzohVar.zza, zzqpVar.zza, zzqpVar.zzc, zzqpVar.zzd);
            long j4 = zzabtVar.zzb;
            int i6 = (int) (j3 - j4);
            zzabtVar.zzb = j4 + ((long) i6);
            zzabtVar.zza -= i6;
        } else {
            zzabpVarZzm = zzabpVar;
        }
        if (!zzolVar.zze()) {
            zzolVar.zzi(zzabtVar.zza);
            return zzl(zzabpVarZzm, zzabtVar.zzb, zzolVar.zzb, zzabtVar.zza);
        }
        zzahdVar.zza(4);
        zzabp zzabpVarZzm3 = zzm(zzabpVarZzm, zzabtVar.zzb, zzahdVar.zzi(), 4);
        int iZzB = zzahdVar.zzB();
        zzabtVar.zzb += 4;
        zzabtVar.zza -= 4;
        zzolVar.zzi(iZzB);
        zzabp zzabpVarZzl = zzl(zzabpVarZzm3, zzabtVar.zzb, zzolVar.zzb, iZzB);
        zzabtVar.zzb += (long) iZzB;
        int i7 = zzabtVar.zza - iZzB;
        zzabtVar.zza = i7;
        ByteBuffer byteBuffer = zzolVar.zze;
        if (byteBuffer == null || byteBuffer.capacity() < i7) {
            zzolVar.zze = ByteBuffer.allocate(i7);
        } else {
            zzolVar.zze.clear();
        }
        return zzl(zzabpVarZzl, zzabtVar.zzb, zzolVar.zze, zzabtVar.zza);
    }

    private static zzabp zzl(zzabp zzabpVar, long j, ByteBuffer byteBuffer, int i) {
        zzabp zzabpVarZzn = zzn(zzabpVar, j);
        while (i > 0) {
            int iMin = Math.min(i, (int) (zzabpVarZzn.zzb - j));
            byteBuffer.put(zzabpVarZzn.zzd.zza, zzabpVarZzn.zza(j), iMin);
            i -= iMin;
            j += (long) iMin;
            if (j == zzabpVarZzn.zzb) {
                zzabpVarZzn = zzabpVarZzn.zze;
            }
        }
        return zzabpVarZzn;
    }

    private static zzabp zzm(zzabp zzabpVar, long j, byte[] bArr, int i) {
        zzabp zzabpVarZzn = zzn(zzabpVar, j);
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (zzabpVarZzn.zzb - j));
            System.arraycopy(zzabpVarZzn.zzd.zza, zzabpVarZzn.zza(j), bArr, i - i2, iMin);
            i2 -= iMin;
            j += (long) iMin;
            if (j == zzabpVarZzn.zzb) {
                zzabpVarZzn = zzabpVarZzn.zze;
            }
        }
        return zzabpVarZzn;
    }

    private static zzabp zzn(zzabp zzabpVar, long j) {
        while (j >= zzabpVar.zzb) {
            zzabpVar = zzabpVar.zze;
        }
        return zzabpVar;
    }

    public final void zza() {
        zzabp zzabpVarZzb = this.zzb;
        if (zzabpVarZzb.zzc) {
            zzabp zzabpVar = this.zzd;
            boolean z = zzabpVar.zzc;
            int i = (z ? 1 : 0) + (((int) (zzabpVar.zza - zzabpVarZzb.zza)) / 65536);
            zzadr[] zzadrVarArr = new zzadr[i];
            for (int i2 = 0; i2 < i; i2++) {
                zzadrVarArr[i2] = zzabpVarZzb.zzd;
                zzabpVarZzb = zzabpVarZzb.zzb();
            }
            this.zzf.zze(zzadrVarArr);
        }
        zzabp zzabpVar2 = new zzabp(0L, 65536);
        this.zzb = zzabpVar2;
        this.zzc = zzabpVar2;
        this.zzd = zzabpVar2;
        this.zze = 0L;
        this.zzf.zzf();
    }

    public final void zzb() {
        this.zzc = this.zzb;
    }

    public final void zzc(zzol zzolVar, zzabt zzabtVar) {
        this.zzc = zzk(this.zzc, zzolVar, zzabtVar, this.zza);
    }

    public final void zzd(zzol zzolVar, zzabt zzabtVar) {
        zzk(this.zzc, zzolVar, zzabtVar, this.zza);
    }

    public final void zze(long j) {
        zzabp zzabpVar;
        if (j != -1) {
            while (true) {
                zzabpVar = this.zzb;
                if (j < zzabpVar.zzb) {
                    break;
                }
                this.zzf.zzd(zzabpVar.zzd);
                this.zzb = this.zzb.zzb();
            }
            if (this.zzc.zza < zzabpVar.zza) {
                this.zzc = zzabpVar;
            }
        }
    }

    public final long zzf() {
        return this.zze;
    }

    public final int zzg(zzaec zzaecVar, int i, boolean z) throws IOException {
        int iZzi = zzi(i);
        zzabp zzabpVar = this.zzd;
        int iZza = zzaecVar.zza(zzabpVar.zzd.zza, zzabpVar.zza(this.zze), iZzi);
        if (iZza != -1) {
            zzj(iZza);
            return iZza;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    public final void zzh(zzahd zzahdVar, int i) {
        while (i > 0) {
            int iZzi = zzi(i);
            zzabp zzabpVar = this.zzd;
            zzahdVar.zzm(zzabpVar.zzd.zza, zzabpVar.zza(this.zze), iZzi);
            i -= iZzi;
            zzj(iZzi);
        }
    }
}
