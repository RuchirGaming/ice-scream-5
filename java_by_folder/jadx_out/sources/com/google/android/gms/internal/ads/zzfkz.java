package com.google.android.gms.internal.ads;

import com.ironsource.sdk.constants.Constants;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
abstract class zzfkz<T> extends AtomicReference<Runnable> implements Runnable {
    private static final Runnable zza = new zzfky(null);
    private static final Runnable zzb = new zzfky(null);
    private static final Runnable zzc = new zzfky(null);

    zzfkz() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        T tZza;
        Thread threadCurrentThread = Thread.currentThread();
        if (compareAndSet(null, threadCurrentThread)) {
            boolean z = !zzd();
            if (z) {
                try {
                    tZza = zza();
                } catch (Throwable th) {
                    if (!compareAndSet(threadCurrentThread, zza)) {
                        Runnable runnable = get();
                        boolean z2 = false;
                        int i = 0;
                        while (true) {
                            if (runnable != zzb && runnable != zzc) {
                                break;
                            }
                            i++;
                            if (i > 1000) {
                                Runnable runnable2 = zzc;
                                if (runnable == runnable2 || compareAndSet(zzb, runnable2)) {
                                    z2 = Thread.interrupted() || z2;
                                    LockSupport.park(this);
                                }
                            } else {
                                Thread.yield();
                            }
                            runnable = get();
                        }
                        if (z2) {
                            threadCurrentThread.interrupt();
                        }
                    }
                    zzf(null, th);
                    return;
                }
            } else {
                tZza = null;
            }
            if (!compareAndSet(threadCurrentThread, zza)) {
                Runnable runnable3 = get();
                boolean z3 = false;
                int i2 = 0;
                while (true) {
                    if (runnable3 != zzb && runnable3 != zzc) {
                        break;
                    }
                    i2++;
                    if (i2 > 1000) {
                        Runnable runnable4 = zzc;
                        if (runnable3 == runnable4 || compareAndSet(zzb, runnable4)) {
                            z3 = Thread.interrupted() || z3;
                            LockSupport.park(this);
                        }
                    } else {
                        Thread.yield();
                    }
                    runnable3 = get();
                }
                if (z3) {
                    threadCurrentThread.interrupt();
                }
            }
            if (z) {
                zzf(tZza, null);
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String string;
        Runnable runnable = get();
        if (runnable == zza) {
            string = "running=[DONE]";
        } else if (runnable == zzb) {
            string = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            String name = ((Thread) runnable).getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 21);
            sb.append("running=[RUNNING ON ");
            sb.append(name);
            sb.append(Constants.RequestParameters.RIGHT_BRACKETS);
            string = sb.toString();
        } else {
            string = "running=[NOT STARTED YET]";
        }
        String strZzc = zzc();
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 2 + String.valueOf(strZzc).length());
        sb2.append(string);
        sb2.append(", ");
        sb2.append(strZzc);
        return sb2.toString();
    }

    abstract T zza() throws Exception;

    abstract String zzc();

    abstract boolean zzd();

    abstract void zzf(@NullableDecl T t, @NullableDecl Throwable th);

    final void zzg() {
        Runnable runnable = get();
        if ((runnable instanceof Thread) && compareAndSet(runnable, zzb)) {
            try {
                ((Thread) runnable).interrupt();
                if (getAndSet(zza) == zzc) {
                }
            } finally {
                if (getAndSet(zza) == zzc) {
                    LockSupport.unpark((Thread) runnable);
                }
            }
        }
    }
}
