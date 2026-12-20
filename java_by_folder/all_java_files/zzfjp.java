package com.google.android.gms.internal.ads;

import com.ironsource.sdk.constants.Constants;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
abstract class zzfjp<I, O, F, T> extends zzfki<O> implements Runnable {
    public static final /* synthetic */ int zzc = 0;

    @NullableDecl
    zzfla<? extends I> zza;

    @NullableDecl
    F zzb;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        zzfla<? extends I> zzflaVar = this.zza;
        F f = this.zzb;
        if ((isCancelled() | (zzflaVar == null)) || (f == null)) {
            return;
        }
        this.zza = null;
        if (zzflaVar.isCancelled()) {
            zzj(zzflaVar);
            return;
        }
        try {
            try {
                Object objZzb = zzb(f, zzfks.zzq(zzflaVar));
                this.zzb = null;
                zza(objZzb);
            } catch (Throwable th) {
                try {
                    zzi(th);
                } finally {
                    this.zzb = null;
                }
            }
        } catch (Error e) {
            zzi(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (RuntimeException e2) {
            zzi(e2);
        } catch (ExecutionException e3) {
            zzi(e3.getCause());
        }
    }

    abstract void zza(@NullableDecl T t);

    @NullableDecl
    abstract T zzb(F f, @NullableDecl I i) throws Exception;

    @Override // com.google.android.gms.internal.ads.zzfjl
    protected final String zzc() {
        String string;
        zzfla<? extends I> zzflaVar = this.zza;
        F f = this.zzb;
        String strZzc = super.zzc();
        if (zzflaVar != null) {
            String strValueOf = String.valueOf(zzflaVar);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 16);
            sb.append("inputFuture=[");
            sb.append(strValueOf);
            sb.append("], ");
            string = sb.toString();
        } else {
            string = "";
        }
        if (f == null) {
            if (strZzc == null) {
                return null;
            }
            String strValueOf2 = String.valueOf(string);
            return strZzc.length() != 0 ? strValueOf2.concat(strZzc) : new String(strValueOf2);
        }
        String strValueOf3 = String.valueOf(f);
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 11 + String.valueOf(strValueOf3).length());
        sb2.append(string);
        sb2.append("function=[");
        sb2.append(strValueOf3);
        sb2.append(Constants.RequestParameters.RIGHT_BRACKETS);
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfjl
    protected final void zzd() {
        zzl(this.zza);
        this.zza = null;
        this.zzb = null;
    }

    zzfjp(zzfla<? extends I> zzflaVar, F f) {
        if (zzflaVar == null) {
            throw null;
        }
        this.zza = zzflaVar;
        if (f == null) {
            throw null;
        }
        this.zzb = f;
    }
}
