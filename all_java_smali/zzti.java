package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzti implements zzpr, zzqm {
    public static final zzpx zza = zztg.zza;
    private final zzahd zzb;
    private final zzahd zzc;
    private final zzahd zzd;
    private final zzahd zze;
    private final ArrayDeque<zzso> zzf;
    private final zztk zzg;
    private final List<zzxt> zzh;
    private int zzi;
    private int zzj;
    private long zzk;
    private int zzl;
    private zzahd zzm;
    private int zzn;
    private int zzo;
    private int zzp;
    private int zzq;
    private zzpu zzr;
    private zzth[] zzs;
    private long[][] zzt;
    private int zzu;
    private long zzv;
    private int zzw;
    private zzzj zzx;

    public zzti() {
        this(0);
    }

    private final void zzh() {
        this.zzi = 0;
        this.zzl = 0;
    }

    private final void zzi(long j) throws zzkr {
        zzti zztiVar;
        zzxu zzxuVar;
        zzxu zzxuVar2;
        long j2;
        zzti zztiVar2;
        zzxu zzxuVar3;
        char c;
        int i;
        zzti zztiVar3 = this;
        while (!zztiVar3.zzf.isEmpty() && zztiVar3.zzf.peek().zza == j) {
            zzso zzsoVarPop = zztiVar3.zzf.pop();
            if (zzsoVarPop.zzd == 1836019574) {
                ArrayList arrayList = new ArrayList();
                boolean z = zztiVar3.zzw == 1;
                zzqg zzqgVar = new zzqg();
                zzsp zzspVarZzc = zzsoVarPop.zzc(Atom.TYPE_udta);
                if (zzspVarZzc != null) {
                    Pair<zzxu, zzxu> pairZzb = zzsx.zzb(zzspVarZzc);
                    zzxu zzxuVar4 = (zzxu) pairZzb.first;
                    zzxu zzxuVar5 = (zzxu) pairZzb.second;
                    if (zzxuVar4 != null) {
                        zzqgVar.zza(zzxuVar4);
                    }
                    zzxuVar = zzxuVar5;
                    zzxuVar2 = zzxuVar4;
                } else {
                    zzxuVar = null;
                    zzxuVar2 = null;
                }
                zzso zzsoVarZzd = zzsoVarPop.zzd(Atom.TYPE_meta);
                zzxu zzxuVarZzc = zzsoVarZzd != null ? zzsx.zzc(zzsoVarZzd) : null;
                List<zztp> listZza = zzsx.zza(zzsoVarPop, zzqgVar, C.TIME_UNSET, null, false, z, zztf.zza);
                zzpu zzpuVar = zztiVar3.zzr;
                if (zzpuVar == null) {
                    throw null;
                }
                int size = listZza.size();
                long j3 = C.TIME_UNSET;
                long j4 = -9223372036854775807L;
                int i2 = 0;
                int size2 = -1;
                while (true) {
                    j2 = 0;
                    if (i2 >= size) {
                        break;
                    }
                    zztp zztpVar = listZza.get(i2);
                    if (zztpVar.zzb == 0) {
                        zztiVar2 = zztiVar3;
                    } else {
                        zztm zztmVar = zztpVar.zza;
                        ArrayList arrayList2 = arrayList;
                        long j5 = zztmVar.zze;
                        if (j5 == j3) {
                            j5 = zztpVar.zzh;
                        }
                        long jMax = Math.max(j4, j5);
                        zzth zzthVar = new zzth(zztmVar, zztpVar, zzpuVar.zzbi(i2, zztmVar.zzb));
                        int i3 = zztpVar.zze;
                        zzjp zzjpVarZza = zztmVar.zzf.zza();
                        zzjpVarZza.zzk(i3 + 30);
                        if (zztmVar.zzb == 2 && j5 > 0 && (i = zztpVar.zzb) > 1) {
                            zzjpVarZza.zzq(i / (j5 / 1000000.0f));
                        }
                        int i4 = zztmVar.zzb;
                        int i5 = zzte.zzb;
                        if (i4 == 1 && zzqgVar.zzb()) {
                            zzjpVarZza.zzz(zzqgVar.zza);
                            zzjpVarZza.zzA(zzqgVar.zzb);
                        }
                        int i6 = zztmVar.zzb;
                        zzxu[] zzxuVarArr = new zzxu[2];
                        zzxuVarArr[0] = zzxuVar;
                        zztiVar2 = this;
                        if (zztiVar2.zzh.isEmpty()) {
                            c = 1;
                            zzxuVar3 = null;
                        } else {
                            zzxuVar3 = new zzxu(zztiVar2.zzh);
                            c = 1;
                        }
                        zzxuVarArr[c] = zzxuVar3;
                        zzxu zzxuVar6 = new zzxu(new zzxt[0]);
                        if (i6 == 1) {
                            if (zzxuVar2 != null) {
                                zzxuVar6 = zzxuVar2;
                            }
                        } else if (i6 == 2 && zzxuVarZzc != null) {
                            for (int i7 = 0; i7 < zzxuVarZzc.zza(); i7++) {
                                zzxt zzxtVarZzb = zzxuVarZzc.zzb(i7);
                                if (zzxtVarZzb instanceof zzzh) {
                                    zzzh zzzhVar = (zzzh) zzxtVarZzb;
                                    if (MdtaMetadataEntry.KEY_ANDROID_CAPTURE_FPS.equals(zzzhVar.zza)) {
                                        zzxuVar6 = new zzxu(zzzhVar);
                                        break;
                                    }
                                }
                            }
                        }
                        for (int i8 = 0; i8 < 2; i8++) {
                            zzxuVar6 = zzxuVar6.zzc(zzxuVarArr[i8]);
                        }
                        if (zzxuVar6.zza() > 0) {
                            zzjpVarZza.zzi(zzxuVar6);
                        }
                        zzthVar.zzc.zza(zzjpVarZza.zzD());
                        if (zztmVar.zzb == 2 && size2 == -1) {
                            size2 = arrayList2.size();
                        }
                        arrayList = arrayList2;
                        arrayList.add(zzthVar);
                        j4 = jMax;
                    }
                    i2++;
                    zztiVar3 = zztiVar2;
                    listZza = listZza;
                    size = size;
                    j3 = C.TIME_UNSET;
                }
                zztiVar = zztiVar3;
                zztiVar.zzu = size2;
                zztiVar.zzv = j4;
                zzth[] zzthVarArr = (zzth[]) arrayList.toArray(new zzth[0]);
                zztiVar.zzs = zzthVarArr;
                int length = zzthVarArr.length;
                long[][] jArr = new long[length][];
                int[] iArr = new int[length];
                long[] jArr2 = new long[length];
                boolean[] zArr = new boolean[length];
                for (int i9 = 0; i9 < zzthVarArr.length; i9++) {
                    jArr[i9] = new long[zzthVarArr[i9].zzb.zzb];
                    jArr2[i9] = zzthVarArr[i9].zzb.zzf[0];
                }
                int i10 = 0;
                while (i10 < zzthVarArr.length) {
                    long j6 = Long.MAX_VALUE;
                    int i11 = -1;
                    for (int i12 = 0; i12 < zzthVarArr.length; i12++) {
                        if (!zArr[i12]) {
                            long j7 = jArr2[i12];
                            if (j7 <= j6) {
                                i11 = i12;
                                j6 = j7;
                            }
                        }
                    }
                    int i13 = iArr[i11];
                    long[] jArr3 = jArr[i11];
                    jArr3[i13] = j2;
                    zztp zztpVar2 = zzthVarArr[i11].zzb;
                    j2 += (long) zztpVar2.zzd[i13];
                    int i14 = i13 + 1;
                    iArr[i11] = i14;
                    if (i14 < jArr3.length) {
                        jArr2[i11] = zztpVar2.zzf[i14];
                    } else {
                        zArr[i11] = true;
                        i10++;
                    }
                }
                zztiVar.zzt = jArr;
                zzpuVar.zzbj();
                zzpuVar.zzbk(zztiVar);
                zztiVar.zzf.clear();
                zztiVar.zzi = 2;
            } else {
                zztiVar = zztiVar3;
                if (!zztiVar.zzf.isEmpty()) {
                    zztiVar.zzf.peek().zzb(zzsoVarPop);
                }
            }
            zztiVar3 = zztiVar;
        }
        if (zztiVar3.zzi != 2) {
            zzh();
        }
    }

    private static long zzj(zztp zztpVar, long j, long j2) {
        int iZzk = zzk(zztpVar, j);
        return iZzk == -1 ? j2 : Math.min(zztpVar.zzc[iZzk], j2);
    }

    private static int zzk(zztp zztpVar, long j) {
        int iZza = zztpVar.zza(j);
        return iZza == -1 ? zztpVar.zzb(j) : iZza;
    }

    private static int zzl(int i) {
        if (i != 1751476579) {
            return i != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.zzqm
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzqm
    public final long zzc() {
        return this.zzv;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final boolean zzd(zzps zzpsVar) throws IOException {
        return zztl.zzb(zzpsVar, false);
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zze(zzpu zzpuVar) {
        this.zzr = zzpuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zzg(long j, long j2) {
        this.zzf.clear();
        this.zzl = 0;
        this.zzn = -1;
        this.zzo = 0;
        this.zzp = 0;
        this.zzq = 0;
        if (j == 0) {
            zzh();
            return;
        }
        zzth[] zzthVarArr = this.zzs;
        if (zzthVarArr != null) {
            for (zzth zzthVar : zzthVarArr) {
                zztp zztpVar = zzthVar.zzb;
                int iZza = zztpVar.zza(j2);
                if (iZza == -1) {
                    iZza = zztpVar.zzb(j2);
                }
                zzthVar.zzd = iZza;
            }
        }
    }

    public zzti(int i) {
        this.zzi = 0;
        this.zzg = new zztk();
        this.zzh = new ArrayList();
        this.zze = new zzahd(16);
        this.zzf = new ArrayDeque<>();
        this.zzb = new zzahd(zzagv.zza);
        this.zzc = new zzahd(4);
        this.zzd = new zzahd();
        this.zzn = -1;
    }

    @Override // com.google.android.gms.internal.ads.zzqm
    public final zzqk zzb(long j) {
        long j2;
        long j3;
        int iZzb;
        zzth[] zzthVarArr = this.zzs;
        if (zzthVarArr == null) {
            throw null;
        }
        if (zzthVarArr.length == 0) {
            zzqn zzqnVar = zzqn.zza;
            return new zzqk(zzqnVar, zzqnVar);
        }
        int i = this.zzu;
        long jZzj = -1;
        if (i != -1) {
            zztp zztpVar = zzthVarArr[i].zzb;
            int iZzk = zzk(zztpVar, j);
            if (iZzk == -1) {
                zzqn zzqnVar2 = zzqn.zza;
                return new zzqk(zzqnVar2, zzqnVar2);
            }
            long j4 = zztpVar.zzf[iZzk];
            j2 = zztpVar.zzc[iZzk];
            if (j4 >= j || iZzk >= zztpVar.zzb - 1 || (iZzb = zztpVar.zzb(j)) == -1 || iZzb == iZzk) {
                j3 = -9223372036854775807L;
            } else {
                j3 = zztpVar.zzf[iZzb];
                jZzj = zztpVar.zzc[iZzb];
            }
            j = j4;
        } else {
            j2 = Long.MAX_VALUE;
            j3 = -9223372036854775807L;
        }
        int i2 = 0;
        while (true) {
            zzth[] zzthVarArr2 = this.zzs;
            if (i2 >= zzthVarArr2.length) {
                break;
            }
            if (i2 != this.zzu) {
                zztp zztpVar2 = zzthVarArr2[i2].zzb;
                long jZzj2 = zzj(zztpVar2, j, j2);
                if (j3 != C.TIME_UNSET) {
                    jZzj = zzj(zztpVar2, j3, jZzj);
                }
                j2 = jZzj2;
            }
            i2++;
        }
        zzqn zzqnVar3 = new zzqn(j, j2);
        return j3 == C.TIME_UNSET ? new zzqk(zzqnVar3, zzqnVar3) : new zzqk(zzqnVar3, new zzqn(j3, jZzj));
    }

    /* JADX WARN: Code duplicated, block: B:252:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code duplicated, block: B:33:0x0087  */
    @Override // com.google.android.gms.internal.ads.zzpr
    public final int zzf(zzps zzpsVar, zzqj zzqjVar) throws IOException {
        boolean z;
        boolean z2;
        zzso zzsoVarPeek;
        while (true) {
            int i = this.zzi;
            if (i == 0) {
                if (this.zzl == 0) {
                    if (!zzpsVar.zzb(this.zze.zzi(), 0, 8, true)) {
                        return -1;
                    }
                    this.zzl = 8;
                    this.zze.zzh(0);
                    this.zzk = this.zze.zzt();
                    this.zzj = this.zze.zzv();
                }
                long j = this.zzk;
                if (j == 1) {
                    zzpsVar.zzc(this.zze.zzi(), 8, 8);
                    this.zzl += 8;
                    this.zzk = this.zze.zzD();
                } else if (j == 0) {
                    long jZzo = zzpsVar.zzo();
                    if (jZzo == -1 && (zzsoVarPeek = this.zzf.peek()) != null) {
                        jZzo = zzsoVarPeek.zza;
                    }
                    if (jZzo != -1) {
                        this.zzk = (jZzo - zzpsVar.zzn()) + ((long) this.zzl);
                    }
                }
                long j2 = this.zzk;
                int i2 = this.zzl;
                if (j2 < i2) {
                    throw new zzkr("Atom size less than header length (unsupported).");
                }
                int i3 = this.zzj;
                if (i3 == 1836019574 || i3 == 1953653099 || i3 == 1835297121 || i3 == 1835626086 || i3 == 1937007212 || i3 == 1701082227 || i3 == 1835365473) {
                    long jZzn = zzpsVar.zzn();
                    long j3 = this.zzk;
                    long j4 = this.zzl;
                    long j5 = (jZzn + j3) - j4;
                    if (j3 != j4 && this.zzj == 1835365473) {
                        this.zzd.zza(8);
                        zzpsVar.zzi(this.zzd.zzi(), 0, 8);
                        zzsx.zzd(this.zzd);
                        zzpsVar.zzf(this.zzd.zzg());
                        zzpsVar.zzl();
                    }
                    this.zzf.push(new zzso(this.zzj, j5));
                    if (this.zzk == this.zzl) {
                        zzi(j5);
                    } else {
                        zzh();
                    }
                } else if (i3 == 1835296868 || i3 == 1836476516 || i3 == 1751411826 || i3 == 1937011556 || i3 == 1937011827 || i3 == 1937011571 || i3 == 1668576371 || i3 == 1701606260 || i3 == 1937011555 || i3 == 1937011578 || i3 == 1937013298 || i3 == 1937007471 || i3 == 1668232756 || i3 == 1953196132 || i3 == 1718909296 || i3 == 1969517665 || i3 == 1801812339 || i3 == 1768715124) {
                    zzafs.zzd(i2 == 8);
                    zzafs.zzd(this.zzk <= 2147483647L);
                    zzahd zzahdVar = new zzahd((int) this.zzk);
                    System.arraycopy(this.zze.zzi(), 0, zzahdVar.zzi(), 0, 8);
                    this.zzm = zzahdVar;
                    this.zzi = 1;
                } else {
                    long jZzn2 = zzpsVar.zzn();
                    long j6 = this.zzl;
                    long j7 = jZzn2 - j6;
                    if (this.zzj == 1836086884) {
                        this.zzx = new zzzj(0L, j7, C.TIME_UNSET, j7 + j6, this.zzk - j6);
                    }
                    this.zzm = null;
                    this.zzi = 1;
                }
            } else {
                if (i != 1) {
                    long jZzn3 = zzpsVar.zzn();
                    if (this.zzn == -1) {
                        long j8 = Long.MAX_VALUE;
                        long j9 = Long.MAX_VALUE;
                        long j10 = Long.MAX_VALUE;
                        int i4 = -1;
                        boolean z3 = true;
                        boolean z4 = true;
                        int i5 = -1;
                        for (int i6 = 0; i6 < ((zzth[]) zzaht.zzd(this.zzs)).length; i6++) {
                            zzth zzthVar = this.zzs[i6];
                            int i7 = zzthVar.zzd;
                            zztp zztpVar = zzthVar.zzb;
                            if (i7 != zztpVar.zzb) {
                                long j11 = zztpVar.zzc[i7];
                                long j12 = ((long[][]) zzaht.zzd(this.zzt))[i6][i7];
                                long j13 = j11 - jZzn3;
                                boolean z5 = j13 < 0 || j13 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                                if (z5) {
                                    z = z4;
                                } else {
                                    if (z4) {
                                        i4 = i6;
                                        z4 = z5;
                                        j9 = j13;
                                        j10 = j12;
                                    } else {
                                        z = false;
                                    }
                                    if (j12 < j8) {
                                        i5 = i6;
                                        z3 = z5;
                                        j8 = j12;
                                    }
                                }
                                if (z5 != z || j13 >= j9) {
                                    z4 = z;
                                } else {
                                    i4 = i6;
                                    z4 = z5;
                                    j9 = j13;
                                    j10 = j12;
                                }
                                if (j12 < j8) {
                                    i5 = i6;
                                    z3 = z5;
                                    j8 = j12;
                                }
                            }
                        }
                        int i8 = (j8 == Long.MAX_VALUE || !z3 || j10 < j8 + 10485760) ? i4 : i5;
                        this.zzn = i8;
                        if (i8 == -1) {
                            return -1;
                        }
                    }
                    zzth zzthVar2 = ((zzth[]) zzaht.zzd(this.zzs))[this.zzn];
                    zzqq zzqqVar = zzthVar2.zzc;
                    int i9 = zzthVar2.zzd;
                    zztp zztpVar2 = zzthVar2.zzb;
                    long j14 = zztpVar2.zzc[i9];
                    int i10 = zztpVar2.zzd[i9];
                    long j15 = (j14 - jZzn3) + ((long) this.zzo);
                    if (j15 < 0 || j15 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                        zzqjVar.zza = j14;
                        return 1;
                    }
                    if (zzthVar2.zza.zzg == 1) {
                        j15 += 8;
                        i10 -= 8;
                    }
                    zzpsVar.zzf((int) j15);
                    zztm zztmVar = zzthVar2.zza;
                    if (zztmVar.zzj == 0) {
                        if (MimeTypes.AUDIO_AC4.equals(zztmVar.zzf.zzl)) {
                            if (this.zzp == 0) {
                                zzma.zzb(i10, this.zzd);
                                zzqo.zzb(zzqqVar, this.zzd, 7);
                                this.zzp += 7;
                            }
                            i10 += 7;
                        }
                        while (true) {
                            int i11 = this.zzp;
                            if (i11 >= i10) {
                                break;
                            }
                            int iZza = zzqo.zza(zzqqVar, zzpsVar, i10 - i11, false);
                            this.zzo += iZza;
                            this.zzp += iZza;
                            this.zzq -= iZza;
                        }
                    } else {
                        byte[] bArrZzi = this.zzc.zzi();
                        bArrZzi[0] = 0;
                        bArrZzi[1] = 0;
                        bArrZzi[2] = 0;
                        int i12 = zzthVar2.zza.zzj;
                        int i13 = 4 - i12;
                        while (this.zzp < i10) {
                            int i14 = this.zzq;
                            if (i14 == 0) {
                                zzpsVar.zzc(bArrZzi, i13, i12);
                                this.zzo += i12;
                                this.zzc.zzh(0);
                                int iZzv = this.zzc.zzv();
                                if (iZzv < 0) {
                                    throw new zzkr("Invalid NAL length");
                                }
                                this.zzq = iZzv;
                                this.zzb.zzh(0);
                                zzqo.zzb(zzqqVar, this.zzb, 4);
                                this.zzp += 4;
                                i10 += i13;
                            } else {
                                int iZza2 = zzqo.zza(zzqqVar, zzpsVar, i14, false);
                                this.zzo += iZza2;
                                this.zzp += iZza2;
                                this.zzq -= iZza2;
                            }
                        }
                    }
                    zztp zztpVar3 = zzthVar2.zzb;
                    zzqqVar.zzd(zztpVar3.zzf[i9], zztpVar3.zzg[i9], i10, 0, null);
                    zzthVar2.zzd++;
                    this.zzn = -1;
                    this.zzo = 0;
                    this.zzp = 0;
                    this.zzq = 0;
                    return 0;
                }
                long j16 = this.zzk - ((long) this.zzl);
                long jZzn4 = zzpsVar.zzn() + j16;
                zzahd zzahdVar2 = this.zzm;
                if (zzahdVar2 != null) {
                    zzpsVar.zzc(zzahdVar2.zzi(), this.zzl, (int) j16);
                    if (this.zzj == 1718909296) {
                        zzahdVar2.zzh(8);
                        int iZzl = zzl(zzahdVar2.zzv());
                        if (iZzl == 0) {
                            zzahdVar2.zzk(4);
                            do {
                                if (zzahdVar2.zzd() <= 0) {
                                    iZzl = 0;
                                    break;
                                }
                                iZzl = zzl(zzahdVar2.zzv());
                            } while (iZzl == 0);
                        }
                        this.zzw = iZzl;
                    } else if (!this.zzf.isEmpty()) {
                        this.zzf.peek().zza(new zzsp(this.zzj, zzahdVar2));
                    }
                } else {
                    if (j16 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                        zzpsVar.zzf((int) j16);
                    } else {
                        zzqjVar.zza = zzpsVar.zzn() + j16;
                        z2 = true;
                    }
                    zzi(jZzn4);
                    if (z2 && this.zzi != 2) {
                        return 1;
                    }
                }
                z2 = false;
                zzi(jZzn4);
                if (z2) {
                    continue;
                }
            }
        }
    }
}
