package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzaia extends HandlerThread implements Handler.Callback {
    private zzaga zza;
    private Handler zzb;
    private Error zzc;
    private RuntimeException zzd;
    private zzaib zze;

    public zzaia() {
        super("ExoPlayer:DummySurface");
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        try {
            if (i == 1) {
                try {
                    int i2 = message.arg1;
                    zzaga zzagaVar = this.zza;
                    if (zzagaVar == null) {
                        throw null;
                    }
                    zzagaVar.zza(i2);
                    this.zze = new zzaib(this, this.zza.zzc(), i2 != 0, null);
                    synchronized (this) {
                        notify();
                    }
                    return true;
                } catch (Error e) {
                    zzagm.zzb("DummySurface", "Failed to initialize dummy surface", e);
                    this.zzc = e;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e2) {
                    zzagm.zzb("DummySurface", "Failed to initialize dummy surface", e2);
                    this.zzd = e2;
                    synchronized (this) {
                        notify();
                    }
                }
            } else {
                if (i != 2) {
                    return true;
                }
                try {
                    zzaga zzagaVar2 = this.zza;
                    if (zzagaVar2 == null) {
                        throw null;
                    }
                    zzagaVar2.zzb();
                    return true;
                } catch (Throwable th) {
                    try {
                        zzagm.zzb("DummySurface", "Failed to release dummy surface", th);
                    } finally {
                        quit();
                    }
                }
            }
        } catch (Throwable th2) {
            synchronized (this) {
                notify();
                throw th2;
            }
        }
    }

    public final zzaib zza(int i) {
        boolean z;
        start();
        Handler handler = new Handler(getLooper(), this);
        this.zzb = handler;
        this.zza = new zzaga(handler, null);
        synchronized (this) {
            z = false;
            this.zzb.obtainMessage(1, i, 0).sendToTarget();
            while (this.zze == null && this.zzd == null && this.zzc == null) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = this.zzd;
        if (runtimeException != null) {
            throw runtimeException;
        }
        Error error = this.zzc;
        if (error != null) {
            throw error;
        }
        zzaib zzaibVar = this.zze;
        if (zzaibVar != null) {
            return zzaibVar;
        }
        throw null;
    }

    public final void zzb() {
        Handler handler = this.zzb;
        if (handler == null) {
            throw null;
        }
        handler.sendEmptyMessage(2);
    }
}
