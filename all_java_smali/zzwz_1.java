package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.base.Ascii;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzwz extends zzhv {
    private static final byte[] zzb = {0, 0, 1, 103, 66, -64, Ascii.VT, -38, 37, -112, 0, 0, 1, 104, -50, Ascii.SI, 19, 32, 0, 0, 1, 101, -120, -124, Ascii.CR, -50, 113, Ascii.CAN, -96, 0, 47, -65, Ascii.FS, 49, -61, 39, 93, 120};
    private ArrayDeque<zzwx> zzA;
    private zzwy zzB;
    private zzwx zzC;
    private int zzD;
    private boolean zzE;
    private boolean zzF;
    private boolean zzG;
    private boolean zzH;
    private boolean zzI;
    private boolean zzJ;
    private boolean zzK;
    private boolean zzL;
    private boolean zzM;
    private boolean zzN;
    private zzwt zzO;
    private long zzP;
    private int zzQ;
    private int zzR;
    private ByteBuffer zzS;
    private boolean zzT;
    private boolean zzU;
    private boolean zzV;
    private boolean zzW;
    private boolean zzX;
    private boolean zzY;
    private int zzZ;
    protected zzoi zza;
    private int zzaa;
    private int zzab;
    private boolean zzac;
    private boolean zzad;
    private boolean zzae;
    private long zzaf;
    private long zzag;
    private boolean zzah;
    private boolean zzai;
    private boolean zzaj;
    private boolean zzak;
    private zzid zzal;
    private long zzam;
    private long zzan;
    private int zzao;
    private zzxr zzap;
    private zzpa zzaq;
    private zzpa zzar;
    private final zzwu zzc;
    private final zzxb zzd;
    private final float zze;
    private final zzol zzf;
    private final zzol zzg;
    private final zzol zzh;
    private final zzws zzi;
    private final zzahp<zzjq> zzj;
    private final ArrayList<Long> zzk;
    private final MediaCodec.BufferInfo zzl;
    private final long[] zzm;
    private final long[] zzn;
    private final long[] zzo;
    private zzjq zzp;
    private zzjq zzq;
    private MediaCrypto zzr;
    private boolean zzs;
    private long zzt;
    private float zzu;
    private float zzv;
    private zzjq zzw;
    private MediaFormat zzx;
    private boolean zzy;
    private float zzz;

    public zzwz(int i, zzwu zzwuVar, zzxb zzxbVar, boolean z, float f) {
        super(i);
        this.zzc = zzwuVar;
        if (zzxbVar == null) {
            throw null;
        }
        this.zzd = zzxbVar;
        this.zze = f;
        this.zzf = new zzol(0, 0);
        this.zzg = new zzol(0, 0);
        this.zzh = new zzol(2, 0);
        this.zzi = new zzws();
        this.zzj = new zzahp<>(10);
        this.zzk = new ArrayList<>();
        this.zzl = new MediaCodec.BufferInfo();
        this.zzu = 1.0f;
        this.zzv = 1.0f;
        this.zzt = C.TIME_UNSET;
        this.zzm = new long[10];
        this.zzn = new long[10];
        this.zzo = new long[10];
        this.zzam = C.TIME_UNSET;
        this.zzan = C.TIME_UNSET;
        this.zzi.zzi(0);
        this.zzi.zzb.order(ByteOrder.nativeOrder());
        zzaq();
    }

    private final void zzY() {
        this.zzX = false;
        this.zzi.zza();
        this.zzh.zza();
        this.zzW = false;
        this.zzV = false;
    }

    private final boolean zzaA() {
        return this.zzR >= 0;
    }

    private final void zzaB() {
        this.zzQ = -1;
        this.zzg.zzb = null;
    }

    private final void zzaC() {
        this.zzR = -1;
        this.zzS = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    private final boolean zzaD() throws zzid {
        zzxr zzxrVar = this.zzap;
        boolean z = 0;
        if (zzxrVar == null || this.zzaa == 2 || this.zzah) {
            return false;
        }
        if (this.zzQ < 0) {
            int iZzc = zzxrVar.zzc();
            this.zzQ = iZzc;
            if (iZzc < 0) {
                return false;
            }
            this.zzg.zzb = this.zzap.zzf(iZzc);
            this.zzg.zza();
        }
        if (this.zzaa == 1) {
            if (!this.zzN) {
                this.zzad = true;
                this.zzap.zzh(this.zzQ, 0, 0, 0L, 4);
                zzaB();
            }
            this.zzaa = 2;
            return false;
        }
        if (this.zzL) {
            this.zzL = false;
            this.zzg.zzb.put(zzb);
            this.zzap.zzh(this.zzQ, 0, 38, 0L, 0);
            zzaB();
            this.zzac = true;
            return true;
        }
        if (this.zzZ == 1) {
            for (int i = 0; i < this.zzw.zzn.size(); i++) {
                this.zzg.zzb.put(this.zzw.zzn.get(i));
            }
            this.zzZ = 2;
        }
        int iPosition = this.zzg.zzb.position();
        zzjr zzjrVarZzB = zzB();
        try {
            int iZzF = zzF(zzjrVarZzB, this.zzg, 0);
            if (zzj()) {
                this.zzag = this.zzaf;
            }
            if (iZzF == -3) {
                return false;
            }
            if (iZzF == -5) {
                if (this.zzZ == 2) {
                    this.zzg.zza();
                    this.zzZ = 1;
                }
                zzW(zzjrVarZzB);
                return true;
            }
            if (this.zzg.zzc()) {
                if (this.zzZ == 2) {
                    this.zzg.zza();
                    this.zzZ = 1;
                }
                this.zzah = true;
                if (!this.zzac) {
                    zzaH();
                    return false;
                }
                try {
                    if (!this.zzN) {
                        this.zzad = true;
                        this.zzap.zzh(this.zzQ, 0, 0, 0L, 4);
                        zzaB();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e) {
                    throw zzE(e, this.zzp, false);
                }
            }
            if (!this.zzac && !this.zzg.zzd()) {
                this.zzg.zza();
                if (this.zzZ == 2) {
                    this.zzZ = 1;
                }
                return true;
            }
            boolean zZzj = this.zzg.zzj();
            if (zZzj) {
                this.zzg.zza.zzc(iPosition);
            }
            if (this.zzE && !zZzj) {
                ByteBuffer byteBuffer = this.zzg.zzb;
                byte[] bArr = zzagv.zza;
                int iPosition2 = byteBuffer.position();
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    int i4 = i2 + 1;
                    if (i4 >= iPosition2) {
                        byteBuffer.clear();
                        break;
                    }
                    int i5 = byteBuffer.get(i2) & 255;
                    if (i3 == 3) {
                        if (i5 == 1) {
                            if ((byteBuffer.get(i4) & Ascii.US) == 7) {
                                ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                                byteBufferDuplicate.position(i2 - 3);
                                byteBufferDuplicate.limit(iPosition2);
                                byteBuffer.position(0);
                                byteBuffer.put(byteBufferDuplicate);
                                break;
                            }
                            i5 = 1;
                        }
                    } else if (i5 == 0) {
                        i3++;
                    }
                    if (i5 != 0) {
                        i3 = 0;
                    }
                    i2 = i4;
                }
                if (this.zzg.zzb.position() == 0) {
                    return true;
                }
                this.zzE = false;
            }
            zzol zzolVar = this.zzg;
            long jZzb = zzolVar.zzd;
            zzwt zzwtVar = this.zzO;
            if (zzwtVar != null) {
                jZzb = zzwtVar.zzb(this.zzp, zzolVar);
            }
            long j = jZzb;
            if (this.zzg.zzb()) {
                this.zzk.add(Long.valueOf(j));
            }
            if (this.zzaj) {
                this.zzj.zza(j, this.zzp);
                this.zzaj = false;
            }
            if (this.zzO != null) {
                this.zzaf = Math.max(this.zzaf, this.zzg.zzd);
            } else {
                this.zzaf = Math.max(this.zzaf, j);
            }
            this.zzg.zzk();
            if (this.zzg.zze()) {
                zzas(this.zzg);
            }
            zzZ(this.zzg);
            try {
                if (zZzj) {
                    this.zzap.zzi(this.zzQ, 0, this.zzg.zza, j, 0);
                } else {
                    this.zzap.zzh(this.zzQ, 0, this.zzg.zzb.limit(), j, 0);
                }
                zzaB();
                this.zzac = true;
                this.zzZ = 0;
                zzoi zzoiVar = this.zza;
                z = zzoiVar.zzc + 1;
                zzoiVar.zzc = z;
                return true;
            } catch (MediaCodec.CryptoException e2) {
                throw zzE(e2, this.zzp, z);
            }
        } catch (zzok e3) {
            zzV(e3);
            throw zzE(zzar(e3, this.zzC), this.zzp, false);
        }
    }

    private final boolean zzaE(zzjq zzjqVar) throws zzid {
        if (zzaht.zza >= 23 && this.zzap != null && this.zzab != 3 && zze() != 0) {
            float fZzS = zzS(this.zzv, zzjqVar, zzC());
            float f = this.zzz;
            if (f == fZzS) {
                return true;
            }
            if (fZzS == -1.0f) {
                zzaG();
                return false;
            }
            if (f == -1.0f && fZzS <= this.zze) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fZzS);
            this.zzap.zzp(bundle);
            this.zzz = fZzS;
        }
        return true;
    }

    private final boolean zzaF() throws zzid {
        if (this.zzac) {
            this.zzaa = 1;
            if (this.zzF || this.zzH) {
                this.zzab = 3;
                return false;
            }
            this.zzab = 2;
        } else {
            zzaI();
        }
        return true;
    }

    private final void zzaG() throws zzid {
        if (this.zzac) {
            this.zzaa = 1;
            this.zzab = 3;
        } else {
            zzam();
            zzag();
        }
    }

    private final void zzaI() throws zzid {
        try {
            throw null;
        } catch (MediaCryptoException e) {
            throw zzE(e, this.zzp, false);
        }
    }

    private final void zzac() {
        try {
            this.zzap.zzl();
        } finally {
            zzap();
        }
    }

    private final boolean zzad(int i) throws zzid {
        zzjr zzjrVarZzB = zzB();
        this.zzf.zza();
        int iZzF = zzF(zzjrVarZzB, this.zzf, i | 4);
        if (iZzF == -5) {
            zzW(zzjrVarZzB);
            return true;
        }
        if (iZzF != -4 || !this.zzf.zzc()) {
            return false;
        }
        this.zzah = true;
        zzaH();
        return false;
    }

    protected static boolean zzax(zzjq zzjqVar) {
        Class cls = zzjqVar.zzE;
        return cls == null || zzpb.class.equals(cls);
    }

    private final boolean zzaz(long j) {
        return this.zzt == C.TIME_UNSET || SystemClock.elapsedRealtime() - j < this.zzt;
    }

    @Override // com.google.android.gms.internal.ads.zzhv
    protected void zzA() {
        try {
            zzY();
            zzam();
        } finally {
            this.zzar = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhv, com.google.android.gms.internal.ads.zzlg
    public void zzI(float f, float f2) throws zzid {
        this.zzu = f;
        this.zzv = f2;
        zzaE(this.zzw);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 9581. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // com.google.android.gms.internal.ads.zzlg
    public final void zzK(long r24, long r26) throws com.google.android.gms.internal.ads.zzid {
        /*
            Method dump skipped, instruction units count: 958
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzwz.zzK(long, long):void");
    }

    @Override // com.google.android.gms.internal.ads.zzlg
    public boolean zzL() {
        if (this.zzp != null) {
            if (zzH() || zzaA()) {
                return true;
            }
            if (this.zzP != C.TIME_UNSET && SystemClock.elapsedRealtime() < this.zzP) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzlg
    public boolean zzM() {
        return this.zzai;
    }

    @Override // com.google.android.gms.internal.ads.zzlh
    public final int zzN(zzjq zzjqVar) throws zzid {
        try {
            return zzO(this.zzd, zzjqVar);
        } catch (zzxi e) {
            throw zzE(e, zzjqVar, false);
        }
    }

    protected abstract int zzO(zzxb zzxbVar, zzjq zzjqVar) throws zzxi;

    protected abstract List<zzwx> zzP(zzxb zzxbVar, zzjq zzjqVar, boolean z) throws zzxi;

    protected boolean zzQ(zzjq zzjqVar) {
        return false;
    }

    protected zzom zzR(zzwx zzwxVar, zzjq zzjqVar, zzjq zzjqVar2) {
        throw null;
    }

    protected float zzS(float f, zzjq zzjqVar, zzjq[] zzjqVarArr) {
        throw null;
    }

    protected void zzT(String str, long j, long j2) {
        throw null;
    }

    protected void zzU(String str) {
        throw null;
    }

    protected void zzV(Exception exc) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:58:0x009c  */
    protected zzom zzW(zzjr zzjrVar) throws zzid {
        int i;
        boolean z = true;
        this.zzaj = true;
        zzjq zzjqVar = zzjrVar.zza;
        if (zzjqVar == null) {
            throw null;
        }
        if (zzjqVar.zzl == null) {
            throw zzE(new IllegalArgumentException(), zzjqVar, false);
        }
        zzpa zzpaVar = zzjrVar.zzb;
        this.zzar = zzpaVar;
        this.zzp = zzjqVar;
        if (this.zzV) {
            this.zzX = true;
            return null;
        }
        zzxr zzxrVar = this.zzap;
        if (zzxrVar == null) {
            this.zzA = null;
            zzag();
            return null;
        }
        zzwx zzwxVar = this.zzC;
        zzjq zzjqVar2 = this.zzw;
        zzpa zzpaVar2 = this.zzaq;
        if (zzpaVar2 != zzpaVar) {
            if (zzpaVar != null && zzpaVar2 != null && zzaht.zza >= 23 && !zzhx.zze.equals(zzhx.zza)) {
                zzhx.zze.equals(zzhx.zza);
            }
            zzaG();
            return new zzom(zzwxVar.zza, zzjqVar2, zzjqVar, 0, 128);
        }
        zzafs.zzd(zzpaVar == zzpaVar2 || zzaht.zza >= 23);
        zzom zzomVarZzR = zzR(zzwxVar, zzjqVar2, zzjqVar);
        int i2 = zzomVarZzR.zzd;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (zzaE(zzjqVar)) {
                        this.zzw = zzjqVar;
                        if (zzpaVar != zzpaVar2 && !zzaF()) {
                            i = 2;
                        }
                    } else {
                        i = 16;
                    }
                } else if (zzaE(zzjqVar)) {
                    this.zzY = true;
                    this.zzZ = 1;
                    int i3 = this.zzD;
                    if (i3 != 2 && (i3 != 1 || zzjqVar.zzq != zzjqVar2.zzq || zzjqVar.zzr != zzjqVar2.zzr)) {
                        z = false;
                    }
                    this.zzL = z;
                    this.zzw = zzjqVar;
                    if (zzpaVar != zzpaVar2 && !zzaF()) {
                        i = 2;
                    }
                } else {
                    i = 16;
                }
            } else if (zzaE(zzjqVar)) {
                this.zzw = zzjqVar;
                if (zzpaVar != zzpaVar2) {
                    if (!zzaF()) {
                        i = 2;
                    }
                } else if (this.zzac) {
                    this.zzaa = 1;
                    if (this.zzF || this.zzH) {
                        this.zzab = 3;
                        i = 2;
                    } else {
                        this.zzab = 1;
                    }
                }
            } else {
                i = 16;
            }
            return (zzomVarZzR.zzd != 0 || (this.zzap == zzxrVar && this.zzab != 3)) ? zzomVarZzR : new zzom(zzwxVar.zza, zzjqVar2, zzjqVar, 0, i);
        }
        zzaG();
        i = 0;
        if (zzomVarZzR.zzd != 0) {
        }
    }

    protected void zzX(zzjq zzjqVar, MediaFormat mediaFormat) throws zzid {
        throw null;
    }

    protected void zzZ(zzol zzolVar) throws zzid {
        throw null;
    }

    protected void zzaa() {
    }

    protected void zzab() throws zzid {
    }

    protected abstract void zzae(zzwx zzwxVar, zzxr zzxrVar, zzjq zzjqVar, MediaCrypto mediaCrypto, float f);

    protected abstract boolean zzaf(long j, long j2, zzxr zzxrVar, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, zzjq zzjqVar) throws zzid;

    /* JADX WARN: Code duplicated, block: B:134:0x022f  */
    /* JADX WARN: Code duplicated, block: B:186:0x02eb  */
    /* JADX WARN: Multi-variable type inference failed */
    protected final void zzag() throws zzid {
        zzjq zzjqVar;
        zzxr zzxrVar;
        zzxr zzxrVar2;
        int i;
        boolean z;
        boolean z2;
        if (this.zzap != null || this.zzV || (zzjqVar = this.zzp) == null) {
            return;
        }
        if (this.zzar == null && zzQ(zzjqVar)) {
            zzjq zzjqVar2 = this.zzp;
            zzY();
            String str = zzjqVar2.zzl;
            if (MimeTypes.AUDIO_AAC.equals(str) || MimeTypes.AUDIO_MPEG.equals(str) || MimeTypes.AUDIO_OPUS.equals(str)) {
                this.zzi.zzl(32);
            } else {
                this.zzi.zzl(1);
            }
            this.zzV = true;
            return;
        }
        this.zzaq = this.zzar;
        String str2 = this.zzp.zzl;
        if (this.zzaq != null && zzpb.zza) {
            throw zzE(this.zzaq.zza(), this.zzp, false);
        }
        try {
            zzxp zzxpVar = null;
            if (this.zzA == null) {
                try {
                    List<zzwx> listZzP = zzP(this.zzd, this.zzp, false);
                    listZzP.isEmpty();
                    this.zzA = new ArrayDeque<>();
                    if (!listZzP.isEmpty()) {
                        this.zzA.add(listZzP.get(0));
                    }
                    this.zzB = null;
                } catch (zzxi e) {
                    throw new zzwy(this.zzp, (Throwable) e, false, -49998);
                }
            }
            if (this.zzA.isEmpty()) {
                throw new zzwy(this.zzp, (Throwable) null, false, -49999);
            }
            while (this.zzap == null) {
                zzwx zzwxVarPeekFirst = this.zzA.peekFirst();
                if (!zzah(zzwxVarPeekFirst)) {
                    return;
                }
                try {
                    String str3 = zzwxVarPeekFirst.zza;
                    float fZzS = zzaht.zza < 23 ? -1.0f : zzS(this.zzv, this.zzp, zzC());
                    float f = fZzS <= this.zze ? -1.0f : fZzS;
                    try {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        String strValueOf = String.valueOf(str3);
                        zzahr.zza(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
                        zzxr zzxrVar3 = new zzxr(MediaCodec.createByCodecName(str3), zzxpVar);
                        try {
                            zzahr.zzb();
                            zzahr.zza("configureCodec");
                            try {
                                zzae(zzwxVarPeekFirst, zzxrVar3, this.zzp, null, f);
                                zzahr.zzb();
                                zzahr.zza("startCodec");
                                zzxrVar3.zzb();
                                zzahr.zzb();
                                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                this.zzap = zzxrVar3;
                                this.zzC = zzwxVarPeekFirst;
                                this.zzz = f;
                                this.zzw = this.zzp;
                                if (zzaht.zza <= 25 && "OMX.Exynos.avc.dec.secure".equals(str3) && (zzaht.zzd.startsWith("SM-T585") || zzaht.zzd.startsWith("SM-A510") || zzaht.zzd.startsWith("SM-A520") || zzaht.zzd.startsWith("SM-J700"))) {
                                    i = 2;
                                } else {
                                    i = (zzaht.zza >= 24 || !(("OMX.Nvidia.h264.decode".equals(str3) || "OMX.Nvidia.h264.decode.secure".equals(str3)) && ("flounder".equals(zzaht.zzb) || "flounder_lte".equals(zzaht.zzb) || "grouper".equals(zzaht.zzb) || "tilapia".equals(zzaht.zzb)))) ? 0 : 1;
                                }
                                this.zzD = i;
                                this.zzE = zzaht.zza < 21 && this.zzw.zzn.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str3);
                                this.zzF = zzaht.zza < 18 || (zzaht.zza == 18 && ("OMX.SEC.avc.dec".equals(str3) || "OMX.SEC.avc.dec.secure".equals(str3))) || (zzaht.zza == 19 && zzaht.zzd.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str3) || "OMX.Exynos.avc.dec.secure".equals(str3)));
                                this.zzG = zzaht.zza == 29 && "c2.android.aac.decoder".equals(str3);
                                if (zzaht.zza <= 23 && "OMX.google.vorbis.decoder".equals(str3)) {
                                    z = true;
                                } else if (zzaht.zza > 19 || !(("hb2000".equals(zzaht.zzb) || "stvm8".equals(zzaht.zzb)) && ("OMX.amlogic.avc.decoder.awesome".equals(str3) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str3)))) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                this.zzH = z;
                                this.zzI = zzaht.zza == 21 && "OMX.google.aac.decoder".equals(str3);
                                this.zzJ = zzaht.zza < 21 && "OMX.SEC.mp3.dec".equals(str3) && "samsung".equals(zzaht.zzc) && (zzaht.zzb.startsWith("baffin") || zzaht.zzb.startsWith("grand") || zzaht.zzb.startsWith("fortuna") || zzaht.zzb.startsWith("gprimelte") || zzaht.zzb.startsWith("j2y18lte") || zzaht.zzb.startsWith("ms01"));
                                this.zzK = zzaht.zza <= 18 && this.zzw.zzy == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str3);
                                String str4 = zzwxVarPeekFirst.zza;
                                if (zzaht.zza <= 25 && "OMX.rk.video_decoder.avc".equals(str4)) {
                                    z2 = true;
                                } else if ((zzaht.zza > 17 || !"OMX.allwinner.video.decoder.avc".equals(str4)) && ((zzaht.zza > 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str4) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str4))) && !(("Amazon".equals(zzaht.zzc) && "AFTS".equals(zzaht.zzd) && zzwxVarPeekFirst.zzf) || zzai()))) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                this.zzN = z2;
                                if ("c2.android.mp3.decoder".equals(zzwxVarPeekFirst.zza)) {
                                    this.zzO = new zzwt();
                                }
                                if (zze() == 2) {
                                    this.zzP = SystemClock.elapsedRealtime() + 1000;
                                }
                                this.zza.zza++;
                                zzT(str3, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
                            } catch (Exception e2) {
                                e = e2;
                                zzxrVar2 = zzxrVar3;
                                zzxrVar = zzxrVar2;
                                if (zzxrVar != null) {
                                    zzxrVar.zzm();
                                }
                                throw e;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            zzxrVar2 = zzxrVar3;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        zzxrVar = null;
                    }
                } catch (Exception e5) {
                    String strValueOf2 = String.valueOf(zzwxVarPeekFirst);
                    StringBuilder sb = new StringBuilder(String.valueOf(strValueOf2).length() + 30);
                    sb.append("Failed to initialize decoder: ");
                    sb.append(strValueOf2);
                    zzagm.zza("MediaCodecRenderer", sb.toString(), e5);
                    this.zzA.removeFirst();
                    zzwy zzwyVar = new zzwy(this.zzp, (Throwable) e5, false, zzwxVarPeekFirst);
                    zzwy zzwyVar2 = this.zzB;
                    if (zzwyVar2 == null) {
                        this.zzB = zzwyVar;
                    } else {
                        this.zzB = zzwy.zza(zzwyVar2, zzwyVar);
                    }
                    if (this.zzA.isEmpty()) {
                        throw this.zzB;
                    }
                }
                zzxpVar = null;
            }
            this.zzA = zzxpVar;
        } catch (zzwy e6) {
            throw zzE(e6, this.zzp, false);
        }
    }

    protected boolean zzah(zzwx zzwxVar) {
        return true;
    }

    protected boolean zzai() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzaj(zzid zzidVar) {
        this.zzal = zzidVar;
    }

    protected final void zzak(long j) throws zzid {
        zzjq zzjqVarZze = this.zzj.zze(j);
        if (zzjqVarZze == null && this.zzy) {
            zzjqVarZze = this.zzj.zzd();
        }
        if (zzjqVarZze != null) {
            this.zzq = zzjqVarZze;
        } else if (!this.zzy || this.zzq == null) {
            return;
        }
        zzX(this.zzq, this.zzx);
        this.zzy = false;
    }

    protected final zzwx zzal() {
        return this.zzC;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void zzam() {
        try {
            zzxr zzxrVar = this.zzap;
            if (zzxrVar != null) {
                zzxrVar.zzm();
                this.zza.zzb++;
                zzU(this.zzC.zza);
            }
        } finally {
            this.zzap = null;
            this.zzr = null;
            this.zzaq = null;
            zzaq();
        }
    }

    protected final boolean zzan() throws zzid {
        boolean zZzao = zzao();
        if (zZzao) {
            zzag();
        }
        return zZzao;
    }

    protected final boolean zzao() {
        if (this.zzap == null) {
            return false;
        }
        if (this.zzab == 3 || this.zzF || ((this.zzG && !this.zzae) || (this.zzH && this.zzad))) {
            zzam();
            return true;
        }
        zzac();
        return false;
    }

    protected void zzap() {
        zzaB();
        zzaC();
        this.zzP = C.TIME_UNSET;
        this.zzad = false;
        this.zzac = false;
        this.zzL = false;
        this.zzM = false;
        this.zzT = false;
        this.zzU = false;
        this.zzk.clear();
        this.zzaf = C.TIME_UNSET;
        this.zzag = C.TIME_UNSET;
        zzwt zzwtVar = this.zzO;
        if (zzwtVar != null) {
            zzwtVar.zza();
        }
        this.zzaa = 0;
        this.zzab = 0;
        this.zzZ = this.zzY ? 1 : 0;
    }

    protected final void zzaq() {
        zzap();
        this.zzal = null;
        this.zzO = null;
        this.zzA = null;
        this.zzC = null;
        this.zzw = null;
        this.zzx = null;
        this.zzy = false;
        this.zzae = false;
        this.zzz = -1.0f;
        this.zzD = 0;
        this.zzE = false;
        this.zzF = false;
        this.zzG = false;
        this.zzH = false;
        this.zzI = false;
        this.zzJ = false;
        this.zzK = false;
        this.zzN = false;
        this.zzY = false;
        this.zzZ = 0;
        this.zzs = false;
    }

    protected zzww zzar(Throwable th, zzwx zzwxVar) {
        return new zzww(th, zzwxVar);
    }

    protected void zzas(zzol zzolVar) throws zzid {
    }

    protected void zzat(long j) {
        while (true) {
            int i = this.zzao;
            if (i == 0 || j < this.zzo[0]) {
                return;
            }
            long[] jArr = this.zzm;
            this.zzam = jArr[0];
            this.zzan = this.zzn[0];
            int i2 = i - 1;
            this.zzao = i2;
            System.arraycopy(jArr, 1, jArr, 0, i2);
            long[] jArr2 = this.zzn;
            System.arraycopy(jArr2, 1, jArr2, 0, this.zzao);
            long[] jArr3 = this.zzo;
            System.arraycopy(jArr3, 1, jArr3, 0, this.zzao);
            zzaa();
        }
    }

    protected final float zzau() {
        return this.zzu;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzav() {
        this.zzak = true;
    }

    protected final long zzaw() {
        return this.zzan;
    }

    protected final zzxr zzay() {
        return this.zzap;
    }

    @Override // com.google.android.gms.internal.ads.zzhv, com.google.android.gms.internal.ads.zzlh
    public final int zzs() {
        return 8;
    }

    @Override // com.google.android.gms.internal.ads.zzhv
    protected void zzu(boolean z, boolean z2) throws zzid {
        this.zza = new zzoi();
    }

    @Override // com.google.android.gms.internal.ads.zzhv
    protected final void zzv(zzjq[] zzjqVarArr, long j, long j2) throws zzid {
        if (this.zzan == C.TIME_UNSET) {
            zzafs.zzd(this.zzam == C.TIME_UNSET);
            this.zzam = j;
            this.zzan = j2;
            return;
        }
        int i = this.zzao;
        if (i == 10) {
            long j3 = this.zzn[9];
            StringBuilder sb = new StringBuilder(65);
            sb.append("Too many stream changes, so dropping offset: ");
            sb.append(j3);
            Log.w("MediaCodecRenderer", sb.toString());
        } else {
            this.zzao = i + 1;
        }
        long[] jArr = this.zzm;
        int i2 = this.zzao - 1;
        jArr[i2] = j;
        this.zzn[i2] = j2;
        this.zzo[i2] = this.zzaf;
    }

    @Override // com.google.android.gms.internal.ads.zzhv
    protected void zzw(long j, boolean z) throws zzid {
        this.zzah = false;
        this.zzai = false;
        this.zzak = false;
        if (this.zzV) {
            this.zzi.zza();
            this.zzh.zza();
            this.zzW = false;
        } else {
            zzan();
        }
        if (this.zzj.zzc() > 0) {
            this.zzaj = true;
        }
        this.zzj.zzb();
        int i = this.zzao;
        if (i != 0) {
            int i2 = i - 1;
            this.zzan = this.zzn[i2];
            this.zzam = this.zzm[i2];
            this.zzao = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhv
    protected void zzz() {
        this.zzp = null;
        this.zzam = C.TIME_UNSET;
        this.zzan = C.TIME_UNSET;
        this.zzao = 0;
        if (this.zzar == null && this.zzaq == null) {
            zzao();
        } else {
            zzA();
        }
    }

    private final void zzaH() throws zzid {
        int i = this.zzab;
        if (i == 1) {
            zzac();
            return;
        }
        if (i == 2) {
            zzac();
            zzaI();
        } else if (i != 3) {
            this.zzai = true;
            zzab();
        } else {
            zzam();
            zzag();
        }
    }
}
