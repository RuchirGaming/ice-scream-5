package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zznq implements zzmz {
    private float zzA;
    private zzmh[] zzB;
    private ByteBuffer[] zzC;
    private ByteBuffer zzD;
    private ByteBuffer zzE;
    private byte[] zzF;
    private int zzG;
    private int zzH;
    private boolean zzI;
    private boolean zzJ;
    private boolean zzK;
    private boolean zzL;
    private int zzM;
    private zzne zzN;
    private boolean zzO;
    private long zzP;
    private boolean zzQ;
    private boolean zzR;
    private final zznj zzS;
    private final zzng zza;
    private final zzod zzb;
    private final zzmh[] zzc;
    private final zzmh[] zzd;
    private final ConditionVariable zze;
    private final zznd zzf;
    private final ArrayDeque<zznk> zzg;
    private zznp zzh;
    private final zznl<zzmv> zzi;
    private final zznl<zzmy> zzj;
    private zzmw zzk;
    private zzni zzl;
    private zzni zzm;
    private AudioTrack zzn;
    private zzmd zzo;
    private zznk zzp;
    private zznk zzq;
    private final zzku zzr;
    private ByteBuffer zzs;
    private int zzt;
    private long zzu;
    private long zzv;
    private long zzw;
    private boolean zzx;
    private boolean zzy;
    private long zzz;

    public zznq(zzme zzmeVar, zzmh[] zzmhVarArr, boolean z) {
        zznj zznjVar = new zznj(zzmhVarArr);
        this.zzS = zznjVar;
        int i = zzaht.zza;
        this.zze = new ConditionVariable(true);
        this.zzf = new zznd(new zznm(this, null));
        this.zza = new zzng();
        this.zzb = new zzod();
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new zznz(), this.zza, this.zzb);
        Collections.addAll(arrayList, zznjVar.zza());
        this.zzc = (zzmh[]) arrayList.toArray(new zzmh[0]);
        this.zzd = new zzmh[]{new zzns()};
        this.zzA = 1.0f;
        this.zzo = zzmd.zza;
        this.zzM = 0;
        this.zzN = new zzne(0, 0.0f);
        this.zzq = new zznk(zzku.zza, false, 0L, 0L, null);
        this.zzr = zzku.zza;
        this.zzH = -1;
        this.zzB = new zzmh[0];
        this.zzC = new ByteBuffer[0];
        this.zzg = new ArrayDeque<>();
        this.zzi = new zznl<>(100L);
        this.zzj = new zznl<>(100L);
    }

    private final void zzF() {
        int i = 0;
        while (true) {
            zzmh[] zzmhVarArr = this.zzB;
            if (i >= zzmhVarArr.length) {
                return;
            }
            zzmh zzmhVar = zzmhVarArr[i];
            zzmhVar.zzg();
            this.zzC[i] = zzmhVar.zze();
            i++;
        }
    }

    private final void zzG(long j) throws Exception {
        ByteBuffer byteBuffer;
        int length = this.zzB.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.zzC[i - 1];
            } else {
                byteBuffer = this.zzD;
                if (byteBuffer == null) {
                    byteBuffer = zzmh.zza;
                }
            }
            if (i == length) {
                zzH(byteBuffer, j);
            } else {
                zzmh zzmhVar = this.zzB[i];
                if (i > this.zzH) {
                    zzmhVar.zzc(byteBuffer);
                }
                ByteBuffer byteBufferZze = zzmhVar.zze();
                this.zzC[i] = byteBufferZze;
                if (byteBufferZze.hasRemaining()) {
                    i++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i--;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e9  */
    private final void zzH(ByteBuffer byteBuffer, long j) throws Exception {
        int iWrite;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.zzE;
            boolean z = true;
            if (byteBuffer2 != null) {
                zzafs.zza(byteBuffer2 == byteBuffer);
            } else {
                this.zzE = byteBuffer;
                if (zzaht.zza < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.zzF;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.zzF = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.zzF, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.zzG = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            if (zzaht.zza < 21) {
                int iZzf = this.zzf.zzf(this.zzv);
                if (iZzf > 0) {
                    iWrite = this.zzn.write(this.zzF, this.zzG, Math.min(iRemaining2, iZzf));
                    if (iWrite > 0) {
                        this.zzG += iWrite;
                        byteBuffer.position(byteBuffer.position() + iWrite);
                    }
                } else {
                    iWrite = 0;
                }
            } else if (this.zzO) {
                zzafs.zzd(j != C.TIME_UNSET);
                AudioTrack audioTrack = this.zzn;
                if (zzaht.zza >= 26) {
                    iWrite = audioTrack.write(byteBuffer, iRemaining2, 1, j * 1000);
                } else {
                    if (this.zzs == null) {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
                        this.zzs = byteBufferAllocate;
                        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
                        this.zzs.putInt(1431633921);
                    }
                    if (this.zzt == 0) {
                        this.zzs.putInt(4, iRemaining2);
                        this.zzs.putLong(8, j * 1000);
                        this.zzs.position(0);
                        this.zzt = iRemaining2;
                    }
                    int iRemaining3 = this.zzs.remaining();
                    if (iRemaining3 <= 0) {
                        iWrite = audioTrack.write(byteBuffer, iRemaining2, 1);
                        if (iWrite < 0) {
                            this.zzt = 0;
                        } else {
                            this.zzt -= iWrite;
                        }
                    } else {
                        int iWrite2 = audioTrack.write(this.zzs, iRemaining3, 1);
                        if (iWrite2 < 0) {
                            this.zzt = 0;
                            iWrite = iWrite2;
                        } else if (iWrite2 < iRemaining3) {
                            iWrite = 0;
                        } else {
                            iWrite = audioTrack.write(byteBuffer, iRemaining2, 1);
                            if (iWrite < 0) {
                                this.zzt = 0;
                            } else {
                                this.zzt -= iWrite;
                            }
                        }
                    }
                }
            } else {
                iWrite = this.zzn.write(byteBuffer, iRemaining2, 1);
            }
            this.zzP = SystemClock.elapsedRealtime();
            if (iWrite < 0) {
                if ((zzaht.zza < 24 || iWrite != -6) && iWrite != -32) {
                    z = false;
                }
                zzmy zzmyVar = new zzmy(iWrite, this.zzm.zza, z);
                zzmw zzmwVar = this.zzk;
                if (zzmwVar != null) {
                    zzmwVar.zzb(zzmyVar);
                }
                if (zzmyVar.zza) {
                    throw zzmyVar;
                }
                this.zzj.zza(zzmyVar);
                return;
            }
            this.zzj.zzb();
            if (zzR(this.zzn) && this.zzK && this.zzk != null && iWrite < iRemaining2 && !this.zzR) {
                long jZzg = this.zzf.zzg(0L);
                zznu zznuVar = (zznu) this.zzk;
                if (zznuVar.zza.zzl != null) {
                    zznuVar.zza.zzl.zza(jZzg);
                }
            }
            int i = this.zzm.zzc;
            this.zzv += (long) iWrite;
            if (iWrite == iRemaining2) {
                this.zzE = null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0029 -> B:5:0x0009). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final boolean zzI() throws com.google.android.gms.internal.ads.zzmy {
        /*
            r9 = this;
            int r0 = r9.zzH
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 != r1) goto Lb
            r9.zzH = r3
        L9:
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            int r4 = r9.zzH
            com.google.android.gms.internal.ads.zzmh[] r5 = r9.zzB
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L2f
            r4 = r5[r4]
            if (r0 == 0) goto L1f
            r4.zzd()
        L1f:
            r9.zzG(r7)
            boolean r0 = r4.zzf()
            if (r0 != 0) goto L29
            return r3
        L29:
            int r0 = r9.zzH
            int r0 = r0 + r2
            r9.zzH = r0
            goto L9
        L2f:
            java.nio.ByteBuffer r0 = r9.zzE
            if (r0 == 0) goto L3b
            r9.zzH(r0, r7)
            java.nio.ByteBuffer r0 = r9.zzE
            if (r0 == 0) goto L3b
            return r3
        L3b:
            r9.zzH = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zznq.zzI():boolean");
    }

    private final void zzJ() {
        if (zzO()) {
            if (zzaht.zza >= 21) {
                this.zzn.setVolume(this.zzA);
                return;
            }
            AudioTrack audioTrack = this.zzn;
            float f = this.zzA;
            audioTrack.setStereoVolume(f, f);
        }
    }

    private final void zzK(zzku zzkuVar, boolean z) {
        zznk zznkVarZzL = zzL();
        if (zzkuVar.equals(zznkVarZzL.zza) && z == zznkVarZzL.zzb) {
            return;
        }
        zznk zznkVar = new zznk(zzkuVar, z, C.TIME_UNSET, C.TIME_UNSET, null);
        if (zzO()) {
            this.zzp = zznkVar;
        } else {
            this.zzq = zznkVar;
        }
    }

    private final zznk zzL() {
        zznk zznkVar = this.zzp;
        if (zznkVar != null) {
            return zznkVar;
        }
        return !this.zzg.isEmpty() ? this.zzg.getLast() : this.zzq;
    }

    private final void zzM(long j) {
        zzku zzkuVar;
        boolean z;
        if (zzN()) {
            zznj zznjVar = this.zzS;
            zzkuVar = zzL().zza;
            zznjVar.zzb(zzkuVar);
        } else {
            zzkuVar = zzku.zza;
        }
        zzku zzkuVar2 = zzkuVar;
        if (zzN()) {
            zznj zznjVar2 = this.zzS;
            boolean z2 = zzL().zzb;
            zznjVar2.zzc(z2);
            z = z2;
        } else {
            z = false;
        }
        this.zzg.add(new zznk(zzkuVar2, z, Math.max(0L, j), this.zzm.zza(zzQ()), null));
        zzmh[] zzmhVarArr = this.zzm.zzi;
        ArrayList arrayList = new ArrayList();
        for (zzmh zzmhVar : zzmhVarArr) {
            if (zzmhVar.zzb()) {
                arrayList.add(zzmhVar);
            } else {
                zzmhVar.zzg();
            }
        }
        int size = arrayList.size();
        this.zzB = (zzmh[]) arrayList.toArray(new zzmh[size]);
        this.zzC = new ByteBuffer[size];
        zzF();
        zzmw zzmwVar = this.zzk;
        if (zzmwVar != null) {
            ((zznu) zzmwVar).zza.zzc.zzh(z);
        }
    }

    private final boolean zzN() {
        if (this.zzO || !MimeTypes.AUDIO_RAW.equals(this.zzm.zza.zzl)) {
            return false;
        }
        int i = this.zzm.zza.zzA;
        return true;
    }

    private final boolean zzO() {
        return this.zzn != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long zzP() {
        zzni zzniVar = this.zzm;
        int i = zzniVar.zzc;
        return this.zzu / ((long) zzniVar.zzb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long zzQ() {
        zzni zzniVar = this.zzm;
        int i = zzniVar.zzc;
        return this.zzv / ((long) zzniVar.zzd);
    }

    private static boolean zzR(AudioTrack audioTrack) {
        return zzaht.zza >= 29 && audioTrack.isOffloadedPlayback();
    }

    private final void zzS() {
        if (this.zzJ) {
            return;
        }
        this.zzJ = true;
        this.zzf.zzi(zzQ());
        this.zzn.stop();
        this.zzt = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzmz
    public final void zza(zzmw zzmwVar) {
        this.zzk = zzmwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzmz
    public final boolean zzb(zzjq zzjqVar) {
        return zzc(zzjqVar) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzmz
    public final int zzc(zzjq zzjqVar) {
        if (!MimeTypes.AUDIO_RAW.equals(zzjqVar.zzl)) {
            int i = zzaht.zza;
            return 0;
        }
        if (zzaht.zzO(zzjqVar.zzA)) {
            return zzjqVar.zzA != 2 ? 1 : 2;
        }
        int i2 = zzjqVar.zzA;
        StringBuilder sb = new StringBuilder(33);
        sb.append("Invalid PCM encoding: ");
        sb.append(i2);
        Log.w("DefaultAudioSink", sb.toString());
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzmz
    public final long zzd(boolean z) {
        long jZzI;
        if (!zzO() || this.zzy) {
            return Long.MIN_VALUE;
        }
        long jMin = Math.min(this.zzf.zzb(z), this.zzm.zza(zzQ()));
        while (!this.zzg.isEmpty() && jMin >= this.zzg.getFirst().zzd) {
            this.zzq = this.zzg.remove();
        }
        zznk zznkVar = this.zzq;
        long j = jMin - zznkVar.zzd;
        if (zznkVar.zza.equals(zzku.zza)) {
            jZzI = this.zzq.zzc + j;
        } else if (this.zzg.isEmpty()) {
            jZzI = this.zzS.zzd(j) + this.zzq.zzc;
        } else {
            zznk first = this.zzg.getFirst();
            jZzI = first.zzc - zzaht.zzI(first.zzd - jMin, this.zzq.zza.zzb);
        }
        return jZzI + this.zzm.zza(this.zzS.zze());
    }

    @Override // com.google.android.gms.internal.ads.zzmz
    public final void zze(zzjq zzjqVar, int i, int[] iArr) throws zzmu {
        if (!MimeTypes.AUDIO_RAW.equals(zzjqVar.zzl)) {
            int i2 = zzjqVar.zzz;
            int i3 = zzaht.zza;
            String strValueOf = String.valueOf(zzjqVar);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 37);
            sb.append("Unable to configure passthrough for: ");
            sb.append(strValueOf);
            throw new zzmu(sb.toString(), zzjqVar);
        }
        zzafs.zza(zzaht.zzO(zzjqVar.zzA));
        int iZzR = zzaht.zzR(zzjqVar.zzA, zzjqVar.zzy);
        int i4 = zzjqVar.zzA;
        zzmh[] zzmhVarArr = this.zzc;
        this.zzb.zzo(zzjqVar.zzB, zzjqVar.zzC);
        if (zzaht.zza < 21 && zzjqVar.zzy == 8 && iArr == null) {
            iArr = new int[6];
            for (int i5 = 0; i5 < 6; i5++) {
                iArr[i5] = i5;
            }
        }
        this.zza.zzo(iArr);
        zzmf zzmfVar = new zzmf(zzjqVar.zzz, zzjqVar.zzy, zzjqVar.zzA);
        for (zzmh zzmhVar : zzmhVarArr) {
            try {
                zzmf zzmfVarZza = zzmhVar.zza(zzmfVar);
                if (true == zzmhVar.zzb()) {
                    zzmfVar = zzmfVarZza;
                }
            } catch (zzmg e) {
                throw new zzmu(e, zzjqVar);
            }
        }
        int i6 = zzmfVar.zzd;
        int i7 = zzmfVar.zzb;
        int iZzQ = zzaht.zzQ(zzmfVar.zzc);
        int iZzR2 = zzaht.zzR(i6, zzmfVar.zzc);
        if (i6 == 0) {
            String strValueOf2 = String.valueOf(zzjqVar);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 48);
            sb2.append("Invalid output encoding (mode=0) for: ");
            sb2.append(strValueOf2);
            throw new zzmu(sb2.toString(), zzjqVar);
        }
        if (iZzQ == 0) {
            String strValueOf3 = String.valueOf(zzjqVar);
            StringBuilder sb3 = new StringBuilder(String.valueOf(strValueOf3).length() + 54);
            sb3.append("Invalid output channel config (mode=0) for: ");
            sb3.append(strValueOf3);
            throw new zzmu(sb3.toString(), zzjqVar);
        }
        this.zzQ = false;
        zzni zzniVar = new zzni(zzjqVar, iZzR, 0, iZzR2, i7, iZzQ, i6, 0, false, zzmhVarArr);
        if (zzO()) {
            this.zzl = zzniVar;
        } else {
            this.zzm = zzniVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzmz
    public final void zzf() {
        this.zzK = true;
        if (zzO()) {
            this.zzf.zzc();
            this.zzn.play();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzmz
    public final void zzg() {
        this.zzx = true;
    }

    @Override // com.google.android.gms.internal.ads.zzmz
    public final boolean zzh(ByteBuffer byteBuffer, long j, int i) throws Exception {
        ByteBuffer byteBuffer2 = this.zzD;
        zzafs.zza(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.zzl != null) {
            if (!zzI()) {
                return false;
            }
            zzni zzniVar = this.zzl;
            zzni zzniVar2 = this.zzm;
            int i2 = zzniVar2.zzc;
            int i3 = zzniVar.zzc;
            if (zzniVar2.zzg == zzniVar.zzg && zzniVar2.zze == zzniVar.zze && zzniVar2.zzf == zzniVar.zzf && zzniVar2.zzd == zzniVar.zzd) {
                this.zzm = zzniVar;
                this.zzl = null;
                if (zzR(this.zzn)) {
                    this.zzn.setOffloadEndOfStream();
                    AudioTrack audioTrack = this.zzn;
                    zzjq zzjqVar = this.zzm.zza;
                    audioTrack.setOffloadDelayPadding(zzjqVar.zzB, zzjqVar.zzC);
                    this.zzR = true;
                }
            } else {
                zzS();
                if (zzk()) {
                    return false;
                }
                zzv();
            }
            zzM(j);
        }
        if (!zzO()) {
            try {
                this.zze.block();
                try {
                    zzni zzniVar3 = this.zzm;
                    if (zzniVar3 == null) {
                        throw null;
                    }
                    AudioTrack audioTrackZzc = zzniVar3.zzc(this.zzO, this.zzo, this.zzM);
                    this.zzn = audioTrackZzc;
                    if (zzR(audioTrackZzc)) {
                        AudioTrack audioTrack2 = this.zzn;
                        if (this.zzh == null) {
                            this.zzh = new zznp(this);
                        }
                        this.zzh.zza(audioTrack2);
                        AudioTrack audioTrack3 = this.zzn;
                        zzjq zzjqVar2 = this.zzm.zza;
                        audioTrack3.setOffloadDelayPadding(zzjqVar2.zzB, zzjqVar2.zzC);
                    }
                    this.zzM = this.zzn.getAudioSessionId();
                    zznd zzndVar = this.zzf;
                    AudioTrack audioTrack4 = this.zzn;
                    zzni zzniVar4 = this.zzm;
                    int i4 = zzniVar4.zzc;
                    zzndVar.zza(audioTrack4, false, zzniVar4.zzg, zzniVar4.zzd, zzniVar4.zzh);
                    zzJ();
                    int i5 = this.zzN.zza;
                    this.zzy = true;
                } catch (zzmv e) {
                    zzmw zzmwVar = this.zzk;
                    if (zzmwVar != null) {
                        zzmwVar.zzb(e);
                    }
                    throw e;
                }
            } catch (zzmv e2) {
                this.zzi.zza(e2);
                return false;
            }
        }
        this.zzi.zzb();
        if (this.zzy) {
            this.zzz = Math.max(0L, j);
            this.zzx = false;
            this.zzy = false;
            zzM(j);
            if (this.zzK) {
                zzf();
            }
        }
        if (!this.zzf.zze(zzQ())) {
            return false;
        }
        if (this.zzD == null) {
            zzafs.zza(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            int i6 = this.zzm.zzc;
            if (this.zzp != null) {
                if (!zzI()) {
                    return false;
                }
                zzM(j);
                this.zzp = null;
            }
            long jZzP = this.zzz + (((zzP() - this.zzb.zzq()) * 1000000) / ((long) this.zzm.zza.zzz));
            if (!this.zzx && Math.abs(jZzP - j) > 200000) {
                this.zzk.zzb(new zzmx(j, jZzP));
                this.zzx = true;
            }
            if (this.zzx) {
                if (!zzI()) {
                    return false;
                }
                long j2 = j - jZzP;
                this.zzz += j2;
                this.zzx = false;
                zzM(j);
                zzmw zzmwVar2 = this.zzk;
                if (zzmwVar2 != null && j2 != 0) {
                    ((zznu) zzmwVar2).zza.zzY();
                }
            }
            int i7 = this.zzm.zzc;
            this.zzu += (long) byteBuffer.remaining();
            this.zzD = byteBuffer;
        }
        zzG(j);
        if (!this.zzD.hasRemaining()) {
            this.zzD = null;
            return true;
        }
        if (!this.zzf.zzh(zzQ())) {
            return false;
        }
        Log.w("DefaultAudioSink", "Resetting stalled audio track");
        zzv();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzmz
    public final void zzi() throws zzmy {
        if (!this.zzI && zzO() && zzI()) {
            zzS();
            this.zzI = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzmz
    public final boolean zzj() {
        return !zzO() || (this.zzI && !zzk());
    }

    @Override // com.google.android.gms.internal.ads.zzmz
    public final boolean zzk() {
        return zzO() && this.zzf.zzj(zzQ());
    }

    @Override // com.google.android.gms.internal.ads.zzmz
    public final void zzl(zzku zzkuVar) {
        zzK(new zzku(zzaht.zzA(zzkuVar.zzb, 0.1f, 8.0f), zzaht.zzA(zzkuVar.zzc, 0.1f, 8.0f)), zzL().zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzmz
    public final zzku zzm() {
        return zzL().zza;
    }

    @Override // com.google.android.gms.internal.ads.zzmz
    public final void zzn(boolean z) {
        zzK(zzL().zza, z);
    }

    @Override // com.google.android.gms.internal.ads.zzmz
    public final void zzo(zzmd zzmdVar) {
        if (this.zzo.equals(zzmdVar)) {
            return;
        }
        this.zzo = zzmdVar;
        if (this.zzO) {
            return;
        }
        zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzmz
    public final void zzp(int i) {
        if (this.zzM != i) {
            this.zzM = i;
            this.zzL = i != 0;
            zzv();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzmz
    public final void zzq(zzne zzneVar) {
        if (this.zzN.equals(zzneVar)) {
            return;
        }
        int i = zzneVar.zza;
        float f = zzneVar.zzb;
        if (this.zzn != null) {
            int i2 = this.zzN.zza;
        }
        this.zzN = zzneVar;
    }

    @Override // com.google.android.gms.internal.ads.zzmz
    public final void zzr() {
        zzafs.zzd(zzaht.zza >= 21);
        zzafs.zzd(this.zzL);
        if (this.zzO) {
            return;
        }
        this.zzO = true;
        zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzmz
    public final void zzs() {
        if (this.zzO) {
            this.zzO = false;
            zzv();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzmz
    public final void zzt(float f) {
        if (this.zzA != f) {
            this.zzA = f;
            zzJ();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzmz
    public final void zzu() {
        this.zzK = false;
        if (zzO() && this.zzf.zzk()) {
            this.zzn.pause();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzmz
    public final void zzv() {
        if (zzO()) {
            this.zzu = 0L;
            this.zzv = 0L;
            this.zzw = 0L;
            this.zzR = false;
            this.zzq = new zznk(zzL().zza, zzL().zzb, 0L, 0L, null);
            this.zzz = 0L;
            this.zzp = null;
            this.zzg.clear();
            this.zzD = null;
            this.zzE = null;
            this.zzJ = false;
            this.zzI = false;
            this.zzH = -1;
            this.zzs = null;
            this.zzt = 0;
            this.zzb.zzp();
            zzF();
            if (this.zzf.zzd()) {
                this.zzn.pause();
            }
            if (zzR(this.zzn)) {
                zznp zznpVar = this.zzh;
                if (zznpVar == null) {
                    throw null;
                }
                zznpVar.zzb(this.zzn);
            }
            AudioTrack audioTrack = this.zzn;
            this.zzn = null;
            if (zzaht.zza < 21 && !this.zzL) {
                this.zzM = 0;
            }
            zzni zzniVar = this.zzl;
            if (zzniVar != null) {
                this.zzm = zzniVar;
                this.zzl = null;
            }
            this.zzf.zzl();
            this.zze.close();
            new zznh(this, "ExoPlayer:AudioTrackReleaseThread", audioTrack).start();
        }
        this.zzj.zzb();
        this.zzi.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzmz
    public final void zzw() {
        zzv();
        for (zzmh zzmhVar : this.zzc) {
            zzmhVar.zzh();
        }
        zzmh[] zzmhVarArr = this.zzd;
        int length = zzmhVarArr.length;
        for (int i = 0; i <= 0; i++) {
            zzmhVarArr[i].zzh();
        }
        this.zzK = false;
        this.zzQ = false;
    }
}
