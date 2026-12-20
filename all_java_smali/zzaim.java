package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.util.Log;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import com.google.android.exoplayer2.C;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzaim {
    private final zzaid zza = new zzaid();
    private final WindowManager zzb;
    private final zzail zzc;
    private final zzaik zzd;
    private boolean zze;
    private Surface zzf;
    private float zzg;
    private float zzh;
    private float zzi;
    private float zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzq;

    public zzaim(Context context) {
        zzaik zzaikVar = null;
        if (context != null) {
            context = context.getApplicationContext();
            this.zzb = (WindowManager) context.getSystemService("window");
        } else {
            this.zzb = null;
        }
        if (this.zzb != null) {
            if (zzaht.zza >= 17) {
                if (context == null) {
                    throw null;
                }
                DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
                if (displayManager != null) {
                    zzaikVar = new zzaik(this, displayManager);
                }
            }
            this.zzd = zzaikVar;
            this.zzc = zzail.zza();
        } else {
            this.zzd = null;
            this.zzc = null;
        }
        this.zzk = C.TIME_UNSET;
        this.zzl = C.TIME_UNSET;
        this.zzg = -1.0f;
        this.zzj = 1.0f;
    }

    private final void zzl() {
        this.zzm = 0L;
        this.zzp = -1L;
        this.zzn = -1L;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    /* JADX WARN: Code duplicated, block: B:34:0x0069 A[RETURN] */
    private final void zzm() {
        if (zzaht.zza < 30 || this.zzf == null) {
            return;
        }
        float fZzg = this.zza.zzc() ? this.zza.zzg() : this.zzg;
        float f = this.zzh;
        if (fZzg == f) {
            return;
        }
        boolean z = true;
        if (fZzg != -1.0f && f != -1.0f) {
            float f2 = 1.0f;
            if (this.zza.zzc() && this.zza.zze() >= 5000000000L) {
                f2 = 0.02f;
            }
            if (Math.abs(fZzg - this.zzh) < f2) {
                z = false;
            }
            if (!z) {
                return;
            }
        } else if (fZzg == -1.0f) {
            if (this.zza.zzd() < 30) {
                z = false;
            }
            if (!z) {
                return;
            }
        }
        this.zzh = fZzg;
        zzn(false);
    }

    private final void zzn(boolean z) {
        Surface surface;
        if (zzaht.zza < 30 || (surface = this.zzf) == null) {
            return;
        }
        float f = 0.0f;
        if (this.zze) {
            float f2 = this.zzh;
            if (f2 != -1.0f) {
                f = this.zzj * f2;
            }
        }
        if (z || this.zzi != f) {
            this.zzi = f;
            zzp(surface, f);
        }
    }

    private final void zzo() {
        Surface surface;
        if (zzaht.zza < 30 || (surface = this.zzf) == null || this.zzi == 0.0f) {
            return;
        }
        this.zzi = 0.0f;
        zzp(surface, 0.0f);
    }

    private static void zzp(Surface surface, float f) {
        try {
            surface.setFrameRate(f, f == 0.0f ? 0 : 1);
        } catch (IllegalStateException e) {
            zzagm.zzb("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzq() {
        WindowManager windowManager = this.zzb;
        if (windowManager == null) {
            throw null;
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        if (defaultDisplay == null) {
            Log.w("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.zzk = C.TIME_UNSET;
            this.zzl = C.TIME_UNSET;
        } else {
            double refreshRate = defaultDisplay.getRefreshRate();
            Double.isNaN(refreshRate);
            long j = (long) (1.0E9d / refreshRate);
            this.zzk = j;
            this.zzl = (j * 80) / 100;
        }
    }

    public final void zza() {
        if (this.zzb != null) {
            zzail zzailVar = this.zzc;
            if (zzailVar == null) {
                throw null;
            }
            zzailVar.zzb();
            zzaik zzaikVar = this.zzd;
            if (zzaikVar != null) {
                zzaikVar.zza();
            }
            zzq();
        }
    }

    public final void zzb() {
        this.zze = true;
        zzl();
        zzn(false);
    }

    public final void zzc(Surface surface) {
        if (true == (surface instanceof zzaib)) {
            surface = null;
        }
        if (this.zzf == surface) {
            return;
        }
        zzo();
        this.zzf = surface;
        zzn(true);
    }

    public final void zzd() {
        zzl();
    }

    public final void zze(float f) {
        this.zzj = f;
        zzl();
        zzn(false);
    }

    public final void zzf(float f) {
        this.zzg = f;
        this.zza.zza();
        zzm();
    }

    public final void zzg(long j) {
        long j2 = this.zzn;
        if (j2 != -1) {
            this.zzp = j2;
            this.zzq = this.zzo;
        }
        this.zzm++;
        this.zza.zzb(j * 1000);
        zzm();
    }

    public final void zzh() {
        this.zze = false;
        zzo();
    }

    public final void zzi() {
        if (this.zzb != null) {
            zzaik zzaikVar = this.zzd;
            if (zzaikVar != null) {
                zzaikVar.zzb();
            }
            zzail zzailVar = this.zzc;
            if (zzailVar == null) {
                throw null;
            }
            zzailVar.zzc();
        }
    }

    public final long zzj(long j) {
        long j2;
        if (this.zzp != -1 && this.zza.zzc()) {
            long jZzf = this.zzq + ((long) ((this.zza.zzf() * (this.zzm - this.zzp)) / this.zzj));
            if (Math.abs(j - jZzf) <= 20000000) {
                j = jZzf;
            } else {
                zzl();
            }
        }
        this.zzn = this.zzm;
        this.zzo = j;
        zzail zzailVar = this.zzc;
        if (zzailVar == null || this.zzk == C.TIME_UNSET) {
            return j;
        }
        long j3 = zzailVar.zza;
        if (j3 == C.TIME_UNSET) {
            return j;
        }
        long j4 = this.zzk;
        long j5 = j3 + (((j - j3) / j4) * j4);
        if (j <= j5) {
            j2 = j5 - j4;
        } else {
            j5 = j4 + j5;
            j2 = j5;
        }
        if (j5 - j >= j - j2) {
            j5 = j2;
        }
        return j5 - this.zzl;
    }
}
