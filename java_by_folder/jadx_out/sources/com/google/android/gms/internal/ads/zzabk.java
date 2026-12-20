package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzabk implements zzaah, zzpu, zzafe, zzafi, zzabv {
    private static final Map<String, String> zzb;
    private static final zzjq zzc;
    private boolean zzA;
    private boolean zzC;
    private boolean zzD;
    private int zzE;
    private long zzG;
    private boolean zzI;
    private int zzJ;
    private boolean zzK;
    private boolean zzL;
    private final zzaet zzM;
    private final zzaek zzN;
    private final Uri zzd;
    private final zzaef zze;
    private final zzoz zzf;
    private final zzaas zzg;
    private final zzou zzh;
    private final zzabg zzi;
    private final long zzj;
    private final zzabb zzl;
    private zzaag zzq;
    private zzye zzr;
    private boolean zzu;
    private boolean zzv;
    private boolean zzw;
    private zzabj zzx;
    private zzqm zzy;
    private final zzafl zzk = new zzafl("ProgressiveMediaPeriod");
    private final zzafv zzm = new zzafv(zzaft.zza);
    private final Runnable zzn = new Runnable(this) { // from class: com.google.android.gms.internal.ads.zzabc
        private final zzabk zza;

        {
            this.zza = this;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.zza.zzJ();
        }
    };
    private final Runnable zzo = new Runnable(this) { // from class: com.google.android.gms.internal.ads.zzabd
        private final zzabk zza;

        {
            this.zza = this;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.zza.zzA();
        }
    };
    private final Handler zzp = zzaht.zzh(null);
    private zzabi[] zzt = new zzabi[0];
    private zzabw[] zzs = new zzabw[0];
    private long zzH = C.TIME_UNSET;
    private long zzF = -1;
    private long zzz = C.TIME_UNSET;
    private int zzB = 1;

    static {
        HashMap map = new HashMap();
        map.put(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_NAME, "1");
        zzb = Collections.unmodifiableMap(map);
        zzjp zzjpVar = new zzjp();
        zzjpVar.zza("icy");
        zzjpVar.zzj(MimeTypes.APPLICATION_ICY);
        zzc = zzjpVar.zzD();
    }

    public zzabk(Uri uri, zzaef zzaefVar, zzabb zzabbVar, zzoz zzozVar, zzou zzouVar, zzaet zzaetVar, zzaas zzaasVar, zzabg zzabgVar, zzaek zzaekVar, String str, int i, byte[] bArr) {
        this.zzd = uri;
        this.zze = zzaefVar;
        this.zzf = zzozVar;
        this.zzh = zzouVar;
        this.zzM = zzaetVar;
        this.zzg = zzaasVar;
        this.zzi = zzabgVar;
        this.zzN = zzaekVar;
        this.zzj = i;
        this.zzl = zzabbVar;
    }

    private final void zzK(int i) {
        zzU();
        zzabj zzabjVar = this.zzx;
        boolean[] zArr = zzabjVar.zzd;
        if (zArr[i]) {
            return;
        }
        zzjq zzjqVarZza = zzabjVar.zza.zza(i).zza(0);
        this.zzg.zzl(zzags.zzf(zzjqVarZza.zzl), zzjqVarZza, 0, null, this.zzG);
        zArr[i] = true;
    }

    private final void zzL(int i) {
        zzU();
        boolean[] zArr = this.zzx.zzb;
        if (this.zzI && zArr[i] && !this.zzs[i].zzq(false)) {
            this.zzH = 0L;
            this.zzI = false;
            this.zzD = true;
            this.zzG = 0L;
            this.zzJ = 0;
            for (zzabw zzabwVar : this.zzs) {
                zzabwVar.zzh(false);
            }
            zzaag zzaagVar = this.zzq;
            if (zzaagVar == null) {
                throw null;
            }
            zzaagVar.zzm(this);
        }
    }

    private final boolean zzM() {
        return this.zzD || zzT();
    }

    private final zzqq zzN(zzabi zzabiVar) {
        int length = this.zzs.length;
        for (int i = 0; i < length; i++) {
            if (zzabiVar.equals(this.zzt[i])) {
                return this.zzs[i];
            }
        }
        zzaek zzaekVar = this.zzN;
        Looper looper = this.zzp.getLooper();
        zzoz zzozVar = this.zzf;
        zzou zzouVar = this.zzh;
        if (looper == null || zzozVar == null) {
            throw null;
        }
        zzabw zzabwVar = new zzabw(zzaekVar, looper, zzozVar, zzouVar, null);
        zzabwVar.zzx(this);
        int i2 = length + 1;
        zzabi[] zzabiVarArr = (zzabi[]) Arrays.copyOf(this.zzt, i2);
        zzabiVarArr[length] = zzabiVar;
        this.zzt = (zzabi[]) zzaht.zze(zzabiVarArr);
        zzabw[] zzabwVarArr = (zzabw[]) Arrays.copyOf(this.zzs, i2);
        zzabwVarArr[length] = zzabwVar;
        this.zzs = (zzabw[]) zzaht.zze(zzabwVarArr);
        return zzabwVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzO, reason: merged with bridge method [inline-methods] */
    public final void zzJ() {
        if (this.zzL || this.zzv || !this.zzu || this.zzy == null) {
            return;
        }
        for (zzabw zzabwVar : this.zzs) {
            if (zzabwVar.zzn() == null) {
                return;
            }
        }
        this.zzm.zzb();
        int length = this.zzs.length;
        zzacf[] zzacfVarArr = new zzacf[length];
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            zzjq zzjqVarZzn = this.zzs[i].zzn();
            if (zzjqVarZzn == null) {
                throw null;
            }
            String str = zzjqVarZzn.zzl;
            boolean zZza = zzags.zza(str);
            boolean z = zZza || zzags.zzb(str);
            zArr[i] = z;
            this.zzw = z | this.zzw;
            zzye zzyeVar = this.zzr;
            if (zzyeVar != null) {
                if (zZza || this.zzt[i].zzb) {
                    zzxu zzxuVar = zzjqVarZzn.zzj;
                    zzxu zzxuVar2 = zzxuVar == null ? new zzxu(zzyeVar) : zzxuVar.zzd(zzyeVar);
                    zzjp zzjpVarZza = zzjqVarZzn.zza();
                    zzjpVarZza.zzi(zzxuVar2);
                    zzjqVarZzn = zzjpVarZza.zzD();
                }
                if (zZza && zzjqVarZzn.zzf == -1 && zzjqVarZzn.zzg == -1 && zzyeVar.zza != -1) {
                    zzjp zzjpVarZza2 = zzjqVarZzn.zza();
                    zzjpVarZza2.zzf(zzyeVar.zza);
                    zzjqVarZzn = zzjpVarZza2.zzD();
                }
            }
            zzacfVarArr[i] = new zzacf(zzjqVarZzn.zzb(this.zzf.zza(zzjqVarZzn)));
        }
        this.zzx = new zzabj(new zzach(zzacfVarArr), zArr);
        this.zzv = true;
        zzaag zzaagVar = this.zzq;
        if (zzaagVar == null) {
            throw null;
        }
        zzaagVar.zzj(this);
    }

    private final void zzP(zzabf zzabfVar) {
        if (this.zzF == -1) {
            this.zzF = zzabfVar.zzm;
        }
    }

    private final void zzQ() {
        zzabf zzabfVar = new zzabf(this, this.zzd, this.zze, this.zzl, this, this.zzm);
        if (this.zzv) {
            zzafs.zzd(zzT());
            long j = this.zzz;
            if (j != C.TIME_UNSET && this.zzH > j) {
                this.zzK = true;
                this.zzH = C.TIME_UNSET;
                return;
            }
            zzqm zzqmVar = this.zzy;
            if (zzqmVar == null) {
                throw null;
            }
            zzabf.zzi(zzabfVar, zzqmVar.zzb(this.zzH).zza.zzc, this.zzH);
            for (zzabw zzabwVar : this.zzs) {
                zzabwVar.zzi(this.zzH);
            }
            this.zzH = C.TIME_UNSET;
        }
        this.zzJ = zzR();
        long jZzd = this.zzk.zzd(zzabfVar, this, zzaet.zza(this.zzB));
        zzaej zzaejVar = zzabfVar.zzl;
        this.zzg.zzd(new zzaaa(zzabfVar.zzb, zzaejVar, zzaejVar.zza, Collections.emptyMap(), jZzd, 0L, 0L), 1, -1, null, 0, null, zzabfVar.zzk, this.zzz);
    }

    private final int zzR() {
        int iZzj = 0;
        for (zzabw zzabwVar : this.zzs) {
            iZzj += zzabwVar.zzj();
        }
        return iZzj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long zzS() {
        long jMax = Long.MIN_VALUE;
        for (zzabw zzabwVar : this.zzs) {
            jMax = Math.max(jMax, zzabwVar.zzo());
        }
        return jMax;
    }

    private final boolean zzT() {
        return this.zzH != C.TIME_UNSET;
    }

    @EnsuresNonNull({"trackState", "seekMap"})
    private final void zzU() {
        zzafs.zzd(this.zzv);
        if (this.zzx == null || this.zzy == null) {
            throw null;
        }
    }

    final /* synthetic */ void zzA() {
        if (this.zzL) {
            return;
        }
        zzaag zzaagVar = this.zzq;
        if (zzaagVar == null) {
            throw null;
        }
        zzaagVar.zzm(this);
    }

    @Override // com.google.android.gms.internal.ads.zzaah
    public final void zza(zzaag zzaagVar, long j) {
        this.zzq = zzaagVar;
        this.zzm.zza();
        zzQ();
    }

    @Override // com.google.android.gms.internal.ads.zzaah
    public final void zzb() throws IOException {
        zzr();
        if (this.zzK && !this.zzv) {
            throw new zzkr("Loading finished before preparation is complete.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final zzqq zzbi(int i, int i2) {
        return zzN(new zzabi(i, false));
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final void zzbj() {
        this.zzu = true;
        this.zzp.post(this.zzn);
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final void zzbk(final zzqm zzqmVar) {
        this.zzp.post(new Runnable(this, zzqmVar) { // from class: com.google.android.gms.internal.ads.zzabe
            private final zzabk zza;
            private final zzqm zzb;

            {
                this.zza = this;
                this.zzb = zzqmVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzz(this.zzb);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaah
    public final zzach zzc() {
        zzU();
        return this.zzx.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzaah
    public final void zzd(long j, boolean z) {
        zzU();
        if (zzT()) {
            return;
        }
        boolean[] zArr = this.zzx.zzc;
        int length = this.zzs.length;
        for (int i = 0; i < length; i++) {
            this.zzs[i].zzv(j, false, zArr[i]);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaah, com.google.android.gms.internal.ads.zzabz
    public final void zze(long j) {
    }

    @Override // com.google.android.gms.internal.ads.zzaah
    public final long zzf() {
        if (!this.zzD) {
            return C.TIME_UNSET;
        }
        if (!this.zzK && zzR() <= this.zzJ) {
            return C.TIME_UNSET;
        }
        this.zzD = false;
        return this.zzG;
    }

    @Override // com.google.android.gms.internal.ads.zzaah, com.google.android.gms.internal.ads.zzabz
    public final long zzg() {
        long jZzS;
        zzU();
        boolean[] zArr = this.zzx.zzb;
        if (this.zzK) {
            return Long.MIN_VALUE;
        }
        if (zzT()) {
            return this.zzH;
        }
        if (this.zzw) {
            int length = this.zzs.length;
            jZzS = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                if (zArr[i] && !this.zzs[i].zzp()) {
                    jZzS = Math.min(jZzS, this.zzs[i].zzo());
                }
            }
        } else {
            jZzS = Long.MAX_VALUE;
        }
        if (jZzS == Long.MAX_VALUE) {
            jZzS = zzS();
        }
        return jZzS == Long.MIN_VALUE ? this.zzG : jZzS;
    }

    @Override // com.google.android.gms.internal.ads.zzaah
    public final long zzh(long j) {
        zzU();
        boolean[] zArr = this.zzx.zzb;
        if (true != this.zzy.zza()) {
            j = 0;
        }
        this.zzD = false;
        this.zzG = j;
        if (zzT()) {
            this.zzH = j;
            return j;
        }
        if (this.zzB != 7) {
            int length = this.zzs.length;
            for (int i = 0; i < length; i++) {
                if (this.zzs[i].zzs(j, false) || (!zArr[i] && this.zzw)) {
                }
            }
            return j;
        }
        this.zzI = false;
        this.zzH = j;
        this.zzK = false;
        if (this.zzk.zze()) {
            for (zzabw zzabwVar : this.zzs) {
                zzabwVar.zzw();
            }
            this.zzk.zzf();
        } else {
            this.zzk.zzc();
            for (zzabw zzabwVar2 : this.zzs) {
                zzabwVar2.zzh(false);
            }
        }
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzaah
    public final long zzi(long j, zzlj zzljVar) {
        zzU();
        if (!this.zzy.zza()) {
            return 0L;
        }
        zzqk zzqkVarZzb = this.zzy.zzb(j);
        long j2 = zzqkVarZzb.zza.zzb;
        long j3 = zzqkVarZzb.zzb.zzb;
        long j4 = zzljVar.zzf;
        if (j4 == 0 && zzljVar.zzg == 0) {
            return j;
        }
        long jZzC = zzaht.zzC(j, j4, Long.MIN_VALUE);
        long jZzB = zzaht.zzB(j, zzljVar.zzg, Long.MAX_VALUE);
        boolean z = jZzC <= j2 && j2 <= jZzB;
        boolean z2 = jZzC <= j3 && j3 <= jZzB;
        if (z && z2) {
            if (Math.abs(j2 - j) > Math.abs(j3 - j)) {
                return j3;
            }
        } else if (!z) {
            return z2 ? j3 : jZzC;
        }
        return j2;
    }

    public final void zzj() {
        if (this.zzv) {
            for (zzabw zzabwVar : this.zzs) {
                zzabwVar.zzk();
            }
        }
        this.zzk.zzg(this);
        this.zzp.removeCallbacksAndMessages(null);
        this.zzq = null;
        this.zzL = true;
    }

    @Override // com.google.android.gms.internal.ads.zzaah, com.google.android.gms.internal.ads.zzabz
    public final long zzk() {
        if (this.zzE == 0) {
            return Long.MIN_VALUE;
        }
        return zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzaah, com.google.android.gms.internal.ads.zzabz
    public final boolean zzl(long j) {
        if (this.zzK || this.zzk.zzb() || this.zzI) {
            return false;
        }
        if (this.zzv && this.zzE == 0) {
            return false;
        }
        boolean zZza = this.zzm.zza();
        if (this.zzk.zze()) {
            return zZza;
        }
        zzQ();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzafi
    public final void zzm() {
        for (zzabw zzabwVar : this.zzs) {
            zzabwVar.zzg();
        }
        this.zzl.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzaah, com.google.android.gms.internal.ads.zzabz
    public final boolean zzn() {
        return this.zzk.zze() && this.zzm.zzd();
    }

    final boolean zzo(int i) {
        return !zzM() && this.zzs[i].zzq(this.zzK);
    }

    @Override // com.google.android.gms.internal.ads.zzaah
    public final long zzp(zzacs[] zzacsVarArr, boolean[] zArr, zzabx[] zzabxVarArr, boolean[] zArr2, long j) {
        zzacs zzacsVar;
        zzU();
        zzabj zzabjVar = this.zzx;
        zzach zzachVar = zzabjVar.zza;
        boolean[] zArr3 = zzabjVar.zzc;
        int i = this.zzE;
        int i2 = 0;
        for (int i3 = 0; i3 < zzacsVarArr.length; i3++) {
            zzabx zzabxVar = zzabxVarArr[i3];
            if (zzabxVar != null && (zzacsVarArr[i3] == null || !zArr[i3])) {
                int i4 = ((zzabh) zzabxVar).zzb;
                zzafs.zzd(zArr3[i4]);
                this.zzE--;
                zArr3[i4] = false;
                zzabxVarArr[i3] = null;
            }
        }
        boolean z = !this.zzC ? j == 0 : i != 0;
        for (int i5 = 0; i5 < zzacsVarArr.length; i5++) {
            if (zzabxVarArr[i5] == null && (zzacsVar = zzacsVarArr[i5]) != null) {
                zzafs.zzd(zzacsVar.zzc() == 1);
                zzafs.zzd(zzacsVar.zze(0) == 0);
                int iZzb = zzachVar.zzb(zzacsVar.zzb());
                zzafs.zzd(!zArr3[iZzb]);
                this.zzE++;
                zArr3[iZzb] = true;
                zzabxVarArr[i5] = new zzabh(this, iZzb);
                zArr2[i5] = true;
                if (!z) {
                    zzabw zzabwVar = this.zzs[iZzb];
                    z = (zzabwVar.zzs(j, true) || zzabwVar.zzm() == 0) ? false : true;
                }
            }
        }
        if (this.zzE == 0) {
            this.zzI = false;
            this.zzD = false;
            if (this.zzk.zze()) {
                zzabw[] zzabwVarArr = this.zzs;
                int length = zzabwVarArr.length;
                while (i2 < length) {
                    zzabwVarArr[i2].zzw();
                    i2++;
                }
                this.zzk.zzf();
            } else {
                for (zzabw zzabwVar2 : this.zzs) {
                    zzabwVar2.zzh(false);
                }
            }
        } else if (z) {
            j = zzh(j);
            while (i2 < zzabxVarArr.length) {
                if (zzabxVarArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.zzC = true;
        return j;
    }

    final void zzq(int i) throws IOException {
        this.zzs[i].zzl();
        zzr();
    }

    final void zzr() throws IOException {
        this.zzk.zzh(zzaet.zza(this.zzB));
    }

    final int zzs(int i, zzjr zzjrVar, zzol zzolVar, int i2) {
        if (zzM()) {
            return -3;
        }
        zzK(i);
        int iZzr = this.zzs[i].zzr(zzjrVar, zzolVar, i2, this.zzK);
        if (iZzr == -3) {
            zzL(i);
        }
        return iZzr;
    }

    final int zzt(int i, long j) {
        if (zzM()) {
            return 0;
        }
        zzK(i);
        zzabw zzabwVar = this.zzs[i];
        int iZzt = zzabwVar.zzt(j, this.zzK);
        zzabwVar.zzu(iZzt);
        if (iZzt != 0) {
            return iZzt;
        }
        zzL(i);
        return 0;
    }

    final zzqq zzu() {
        return zzN(new zzabi(0, true));
    }

    @Override // com.google.android.gms.internal.ads.zzabv
    public final void zzv(zzjq zzjqVar) {
        this.zzp.post(this.zzn);
    }

    @Override // com.google.android.gms.internal.ads.zzafe
    public final /* bridge */ /* synthetic */ zzaff zzw(zzafh zzafhVar, long j, long j2, IOException iOException, int i) {
        zzaff zzaffVarZza;
        zzqm zzqmVar;
        zzabf zzabfVar = (zzabf) zzafhVar;
        zzP(zzabfVar);
        zzafo zzafoVar = zzabfVar.zzd;
        zzaaa zzaaaVar = new zzaaa(zzabfVar.zzb, zzabfVar.zzl, zzafoVar.zzh(), zzafoVar.zzi(), j, j2, zzafoVar.zzg());
        new zzaaf(1, -1, null, 0, null, zzhx.zza(zzabfVar.zzk), zzhx.zza(this.zzz));
        long jMin = ((iOException instanceof zzkr) || (iOException instanceof FileNotFoundException) || (iOException instanceof zzaex) || (iOException instanceof zzafk)) ? -9223372036854775807L : Math.min((i - 1) * 1000, 5000);
        if (jMin == C.TIME_UNSET) {
            zzaffVarZza = zzafl.zzd;
        } else {
            int iZzR = zzR();
            boolean z = iZzR > this.zzJ;
            if (this.zzF != -1 || ((zzqmVar = this.zzy) != null && zzqmVar.zzc() != C.TIME_UNSET)) {
                this.zzJ = iZzR;
            } else if (!this.zzv || zzM()) {
                this.zzD = this.zzv;
                this.zzG = 0L;
                this.zzJ = 0;
                for (zzabw zzabwVar : this.zzs) {
                    zzabwVar.zzh(false);
                }
                zzabf.zzi(zzabfVar, 0L, 0L);
            } else {
                this.zzI = true;
                zzaffVarZza = zzafl.zzc;
            }
            zzaffVarZza = zzafl.zza(z, jMin);
        }
        zzaff zzaffVar = zzaffVarZza;
        boolean z2 = !zzaffVar.zza();
        this.zzg.zzj(zzaaaVar, 1, -1, null, 0, null, zzabfVar.zzk, this.zzz, iOException, z2);
        if (z2) {
            long unused = zzabfVar.zzb;
        }
        return zzaffVar;
    }

    @Override // com.google.android.gms.internal.ads.zzafe
    public final /* bridge */ /* synthetic */ void zzx(zzafh zzafhVar, long j, long j2, boolean z) {
        zzabf zzabfVar = (zzabf) zzafhVar;
        zzafo zzafoVar = zzabfVar.zzd;
        zzaaa zzaaaVar = new zzaaa(zzabfVar.zzb, zzabfVar.zzl, zzafoVar.zzh(), zzafoVar.zzi(), j, j2, zzafoVar.zzg());
        long unused = zzabfVar.zzb;
        this.zzg.zzh(zzaaaVar, 1, -1, null, 0, null, zzabfVar.zzk, this.zzz);
        if (z) {
            return;
        }
        zzP(zzabfVar);
        for (zzabw zzabwVar : this.zzs) {
            zzabwVar.zzh(false);
        }
        if (this.zzE > 0) {
            zzaag zzaagVar = this.zzq;
            if (zzaagVar == null) {
                throw null;
            }
            zzaagVar.zzm(this);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafe
    public final /* bridge */ /* synthetic */ void zzy(zzafh zzafhVar, long j, long j2) {
        zzqm zzqmVar;
        if (this.zzz == C.TIME_UNSET && (zzqmVar = this.zzy) != null) {
            boolean zZza = zzqmVar.zza();
            long jZzS = zzS();
            long j3 = jZzS == Long.MIN_VALUE ? 0L : jZzS + 10000;
            this.zzz = j3;
            this.zzi.zzb(j3, zZza, this.zzA);
        }
        zzabf zzabfVar = (zzabf) zzafhVar;
        zzafo zzafoVar = zzabfVar.zzd;
        zzaaa zzaaaVar = new zzaaa(zzabfVar.zzb, zzabfVar.zzl, zzafoVar.zzh(), zzafoVar.zzi(), j, j2, zzafoVar.zzg());
        long unused = zzabfVar.zzb;
        this.zzg.zzf(zzaaaVar, 1, -1, null, 0, null, zzabfVar.zzk, this.zzz);
        zzP(zzabfVar);
        this.zzK = true;
        zzaag zzaagVar = this.zzq;
        if (zzaagVar == null) {
            throw null;
        }
        zzaagVar.zzm(this);
    }

    final /* synthetic */ void zzz(zzqm zzqmVar) {
        this.zzy = this.zzr == null ? zzqmVar : new zzql(C.TIME_UNSET, 0L);
        this.zzz = zzqmVar.zzc();
        boolean z = false;
        if (this.zzF == -1 && zzqmVar.zzc() == C.TIME_UNSET) {
            z = true;
        }
        this.zzA = z;
        this.zzB = true == z ? 7 : 1;
        this.zzi.zzb(this.zzz, zzqmVar.zza(), this.zzA);
        if (this.zzv) {
            return;
        }
        zzJ();
    }
}
