package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.DefaultLoadControl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzchd {
    private final zzaek zza = new zzaek(true, 65536);
    private long zzb = 15000000;
    private long zzc = 30000000;
    private long zzd = 2500000;
    private long zze = 5000000;
    private int zzf;
    private boolean zzg;

    zzchd() {
    }

    public final void zza() {
        zzj(false);
    }

    public final void zzb() {
        zzj(true);
    }

    public final void zzc() {
        zzj(true);
    }

    public final boolean zzd(long j, long j2, float f) {
        char c;
        boolean z = true;
        if (j2 > this.zzc) {
            c = 0;
        } else {
            c = j2 < this.zzb ? (char) 2 : (char) 1;
        }
        int iZzg = this.zza.zzg();
        int i = this.zzf;
        if (c != 2 && (c != 1 || !this.zzg || iZzg >= i)) {
            z = false;
        }
        this.zzg = z;
        return z;
    }

    public final boolean zze(long j, float f, boolean z, long j2) {
        long j3 = z ? this.zze : this.zzd;
        return j3 <= 0 || j >= j3;
    }

    public final synchronized void zzf(int i) {
        this.zzb = ((long) i) * 1000;
    }

    public final synchronized void zzg(int i) {
        this.zzc = ((long) i) * 1000;
    }

    public final synchronized void zzh(int i) {
        this.zzd = ((long) i) * 1000;
    }

    public final synchronized void zzi(int i) {
        this.zze = ((long) i) * 1000;
    }

    final void zzj(boolean z) {
        this.zzf = 0;
        this.zzg = false;
        if (z) {
            this.zza.zza();
        }
    }

    public final zzaek zzk() {
        return this.zza;
    }

    public final void zzl(zzlg[] zzlgVarArr, zzach zzachVar, zzacs[] zzacsVarArr) {
        this.zzf = 0;
        for (int i = 0; i < 2; i++) {
            if (zzacsVarArr[i] != null) {
                this.zzf += zzlgVarArr[i].zza() != 1 ? DefaultLoadControl.DEFAULT_VIDEO_BUFFER_SIZE : 13107200;
            }
        }
        this.zza.zzb(this.zzf);
    }
}
