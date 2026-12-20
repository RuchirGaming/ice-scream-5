package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzuv implements zzut {
    private static final double[] zzc = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private String zza;
    private zzqq zzb;
    private final zzwi zzd;
    private final zzahd zze;
    private final zzvi zzf;
    private final boolean[] zzg;
    private final zzuu zzh;
    private long zzi;
    private boolean zzj;
    private boolean zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private boolean zzp;
    private boolean zzq;

    public zzuv() {
        this(null);
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zza() {
        zzagv.zze(this.zzg);
        this.zzh.zza();
        zzvi zzviVar = this.zzf;
        if (zzviVar != null) {
            zzviVar.zza();
        }
        this.zzi = 0L;
        this.zzj = false;
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzb(zzpu zzpuVar, zzwf zzwfVar) {
        zzwfVar.zza();
        this.zza = zzwfVar.zzc();
        this.zzb = zzpuVar.zzbi(zzwfVar.zzb(), 2);
        zzwi zzwiVar = this.zzd;
        if (zzwiVar != null) {
            zzwiVar.zza(zzpuVar, zzwfVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzc(long j, int i) {
        this.zzm = j;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x010e  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzd(zzahd zzahdVar) {
        int i;
        float f;
        int i2;
        float f2;
        int i3;
        long j;
        zzafs.zzf(this.zzb);
        int iZzg = zzahdVar.zzg();
        int iZze = zzahdVar.zze();
        byte[] bArrZzi = zzahdVar.zzi();
        this.zzi += (long) zzahdVar.zzd();
        zzqo.zzb(this.zzb, zzahdVar, zzahdVar.zzd());
        while (true) {
            int iZzd = zzagv.zzd(bArrZzi, iZzg, iZze, this.zzg);
            if (iZzd == iZze) {
                if (!this.zzk) {
                    this.zzh.zzc(bArrZzi, iZzg, iZze);
                }
                zzvi zzviVar = this.zzf;
                if (zzviVar != null) {
                    zzviVar.zzd(bArrZzi, iZzg, iZze);
                    return;
                }
                return;
            }
            int i4 = iZzd + 3;
            int i5 = zzahdVar.zzi()[i4] & 255;
            int i6 = iZzd - iZzg;
            if (!this.zzk) {
                if (i6 > 0) {
                    this.zzh.zzc(bArrZzi, iZzg, iZzd);
                }
                if (this.zzh.zzb(i5, i6 < 0 ? -i6 : 0)) {
                    zzuu zzuuVar = this.zzh;
                    String str = this.zza;
                    if (str == null) {
                        throw null;
                    }
                    byte[] bArrCopyOf = Arrays.copyOf(zzuuVar.zzc, zzuuVar.zza);
                    byte b = bArrCopyOf[4];
                    int i7 = bArrCopyOf[5] & 255;
                    int i8 = ((b & 255) << 4) | (i7 >> 4);
                    int i9 = ((i7 & 15) << 8) | (bArrCopyOf[6] & 255);
                    int i10 = (bArrCopyOf[7] & 240) >> 4;
                    if (i10 == 2) {
                        f = i9 * 4;
                        i2 = i8 * 3;
                    } else if (i10 != 3) {
                        if (i10 != 4) {
                            f2 = 1.0f;
                        } else {
                            f = i9 * 121;
                            i2 = i8 * 100;
                        }
                        zzjp zzjpVar = new zzjp();
                        zzjpVar.zza(str);
                        zzjpVar.zzj(MimeTypes.VIDEO_MPEG2);
                        zzjpVar.zzo(i8);
                        zzjpVar.zzp(i9);
                        zzjpVar.zzs(f2);
                        zzjpVar.zzl(Collections.singletonList(bArrCopyOf));
                        zzjq zzjqVarZzD = zzjpVar.zzD();
                        i3 = (bArrCopyOf[7] & Ascii.SI) - 1;
                        if (i3 >= 0 || i3 >= 8) {
                            j = 0;
                        } else {
                            double d = zzc[i3];
                            byte b2 = bArrCopyOf[zzuuVar.zzb + 9];
                            int i11 = (b2 & 96) >> 5;
                            int i12 = b2 & Ascii.US;
                            if (i11 != i12) {
                                double d2 = i11;
                                Double.isNaN(d2);
                                double d3 = i12 + 1;
                                Double.isNaN(d3);
                                d *= (d2 + 1.0d) / d3;
                            }
                            j = (long) (1000000.0d / d);
                        }
                        Pair pairCreate = Pair.create(zzjqVarZzD, Long.valueOf(j));
                        this.zzb.zza((zzjq) pairCreate.first);
                        this.zzl = ((Long) pairCreate.second).longValue();
                        this.zzk = true;
                    } else {
                        f = i9 * 16;
                        i2 = i8 * 9;
                    }
                    f2 = f / i2;
                    zzjp zzjpVar2 = new zzjp();
                    zzjpVar2.zza(str);
                    zzjpVar2.zzj(MimeTypes.VIDEO_MPEG2);
                    zzjpVar2.zzo(i8);
                    zzjpVar2.zzp(i9);
                    zzjpVar2.zzs(f2);
                    zzjpVar2.zzl(Collections.singletonList(bArrCopyOf));
                    zzjq zzjqVarZzD2 = zzjpVar2.zzD();
                    i3 = (bArrCopyOf[7] & Ascii.SI) - 1;
                    if (i3 >= 0) {
                        j = 0;
                    } else {
                        j = 0;
                    }
                    Pair pairCreate2 = Pair.create(zzjqVarZzD2, Long.valueOf(j));
                    this.zzb.zza((zzjq) pairCreate2.first);
                    this.zzl = ((Long) pairCreate2.second).longValue();
                    this.zzk = true;
                }
            }
            zzvi zzviVar2 = this.zzf;
            if (zzviVar2 != null) {
                if (i6 > 0) {
                    zzviVar2.zzd(bArrZzi, iZzg, iZzd);
                    i = 0;
                } else {
                    i = -i6;
                }
                if (this.zzf.zze(i)) {
                    zzvi zzviVar3 = this.zzf;
                    int iZza = zzagv.zza(zzviVar3.zza, zzviVar3.zzb);
                    zzahd zzahdVar2 = this.zze;
                    int i13 = zzaht.zza;
                    zzahdVar2.zzb(this.zzf.zza, iZza);
                    this.zzd.zzb(this.zzo, this.zze);
                }
                if (i5 == 178) {
                    if (zzahdVar.zzi()[iZzd + 2] == 1) {
                        this.zzf.zzc(178);
                    }
                    i5 = 178;
                }
            }
            if (i5 == 0 || i5 == 179) {
                int i14 = iZze - iZzd;
                if (this.zzj && this.zzq && this.zzk) {
                    this.zzb.zzd(this.zzo, this.zzp ? 1 : 0, ((int) (this.zzi - this.zzn)) - i14, i14, null);
                }
                boolean z = this.zzj;
                if (!z || this.zzq) {
                    this.zzn = this.zzi - ((long) i14);
                    long j2 = this.zzm;
                    if (j2 == C.TIME_UNSET) {
                        j2 = z ? this.zzo + this.zzl : 0L;
                    }
                    this.zzo = j2;
                    this.zzp = false;
                    this.zzm = C.TIME_UNSET;
                    this.zzj = true;
                }
                this.zzq = i5 == 0;
            } else if (i5 == 184) {
                this.zzp = true;
            }
            iZzg = i4;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zze() {
    }

    zzuv(zzwi zzwiVar) {
        zzahd zzahdVar;
        this.zzd = zzwiVar;
        this.zzg = new boolean[4];
        this.zzh = new zzuu(128);
        if (zzwiVar != null) {
            this.zzf = new zzvi(178, 128);
            zzahdVar = new zzahd();
        } else {
            zzahdVar = null;
            this.zzf = null;
        }
        this.zze = zzahdVar;
    }
}
