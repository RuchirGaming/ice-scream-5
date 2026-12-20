package com.google.android.gms.internal.ads;

import com.ironsource.sdk.constants.Constants;
import java.lang.Throwable;
import java.util.concurrent.ExecutionException;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
abstract class zzfjk<V, X extends Throwable, F, T> extends zzfki<V> implements Runnable {

    @NullableDecl
    zzfla<? extends V> zza;

    @NullableDecl
    Class<X> zzb;

    @NullableDecl
    F zzc;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [F, java.lang.Class<X extends java.lang.Throwable>] */
    @Override // java.lang.Runnable
    public final void run() {
        Object objZzq;
        zzfla<? extends V> zzflaVar = this.zza;
        Class<X> cls = this.zzb;
        F f = this.zzc;
        if (((f == null) || ((zzflaVar == 0) | (cls == null))) || isCancelled()) {
            return;
        }
        ?? r3 = (Class<X>) null;
        this.zza = null;
        try {
            th = zzflaVar instanceof zzfls ? ((zzfls) zzflaVar).zzk() : null;
            objZzq = th == null ? zzfks.zzq(zzflaVar) : null;
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                String strValueOf = String.valueOf(zzflaVar.getClass());
                String strValueOf2 = String.valueOf(e.getClass());
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 35 + String.valueOf(strValueOf2).length());
                sb.append("Future type ");
                sb.append(strValueOf);
                sb.append(" threw ");
                sb.append(strValueOf2);
                sb.append(" without a cause");
                cause = new NullPointerException(sb.toString());
            }
            th = cause;
        } catch (Throwable th) {
            th = th;
        }
        if (th == null) {
            zzh(objZzq);
            return;
        }
        if (!cls.isInstance(th)) {
            zzj(zzflaVar);
            return;
        }
        try {
            Object objZzb = zzb(f, th);
            this.zzb = null;
            this.zzc = null;
            zza(objZzb);
        } catch (Throwable th2) {
            try {
                zzi(th2);
            } finally {
                this.zzb = null;
                this.zzc = null;
            }
        }
    }

    abstract void zza(@NullableDecl T t);

    @NullableDecl
    abstract T zzb(F f, X x) throws Exception;

    @Override // com.google.android.gms.internal.ads.zzfjl
    protected final String zzc() {
        String string;
        zzfla<? extends V> zzflaVar = this.zza;
        Class<X> cls = this.zzb;
        F f = this.zzc;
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
        if (cls == null || f == null) {
            if (strZzc == null) {
                return null;
            }
            String strValueOf2 = String.valueOf(string);
            return strZzc.length() != 0 ? strValueOf2.concat(strZzc) : new String(strValueOf2);
        }
        String strValueOf3 = String.valueOf(cls);
        String strValueOf4 = String.valueOf(f);
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 29 + String.valueOf(strValueOf3).length() + String.valueOf(strValueOf4).length());
        sb2.append(string);
        sb2.append("exceptionType=[");
        sb2.append(strValueOf3);
        sb2.append("], fallback=[");
        sb2.append(strValueOf4);
        sb2.append(Constants.RequestParameters.RIGHT_BRACKETS);
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfjl
    protected final void zzd() {
        zzl(this.zza);
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
    }

    zzfjk(zzfla<? extends V> zzflaVar, Class<X> cls, F f) {
        if (zzflaVar == null) {
            throw null;
        }
        this.zza = zzflaVar;
        this.zzb = cls;
        if (f == null) {
            throw null;
        }
        this.zzc = f;
    }
}
