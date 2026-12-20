package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.SystemClock;
import com.google.android.exoplayer2.C;
import com.google.common.base.Ascii;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzann extends zzajd {
    private static final byte[] zzb = zzarj.zzm("0000016742C00BDA259000000168CE0F13200000016588840DCE7118A0002FBF1C31C3275D78");
    private boolean zzA;
    private int zzB;
    private int zzC;
    private boolean zzD;
    private boolean zzE;
    private boolean zzF;
    private boolean zzG;
    private boolean zzH;
    protected zzall zza;
    private final zzanp zzc;
    private final zzalm zzd;
    private final zzalm zze;
    private final zzaju zzf;
    private final List<Long> zzg;
    private final MediaCodec.BufferInfo zzh;
    private zzajt zzi;
    private MediaCodec zzj;
    private zzanl zzk;
    private boolean zzl;
    private boolean zzm;
    private boolean zzn;
    private boolean zzo;
    private boolean zzp;
    private boolean zzq;
    private boolean zzr;
    private boolean zzs;
    private boolean zzt;
    private ByteBuffer[] zzu;
    private ByteBuffer[] zzv;
    private long zzw;
    private int zzx;
    private int zzy;
    private boolean zzz;

    public zzann(int i, zzanp zzanpVar, zzalr zzalrVar, boolean z) {
        super(i);
        zzaqu.zzd(zzarj.zza >= 16);
        this.zzc = zzanpVar;
        this.zzd = new zzalm(0);
        this.zze = new zzalm(0);
        this.zzf = new zzaju();
        this.zzg = new ArrayList();
        this.zzh = new MediaCodec.BufferInfo();
        this.zzB = 0;
        this.zzC = 0;
    }

    private final boolean zzN() throws zzajf {
        MediaCodec mediaCodec = this.zzj;
        if (mediaCodec == null || this.zzC == 2 || this.zzF) {
            return false;
        }
        if (this.zzx < 0) {
            int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
            this.zzx = iDequeueInputBuffer;
            if (iDequeueInputBuffer < 0) {
                return false;
            }
            zzalm zzalmVar = this.zzd;
            zzalmVar.zzb = this.zzu[iDequeueInputBuffer];
            zzalmVar.zza();
        }
        if (this.zzC == 1) {
            if (!this.zzo) {
                this.zzE = true;
                this.zzj.queueInputBuffer(this.zzx, 0, 0, 0L, 4);
                this.zzx = -1;
            }
            this.zzC = 2;
            return false;
        }
        if (this.zzs) {
            this.zzs = false;
            this.zzd.zzb.put(zzb);
            MediaCodec mediaCodec2 = this.zzj;
            int i = this.zzx;
            int length = zzb.length;
            mediaCodec2.queueInputBuffer(i, 0, 38, 0L, 0);
            this.zzx = -1;
            this.zzD = true;
            return true;
        }
        if (this.zzB == 1) {
            for (int i2 = 0; i2 < this.zzi.zzh.size(); i2++) {
                this.zzd.zzb.put(this.zzi.zzh.get(i2));
            }
            this.zzB = 2;
        }
        int iPosition = this.zzd.zzb.position();
        int iZzA = zzA(this.zzf, this.zzd, false);
        if (iZzA == -3) {
            return false;
        }
        if (iZzA == -5) {
            if (this.zzB == 2) {
                this.zzd.zza();
                this.zzB = 1;
            }
            zzL(this.zzf.zza);
            return true;
        }
        if (this.zzd.zzc()) {
            if (this.zzB == 2) {
                this.zzd.zza();
                this.zzB = 1;
            }
            this.zzF = true;
            if (!this.zzD) {
                zzO();
                return false;
            }
            try {
                if (!this.zzo) {
                    this.zzE = true;
                    this.zzj.queueInputBuffer(this.zzx, 0, 0, 0L, 4);
                    this.zzx = -1;
                }
                return false;
            } catch (MediaCodec.CryptoException e) {
                throw zzajf.zza(e, zzz());
            }
        }
        if (this.zzH && !this.zzd.zzd()) {
            this.zzd.zza();
            if (this.zzB == 2) {
                this.zzB = 1;
            }
            return true;
        }
        this.zzH = false;
        boolean zZzi = this.zzd.zzi();
        if (this.zzl && !zZzi) {
            ByteBuffer byteBuffer = this.zzd.zzb;
            byte[] bArr = zzara.zza;
            int iPosition2 = byteBuffer.position();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                int i5 = i3 + 1;
                if (i5 >= iPosition2) {
                    byteBuffer.clear();
                    break;
                }
                int i6 = byteBuffer.get(i3) & 255;
                if (i4 == 3) {
                    if (i6 == 1) {
                        if ((byteBuffer.get(i5) & Ascii.US) == 7) {
                            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                            byteBufferDuplicate.position(i3 - 3);
                            byteBufferDuplicate.limit(iPosition2);
                            byteBuffer.position(0);
                            byteBuffer.put(byteBufferDuplicate);
                            break;
                        }
                        i6 = 1;
                    }
                } else if (i6 == 0) {
                    i4++;
                }
                if (i6 != 0) {
                    i4 = 0;
                }
                i3 = i5;
            }
            if (this.zzd.zzb.position() == 0) {
                return true;
            }
            this.zzl = false;
        }
        try {
            zzalm zzalmVar2 = this.zzd;
            long j = zzalmVar2.zzc;
            if (zzalmVar2.zzb()) {
                this.zzg.add(Long.valueOf(j));
            }
            this.zzd.zzb.flip();
            zzZ(this.zzd);
            if (zZzi) {
                MediaCodec.CryptoInfo cryptoInfoZzb = this.zzd.zza.zzb();
                if (iPosition != 0) {
                    if (cryptoInfoZzb.numBytesOfClearData == null) {
                        cryptoInfoZzb.numBytesOfClearData = new int[1];
                    }
                    int[] iArr = cryptoInfoZzb.numBytesOfClearData;
                    iArr[0] = iArr[0] + iPosition;
                }
                this.zzj.queueSecureInputBuffer(this.zzx, 0, cryptoInfoZzb, j, 0);
            } else {
                this.zzj.queueInputBuffer(this.zzx, 0, this.zzd.zzb.limit(), j, 0);
            }
            this.zzx = -1;
            this.zzD = true;
            this.zzB = 0;
            this.zza.zzc++;
            return true;
        } catch (MediaCodec.CryptoException e2) {
            throw zzajf.zza(e2, zzz());
        }
    }

    private final void zzO() throws zzajf {
        if (this.zzC == 2) {
            zzY();
            zzU();
        } else {
            this.zzG = true;
            zzR();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zzD(long j, long j2) throws zzajf {
        boolean zZzQ;
        int iDequeueOutputBuffer;
        boolean z;
        if (this.zzG) {
            zzR();
            return;
        }
        if (this.zzi == null) {
            this.zze.zza();
            int iZzA = zzA(this.zzf, this.zze, true);
            if (iZzA != -5) {
                if (iZzA == -4) {
                    zzaqu.zzd(this.zze.zzc());
                    this.zzF = true;
                    zzO();
                    return;
                }
                return;
            }
            zzL(this.zzf.zza);
        }
        zzU();
        if (this.zzj != null) {
            zzarh.zza("drainAndFeed");
            while (true) {
                if (this.zzy < 0) {
                    if (this.zzq && this.zzE) {
                        try {
                            iDequeueOutputBuffer = this.zzj.dequeueOutputBuffer(this.zzh, 0L);
                            this.zzy = iDequeueOutputBuffer;
                        } catch (IllegalStateException unused) {
                            zzO();
                            if (this.zzG) {
                                zzY();
                            }
                        }
                    } else {
                        iDequeueOutputBuffer = this.zzj.dequeueOutputBuffer(this.zzh, 0L);
                        this.zzy = iDequeueOutputBuffer;
                    }
                    if (iDequeueOutputBuffer < 0) {
                        if (iDequeueOutputBuffer != -2) {
                            if (iDequeueOutputBuffer != -3) {
                                if (!this.zzo || (!this.zzF && this.zzC != 2)) {
                                    break;
                                    break;
                                } else {
                                    zzO();
                                    break;
                                }
                            }
                            this.zzv = this.zzj.getOutputBuffers();
                        } else {
                            MediaFormat outputFormat = this.zzj.getOutputFormat();
                            if (this.zzn && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
                                this.zzt = true;
                            } else {
                                if (this.zzr) {
                                    outputFormat.setInteger("channel-count", 1);
                                }
                                zzM(this.zzj, outputFormat);
                            }
                        }
                    } else if (this.zzt) {
                        this.zzt = false;
                        this.zzj.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        this.zzy = -1;
                    } else {
                        if ((this.zzh.flags & 4) != 0) {
                            zzO();
                            this.zzy = -1;
                            break;
                        }
                        ByteBuffer byteBuffer = this.zzv[this.zzy];
                        if (byteBuffer != null) {
                            byteBuffer.position(this.zzh.offset);
                            byteBuffer.limit(this.zzh.offset + this.zzh.size);
                        }
                        long j3 = this.zzh.presentationTimeUs;
                        int size = this.zzg.size();
                        int i = 0;
                        while (true) {
                            if (i >= size) {
                                z = false;
                                break;
                            } else {
                                if (this.zzg.get(i).longValue() == j3) {
                                    this.zzg.remove(i);
                                    z = true;
                                    break;
                                }
                                i++;
                            }
                        }
                        this.zzz = z;
                    }
                }
                if (this.zzq && this.zzE) {
                    try {
                        MediaCodec mediaCodec = this.zzj;
                        ByteBuffer[] byteBufferArr = this.zzv;
                        int i2 = this.zzy;
                        zZzQ = zzQ(j, j2, mediaCodec, byteBufferArr[i2], i2, this.zzh.flags, this.zzh.presentationTimeUs, this.zzz);
                    } catch (IllegalStateException unused2) {
                        zzO();
                        if (this.zzG) {
                            zzY();
                        }
                    }
                } else {
                    MediaCodec mediaCodec2 = this.zzj;
                    ByteBuffer[] byteBufferArr2 = this.zzv;
                    int i3 = this.zzy;
                    zZzQ = zzQ(j, j2, mediaCodec2, byteBufferArr2[i3], i3, this.zzh.flags, this.zzh.presentationTimeUs, this.zzz);
                }
                if (!zZzQ) {
                    break;
                }
                long j4 = this.zzh.presentationTimeUs;
                this.zzy = -1;
            }
            while (zzN()) {
            }
            zzarh.zzb();
        } else {
            zzB(j);
            this.zze.zza();
            int iZzA2 = zzA(this.zzf, this.zze, false);
            if (iZzA2 == -5) {
                zzL(this.zzf.zza);
            } else if (iZzA2 == -4) {
                zzaqu.zzd(this.zze.zzc());
                this.zzF = true;
                zzO();
            }
        }
        this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public boolean zzE() {
        if (this.zzi != null) {
            if (zzC() || this.zzy >= 0) {
                return true;
            }
            if (this.zzw != C.TIME_UNSET && SystemClock.elapsedRealtime() < this.zzw) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public boolean zzF() {
        return this.zzG;
    }

    @Override // com.google.android.gms.internal.ads.zzajz
    public final int zzG(zzajt zzajtVar) throws zzajf {
        try {
            return zzH(this.zzc, zzajtVar);
        } catch (zzans e) {
            throw zzajf.zza(e, zzz());
        }
    }

    protected abstract int zzH(zzanp zzanpVar, zzajt zzajtVar) throws zzans;

    protected zzanl zzI(zzanp zzanpVar, zzajt zzajtVar, boolean z) throws zzans {
        return zzanw.zza(zzajtVar.zzf, false);
    }

    protected abstract void zzJ(zzanl zzanlVar, MediaCodec mediaCodec, zzajt zzajtVar, MediaCrypto mediaCrypto) throws zzans;

    protected void zzK(String str, long j, long j2) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    protected void zzL(zzajt zzajtVar) throws zzajf {
        boolean z;
        zzajt zzajtVar2 = this.zzi;
        this.zzi = zzajtVar;
        if (!zzarj.zza(zzajtVar.zzi, zzajtVar2 == null ? null : zzajtVar2.zzi) && this.zzi.zzi != null) {
            throw zzajf.zza(new IllegalStateException("Media requires a DrmSessionManager"), zzz());
        }
        MediaCodec mediaCodec = this.zzj;
        if (mediaCodec == null || !zzaa(mediaCodec, this.zzk.zzb, zzajtVar2, this.zzi)) {
            if (this.zzD) {
                this.zzC = 1;
                return;
            } else {
                zzY();
                zzU();
                return;
            }
        }
        this.zzA = true;
        this.zzB = 1;
        if (this.zzn) {
            zzajt zzajtVar3 = this.zzi;
            z = zzajtVar3.zzj == zzajtVar2.zzj && zzajtVar3.zzk == zzajtVar2.zzk;
        }
        this.zzs = z;
    }

    protected void zzM(MediaCodec mediaCodec, MediaFormat mediaFormat) throws zzajf {
        throw null;
    }

    protected abstract boolean zzQ(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws zzajf;

    protected void zzR() throws zzajf {
    }

    protected final void zzU() throws zzajf {
        zzajt zzajtVar;
        if (this.zzj != null || (zzajtVar = this.zzi) == null) {
            return;
        }
        zzanl zzanlVarZzI = this.zzk;
        if (zzanlVarZzI == null) {
            try {
                zzanlVarZzI = zzI(this.zzc, zzajtVar, false);
                this.zzk = zzanlVarZzI;
                if (zzanlVarZzI == null) {
                    throw zzajf.zza(new zzanm(this.zzi, (Throwable) null, false, -49999), zzz());
                }
            } catch (zzans e) {
                throw zzajf.zza(new zzanm(this.zzi, (Throwable) e, false, -49998), zzz());
            }
        }
        if (zzV(zzanlVarZzI)) {
            String str = this.zzk.zza;
            this.zzl = zzarj.zza < 21 && this.zzi.zzh.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
            this.zzm = zzarj.zza < 18 || (zzarj.zza == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (zzarj.zza == 19 && zzarj.zzd.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
            this.zzn = zzarj.zza < 24 && ("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str)) && ("flounder".equals(zzarj.zzb) || "flounder_lte".equals(zzarj.zzb) || "grouper".equals(zzarj.zzb) || "tilapia".equals(zzarj.zzb));
            this.zzo = zzarj.zza <= 17 && ("OMX.rk.video_decoder.avc".equals(str) || "OMX.allwinner.video.decoder.avc".equals(str));
            this.zzp = (zzarj.zza <= 23 && "OMX.google.vorbis.decoder".equals(str)) || (zzarj.zza <= 19 && "hb2000".equals(zzarj.zzb) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str)));
            this.zzq = zzarj.zza == 21 && "OMX.google.aac.decoder".equals(str);
            this.zzr = zzarj.zza <= 18 && this.zzi.zzr == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                String strValueOf = String.valueOf(str);
                zzarh.zza(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
                this.zzj = MediaCodec.createByCodecName(str);
                zzarh.zzb();
                zzarh.zza("configureCodec");
                zzJ(this.zzk, this.zzj, this.zzi, null);
                zzarh.zzb();
                zzarh.zza("startCodec");
                this.zzj.start();
                zzarh.zzb();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                zzK(str, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
                this.zzu = this.zzj.getInputBuffers();
                this.zzv = this.zzj.getOutputBuffers();
                this.zzw = zze() == 2 ? SystemClock.elapsedRealtime() + 1000 : C.TIME_UNSET;
                this.zzx = -1;
                this.zzy = -1;
                this.zzH = true;
                this.zza.zza++;
            } catch (Exception e2) {
                throw zzajf.zza(new zzanm(this.zzi, (Throwable) e2, false, str), zzz());
            }
        }
    }

    protected boolean zzV(zzanl zzanlVar) {
        return true;
    }

    protected final MediaCodec zzW() {
        return this.zzj;
    }

    protected final zzanl zzX() {
        return this.zzk;
    }

    protected void zzY() {
        this.zzw = C.TIME_UNSET;
        this.zzx = -1;
        this.zzy = -1;
        this.zzz = false;
        this.zzg.clear();
        this.zzu = null;
        this.zzv = null;
        this.zzk = null;
        this.zzA = false;
        this.zzD = false;
        this.zzl = false;
        this.zzm = false;
        this.zzn = false;
        this.zzo = false;
        this.zzp = false;
        this.zzr = false;
        this.zzs = false;
        this.zzt = false;
        this.zzE = false;
        this.zzB = 0;
        this.zzC = 0;
        this.zzd.zzb = null;
        MediaCodec mediaCodec = this.zzj;
        if (mediaCodec != null) {
            this.zza.zzb++;
            try {
                mediaCodec.stop();
                try {
                    this.zzj.release();
                } finally {
                    this.zzj = null;
                }
            } catch (Throwable th) {
                try {
                    this.zzj.release();
                    throw th;
                } finally {
                    this.zzj = null;
                }
            }
        }
    }

    protected void zzZ(zzalm zzalmVar) {
    }

    protected boolean zzaa(MediaCodec mediaCodec, boolean z, zzajt zzajtVar, zzajt zzajtVar2) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzajd, com.google.android.gms.internal.ads.zzajz
    public final int zzq() {
        return 4;
    }

    @Override // com.google.android.gms.internal.ads.zzajd
    protected void zzs(boolean z) throws zzajf {
        this.zza = new zzall();
    }

    @Override // com.google.android.gms.internal.ads.zzajd
    protected void zzu(long j, boolean z) throws zzajf {
        this.zzF = false;
        this.zzG = false;
        if (this.zzj != null) {
            this.zzw = C.TIME_UNSET;
            this.zzx = -1;
            this.zzy = -1;
            this.zzH = true;
            this.zzz = false;
            this.zzg.clear();
            this.zzs = false;
            this.zzt = false;
            if (this.zzm || ((this.zzp && this.zzE) || this.zzC != 0)) {
                zzY();
                zzU();
            } else {
                this.zzj.flush();
                this.zzD = false;
            }
            if (!this.zzA || this.zzi == null) {
                return;
            }
            this.zzB = 1;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajd
    protected void zzx() {
        this.zzi = null;
        zzY();
    }
}
