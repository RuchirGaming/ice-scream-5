package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.ironsource.sdk.constants.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzjb extends zzhu implements zzif {
    private zzaca zzA;
    final zzadq zzb;
    final zzkx zzc;
    private final zzlg[] zzd;
    private final zzadp zze;
    private final zzagf zzf;
    private final zzjj zzg;
    private final zzjl zzh;
    private final zzagl<zzky> zzi;
    private final CopyOnWriteArraySet<zzie> zzj;
    private final zzln zzk;
    private final List<zzja> zzl;
    private final boolean zzm;
    private final zzaau zzn;
    private final Looper zzo;
    private final zzadx zzp;
    private final zzaft zzq;
    private int zzr;
    private int zzs;
    private boolean zzt;
    private int zzu;
    private zzlj zzv;
    private zzkx zzw;
    private zzks zzx;
    private int zzy;
    private long zzz;

    public zzjb(zzlg[] zzlgVarArr, zzadp zzadpVar, zzaau zzaauVar, zzchd zzchdVar, zzadx zzadxVar, zzlr zzlrVar, boolean z, zzlj zzljVar, zzhz zzhzVar, long j, boolean z2, zzaft zzaftVar, Looper looper, zzla zzlaVar, zzkx zzkxVar, byte[] bArr) {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = zzaht.zze;
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 30 + String.valueOf(str).length());
        sb.append("Init ");
        sb.append(hexString);
        sb.append(" [ExoPlayerLib/2.13.2] [");
        sb.append(str);
        sb.append(Constants.RequestParameters.RIGHT_BRACKETS);
        Log.i("ExoPlayerImpl", sb.toString());
        this.zzd = zzlgVarArr;
        if (zzadpVar == null) {
            throw null;
        }
        this.zze = zzadpVar;
        this.zzn = zzaauVar;
        this.zzp = zzadxVar;
        this.zzm = true;
        this.zzv = zzljVar;
        this.zzo = looper;
        this.zzq = zzaftVar;
        this.zzi = new zzagl<>(looper, zzaftVar, new zzagj(this) { // from class: com.google.android.gms.internal.ads.zzih
            private final zzla zza;

            {
                this.zza = this;
            }
        });
        this.zzj = new CopyOnWriteArraySet<>();
        this.zzl = new ArrayList();
        this.zzA = new zzaca(0);
        this.zzb = new zzadq(new zzli[2], new zzacs[2], null, null);
        this.zzk = new zzln();
        zzkw zzkwVar = new zzkw();
        zzkwVar.zzc(1, 2, 8, 9, 10, 11, 12, 13, 14);
        zzkwVar.zzd(zzkxVar);
        this.zzc = zzkwVar.zze();
        zzkw zzkwVar2 = new zzkw();
        zzkwVar2.zzd(this.zzc);
        zzkwVar2.zza(3);
        zzkwVar2.zza(7);
        this.zzw = zzkwVar2.zze();
        this.zzy = -1;
        this.zzf = zzaftVar.zza(looper, null);
        this.zzg = new zzjj(this) { // from class: com.google.android.gms.internal.ads.zzis
            private final zzjb zza;

            {
                this.zza = this;
            }

            @Override // com.google.android.gms.internal.ads.zzjj
            public final void zza(zzji zzjiVar) {
                this.zza.zzr(zzjiVar);
            }
        };
        this.zzx = zzks.zza(this.zzb);
        this.zzh = new zzjl(zzlgVarArr, zzadpVar, this.zzb, zzchdVar, zzadxVar, 0, false, null, zzljVar, zzhzVar, 500L, false, looper, zzaftVar, this.zzg, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zzA(zzks zzksVar) {
        return zzksVar.zze == 3 && zzksVar.zzl && zzksVar.zzm == 0;
    }

    private final int zzt() {
        if (this.zzx.zza.zzt()) {
            return this.zzy;
        }
        zzks zzksVar = this.zzx;
        return zzksVar.zza.zzf(zzksVar.zzb.zza, this.zzk).zzc;
    }

    private final long zzu(zzks zzksVar) {
        if (zzksVar.zza.zzt()) {
            return zzhx.zzb(this.zzz);
        }
        if (zzksVar.zzb.zzb()) {
            return zzksVar.zzs;
        }
        zzlq zzlqVar = zzksVar.zza;
        zzaaj zzaajVar = zzksVar.zzb;
        long j = zzksVar.zzs;
        zzz(zzlqVar, zzaajVar, j);
        return j;
    }

    private final void zzv(final zzks zzksVar, final int i, final int i2, boolean z, boolean z2, final int i3, long j, int i4) {
        Pair pair;
        int i5;
        boolean z3;
        int i6;
        Object obj;
        Object obj2;
        int i7;
        long jZzw;
        long jZzw2;
        Object obj3;
        Object obj4;
        int iZzh;
        zzks zzksVar2 = this.zzx;
        this.zzx = zzksVar;
        boolean z4 = !zzksVar2.zza.equals(zzksVar.zza);
        zzlq zzlqVar = zzksVar2.zza;
        zzlq zzlqVar2 = zzksVar.zza;
        if (zzlqVar2.zzt() && zzlqVar.zzt()) {
            pair = new Pair(false, -1);
        } else if (zzlqVar2.zzt() != zzlqVar.zzt()) {
            pair = new Pair(true, 3);
        } else {
            Object obj5 = zzlqVar.zze(zzlqVar.zzf(zzksVar2.zzb.zza, this.zzk).zzc, this.zza, 0L).zzb;
            Object obj6 = zzlqVar2.zze(zzlqVar2.zzf(zzksVar.zzb.zza, this.zzk).zzc, this.zza, 0L).zzb;
            int i8 = this.zza.zzo;
            if (obj5.equals(obj6)) {
                pair = (z2 && i3 == 0 && zzlqVar2.zzh(zzksVar.zzb.zza) == i8) ? new Pair(true, 0) : new Pair(false, -1);
            } else {
                if (z2 && i3 == 0) {
                    i5 = 1;
                } else if (z2 && i3 == 1) {
                    i5 = 2;
                } else {
                    if (!z4) {
                        throw new IllegalStateException();
                    }
                    i5 = 3;
                }
                pair = new Pair(true, Integer.valueOf(i5));
            }
        }
        boolean zBooleanValue = ((Boolean) pair.first).booleanValue();
        final int iIntValue = ((Integer) pair.second).intValue();
        if (!zzksVar2.zza.equals(zzksVar.zza)) {
            this.zzi.zzc(0, new zzagi(zzksVar, i) { // from class: com.google.android.gms.internal.ads.zziv
                private final zzks zza;

                {
                    this.zza = zzksVar;
                }

                @Override // com.google.android.gms.internal.ads.zzagi
                public final void zza(Object obj7) {
                    zzks zzksVar3 = this.zza;
                    if (zzksVar3.zza.zzr() == 1) {
                        Object obj8 = zzksVar3.zza.zze(0, new zzlp(), 0L).zzd;
                    }
                    zzlq zzlqVar3 = zzksVar3.zza;
                }
            });
        }
        if (z2) {
            zzln zzlnVar = new zzln();
            if (zzksVar2.zza.zzt()) {
                i6 = i4;
                obj = null;
                obj2 = null;
                i7 = -1;
            } else {
                Object obj7 = zzksVar2.zzb.zza;
                zzksVar2.zza.zzf(obj7, zzlnVar);
                int i9 = zzlnVar.zzc;
                int iZzh2 = zzksVar2.zza.zzh(obj7);
                obj2 = obj7;
                i6 = i9;
                obj = zzksVar2.zza.zze(i9, this.zza, 0L).zzb;
                i7 = iZzh2;
            }
            if (i3 == 0) {
                jZzw = zzlnVar.zzd;
                if (zzksVar2.zzb.zzb()) {
                    zzaaj zzaajVar = zzksVar2.zzb;
                    zzlnVar.zzg(zzaajVar.zzb, zzaajVar.zzc);
                    jZzw = -9223372036854775807L;
                    jZzw2 = zzw(zzksVar2);
                } else {
                    if (zzksVar2.zzb.zze != -1 && this.zzx.zzb.zzb()) {
                        jZzw = zzw(this.zzx);
                    }
                    jZzw2 = jZzw;
                }
            } else if (zzksVar2.zzb.zzb()) {
                jZzw = zzksVar2.zzs;
                jZzw2 = zzw(zzksVar2);
            } else {
                jZzw = zzksVar2.zzs;
                jZzw2 = jZzw;
            }
            long jZza = zzhx.zza(jZzw);
            zzaaj zzaajVar2 = zzksVar2.zzb;
            final zzkz zzkzVar = new zzkz(obj, i6, obj2, i7, jZza, zzhx.zza(jZzw2), zzaajVar2.zzb, zzaajVar2.zzc);
            int iZzl = zzl();
            if (this.zzx.zza.zzt()) {
                obj3 = null;
                obj4 = null;
                iZzh = -1;
            } else {
                zzks zzksVar3 = this.zzx;
                Object obj8 = zzksVar3.zzb.zza;
                zzksVar3.zza.zzf(obj8, this.zzk);
                iZzh = this.zzx.zza.zzh(obj8);
                obj4 = obj8;
                obj3 = this.zzx.zza.zze(iZzl, this.zza, 0L).zzb;
            }
            long jZza2 = zzhx.zza(j);
            long jZza3 = this.zzx.zzb.zzb() ? zzhx.zza(zzw(this.zzx)) : jZza2;
            zzaaj zzaajVar3 = this.zzx.zzb;
            final zzkz zzkzVar2 = new zzkz(obj3, iZzl, obj4, iZzh, jZza2, jZza3, zzaajVar3.zzb, zzaajVar3.zzc);
            this.zzi.zzc(12, new zzagi(i3, zzkzVar, zzkzVar2) { // from class: com.google.android.gms.internal.ads.zziw
                private final zzkz zza;
                private final zzkz zzb;

                {
                    this.zza = zzkzVar;
                    this.zzb = zzkzVar2;
                }

                @Override // com.google.android.gms.internal.ads.zzagi
                public final void zza(Object obj9) {
                }
            });
        }
        if (zBooleanValue) {
            final zzkd zzkdVar = zzksVar.zza.zzt() ? null : zzksVar.zza.zze(zzksVar.zza.zzf(zzksVar.zzb.zza, this.zzk).zzc, this.zza, 0L).zzc;
            this.zzi.zzc(1, new zzagi(zzkdVar, iIntValue) { // from class: com.google.android.gms.internal.ads.zzix
                private final zzkd zza;

                {
                    this.zza = zzkdVar;
                }

                @Override // com.google.android.gms.internal.ads.zzagi
                public final void zza(Object obj9) {
                }
            });
        }
        zzid zzidVar = zzksVar2.zzf;
        zzid zzidVar2 = zzksVar.zzf;
        if (zzidVar != zzidVar2 && zzidVar2 != null) {
            this.zzi.zzc(11, new zzagi(zzksVar) { // from class: com.google.android.gms.internal.ads.zziy
                private final zzks zza;

                {
                    this.zza = zzksVar;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.android.gms.internal.ads.zzagi
                public final void zza(Object obj9) {
                    obj9.zzg(this.zza.zzf);
                }
            });
        }
        zzadq zzadqVar = zzksVar2.zzi;
        zzadq zzadqVar2 = zzksVar.zzi;
        if (zzadqVar != zzadqVar2) {
            this.zze.zzi(zzadqVar2.zzc);
            final zzadk zzadkVar = new zzadk(zzksVar.zzi.zzd, null);
            this.zzi.zzc(2, new zzagi(zzksVar, zzadkVar) { // from class: com.google.android.gms.internal.ads.zziz
                private final zzks zza;
                private final zzadk zzb;

                {
                    this.zza = zzksVar;
                    this.zzb = zzadkVar;
                }

                @Override // com.google.android.gms.internal.ads.zzagi
                public final void zza(Object obj9) {
                    zzach zzachVar = this.zza.zzh;
                }
            });
        }
        if (!zzksVar2.zzj.equals(zzksVar.zzj)) {
            this.zzi.zzc(3, new zzagi(zzksVar) { // from class: com.google.android.gms.internal.ads.zzii
                private final zzks zza;

                {
                    this.zza = zzksVar;
                }

                @Override // com.google.android.gms.internal.ads.zzagi
                public final void zza(Object obj9) {
                    List<zzxu> list = this.zza.zzj;
                }
            });
        }
        if (zzksVar2.zzg != zzksVar.zzg) {
            this.zzi.zzc(4, new zzagi(zzksVar) { // from class: com.google.android.gms.internal.ads.zzij
                private final zzks zza;

                {
                    this.zza = zzksVar;
                }

                @Override // com.google.android.gms.internal.ads.zzagi
                public final void zza(Object obj9) {
                    boolean z5 = this.zza.zzg;
                }
            });
        }
        if (zzksVar2.zze != zzksVar.zze || zzksVar2.zzl != zzksVar.zzl) {
            this.zzi.zzc(-1, new zzagi(zzksVar) { // from class: com.google.android.gms.internal.ads.zzik
                private final zzks zza;

                {
                    this.zza = zzksVar;
                }

                @Override // com.google.android.gms.internal.ads.zzagi
                public final void zza(Object obj9) {
                    zzks zzksVar4 = this.zza;
                    boolean z5 = zzksVar4.zzl;
                    int i10 = zzksVar4.zze;
                }
            });
        }
        if (zzksVar2.zze != zzksVar.zze) {
            this.zzi.zzc(5, new zzagi(zzksVar) { // from class: com.google.android.gms.internal.ads.zzil
                private final zzks zza;

                {
                    this.zza = zzksVar;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.android.gms.internal.ads.zzagi
                public final void zza(Object obj9) {
                    obj9.zzf(this.zza.zze);
                }
            });
        }
        if (zzksVar2.zzl != zzksVar.zzl) {
            this.zzi.zzc(6, new zzagi(zzksVar, i2) { // from class: com.google.android.gms.internal.ads.zzim
                private final zzks zza;

                {
                    this.zza = zzksVar;
                }

                @Override // com.google.android.gms.internal.ads.zzagi
                public final void zza(Object obj9) {
                    boolean z5 = this.zza.zzl;
                }
            });
        }
        if (zzksVar2.zzm != zzksVar.zzm) {
            this.zzi.zzc(7, new zzagi(zzksVar) { // from class: com.google.android.gms.internal.ads.zzin
                private final zzks zza;

                {
                    this.zza = zzksVar;
                }

                @Override // com.google.android.gms.internal.ads.zzagi
                public final void zza(Object obj9) {
                    int i10 = this.zza.zzm;
                }
            });
        }
        if (zzA(zzksVar2) != zzA(zzksVar)) {
            this.zzi.zzc(8, new zzagi(zzksVar) { // from class: com.google.android.gms.internal.ads.zzio
                private final zzks zza;

                {
                    this.zza = zzksVar;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.android.gms.internal.ads.zzagi
                public final void zza(Object obj9) {
                    zzjb.zzA(this.zza);
                }
            });
        }
        if (!zzksVar2.zzn.equals(zzksVar.zzn)) {
            this.zzi.zzc(13, new zzagi(zzksVar) { // from class: com.google.android.gms.internal.ads.zzip
                private final zzks zza;

                {
                    this.zza = zzksVar;
                }

                @Override // com.google.android.gms.internal.ads.zzagi
                public final void zza(Object obj9) {
                    zzku zzkuVar = this.zza.zzn;
                }
            });
        }
        if (z) {
            this.zzi.zzc(-1, zziq.zza);
        }
        zzkx zzkxVar = this.zzw;
        zzkx zzkxVar2 = this.zzc;
        zzkw zzkwVar = new zzkw();
        zzkwVar.zzd(zzkxVar2);
        zzkwVar.zzb(3, !zzp());
        zzlq zzlqVar3 = this.zzx.zza;
        zzkwVar.zzb(4, (zzlqVar3.zzt() || !zzlqVar3.zze(zzl(), this.zza, 0L).zzh || zzp()) ? false : true);
        zzlq zzlqVar4 = this.zzx.zza;
        zzkwVar.zzb(5, (zzlqVar4.zzt() || zzlqVar4.zza(zzl(), 0, false) == -1 || zzp()) ? false : true);
        zzlq zzlqVar5 = this.zzx.zza;
        if (zzlqVar5.zzt()) {
            z3 = false;
        } else {
            z3 = false;
            if (zzlqVar5.zzb(zzl(), 0, false) != -1 && !zzp()) {
                z3 = true;
            }
        }
        zzkwVar.zzb(6, z3);
        zzkwVar.zzb(7, !zzp());
        zzkx zzkxVarZze = zzkwVar.zze();
        this.zzw = zzkxVarZze;
        if (!zzkxVarZze.equals(zzkxVar)) {
            this.zzi.zzc(14, new zzagi(this) { // from class: com.google.android.gms.internal.ads.zzir
                private final zzjb zza;

                {
                    this.zza = this;
                }

                @Override // com.google.android.gms.internal.ads.zzagi
                public final void zza(Object obj9) {
                }
            });
        }
        this.zzi.zzd();
        if (zzksVar2.zzo != zzksVar.zzo) {
            for (zzie zzieVar : this.zzj) {
                boolean z5 = zzksVar.zzo;
                zzieVar.zza();
            }
        }
        if (zzksVar2.zzp != zzksVar.zzp) {
            for (zzie zzieVar2 : this.zzj) {
                boolean z6 = zzksVar.zzp;
                zzieVar2.zzb();
            }
        }
    }

    private static long zzw(zzks zzksVar) {
        zzlp zzlpVar = new zzlp();
        zzln zzlnVar = new zzln();
        zzksVar.zza.zzf(zzksVar.zzb.zza, zzlnVar);
        long j = zzksVar.zzc;
        if (j != C.TIME_UNSET) {
            return j;
        }
        long j2 = zzksVar.zza.zze(zzlnVar.zzc, zzlpVar, 0L).zzm;
        return 0L;
    }

    private final zzks zzx(zzks zzksVar, zzlq zzlqVar, Pair<Object, Long> pair) {
        long jZzn;
        zzks zzksVarZzc;
        long j;
        zzafs.zza(zzlqVar.zzt() || pair != null);
        zzlq zzlqVar2 = zzksVar.zza;
        zzks zzksVarZzd = zzksVar.zzd(zzlqVar);
        if (zzlqVar.zzt()) {
            zzaaj zzaajVarZzb = zzks.zzb();
            long jZzb = zzhx.zzb(this.zzz);
            zzks zzksVarZzg = zzksVarZzd.zzc(zzaajVarZzb, jZzb, jZzb, jZzb, 0L, zzach.zza, this.zzb, zzfgz.zzi()).zzg(zzaajVarZzb);
            zzksVarZzg.zzq = zzksVarZzg.zzs;
            return zzksVarZzg;
        }
        Object obj = zzksVarZzd.zzb.zza;
        int i = zzaht.zza;
        boolean z = !obj.equals(pair.first);
        zzaaj zzaajVar = z ? new zzaaj(pair.first) : zzksVarZzd.zzb;
        long jLongValue = ((Long) pair.second).longValue();
        if (zzp()) {
            zzks zzksVar2 = this.zzx;
            zzksVar2.zza.zzf(zzksVar2.zzb.zza, this.zzk);
            zzks zzksVar3 = this.zzx;
            if (zzksVar3.zzc == C.TIME_UNSET) {
                long j2 = zzksVar3.zza.zze(zzl(), this.zza, 0L).zzm;
                jZzn = zzhx.zza(0L);
            } else {
                jZzn = zzhx.zza(0L) + zzhx.zza(this.zzx.zzc);
            }
        } else {
            jZzn = zzn();
        }
        long jZzb2 = zzhx.zzb(jZzn);
        if (!zzlqVar2.zzt()) {
            zzlqVar2.zzf(obj, this.zzk);
        }
        if (z || jLongValue < jZzb2) {
            zzafs.zzd(!zzaajVar.zzb());
            zzks zzksVarZzg2 = zzksVarZzd.zzc(r0, jLongValue, jLongValue, jLongValue, 0L, z ? zzach.zza : zzksVarZzd.zzh, z ? this.zzb : zzksVarZzd.zzi, z ? zzfgz.zzi() : zzksVarZzd.zzj).zzg(zzaajVar);
            zzksVarZzg2.zzq = jLongValue;
            return zzksVarZzg2;
        }
        if (jLongValue == jZzb2) {
            int iZzh = zzlqVar.zzh(zzksVarZzd.zzk.zza);
            if (iZzh != -1 && zzlqVar.zzg(iZzh, this.zzk, false).zzc == zzlqVar.zzf(zzaajVar.zza, this.zzk).zzc) {
                return zzksVarZzd;
            }
            zzlqVar.zzf(zzaajVar.zza, this.zzk);
            if (zzaajVar.zzb()) {
                this.zzk.zzg(zzaajVar.zzb, zzaajVar.zzc);
                j = C.TIME_UNSET;
            } else {
                j = this.zzk.zzd;
            }
            zzksVarZzc = zzksVarZzd.zzc(zzaajVar, zzksVarZzd.zzs, zzksVarZzd.zzs, zzksVarZzd.zzd, j - zzksVarZzd.zzs, zzksVarZzd.zzh, zzksVarZzd.zzi, zzksVarZzd.zzj).zzg(zzaajVar);
            zzksVarZzc.zzq = j;
        } else {
            zzafs.zzd(!zzaajVar.zzb());
            long jMax = Math.max(0L, zzksVarZzd.zzr - (jLongValue - jZzb2));
            long j3 = zzksVarZzd.zzq;
            if (zzksVarZzd.zzk.equals(zzksVarZzd.zzb)) {
                j3 = jLongValue + jMax;
            }
            zzksVarZzc = zzksVarZzd.zzc(zzaajVar, jLongValue, jLongValue, jLongValue, jMax, zzksVarZzd.zzh, zzksVarZzd.zzi, zzksVarZzd.zzj);
            zzksVarZzc.zzq = j3;
        }
        return zzksVarZzc;
    }

    private final Pair<Object, Long> zzy(zzlq zzlqVar, int i, long j) {
        if (zzlqVar.zzt()) {
            this.zzy = i;
            if (j == C.TIME_UNSET) {
                j = 0;
            }
            this.zzz = j;
            return null;
        }
        if (i == -1 || i >= zzlqVar.zzr()) {
            i = zzlqVar.zzd(false);
            long j2 = zzlqVar.zze(i, this.zza, 0L).zzm;
            j = zzhx.zza(0L);
        }
        return zzlqVar.zzv(this.zza, this.zzk, i, zzhx.zzb(j));
    }

    private final long zzz(zzlq zzlqVar, zzaaj zzaajVar, long j) {
        zzlqVar.zzf(zzaajVar.zza, this.zzk);
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzif
    public final int zza() {
        int length = this.zzd.length;
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.zzif
    @Deprecated
    public final void zzb(zzaal zzaalVar) {
        List listSingletonList = Collections.singletonList(zzaalVar);
        zzt();
        zzn();
        this.zzr++;
        if (!this.zzl.isEmpty()) {
            int size = this.zzl.size();
            for (int i = size - 1; i >= 0; i--) {
                this.zzl.remove(i);
            }
            this.zzA = this.zzA.zzg(0, size);
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < listSingletonList.size(); i2++) {
            zzko zzkoVar = new zzko((zzaal) listSingletonList.get(i2), this.zzm);
            arrayList.add(zzkoVar);
            this.zzl.add(i2, new zzja(zzkoVar.zzb, zzkoVar.zza.zzx()));
        }
        zzaca zzacaVarZzf = this.zzA.zzf(0, arrayList.size());
        this.zzA = zzacaVarZzf;
        zzle zzleVar = new zzle(this.zzl, zzacaVarZzf, null);
        if (!zzleVar.zzt() && zzleVar.zzr() < 0) {
            throw new zzjs(zzleVar, -1, C.TIME_UNSET);
        }
        int iZzd = zzleVar.zzd(false);
        zzks zzksVarZzx = zzx(this.zzx, zzleVar, zzy(zzleVar, iZzd, C.TIME_UNSET));
        int i3 = zzksVarZzx.zze;
        if (iZzd != -1 && i3 != 1) {
            i3 = (zzleVar.zzt() || iZzd >= zzleVar.zzr()) ? 4 : 2;
        }
        zzks zzksVarZze = zzksVarZzx.zze(i3);
        this.zzh.zzq(arrayList, iZzd, zzhx.zzb(C.TIME_UNSET), this.zzA);
        zzv(zzksVarZze, 0, 1, false, (this.zzx.zzb.zza.equals(zzksVarZze.zzb.zza) || this.zzx.zza.zzt()) ? false : true, 4, zzu(zzksVarZze), -1);
        zzks zzksVar = this.zzx;
        if (zzksVar.zze != 1) {
            return;
        }
        zzks zzksVarZzf = zzksVar.zzf(null);
        zzks zzksVarZze2 = zzksVarZzf.zze(true == zzksVarZzf.zza.zzt() ? 4 : 2);
        this.zzr++;
        this.zzh.zzb();
        zzv(zzksVarZze2, 1, 1, false, false, 5, C.TIME_UNSET, -1);
    }

    @Override // com.google.android.gms.internal.ads.zzif
    public final zzld zzc(zzlc zzlcVar) {
        return new zzld(this.zzh, zzlcVar, this.zzx.zza, zzl(), this.zzq, this.zzh.zzh());
    }

    @Override // com.google.android.gms.internal.ads.zzla
    public final void zzd(zzky zzkyVar) {
        this.zzi.zza(zzkyVar);
    }

    @Override // com.google.android.gms.internal.ads.zzla
    public final void zze(zzky zzkyVar) {
        this.zzi.zzb(zzkyVar);
    }

    @Override // com.google.android.gms.internal.ads.zzla
    public final int zzf() {
        return this.zzx.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzla
    public final void zzg(boolean z) {
        zzks zzksVar = this.zzx;
        if (zzksVar.zzl == z && zzksVar.zzm == 0) {
            return;
        }
        this.zzr++;
        zzks zzksVarZzh = zzksVar.zzh(z, 0);
        this.zzh.zzc(z, 0);
        zzv(zzksVarZzh, 0, 1, false, false, 5, C.TIME_UNSET, -1);
    }

    @Override // com.google.android.gms.internal.ads.zzla
    public final boolean zzh() {
        return this.zzx.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzla
    public final void zzi(int i, long j) {
        zzlq zzlqVar = this.zzx.zza;
        if (i < 0 || (!zzlqVar.zzt() && i >= zzlqVar.zzr())) {
            throw new zzjs(zzlqVar, i, j);
        }
        this.zzr++;
        if (zzp()) {
            Log.w("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            zzji zzjiVar = new zzji(this.zzx);
            zzjiVar.zza(1);
            this.zzg.zza(zzjiVar);
            return;
        }
        int i2 = this.zzx.zze != 1 ? 2 : 1;
        int iZzl = zzl();
        zzks zzksVarZzx = zzx(this.zzx.zze(i2), zzlqVar, zzy(zzlqVar, i, j));
        this.zzh.zzd(zzlqVar, i, zzhx.zzb(j));
        zzv(zzksVarZzx, 0, 1, true, true, 1, zzu(zzksVarZzx), iZzl);
    }

    @Override // com.google.android.gms.internal.ads.zzla
    public final void zzj(boolean z) {
        zzks zzksVar = this.zzx;
        zzks zzksVarZzg = zzksVar.zzg(zzksVar.zzb);
        zzksVarZzg.zzq = zzksVarZzg.zzs;
        zzksVarZzg.zzr = 0L;
        zzks zzksVarZze = zzksVarZzg.zze(1);
        this.zzr++;
        this.zzh.zze();
        zzv(zzksVarZze, 0, 1, false, zzksVarZze.zza.zzt() && !this.zzx.zza.zzt(), 4, zzu(zzksVarZze), -1);
    }

    @Override // com.google.android.gms.internal.ads.zzla
    public final void zzk() {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = zzaht.zze;
        String strZza = zzjm.zza();
        int length = String.valueOf(hexString).length();
        StringBuilder sb = new StringBuilder(length + 36 + String.valueOf(str).length() + String.valueOf(strZza).length());
        sb.append("Release ");
        sb.append(hexString);
        sb.append(" [ExoPlayerLib/2.13.2] [");
        sb.append(str);
        sb.append("] [");
        sb.append(strZza);
        sb.append(Constants.RequestParameters.RIGHT_BRACKETS);
        Log.i("ExoPlayerImpl", sb.toString());
        if (!this.zzh.zzg()) {
            zzagl<zzky> zzaglVar = this.zzi;
            zzaglVar.zzc(11, zziu.zza);
            zzaglVar.zzd();
        }
        this.zzi.zze();
        this.zzf.zzi(null);
        zzks zzksVarZze = this.zzx.zze(1);
        this.zzx = zzksVarZze;
        zzks zzksVarZzg = zzksVarZze.zzg(zzksVarZze.zzb);
        this.zzx = zzksVarZzg;
        zzksVarZzg.zzq = zzksVarZzg.zzs;
        this.zzx.zzr = 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzla
    public final int zzl() {
        int iZzt = zzt();
        if (iZzt == -1) {
            return 0;
        }
        return iZzt;
    }

    @Override // com.google.android.gms.internal.ads.zzla
    public final long zzm() {
        if (!zzp()) {
            zzlq zzlqVar = this.zzx.zza;
            return zzlqVar.zzt() ? C.TIME_UNSET : zzhx.zza(zzlqVar.zze(zzl(), this.zza, 0L).zzn);
        }
        zzks zzksVar = this.zzx;
        zzaaj zzaajVar = zzksVar.zzb;
        zzksVar.zza.zzf(zzaajVar.zza, this.zzk);
        this.zzk.zzg(zzaajVar.zzb, zzaajVar.zzc);
        return zzhx.zza(C.TIME_UNSET);
    }

    @Override // com.google.android.gms.internal.ads.zzla
    public final long zzn() {
        return zzhx.zza(zzu(this.zzx));
    }

    @Override // com.google.android.gms.internal.ads.zzla
    public final long zzo() {
        if (zzp()) {
            zzks zzksVar = this.zzx;
            return zzksVar.zzk.equals(zzksVar.zzb) ? zzhx.zza(this.zzx.zzq) : zzm();
        }
        if (this.zzx.zza.zzt()) {
            return this.zzz;
        }
        zzks zzksVar2 = this.zzx;
        if (zzksVar2.zzk.zzd != zzksVar2.zzb.zzd) {
            return zzhx.zza(zzksVar2.zza.zze(zzl(), this.zza, 0L).zzn);
        }
        long j = zzksVar2.zzq;
        if (this.zzx.zzk.zzb()) {
            zzks zzksVar3 = this.zzx;
            zzln zzlnVarZzf = zzksVar3.zza.zzf(zzksVar3.zzk.zza, this.zzk);
            long jZzb = zzlnVarZzf.zzb(this.zzx.zzk.zzb);
            j = jZzb == Long.MIN_VALUE ? zzlnVarZzf.zzd : jZzb;
        }
        zzks zzksVar4 = this.zzx;
        zzz(zzksVar4.zza, zzksVar4.zzk, j);
        return zzhx.zza(j);
    }

    @Override // com.google.android.gms.internal.ads.zzla
    public final boolean zzp() {
        return this.zzx.zzb.zzb();
    }

    final /* synthetic */ void zzr(final zzji zzjiVar) {
        this.zzf.zzj(new Runnable(this, zzjiVar) { // from class: com.google.android.gms.internal.ads.zzit
            private final zzjb zza;
            private final zzji zzb;

            {
                this.zza = this;
                this.zzb = zzjiVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzs(this.zzb);
            }
        });
    }

    final /* synthetic */ void zzs(zzji zzjiVar) {
        long j;
        boolean z;
        long j2;
        int i = this.zzr - zzjiVar.zzb;
        this.zzr = i;
        boolean z2 = true;
        if (zzjiVar.zzc) {
            this.zzs = zzjiVar.zzd;
            this.zzt = true;
        }
        if (zzjiVar.zze) {
            this.zzu = zzjiVar.zzf;
        }
        if (i == 0) {
            zzlq zzlqVar = zzjiVar.zza.zza;
            if (!this.zzx.zza.zzt() && zzlqVar.zzt()) {
                this.zzy = -1;
                this.zzz = 0L;
            }
            if (!zzlqVar.zzt()) {
                List<zzlq> listZzq = ((zzle) zzlqVar).zzq();
                zzafs.zzd(listZzq.size() == this.zzl.size());
                for (int i2 = 0; i2 < listZzq.size(); i2++) {
                    this.zzl.get(i2).zzb = listZzq.get(i2);
                }
            }
            if (this.zzt) {
                if (zzjiVar.zza.zzb.equals(this.zzx.zzb) && zzjiVar.zza.zzd == this.zzx.zzs) {
                    z2 = false;
                }
                if (z2) {
                    if (zzlqVar.zzt() || zzjiVar.zza.zzb.zzb()) {
                        j2 = zzjiVar.zza.zzd;
                    } else {
                        zzks zzksVar = zzjiVar.zza;
                        zzaaj zzaajVar = zzksVar.zzb;
                        j2 = zzksVar.zzd;
                        zzz(zzlqVar, zzaajVar, j2);
                    }
                    z = z2;
                    j = j2;
                } else {
                    j = -9223372036854775807L;
                    z = z2;
                }
            } else {
                j = -9223372036854775807L;
                z = false;
            }
            this.zzt = false;
            zzv(zzjiVar.zza, 1, this.zzu, false, z, this.zzs, j, -1);
        }
    }
}
