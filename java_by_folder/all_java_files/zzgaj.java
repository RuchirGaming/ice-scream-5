package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzgaj extends zzfxj {
    static final int[] zza = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private final int zzc;
    private final zzfxj zzd;
    private final zzfxj zze;
    private final int zzf;
    private final int zzg;

    private zzgaj(zzfxj zzfxjVar, zzfxj zzfxjVar2) {
        this.zzd = zzfxjVar;
        this.zze = zzfxjVar2;
        int iZzc = zzfxjVar.zzc();
        this.zzf = iZzc;
        this.zzc = iZzc + zzfxjVar2.zzc();
        this.zzg = Math.max(zzfxjVar.zzf(), zzfxjVar2.zzf()) + 1;
    }

    private static zzfxj zzH(zzfxj zzfxjVar, zzfxj zzfxjVar2) {
        int iZzc = zzfxjVar.zzc();
        int iZzc2 = zzfxjVar2.zzc();
        byte[] bArr = new byte[iZzc + iZzc2];
        zzfxjVar.zzy(bArr, 0, 0, iZzc);
        zzfxjVar2.zzy(bArr, 0, iZzc, iZzc2);
        return new zzfxg(bArr);
    }

    static zzfxj zzd(zzfxj zzfxjVar, zzfxj zzfxjVar2) {
        if (zzfxjVar2.zzc() == 0) {
            return zzfxjVar;
        }
        if (zzfxjVar.zzc() == 0) {
            return zzfxjVar2;
        }
        int iZzc = zzfxjVar.zzc() + zzfxjVar2.zzc();
        if (iZzc < 128) {
            return zzH(zzfxjVar, zzfxjVar2);
        }
        if (zzfxjVar instanceof zzgaj) {
            zzgaj zzgajVar = (zzgaj) zzfxjVar;
            if (zzgajVar.zze.zzc() + zzfxjVar2.zzc() < 128) {
                return new zzgaj(zzgajVar.zzd, zzH(zzgajVar.zze, zzfxjVar2));
            }
            if (zzgajVar.zzd.zzf() > zzgajVar.zze.zzf() && zzgajVar.zzg > zzfxjVar2.zzf()) {
                return new zzgaj(zzgajVar.zzd, new zzgaj(zzgajVar.zze, zzfxjVar2));
            }
        }
        return iZzc >= zzh(Math.max(zzfxjVar.zzf(), zzfxjVar2.zzf()) + 1) ? new zzgaj(zzfxjVar, zzfxjVar2) : zzgah.zza(new zzgah(null), zzfxjVar, zzfxjVar2);
    }

    static int zzh(int i) {
        int[] iArr = zza;
        int length = iArr.length;
        if (i >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i];
    }

    @Override // com.google.android.gms.internal.ads.zzfxj
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzfxj)) {
            return false;
        }
        zzfxj zzfxjVar = (zzfxj) obj;
        if (this.zzc != zzfxjVar.zzc()) {
            return false;
        }
        if (this.zzc == 0) {
            return true;
        }
        int iZzC = zzC();
        int iZzC2 = zzfxjVar.zzC();
        if (iZzC != 0 && iZzC2 != 0 && iZzC != iZzC2) {
            return false;
        }
        zzgag zzgagVar = null;
        zzgai zzgaiVar = new zzgai(this, zzgagVar);
        zzfxf zzfxfVarZza = zzgaiVar.next();
        zzgai zzgaiVar2 = new zzgai(zzfxjVar, zzgagVar);
        zzfxf zzfxfVarZza2 = zzgaiVar2.next();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int iZzc = zzfxfVarZza.zzc() - i;
            int iZzc2 = zzfxfVarZza2.zzc() - i2;
            int iMin = Math.min(iZzc, iZzc2);
            if (!(i == 0 ? zzfxfVarZza.zzh(zzfxfVarZza2, i2, iMin) : zzfxfVarZza2.zzh(zzfxfVarZza, i, iMin))) {
                return false;
            }
            i3 += iMin;
            int i4 = this.zzc;
            if (i3 >= i4) {
                if (i3 == i4) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == iZzc) {
                zzfxfVarZza = zzgaiVar.next();
                i = 0;
            } else {
                i += iMin;
                zzfxfVarZza = zzfxfVarZza;
            }
            if (iMin == iZzc2) {
                zzfxfVarZza2 = zzgaiVar2.next();
                i2 = 0;
            } else {
                i2 += iMin;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfxj, java.lang.Iterable
    public final /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
        return new zzgag(this);
    }

    @Override // com.google.android.gms.internal.ads.zzfxj
    public final byte zza(int i) {
        zzD(i, this.zzc);
        return zzb(i);
    }

    @Override // com.google.android.gms.internal.ads.zzfxj
    final byte zzb(int i) {
        int i2 = this.zzf;
        return i < i2 ? this.zzd.zzb(i) : this.zze.zzb(i - i2);
    }

    @Override // com.google.android.gms.internal.ads.zzfxj
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzfxj
    protected final void zze(byte[] bArr, int i, int i2, int i3) {
        int i4 = this.zzf;
        if (i + i3 <= i4) {
            this.zzd.zze(bArr, i, i2, i3);
        } else {
            if (i >= i4) {
                this.zze.zze(bArr, i - i4, i2, i3);
                return;
            }
            int i5 = i4 - i;
            this.zzd.zze(bArr, i, i2, i5);
            this.zze.zze(bArr, 0, i2 + i5, i3 - i5);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfxj
    protected final int zzf() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzfxj
    protected final boolean zzg() {
        return this.zzc >= zzh(this.zzg);
    }

    @Override // com.google.android.gms.internal.ads.zzfxj
    public final zzfxj zzi(int i, int i2) {
        int iZzE = zzE(i, i2, this.zzc);
        if (iZzE == 0) {
            return zzfxj.zzb;
        }
        if (iZzE == this.zzc) {
            return this;
        }
        int i3 = this.zzf;
        if (i2 <= i3) {
            return this.zzd.zzi(i, i2);
        }
        if (i >= i3) {
            return this.zze.zzi(i - i3, i2 - i3);
        }
        zzfxj zzfxjVar = this.zzd;
        return new zzgaj(zzfxjVar.zzi(i, zzfxjVar.zzc()), this.zze.zzi(0, i2 - this.zzf));
    }

    @Override // com.google.android.gms.internal.ads.zzfxj
    public final ByteBuffer zzj() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzfxj
    final void zzk(zzfwz zzfwzVar) throws IOException {
        this.zzd.zzk(zzfwzVar);
        this.zze.zzk(zzfwzVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfxj
    protected final String zzl(Charset charset) {
        return new String(zzz(), charset);
    }

    @Override // com.google.android.gms.internal.ads.zzfxj
    public final boolean zzm() {
        int iZzn = this.zzd.zzn(0, 0, this.zzf);
        zzfxj zzfxjVar = this.zze;
        return zzfxjVar.zzn(iZzn, 0, zzfxjVar.zzc()) == 0;
    }

    @Override // com.google.android.gms.internal.ads.zzfxj
    protected final int zzn(int i, int i2, int i3) {
        int i4 = this.zzf;
        if (i2 + i3 <= i4) {
            return this.zzd.zzn(i, i2, i3);
        }
        if (i2 >= i4) {
            return this.zze.zzn(i, i2 - i4, i3);
        }
        int i5 = i4 - i2;
        return this.zze.zzn(this.zzd.zzn(i, i2, i5), 0, i3 - i5);
    }

    @Override // com.google.android.gms.internal.ads.zzfxj
    protected final int zzo(int i, int i2, int i3) {
        int i4 = this.zzf;
        if (i2 + i3 <= i4) {
            return this.zzd.zzo(i, i2, i3);
        }
        if (i2 >= i4) {
            return this.zze.zzo(i, i2 - i4, i3);
        }
        int i5 = i4 - i2;
        return this.zze.zzo(this.zzd.zzo(i, i2, i5), 0, i3 - i5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzfxj
    public final zzfxo zzp() {
        ArrayList<ByteBuffer> arrayList = new ArrayList();
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        zzgai zzgaiVar = new zzgai(this, null);
        while (zzgaiVar.hasNext()) {
            arrayList.add(zzgaiVar.next().zzj());
        }
        int i = 0;
        int iRemaining = 0;
        for (ByteBuffer byteBuffer : arrayList) {
            iRemaining += byteBuffer.remaining();
            i = byteBuffer.hasArray() ? i | 1 : byteBuffer.isDirect() ? i | 2 : i | 4;
        }
        return i == 2 ? new zzfxm(arrayList, iRemaining, true, objArr2 == true ? 1 : 0) : new zzfxn(new zzfyz(arrayList), 4096, objArr == true ? 1 : 0);
    }

    @Override // com.google.android.gms.internal.ads.zzfxj
    /* JADX INFO: renamed from: zzq */
    public final zzfxe iterator() {
        return new zzgag(this);
    }

    /* synthetic */ zzgaj(zzfxj zzfxjVar, zzfxj zzfxjVar2, zzgag zzgagVar) {
        this(zzfxjVar, zzfxjVar2);
    }
}
