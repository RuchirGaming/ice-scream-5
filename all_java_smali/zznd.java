package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.exoplayer2.C;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zznd {
    private long zzA;
    private long zzB;
    private long zzC;
    private boolean zzD;
    private long zzE;
    private long zzF;
    private final zznc zza;
    private final long[] zzb;
    private AudioTrack zzc;
    private int zzd;
    private int zze;
    private zznb zzf;
    private int zzg;
    private boolean zzh;
    private long zzi;
    private float zzj;
    private boolean zzk;
    private long zzl;
    private long zzm;
    private Method zzn;
    private long zzo;
    private boolean zzp;
    private boolean zzq;
    private long zzr;
    private long zzs;
    private long zzt;
    private long zzu;
    private int zzv;
    private int zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    public zznd(zznc zzncVar) {
        this.zza = zzncVar;
        if (zzaht.zza >= 18) {
            try {
                this.zzn = AudioTrack.class.getMethod("getLatency", (Class[]) null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.zzb = new long[10];
    }

    private final long zzm(long j) {
        return (j * 1000000) / ((long) this.zzg);
    }

    private final void zzn() {
        this.zzl = 0L;
        this.zzw = 0;
        this.zzv = 0;
        this.zzm = 0L;
        this.zzC = 0L;
        this.zzF = 0L;
        this.zzk = false;
    }

    private final long zzo() {
        AudioTrack audioTrack = this.zzc;
        if (audioTrack == null) {
            throw null;
        }
        if (this.zzx != C.TIME_UNSET) {
            return Math.min(this.zzA, this.zzz + ((((SystemClock.elapsedRealtime() * 1000) - this.zzx) * ((long) this.zzg)) / 1000000));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.zzh) {
            if (playState == 2) {
                if (playbackHeadPosition == 0) {
                    this.zzu = this.zzs;
                }
                playState = 2;
            }
            playbackHeadPosition += this.zzu;
        }
        if (zzaht.zza <= 29) {
            if (playbackHeadPosition == 0 && this.zzs > 0 && playState == 3) {
                if (this.zzy == C.TIME_UNSET) {
                    this.zzy = SystemClock.elapsedRealtime();
                }
                return this.zzs;
            }
            this.zzy = C.TIME_UNSET;
        }
        if (this.zzs > playbackHeadPosition) {
            this.zzt++;
        }
        this.zzs = playbackHeadPosition;
        return playbackHeadPosition + (this.zzt << 32);
    }

    public final void zza(AudioTrack audioTrack, boolean z, int i, int i2, int i3) {
        this.zzc = audioTrack;
        this.zzd = i2;
        this.zze = i3;
        this.zzf = new zznb(audioTrack);
        this.zzg = audioTrack.getSampleRate();
        this.zzh = false;
        boolean zZzO = zzaht.zzO(i);
        this.zzq = zZzO;
        this.zzi = zZzO ? zzm(i3 / i2) : -9223372036854775807L;
        this.zzs = 0L;
        this.zzt = 0L;
        this.zzu = 0L;
        this.zzp = false;
        this.zzx = C.TIME_UNSET;
        this.zzy = C.TIME_UNSET;
        this.zzr = 0L;
        this.zzo = 0L;
        this.zzj = 1.0f;
    }

    public final long zzb(boolean z) {
        long jZzm;
        Method method;
        Method method2;
        zznd zzndVar = this;
        AudioTrack audioTrack = zzndVar.zzc;
        if (audioTrack == null) {
            throw null;
        }
        if (audioTrack.getPlayState() == 3) {
            long jZzm2 = zzndVar.zzm(zzo());
            if (jZzm2 != 0) {
                long jNanoTime = System.nanoTime() / 1000;
                if (jNanoTime - zzndVar.zzm >= 30000) {
                    long[] jArr = zzndVar.zzb;
                    int i = zzndVar.zzv;
                    jArr[i] = jZzm2 - jNanoTime;
                    zzndVar.zzv = (i + 1) % 10;
                    int i2 = zzndVar.zzw;
                    if (i2 < 10) {
                        zzndVar.zzw = i2 + 1;
                    }
                    zzndVar.zzm = jNanoTime;
                    zzndVar.zzl = 0L;
                    int i3 = 0;
                    while (true) {
                        int i4 = zzndVar.zzw;
                        if (i3 >= i4) {
                            break;
                        }
                        zzndVar.zzl += zzndVar.zzb[i3] / ((long) i4);
                        i3++;
                    }
                }
                if (!zzndVar.zzh) {
                    zznb zznbVar = zzndVar.zzf;
                    if (zznbVar == null) {
                        throw null;
                    }
                    if (zznbVar.zza(jNanoTime)) {
                        long jZzf = zznbVar.zzf();
                        long jZzg = zznbVar.zzg();
                        if (Math.abs(jZzf - jNanoTime) > 5000000) {
                            zznm zznmVar = (zznm) zzndVar.zza;
                            long jZzP = zznmVar.zza.zzP();
                            long jZzQ = zznmVar.zza.zzQ();
                            StringBuilder sb = new StringBuilder(180);
                            sb.append("Spurious audio timestamp (system clock mismatch): ");
                            sb.append(jZzg);
                            sb.append(", ");
                            sb.append(jZzf);
                            sb.append(", ");
                            sb.append(jNanoTime);
                            sb.append(", ");
                            sb.append(jZzm2);
                            sb.append(", ");
                            sb.append(jZzP);
                            sb.append(", ");
                            sb.append(jZzQ);
                            Log.w("DefaultAudioSink", sb.toString());
                            zznbVar.zzb();
                        } else if (Math.abs(zzndVar.zzm(jZzg) - jZzm2) > 5000000) {
                            zznm zznmVar2 = (zznm) zzndVar.zza;
                            long jZzP2 = zznmVar2.zza.zzP();
                            long jZzQ2 = zznmVar2.zza.zzQ();
                            StringBuilder sb2 = new StringBuilder(182);
                            sb2.append("Spurious audio timestamp (frame position mismatch): ");
                            sb2.append(jZzg);
                            sb2.append(", ");
                            sb2.append(jZzf);
                            sb2.append(", ");
                            sb2.append(jNanoTime);
                            sb2.append(", ");
                            sb2.append(jZzm2);
                            sb2.append(", ");
                            sb2.append(jZzP2);
                            sb2.append(", ");
                            sb2.append(jZzQ2);
                            Log.w("DefaultAudioSink", sb2.toString());
                            zznbVar.zzb();
                        } else {
                            zznbVar.zzc();
                        }
                        zzndVar = this;
                    }
                    if (zzndVar.zzq && (method = zzndVar.zzn) != null && jNanoTime - zzndVar.zzr >= 500000) {
                        try {
                            AudioTrack audioTrack2 = zzndVar.zzc;
                            if (audioTrack2 != null) {
                                Integer num = (Integer) method.invoke(audioTrack2, new Object[0]);
                                int i5 = zzaht.zza;
                                long jIntValue = (((long) num.intValue()) * 1000) - zzndVar.zzi;
                                zzndVar.zzo = jIntValue;
                                long jMax = Math.max(jIntValue, 0L);
                                zzndVar.zzo = jMax;
                                if (jMax > 5000000) {
                                    StringBuilder sb3 = new StringBuilder(61);
                                    sb3.append("Ignoring impossibly large audio latency: ");
                                    sb3.append(jMax);
                                    Log.w("DefaultAudioSink", sb3.toString());
                                    zzndVar.zzo = 0L;
                                }
                                zzndVar.zzr = jNanoTime;
                            } else {
                                method2 = null;
                                try {
                                    throw null;
                                } catch (Exception unused) {
                                }
                            }
                        } catch (Exception unused2) {
                            method2 = null;
                        }
                        zzndVar.zzn = method2;
                        zzndVar.zzr = jNanoTime;
                    }
                }
            }
        }
        long jNanoTime2 = System.nanoTime() / 1000;
        zznb zznbVar2 = zzndVar.zzf;
        if (zznbVar2 == null) {
            throw null;
        }
        boolean zZzd = zznbVar2.zzd();
        if (zZzd) {
            jZzm = zzndVar.zzm(zznbVar2.zzg()) + zzaht.zzI(jNanoTime2 - zznbVar2.zzf(), zzndVar.zzj);
        } else {
            jZzm = zzndVar.zzw == 0 ? zzndVar.zzm(zzo()) : zzndVar.zzl + jNanoTime2;
            if (!z) {
                jZzm = Math.max(0L, jZzm - zzndVar.zzo);
            }
        }
        if (zzndVar.zzD != zZzd) {
            zzndVar.zzF = zzndVar.zzC;
            zzndVar.zzE = zzndVar.zzB;
        }
        long j = jNanoTime2 - zzndVar.zzF;
        if (j < 1000000) {
            long j2 = (j * 1000) / 1000000;
            jZzm = ((jZzm * j2) + ((1000 - j2) * (zzndVar.zzE + zzaht.zzI(j, zzndVar.zzj)))) / 1000;
        }
        if (!zzndVar.zzk) {
            long j3 = zzndVar.zzB;
            if (jZzm > j3) {
                zzndVar.zzk = true;
                long jCurrentTimeMillis = System.currentTimeMillis() - zzhx.zza(zzaht.zzJ(zzhx.zza(jZzm - j3), zzndVar.zzj));
                zznm zznmVar3 = (zznm) zzndVar.zza;
                if (zznmVar3.zza.zzk != null) {
                    ((zznu) zznmVar3.zza.zzk).zza.zzc.zzd(jCurrentTimeMillis);
                }
            }
        }
        zzndVar.zzC = jNanoTime2;
        zzndVar.zzB = jZzm;
        zzndVar.zzD = zZzd;
        return jZzm;
    }

    public final void zzc() {
        zznb zznbVar = this.zzf;
        if (zznbVar == null) {
            throw null;
        }
        zznbVar.zze();
    }

    public final boolean zzd() {
        AudioTrack audioTrack = this.zzc;
        if (audioTrack != null) {
            return audioTrack.getPlayState() == 3;
        }
        throw null;
    }

    public final boolean zze(long j) {
        AudioTrack audioTrack = this.zzc;
        if (audioTrack == null) {
            throw null;
        }
        int playState = audioTrack.getPlayState();
        if (this.zzh) {
            if (playState == 2) {
                this.zzp = false;
                return false;
            }
            if (playState == 1) {
                if (zzo() == 0) {
                    return false;
                }
                playState = 1;
            }
        }
        boolean z = this.zzp;
        boolean zZzj = zzj(j);
        this.zzp = zZzj;
        if (z && !zZzj && playState != 1) {
            zznc zzncVar = this.zza;
            int i = this.zze;
            long jZza = zzhx.zza(this.zzi);
            zznm zznmVar = (zznm) zzncVar;
            if (zznmVar.zza.zzk != null) {
                ((zznu) zznmVar.zza.zzk).zza.zzc.zze(i, jZza, SystemClock.elapsedRealtime() - zznmVar.zza.zzP);
            }
        }
        return true;
    }

    public final int zzf(long j) {
        return this.zze - ((int) (j - (zzo() * ((long) this.zzd))));
    }

    public final long zzg(long j) {
        return zzhx.zza(zzm(-zzo()));
    }

    public final boolean zzh(long j) {
        return this.zzy != C.TIME_UNSET && j > 0 && SystemClock.elapsedRealtime() - this.zzy >= 200;
    }

    public final void zzi(long j) {
        this.zzz = zzo();
        this.zzx = SystemClock.elapsedRealtime() * 1000;
        this.zzA = j;
    }

    public final boolean zzj(long j) {
        if (j > zzo()) {
            return true;
        }
        if (!this.zzh) {
            return false;
        }
        AudioTrack audioTrack = this.zzc;
        if (audioTrack != null) {
            return audioTrack.getPlayState() == 2 && zzo() == 0;
        }
        throw null;
    }

    public final boolean zzk() {
        zzn();
        if (this.zzx != C.TIME_UNSET) {
            return false;
        }
        zznb zznbVar = this.zzf;
        if (zznbVar == null) {
            throw null;
        }
        zznbVar.zze();
        return true;
    }

    public final void zzl() {
        zzn();
        this.zzc = null;
        this.zzf = null;
    }
}
