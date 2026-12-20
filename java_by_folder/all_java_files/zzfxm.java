package com.google.android.gms.internal.ads;

import com.google.common.base.Ascii;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfxm extends zzfxo {
    private final Iterable<ByteBuffer> zzc;
    private final Iterator<ByteBuffer> zzd;
    private ByteBuffer zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private long zzk;
    private long zzl;
    private long zzm;

    /* synthetic */ zzfxm(Iterable iterable, int i, boolean z, zzfxk zzfxkVar) {
        super(null);
        this.zzh = Integer.MAX_VALUE;
        this.zzf = i;
        this.zzc = iterable;
        this.zzd = iterable.iterator();
        this.zzj = 0;
        if (i != 0) {
            zzJ();
            return;
        }
        this.zze = zzfyw.zzd;
        this.zzk = 0L;
        this.zzl = 0L;
        this.zzm = 0L;
    }

    private final void zzI() throws zzfyy {
        if (!this.zzd.hasNext()) {
            throw zzfyy.zzd();
        }
        zzJ();
    }

    private final void zzJ() {
        ByteBuffer next = this.zzd.next();
        this.zze = next;
        this.zzj += (int) (this.zzk - this.zzl);
        long jPosition = next.position();
        this.zzk = jPosition;
        this.zzl = jPosition;
        this.zzm = this.zze.limit();
        long jZzs = zzgbi.zzs(this.zze);
        this.zzk += jZzs;
        this.zzl += jZzs;
        this.zzm += jZzs;
    }

    private final void zzK() {
        int i = this.zzf + this.zzg;
        this.zzf = i;
        int i2 = this.zzh;
        if (i <= i2) {
            this.zzg = 0;
            return;
        }
        int i3 = i - i2;
        this.zzg = i3;
        this.zzf = i - i3;
    }

    private final void zzL(byte[] bArr, int i, int i2) throws IOException {
        if (i2 > zzM()) {
            if (i2 > 0) {
                throw zzfyy.zzd();
            }
            return;
        }
        int i3 = i2;
        while (i3 > 0) {
            if (this.zzm - this.zzk == 0) {
                zzI();
            }
            int iMin = Math.min(i3, (int) (this.zzm - this.zzk));
            long j = iMin;
            zzgbi.zzq(this.zzk, bArr, i2 - i3, j);
            i3 -= iMin;
            this.zzk += j;
        }
    }

    private final int zzM() {
        return (int) ((((long) (this.zzf - this.zzj)) - this.zzk) + this.zzl);
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final void zzA(int i) {
        this.zzh = i;
        zzK();
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final boolean zzB() throws IOException {
        return (((long) this.zzj) + this.zzk) - this.zzl == ((long) this.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final int zzC() {
        return (int) ((((long) this.zzj) + this.zzk) - this.zzl);
    }

    public final byte zzD() throws IOException {
        if (this.zzm - this.zzk == 0) {
            zzI();
        }
        long j = this.zzk;
        this.zzk = 1 + j;
        return zzgbi.zzr(j);
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final int zza() throws IOException {
        if (zzB()) {
            this.zzi = 0;
            return 0;
        }
        int iZzu = zzu();
        this.zzi = iZzu;
        if ((iZzu >>> 3) != 0) {
            return iZzu;
        }
        throw zzfyy.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final void zzb(int i) throws zzfyy {
        if (this.zzi != i) {
            throw zzfyy.zzh();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final double zzd() throws IOException {
        return Double.longBitsToDouble(zzy());
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final float zze() throws IOException {
        return Float.intBitsToFloat(zzx());
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final long zzf() throws IOException {
        return zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final long zzg() throws IOException {
        return zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final int zzh() throws IOException {
        return zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final long zzi() throws IOException {
        return zzy();
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final int zzj() throws IOException {
        return zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final boolean zzk() throws IOException {
        return zzv() != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final String zzl() throws IOException {
        int iZzu = zzu();
        if (iZzu > 0) {
            long j = iZzu;
            long j2 = this.zzm;
            long j3 = this.zzk;
            if (j <= j2 - j3) {
                byte[] bArr = new byte[iZzu];
                zzgbi.zzq(j3, bArr, 0L, j);
                String str = new String(bArr, zzfyw.zza);
                this.zzk += j;
                return str;
            }
        }
        if (iZzu > 0 && iZzu <= zzM()) {
            byte[] bArr2 = new byte[iZzu];
            zzL(bArr2, 0, iZzu);
            return new String(bArr2, zzfyw.zza);
        }
        if (iZzu == 0) {
            return "";
        }
        if (iZzu < 0) {
            throw zzfyy.zze();
        }
        throw zzfyy.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final String zzm() throws IOException {
        int iZzu = zzu();
        if (iZzu > 0) {
            long j = iZzu;
            long j2 = this.zzm;
            long j3 = this.zzk;
            if (j <= j2 - j3) {
                String strZzf = zzgbn.zzf(this.zze, (int) (j3 - this.zzl), iZzu);
                this.zzk += j;
                return strZzf;
            }
        }
        if (iZzu >= 0 && iZzu <= zzM()) {
            byte[] bArr = new byte[iZzu];
            zzL(bArr, 0, iZzu);
            return zzgbn.zzg(bArr, 0, iZzu);
        }
        if (iZzu == 0) {
            return "";
        }
        if (iZzu <= 0) {
            throw zzfyy.zze();
        }
        throw zzfyy.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final zzfxj zzn() throws IOException {
        int iZzu = zzu();
        if (iZzu > 0) {
            long j = iZzu;
            long j2 = this.zzm;
            long j3 = this.zzk;
            if (j <= j2 - j3) {
                byte[] bArr = new byte[iZzu];
                zzgbi.zzq(j3, bArr, 0L, j);
                this.zzk += j;
                return zzfxj.zzu(bArr);
            }
        }
        if (iZzu > 0 && iZzu <= zzM()) {
            byte[] bArr2 = new byte[iZzu];
            zzL(bArr2, 0, iZzu);
            return zzfxj.zzu(bArr2);
        }
        if (iZzu == 0) {
            return zzfxj.zzb;
        }
        if (iZzu < 0) {
            throw zzfyy.zze();
        }
        throw zzfyy.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final int zzo() throws IOException {
        return zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final int zzp() throws IOException {
        return zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final int zzq() throws IOException {
        return zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final long zzr() throws IOException {
        return zzy();
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final int zzs() throws IOException {
        return zzG(zzu());
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final long zzt() throws IOException {
        return zzH(zzv());
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0087, code lost:
    
        if (com.google.android.gms.internal.ads.zzgbi.zzr(r4) >= 0) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzu() throws java.io.IOException {
        /*
            r10 = this;
            long r0 = r10.zzk
            long r2 = r10.zzm
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 != 0) goto La
            goto L8c
        La:
            r2 = 1
            long r4 = r0 + r2
            byte r0 = com.google.android.gms.internal.ads.zzgbi.zzr(r0)
            if (r0 < 0) goto L1a
            long r4 = r10.zzk
            long r4 = r4 + r2
            r10.zzk = r4
            return r0
        L1a:
            long r6 = r10.zzm
            long r8 = r10.zzk
            long r6 = r6 - r8
            r8 = 10
            int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r1 < 0) goto L8c
            long r6 = r4 + r2
            byte r1 = com.google.android.gms.internal.ads.zzgbi.zzr(r4)
            int r1 = r1 << 7
            r0 = r0 ^ r1
            if (r0 >= 0) goto L33
            r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
            goto L89
        L33:
            long r4 = r6 + r2
            byte r1 = com.google.android.gms.internal.ads.zzgbi.zzr(r6)
            int r1 = r1 << 14
            r0 = r0 ^ r1
            if (r0 < 0) goto L42
            r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
        L40:
            r6 = r4
            goto L89
        L42:
            long r6 = r4 + r2
            byte r1 = com.google.android.gms.internal.ads.zzgbi.zzr(r4)
            int r1 = r1 << 21
            r0 = r0 ^ r1
            if (r0 >= 0) goto L52
            r1 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r1
            goto L89
        L52:
            long r4 = r6 + r2
            byte r1 = com.google.android.gms.internal.ads.zzgbi.zzr(r6)
            int r6 = r1 << 28
            r0 = r0 ^ r6
            r6 = 266354560(0xfe03f80, float:2.2112565E-29)
            r0 = r0 ^ r6
            if (r1 >= 0) goto L40
            long r6 = r4 + r2
            byte r1 = com.google.android.gms.internal.ads.zzgbi.zzr(r4)
            if (r1 >= 0) goto L89
            long r4 = r6 + r2
            byte r1 = com.google.android.gms.internal.ads.zzgbi.zzr(r6)
            if (r1 >= 0) goto L40
            long r6 = r4 + r2
            byte r1 = com.google.android.gms.internal.ads.zzgbi.zzr(r4)
            if (r1 >= 0) goto L89
            long r4 = r6 + r2
            byte r1 = com.google.android.gms.internal.ads.zzgbi.zzr(r6)
            if (r1 >= 0) goto L40
            long r6 = r4 + r2
            byte r1 = com.google.android.gms.internal.ads.zzgbi.zzr(r4)
            if (r1 < 0) goto L8c
        L89:
            r10.zzk = r6
            return r0
        L8c:
            long r0 = r10.zzw()
            int r1 = (int) r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfxm.zzu():int");
    }

    public final long zzv() throws IOException {
        long jZzr;
        long j;
        long j2;
        int i;
        long j3 = this.zzk;
        if (this.zzm != j3) {
            long j4 = j3 + 1;
            byte bZzr = zzgbi.zzr(j3);
            if (bZzr >= 0) {
                this.zzk++;
                return bZzr;
            }
            if (this.zzm - this.zzk >= 10) {
                long j5 = j4 + 1;
                int iZzr = bZzr ^ (zzgbi.zzr(j4) << 7);
                if (iZzr >= 0) {
                    long j6 = j5 + 1;
                    int iZzr2 = iZzr ^ (zzgbi.zzr(j5) << Ascii.SO);
                    if (iZzr2 < 0) {
                        j5 = j6 + 1;
                        int iZzr3 = iZzr2 ^ (zzgbi.zzr(j6) << Ascii.NAK);
                        if (iZzr3 < 0) {
                            i = iZzr3 ^ (-2080896);
                        } else {
                            j6 = j5 + 1;
                            long jZzr2 = ((long) iZzr3) ^ (((long) zzgbi.zzr(j5)) << 28);
                            if (jZzr2 >= 0) {
                                j2 = 266354560;
                            } else {
                                long j7 = j6 + 1;
                                long jZzr3 = jZzr2 ^ (((long) zzgbi.zzr(j6)) << 35);
                                if (jZzr3 < 0) {
                                    j = -34093383808L;
                                } else {
                                    j6 = j7 + 1;
                                    jZzr2 = jZzr3 ^ (((long) zzgbi.zzr(j7)) << 42);
                                    if (jZzr2 >= 0) {
                                        j2 = 4363953127296L;
                                    } else {
                                        j7 = j6 + 1;
                                        jZzr3 = jZzr2 ^ (((long) zzgbi.zzr(j6)) << 49);
                                        if (jZzr3 < 0) {
                                            j = -558586000294016L;
                                        } else {
                                            j6 = j7 + 1;
                                            jZzr = (jZzr3 ^ (((long) zzgbi.zzr(j7)) << 56)) ^ 71499008037633920L;
                                            if (jZzr < 0) {
                                                long j8 = 1 + j6;
                                                if (zzgbi.zzr(j6) >= 0) {
                                                    j5 = j8;
                                                }
                                            }
                                        }
                                    }
                                }
                                jZzr = jZzr3 ^ j;
                                j5 = j7;
                            }
                            jZzr = jZzr2 ^ j2;
                        }
                        this.zzk = j5;
                        return jZzr;
                    }
                    jZzr = iZzr2 ^ 16256;
                    j5 = j6;
                    this.zzk = j5;
                    return jZzr;
                }
                i = iZzr ^ (-128);
                jZzr = i;
                this.zzk = j5;
                return jZzr;
            }
        }
        return zzw();
    }

    final long zzw() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte bZzD = zzD();
            j |= ((long) (bZzD & 127)) << i;
            if ((bZzD & 128) == 0) {
                return j;
            }
        }
        throw zzfyy.zzf();
    }

    public final int zzx() throws IOException {
        int iZzD;
        byte bZzD;
        long j = this.zzm;
        long j2 = this.zzk;
        if (j - j2 >= 4) {
            this.zzk = 4 + j2;
            iZzD = (zzgbi.zzr(j2) & 255) | ((zzgbi.zzr(1 + j2) & 255) << 8) | ((zzgbi.zzr(2 + j2) & 255) << 16);
            bZzD = zzgbi.zzr(j2 + 3);
        } else {
            iZzD = (zzD() & 255) | ((zzD() & 255) << 8) | ((zzD() & 255) << 16);
            bZzD = zzD();
        }
        return iZzD | ((bZzD & 255) << 24);
    }

    public final long zzy() throws IOException {
        long jZzD;
        byte bZzD;
        long j = this.zzm;
        long j2 = this.zzk;
        if (j - j2 >= 8) {
            this.zzk = 8 + j2;
            jZzD = (((long) zzgbi.zzr(j2)) & 255) | ((((long) zzgbi.zzr(1 + j2)) & 255) << 8) | ((((long) zzgbi.zzr(2 + j2)) & 255) << 16) | ((((long) zzgbi.zzr(3 + j2)) & 255) << 24) | ((((long) zzgbi.zzr(4 + j2)) & 255) << 32) | ((((long) zzgbi.zzr(5 + j2)) & 255) << 40) | ((((long) zzgbi.zzr(6 + j2)) & 255) << 48);
            bZzD = zzgbi.zzr(j2 + 7);
        } else {
            jZzD = (((long) zzD()) & 255) | ((((long) zzD()) & 255) << 8) | ((((long) zzD()) & 255) << 16) | ((((long) zzD()) & 255) << 24) | ((((long) zzD()) & 255) << 32) | ((((long) zzD()) & 255) << 40) | ((((long) zzD()) & 255) << 48);
            bZzD = zzD();
        }
        return jZzD | ((((long) bZzD) & 255) << 56);
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final int zzz(int i) throws zzfyy {
        if (i < 0) {
            throw zzfyy.zze();
        }
        int iZzC = i + zzC();
        int i2 = this.zzh;
        if (iZzC > i2) {
            throw zzfyy.zzd();
        }
        this.zzh = iZzC;
        zzK();
        return i2;
    }

    public final void zzE(int i) throws IOException {
        if (i < 0 || i > (((long) (this.zzf - this.zzj)) - this.zzk) + this.zzl) {
            if (i >= 0) {
                throw zzfyy.zzd();
            }
            throw zzfyy.zze();
        }
        while (i > 0) {
            if (this.zzm - this.zzk == 0) {
                zzI();
            }
            int iMin = Math.min(i, (int) (this.zzm - this.zzk));
            i -= iMin;
            this.zzk += (long) iMin;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfxo
    public final boolean zzc(int i) throws IOException {
        int iZza;
        int i2 = i & 7;
        if (i2 == 0) {
            for (int i3 = 0; i3 < 10; i3++) {
                if (zzD() >= 0) {
                    return true;
                }
            }
            throw zzfyy.zzf();
        }
        if (i2 == 1) {
            zzE(8);
            return true;
        }
        if (i2 == 2) {
            zzE(zzu());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw zzfyy.zzi();
            }
            zzE(4);
            return true;
        }
        do {
            iZza = zza();
            if (iZza == 0) {
                break;
            }
        } while (zzc(iZza));
        zzb(((i >>> 3) << 3) | 4);
        return true;
    }
}
