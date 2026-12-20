package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import com.google.android.exoplayer2.C;
import com.ironsource.sdk.constants.Constants;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzars extends zzann {
    private static final int[] zzb = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private long zzA;
    private int zzB;
    private final Context zzc;
    private final zzaru zzd;
    private final zzasc zze;
    private final boolean zzf;
    private final long[] zzg;
    private zzajt[] zzh;
    private zzarr zzi;
    private Surface zzj;
    private Surface zzk;
    private boolean zzl;
    private long zzm;
    private long zzn;
    private int zzo;
    private int zzp;
    private int zzq;
    private float zzr;
    private int zzs;
    private int zzt;
    private int zzu;
    private float zzv;
    private int zzw;
    private int zzx;
    private int zzy;
    private float zzz;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzars(Context context, zzanp zzanpVar, long j, Handler handler, zzasd zzasdVar, int i) {
        super(2, zzanpVar, null, false);
        boolean z = false;
        this.zzc = context.getApplicationContext();
        this.zzd = new zzaru(context);
        this.zze = new zzasc(handler, zzasdVar);
        if (zzarj.zza <= 22 && "foster".equals(zzarj.zzb) && "NVIDIA".equals(zzarj.zzc)) {
            z = true;
        }
        this.zzf = z;
        this.zzg = new long[10];
        this.zzA = C.TIME_UNSET;
        this.zzm = C.TIME_UNSET;
        this.zzs = -1;
        this.zzt = -1;
        this.zzv = -1.0f;
        this.zzr = -1.0f;
        zzab();
    }

    private final boolean zzT(boolean z) {
        return zzarj.zza >= 23 && (!z || zzarp.zza(this.zzc));
    }

    private final void zzab() {
        this.zzw = -1;
        this.zzx = -1;
        this.zzz = -1.0f;
        this.zzy = -1;
    }

    private final void zzac() {
        int i = this.zzw;
        int i2 = this.zzs;
        if (i == i2 && this.zzx == this.zzt && this.zzy == this.zzu && this.zzz == this.zzv) {
            return;
        }
        this.zze.zze(i2, this.zzt, this.zzu, this.zzv);
        this.zzw = this.zzs;
        this.zzx = this.zzt;
        this.zzy = this.zzu;
        this.zzz = this.zzv;
    }

    private final void zzad() {
        if (this.zzw == -1 && this.zzx == -1) {
            return;
        }
        this.zze.zze(this.zzs, this.zzt, this.zzu, this.zzv);
    }

    private final void zzae() {
        if (this.zzo > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.zze.zzd(this.zzo, jElapsedRealtime - this.zzn);
            this.zzo = 0;
            this.zzn = jElapsedRealtime;
        }
    }

    private static boolean zzaf(long j) {
        return j < -30000;
    }

    private static int zzag(zzajt zzajtVar) {
        int i = zzajtVar.zzg;
        return i != -1 ? i : zzah(zzajtVar.zzf, zzajtVar.zzj, zzajtVar.zzk);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    /* JADX WARN: Code duplicated, block: B:40:0x007b  */
    private static int zzah(String str, int i, int i2) {
        byte b;
        int iZze;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        int i3 = 4;
        switch (str) {
            case "video/3gpp":
                b = 0;
                break;
            case "video/hevc":
                b = 4;
                break;
            case "video/mp4v-es":
                b = 1;
                break;
            case "video/avc":
                b = 2;
                break;
            case "video/x-vnd.on2.vp8":
                b = 3;
                break;
            case "video/x-vnd.on2.vp9":
                b = 5;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0 || b == 1) {
            iZze = i * i2;
            i3 = 2;
        } else if (b != 2) {
            if (b == 3) {
                iZze = i * i2;
                i3 = 2;
            } else {
                if (b != 4 && b != 5) {
                    return -1;
                }
                iZze = i * i2;
            }
        } else {
            if ("BRAVIA 4K 2015".equals(zzarj.zzd)) {
                return -1;
            }
            iZze = zzarj.zze(i, 16) * zzarj.zze(i2, 16) * 256;
            i3 = 2;
        }
        return (iZze * 3) / (i3 + i3);
    }

    private static boolean zzai(boolean z, zzajt zzajtVar, zzajt zzajtVar2) {
        if (zzajtVar.zzf.equals(zzajtVar2.zzf) && zzaj(zzajtVar) == zzaj(zzajtVar2)) {
            if (z) {
                return true;
            }
            if (zzajtVar.zzj == zzajtVar2.zzj && zzajtVar.zzk == zzajtVar2.zzk) {
                return true;
            }
        }
        return false;
    }

    private static int zzaj(zzajt zzajtVar) {
        int i = zzajtVar.zzm;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    @Override // com.google.android.gms.internal.ads.zzann, com.google.android.gms.internal.ads.zzajy
    public final boolean zzE() {
        Surface surface;
        if (super.zzE() && (this.zzl || (((surface = this.zzk) != null && this.zzj == surface) || zzW() == null))) {
            this.zzm = C.TIME_UNSET;
            return true;
        }
        if (this.zzm == C.TIME_UNSET) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.zzm) {
            return true;
        }
        this.zzm = C.TIME_UNSET;
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    @Override // com.google.android.gms.internal.ads.zzann
    protected final int zzH(zzanp zzanpVar, zzajt zzajtVar) throws zzans {
        boolean z;
        String str = zzajtVar.zzf;
        if (!zzaqz.zzb(str)) {
            return 0;
        }
        zzalq zzalqVar = zzajtVar.zzi;
        if (zzalqVar != null) {
            boolean z2 = false;
            for (int i = 0; i < zzalqVar.zza; i++) {
                z2 |= zzalqVar.zza(i).zzc;
            }
            if (true != z2) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        zzanl zzanlVarZza = zzanw.zza(str, z);
        if (zzanlVarZza == null) {
            return 1;
        }
        boolean zZzd = zzanlVarZza.zzd(zzajtVar.zzc);
        if (zZzd && zzajtVar.zzj > 0 && zzajtVar.zzk > 0) {
            if (zzarj.zza >= 21) {
                zZzd = zzanlVarZza.zze(zzajtVar.zzj, zzajtVar.zzk, zzajtVar.zzl);
            } else {
                zZzd = zzajtVar.zzj * zzajtVar.zzk <= zzanw.zzc();
                if (!zZzd) {
                    int i2 = zzajtVar.zzj;
                    int i3 = zzajtVar.zzk;
                    String str2 = zzarj.zze;
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 56);
                    sb.append("FalseCheck [legacyFrameSize, ");
                    sb.append(i2);
                    sb.append("x");
                    sb.append(i3);
                    sb.append("] [");
                    sb.append(str2);
                    sb.append(Constants.RequestParameters.RIGHT_BRACKETS);
                    Log.d("MediaCodecVideoRenderer", sb.toString());
                }
            }
        }
        return (true != zZzd ? 2 : 3) | (true != zzanlVarZza.zzb ? 4 : 8) | (true == zzanlVarZza.zzc ? 16 : 0);
    }

    @Override // com.google.android.gms.internal.ads.zzann
    protected final void zzJ(zzanl zzanlVar, MediaCodec mediaCodec, zzajt zzajtVar, MediaCrypto mediaCrypto) throws zzans {
        zzarr zzarrVar;
        Point point;
        zzajt[] zzajtVarArr = this.zzh;
        int iMax = zzajtVar.zzj;
        int iMax2 = zzajtVar.zzk;
        int iZzag = zzag(zzajtVar);
        if (zzajtVarArr.length == 1) {
            zzarrVar = new zzarr(iMax, iMax2, iZzag);
        } else {
            boolean z = false;
            for (zzajt zzajtVar2 : zzajtVarArr) {
                if (zzai(zzanlVar.zzb, zzajtVar, zzajtVar2)) {
                    int i = zzajtVar2.zzj;
                    z |= i == -1 || zzajtVar2.zzk == -1;
                    iMax = Math.max(iMax, i);
                    iMax2 = Math.max(iMax2, zzajtVar2.zzk);
                    iZzag = Math.max(iZzag, zzag(zzajtVar2));
                }
            }
            if (z) {
                StringBuilder sb = new StringBuilder(66);
                sb.append("Resolutions unknown. Codec max resolution: ");
                sb.append(iMax);
                sb.append("x");
                sb.append(iMax2);
                Log.w("MediaCodecVideoRenderer", sb.toString());
                int i2 = zzajtVar.zzk;
                int i3 = zzajtVar.zzj;
                int i4 = i2 > i3 ? i2 : i3;
                int i5 = i2 <= i3 ? i2 : i3;
                float f = i5 / i4;
                int[] iArr = zzb;
                int length = iArr.length;
                int i6 = 0;
                while (true) {
                    if (i6 < 9) {
                        int i7 = iArr[i6];
                        int[] iArr2 = iArr;
                        int i8 = (int) (i7 * f);
                        if (i7 > i4 && i8 > i5) {
                            int i9 = i4;
                            int i10 = i5;
                            if (zzarj.zza >= 21) {
                                int i11 = i2 <= i3 ? i7 : i8;
                                if (i2 <= i3) {
                                    i7 = i8;
                                }
                                Point pointZzf = zzanlVar.zzf(i11, i7);
                                if (zzanlVar.zze(pointZzf.x, pointZzf.y, zzajtVar.zzl)) {
                                    point = pointZzf;
                                    break;
                                }
                                i6++;
                                iArr = iArr2;
                                i4 = i9;
                                i5 = i10;
                            } else {
                                int iZze = zzarj.zze(i7, 16) * 16;
                                int iZze2 = zzarj.zze(i8, 16) * 16;
                                if (iZze * iZze2 <= zzanw.zzc()) {
                                    int i12 = i2 <= i3 ? iZze : iZze2;
                                    if (i2 <= i3) {
                                        iZze = iZze2;
                                    }
                                    point = new Point(i12, iZze);
                                    break;
                                }
                                i6++;
                                iArr = iArr2;
                                i4 = i9;
                                i5 = i10;
                            }
                        }
                    }
                    point = null;
                    break;
                }
                if (point != null) {
                    iMax = Math.max(iMax, point.x);
                    iMax2 = Math.max(iMax2, point.y);
                    iZzag = Math.max(iZzag, zzah(zzajtVar.zzf, iMax, iMax2));
                    StringBuilder sb2 = new StringBuilder(57);
                    sb2.append("Codec max resolution adjusted to: ");
                    sb2.append(iMax);
                    sb2.append("x");
                    sb2.append(iMax2);
                    Log.w("MediaCodecVideoRenderer", sb2.toString());
                }
            }
            zzarrVar = new zzarr(iMax, iMax2, iZzag);
        }
        this.zzi = zzarrVar;
        boolean z2 = this.zzf;
        MediaFormat mediaFormatZzl = zzajtVar.zzl();
        mediaFormatZzl.setInteger("max-width", zzarrVar.zza);
        mediaFormatZzl.setInteger("max-height", zzarrVar.zzb);
        int i13 = zzarrVar.zzc;
        if (i13 != -1) {
            mediaFormatZzl.setInteger("max-input-size", i13);
        }
        if (z2) {
            mediaFormatZzl.setInteger("auto-frc", 0);
        }
        if (this.zzj == null) {
            zzaqu.zzd(zzT(zzanlVar.zzd));
            if (this.zzk == null) {
                this.zzk = zzarp.zzb(this.zzc, zzanlVar.zzd);
            }
            this.zzj = this.zzk;
        }
        mediaCodec.configure(mediaFormatZzl, this.zzj, (MediaCrypto) null, 0);
        int i14 = zzarj.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzann
    protected final void zzK(String str, long j, long j2) {
        this.zze.zzb(str, j, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzann
    protected final void zzL(zzajt zzajtVar) throws zzajf {
        super.zzL(zzajtVar);
        this.zze.zzc(zzajtVar);
        float f = zzajtVar.zzn;
        if (f == -1.0f) {
            f = 1.0f;
        }
        this.zzr = f;
        this.zzq = zzaj(zzajtVar);
    }

    @Override // com.google.android.gms.internal.ads.zzann
    protected final void zzM(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        boolean z = false;
        if (mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top")) {
            z = true;
        }
        this.zzs = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
        this.zzt = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        this.zzv = this.zzr;
        if (zzarj.zza >= 21) {
            int i = this.zzq;
            if (i == 90 || i == 270) {
                int i2 = this.zzs;
                this.zzs = this.zzt;
                this.zzt = i2;
                this.zzv = 1.0f / this.zzv;
            }
        } else {
            this.zzu = this.zzq;
        }
        mediaCodec.setVideoScalingMode(1);
    }

    protected final void zzN(MediaCodec mediaCodec, int i, long j) {
        zzarh.zza("skipVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        zzarh.zzb();
        this.zza.zze++;
    }

    protected final void zzO(MediaCodec mediaCodec, int i, long j) {
        zzac();
        zzarh.zza("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, true);
        zzarh.zzb();
        this.zza.zzd++;
        this.zzp = 0;
        zzS();
    }

    protected final void zzP(MediaCodec mediaCodec, int i, long j, long j2) {
        zzac();
        zzarh.zza("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, j2);
        zzarh.zzb();
        this.zza.zzd++;
        this.zzp = 0;
        zzS();
    }

    @Override // com.google.android.gms.internal.ads.zzann
    protected final boolean zzQ(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) {
        while (true) {
            int i3 = this.zzB;
            if (i3 == 0) {
                break;
            }
            long[] jArr = this.zzg;
            long j4 = jArr[0];
            if (j3 < j4) {
                break;
            }
            this.zzA = j4;
            int i4 = i3 - 1;
            this.zzB = i4;
            System.arraycopy(jArr, 1, jArr, 0, i4);
        }
        long j5 = j3 - this.zzA;
        if (z) {
            zzN(mediaCodec, i, j5);
            return true;
        }
        long j6 = j3 - j;
        if (this.zzj == this.zzk) {
            if (!zzaf(j6)) {
                return false;
            }
            zzN(mediaCodec, i, j5);
            return true;
        }
        if (!this.zzl) {
            if (zzarj.zza >= 21) {
                zzP(mediaCodec, i, j5, System.nanoTime());
            } else {
                zzO(mediaCodec, i, j5);
            }
            return true;
        }
        if (zze() != 2) {
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jNanoTime = System.nanoTime();
        long jZzc = this.zzd.zzc(j3, ((j6 - ((jElapsedRealtime * 1000) - j2)) * 1000) + jNanoTime);
        long j7 = (jZzc - jNanoTime) / 1000;
        if (!zzaf(j7)) {
            if (zzarj.zza >= 21) {
                if (j7 < 50000) {
                    zzP(mediaCodec, i, j5, jZzc);
                    return true;
                }
            } else if (j7 < 30000) {
                if (j7 > 11000) {
                    try {
                        Thread.sleep((j7 - 10000) / 1000);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                zzO(mediaCodec, i, j5);
                return true;
            }
            return false;
        }
        zzarh.zza("dropVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        zzarh.zzb();
        zzall zzallVar = this.zza;
        zzallVar.zzf++;
        this.zzo++;
        int i5 = this.zzp + 1;
        this.zzp = i5;
        zzallVar.zzg = Math.max(i5, zzallVar.zzg);
        if (this.zzo == -1) {
            zzae();
        }
        return true;
    }

    final void zzS() {
        if (this.zzl) {
            return;
        }
        this.zzl = true;
        this.zze.zzf(this.zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzann
    protected final boolean zzV(zzanl zzanlVar) {
        return this.zzj != null || zzT(zzanlVar.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzann
    protected final void zzY() {
        try {
            super.zzY();
        } finally {
            Surface surface = this.zzk;
            if (surface != null) {
                if (this.zzj == surface) {
                    this.zzj = null;
                }
                surface.release();
                this.zzk = null;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzann
    protected final void zzZ(zzalm zzalmVar) {
        int i = zzarj.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzann
    protected final boolean zzaa(MediaCodec mediaCodec, boolean z, zzajt zzajtVar, zzajt zzajtVar2) {
        if (!zzai(z, zzajtVar, zzajtVar2)) {
            return false;
        }
        int i = zzajtVar2.zzj;
        zzarr zzarrVar = this.zzi;
        return i <= zzarrVar.zza && zzajtVar2.zzk <= zzarrVar.zzb && zzajtVar2.zzg <= zzarrVar.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzajd, com.google.android.gms.internal.ads.zzajh
    public final void zzr(int i, Object obj) throws zzajf {
        if (i == 1) {
            Surface surfaceZzb = (Surface) obj;
            if (surfaceZzb == null) {
                Surface surface = this.zzk;
                if (surface != null) {
                    surfaceZzb = surface;
                } else {
                    zzanl zzanlVarZzX = zzX();
                    if (zzanlVarZzX != null && zzT(zzanlVarZzX.zzd)) {
                        surfaceZzb = zzarp.zzb(this.zzc, zzanlVarZzX.zzd);
                        this.zzk = surfaceZzb;
                    }
                }
            }
            if (this.zzj == surfaceZzb) {
                if (surfaceZzb == null || surfaceZzb == this.zzk) {
                    return;
                }
                zzad();
                if (this.zzl) {
                    this.zze.zzf(this.zzj);
                    return;
                }
                return;
            }
            this.zzj = surfaceZzb;
            int iZze = zze();
            if (iZze == 1 || iZze == 2) {
                MediaCodec mediaCodecZzW = zzW();
                if (zzarj.zza < 23 || mediaCodecZzW == null || surfaceZzb == null) {
                    zzY();
                    zzU();
                } else {
                    mediaCodecZzW.setOutputSurface(surfaceZzb);
                }
            }
            if (surfaceZzb == null || surfaceZzb == this.zzk) {
                zzab();
                this.zzl = false;
                int i2 = zzarj.zza;
            } else {
                zzad();
                this.zzl = false;
                int i3 = zzarj.zza;
                if (iZze == 2) {
                    this.zzm = C.TIME_UNSET;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzann, com.google.android.gms.internal.ads.zzajd
    protected final void zzs(boolean z) throws zzajf {
        super.zzs(z);
        int i = zzy().zzb;
        this.zze.zza(this.zza);
        this.zzd.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzajd
    protected final void zzt(zzajt[] zzajtVarArr, long j) throws zzajf {
        this.zzh = zzajtVarArr;
        if (this.zzA == C.TIME_UNSET) {
            this.zzA = j;
            return;
        }
        int i = this.zzB;
        if (i == 10) {
            long j2 = this.zzg[9];
            StringBuilder sb = new StringBuilder(65);
            sb.append("Too many stream changes, so dropping offset: ");
            sb.append(j2);
            Log.w("MediaCodecVideoRenderer", sb.toString());
        } else {
            this.zzB = i + 1;
        }
        this.zzg[this.zzB - 1] = j;
    }

    @Override // com.google.android.gms.internal.ads.zzann, com.google.android.gms.internal.ads.zzajd
    protected final void zzu(long j, boolean z) throws zzajf {
        super.zzu(j, z);
        this.zzl = false;
        int i = zzarj.zza;
        this.zzp = 0;
        int i2 = this.zzB;
        if (i2 != 0) {
            this.zzA = this.zzg[i2 - 1];
            this.zzB = 0;
        }
        this.zzm = C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzajd
    protected final void zzv() {
        this.zzo = 0;
        this.zzn = SystemClock.elapsedRealtime();
        this.zzm = C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzajd
    protected final void zzw() {
        zzae();
    }

    @Override // com.google.android.gms.internal.ads.zzann, com.google.android.gms.internal.ads.zzajd
    protected final void zzx() {
        this.zzs = -1;
        this.zzt = -1;
        this.zzv = -1.0f;
        this.zzr = -1.0f;
        this.zzA = C.TIME_UNSET;
        this.zzB = 0;
        zzab();
        this.zzl = false;
        int i = zzarj.zza;
        this.zzd.zzb();
        try {
            super.zzx();
        } finally {
            this.zza.zza();
            this.zze.zzg(this.zza);
        }
    }
}
